package com.banaanae.foreverdale.database.managers;

import com.banaanae.foreverdale.database.Database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class BuildingsManager {
    public void move(long accountId, int globalId, int tileX, int tileY, int orientation) throws SQLException {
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
}