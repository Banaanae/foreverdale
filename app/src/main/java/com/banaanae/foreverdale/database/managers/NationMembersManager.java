package com.banaanae.foreverdale.database.managers;

import com.banaanae.foreverdale.database.Database;
import com.banaanae.foreverdale.titan.time.xTimer;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class NationMembersManager {
    public static void join(long nationId, long accountId) throws SQLException {
        String nationAdd = """
                INSERT INTO nation_members (nation_id, account_id)
                VALUES (?, ?)
                """;

        String nationStats = """
                UPDATE nations
                SET member_count = member_count + 1,
                    last_member_joined_tick = ?,
                    max_member_count = GREATEST(max_member_count, member_count + 1)
                WHERE id = ?
                """;

        try (Connection connection = Database.getConnection(); PreparedStatement memberStatement = connection.prepareStatement(nationAdd); PreparedStatement statsStatement = connection.prepareStatement(nationStats)) {

            connection.setAutoCommit(false);

            try {
                // Add member
                memberStatement.setLong(1, nationId);
                memberStatement.setLong(2, accountId);
                memberStatement.executeUpdate();

                // Increment member count
                statsStatement.setLong(1, xTimer.getNativeTime());
                statsStatement.setLong(2, nationId);

                int updated = statsStatement.executeUpdate();

                if (updated == 0) {
                    throw new SQLException("Nation not found: " + nationId);
                }

                connection.commit();

            } catch (SQLException e) {
                connection.rollback();
                throw e;
            }
        }
    }
}
