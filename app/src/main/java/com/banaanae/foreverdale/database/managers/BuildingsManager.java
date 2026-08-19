package com.banaanae.foreverdale.database.managers;

import com.banaanae.foreverdale.database.Database;
import com.banaanae.foreverdale.database.managers.components.StoredResourcesManager;
import com.banaanae.foreverdale.logic.LogicGameDefines;
import com.banaanae.foreverdale.logic.component.LogicComponent;
import com.banaanae.foreverdale.logic.component.LogicResourceStorageComponent;
import com.banaanae.foreverdale.logic.data.LogicData;
import com.banaanae.foreverdale.logic.data.LogicDataTables;
import com.banaanae.foreverdale.logic.data.TablesData.LogicBuildingData;
import com.banaanae.foreverdale.logic.data.TablesData.LogicBuildingSkinData;
import com.banaanae.foreverdale.logic.data.TablesData.LogicResourceData;
import com.banaanae.foreverdale.logic.reflectable.LogicGameObject;
import com.banaanae.foreverdale.logic.reflectable.scene.LogicBuilding;

import java.sql.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class BuildingsManager {
    public static void create(long accountId, LogicBuilding building) throws SQLException {
        String nextGlobalIdSql = """
            SELECT COALESCE(MAX(global_id), -1) + 1
            FROM game_objects
            WHERE owner_id = ?
            """;

        String createObjectSql = """
            INSERT INTO game_objects (owner_id, global_id, data, x, y)
            VALUES (?, ?, ?, ?, ?)
            RETURNING id
            """;

        String createBuildingSql = """
            INSERT INTO buildings (id, state)
            VALUES (?, ?)
            """;

        try (Connection connection = Database.getConnection()) {
            connection.setAutoCommit(false);

            try {
                // Generate a global ID if one wasn't supplied.
                if (building.getReflectableId() == 0) {
                    try (PreparedStatement statement = connection.prepareStatement(nextGlobalIdSql)) {
                        statement.setLong(1, accountId);

                        try (ResultSet result = statement.executeQuery()) {
                            if (!result.next()) {
                                throw new SQLException("Failed to generate global ID");
                            }

                            building.setReflectableId(result.getInt(1));
                        }
                    }
                }

                long objectId;

                // Create the game object and get its generated ID.
                try (PreparedStatement statement = connection.prepareStatement(createObjectSql)) {

                    statement.setLong(1, accountId);
                    statement.setInt(2, building.getReflectableId());
                    statement.setInt(3, building.getData().getGlobalId());
                    statement.setInt(4, building.x);
                    statement.setInt(5, building.y);

                    try (ResultSet result = statement.executeQuery()) {
                        if (!result.next()) {
                            throw new SQLException("Failed to create game object");
                        }

                        objectId = result.getLong("id");
                    }
                }

                // Components

                for (Map.Entry<Integer, LogicComponent> entry : building.getComponents().entrySet()) {
                    switch (entry.getKey()) {
                        case 1: {
                            HashMap<LogicResourceData, Integer> resources = ((LogicResourceStorageComponent) entry.getValue()).storedResources;
                            for (Map.Entry<LogicResourceData, Integer> res : resources.entrySet()) {
                                StoredResourcesManager.add(connection, accountId, res.getKey().getGlobalId(), res.getValue());
                            }
                        }
                        default: {
                            // TODO
                        }
                    }
                }

                // Create the building using the game object's ID.
                try (PreparedStatement statement = connection.prepareStatement(createBuildingSql)) {
                    statement.setLong(1, objectId);
                    statement.setInt(2, building.state);

                    statement.executeUpdate();
                }

                connection.commit();

            } catch (SQLException e) {
                connection.rollback();
                throw e;
            }
        }
    }

    public static void move(long accountId, int globalId, int tileX, int tileY, int orientation) throws SQLException {
        String findSql = """
                SELECT go.id
                FROM game_objects go
                INNER JOIN buildings b ON b.id = go.id
                WHERE go.owner_id = ?
                  AND go.global_id = ?
                """;

        String moveObjectSql = """
                UPDATE game_objects
                SET x = ?, y = ?
                WHERE id = ?
                """;

        String updateBuildingSql = """
                UPDATE buildings
                SET orientation = ?
                WHERE id = ?
                """;

        try (Connection connection = Database.getDataSource().getConnection()) {
            connection.setAutoCommit(false);

            try {
                long objectId;
                try (PreparedStatement statement = connection.prepareStatement(findSql)) {

                    statement.setLong(1, accountId);
                    statement.setInt(2, globalId);

                    try (ResultSet result = statement.executeQuery()) {

                        if (!result.next()) {
                            throw new SQLException("Building not found for account " + accountId + " with global ID " + globalId);
                        }

                        objectId = result.getLong("id");
                    }
                }

                try (PreparedStatement statement = connection.prepareStatement(moveObjectSql)) {
                    statement.setInt(1, tileX);
                    statement.setInt(2, tileY);
                    statement.setLong(3, objectId);

                    statement.executeUpdate();
                }

                try (PreparedStatement statement = connection.prepareStatement(updateBuildingSql)) {
                    statement.setLong(1, orientation);
                    statement.setLong(2, objectId);

                    statement.executeUpdate();
                }

                connection.commit();

            } catch (SQLException e) {
                connection.rollback();
                throw e;
            }
        }
    }

    public static void setState(long accountId, int globalId, int newState) throws SQLException {
        String findSql = """
                SELECT go.id
                FROM game_objects go
                INNER JOIN buildings b ON b.id = go.id
                WHERE go.owner_id = ?
                  AND go.global_id = ?
                """;

        String setStateSql = """
                UPDATE buildings
                SET state = ?
                WHERE id = ?
                """;

        try (Connection connection = Database.getDataSource().getConnection()) {
            connection.setAutoCommit(false);

            try {
                long objectId;
                try (PreparedStatement statement = connection.prepareStatement(findSql)) {

                    statement.setLong(1, accountId);
                    statement.setInt(2, globalId);

                    try (ResultSet result = statement.executeQuery()) {

                        if (!result.next()) {
                            throw new SQLException("Building not found for account " + accountId + " with global ID " + globalId);
                        }

                        objectId = result.getLong("id");
                    }
                }

                try (PreparedStatement statement = connection.prepareStatement(setStateSql)) {
                    statement.setInt(1, newState);
                    statement.setLong(2, objectId);

                    statement.executeUpdate();
                }

                connection.commit();

            } catch (SQLException e) {
                connection.rollback();
                throw e;
            }
        }
    }

    public static LogicBuilding load(ResultSet rs) throws SQLException {
        LogicBuilding building = new LogicBuilding();

        building.state = rs.getInt("state");

        Array sitesArray = rs.getArray("sites");
        if (sitesArray != null) {
            Integer[] sites = (Integer[]) sitesArray.getArray();
            building.sites = new ArrayList<>(Arrays.asList(sites));
        }

        building.orientation = rs.getInt("orientation");
        building.roofc = rs.getInt("roofc");
        building.stored = rs.getBoolean("stored");

        Integer skin = (Integer) rs.getObject("skin");
        if (skin != null) {
            building.skin = (LogicBuildingSkinData) LogicDataTables.getDataById(skin);
        }

        return building;
    }
}