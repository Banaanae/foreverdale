package com.banaanae.foreverdale.database.managers;

import com.banaanae.foreverdale.database.Database;
import com.banaanae.foreverdale.logic.LogicGameDefines;
import com.banaanae.foreverdale.logic.data.LogicData;
import com.banaanae.foreverdale.logic.data.LogicDataTables;
import com.banaanae.foreverdale.logic.data.TablesData.LogicBuildingData;
import com.banaanae.foreverdale.logic.data.TablesData.LogicBuildingSkinData;
import com.banaanae.foreverdale.logic.reflectable.LogicGameObject;
import com.banaanae.foreverdale.logic.reflectable.scene.LogicBuilding;

import java.sql.*;
import java.util.ArrayList;
import java.util.Arrays;

public class BuildingsManager {
    public static void create(long accountId, int globalId, LogicData data, int x, int y, int state) throws SQLException {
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
                if (globalId == -1) {
                    try (PreparedStatement statement = connection.prepareStatement(nextGlobalIdSql)) {
                        statement.setLong(1, accountId);

                        try (ResultSet result = statement.executeQuery()) {
                            if (!result.next()) {
                                throw new SQLException("Failed to generate global ID");
                            }

                            globalId = result.getInt(1);
                        }
                    }
                }

                int objectId;

                // Create the game object and get its generated ID.
                try (PreparedStatement statement = connection.prepareStatement(createObjectSql)) {

                    statement.setLong(1, accountId);
                    statement.setInt(2, globalId);
                    statement.setInt(3, data.getGlobalId());
                    statement.setInt(4, x);
                    statement.setInt(5, y);

                    try (ResultSet result = statement.executeQuery()) {
                        if (!result.next()) {
                            throw new SQLException("Failed to create game object");
                        }

                        objectId = result.getInt("id");
                    }
                }

                // Create the building using the game object's ID.
                try (PreparedStatement statement = connection.prepareStatement(createBuildingSql)) {
                    statement.setInt(1, objectId);
                    statement.setInt(2, state);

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
                int objectId;
                try (PreparedStatement statement = connection.prepareStatement(findSql)) {

                    statement.setLong(1, accountId);
                    statement.setInt(2, globalId);

                    try (ResultSet result = statement.executeQuery()) {

                        if (!result.next()) {
                            throw new SQLException("Building not found for account " + accountId + " with global ID " + globalId);
                        }

                        objectId = result.getInt("id");
                    }
                }

                try (PreparedStatement statement = connection.prepareStatement(moveObjectSql)) {
                    statement.setInt(1, tileX);
                    statement.setInt(2, tileY);
                    statement.setInt(3, objectId);

                    statement.executeUpdate();
                }

                try (PreparedStatement statement = connection.prepareStatement(updateBuildingSql)) {
                    statement.setInt(1, orientation);
                    statement.setInt(2, objectId);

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
                int objectId;
                try (PreparedStatement statement = connection.prepareStatement(findSql)) {

                    statement.setLong(1, accountId);
                    statement.setInt(2, globalId);

                    try (ResultSet result = statement.executeQuery()) {

                        if (!result.next()) {
                            throw new SQLException("Building not found for account " + accountId + " with global ID " + globalId);
                        }

                        objectId = result.getInt("id");
                    }
                }

                try (PreparedStatement statement = connection.prepareStatement(setStateSql)) {
                    statement.setInt(1, newState);
                    statement.setInt(2, objectId);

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