package com.banaanae.foreverdale.database.managers;

import com.banaanae.foreverdale.database.Database;
import com.banaanae.foreverdale.titan.Debugger;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class GameObjectsManager {
    public static boolean hasGameObjects(long accountId) {
        String sql = """
            SELECT EXISTS (
                SELECT 1
                FROM game_objects
                WHERE owner_id = ?
            )
            """;

        try (Connection connection = Database.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setLong(1, accountId);

            try (ResultSet result = statement.executeQuery()) {
                result.next();
                return result.getBoolean(1);
            }
        } catch (SQLException e) {
            Debugger.warning("GameObjectsManager.hasGameObjects errored");
            return false;
        }
    }
}
