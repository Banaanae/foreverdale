package com.banaanae.foreverdale.database.managers;

import com.banaanae.foreverdale.database.Database;
import com.banaanae.foreverdale.logic.avatar.LogicClientAvatar;
import com.banaanae.foreverdale.logic.avatar.LogicNation;
import com.banaanae.foreverdale.logic.avatar.LogicVillage;
import com.banaanae.foreverdale.logic.containers.LogicScene;
import com.banaanae.foreverdale.logic.data.LogicDataTables;
import com.banaanae.foreverdale.titan.time.xTimer;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AvatarsManager {
    public static void create(long accountId) throws SQLException {
        String account = """
                INSERT INTO accounts (account_id, account_token)
                VALUES (?, ?);
                """;

        String avatars = """
                INSERT INTO avatars (account_id)
                VALUES (?);
                """;

        String home = """
                INSERT INTO homes (account_id, exp_level, exp_points, diamonds, free_diamonds, last_seen_time)
                VALUES (?, 1, 4, 5, 5, ?);
                """;

        try (Connection connection = Database.getConnection();
             PreparedStatement accountStatement = connection.prepareStatement(account);
             PreparedStatement avatarsStatement = connection.prepareStatement(avatars);
             PreparedStatement homeStatement = connection.prepareStatement(home)) {

            connection.setAutoCommit(false);

            try {
                accountStatement.setLong(1, accountId);
                accountStatement.setString(2, "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA");

                avatarsStatement.setLong(1, accountId);

                homeStatement.setLong(1, accountId);
                homeStatement.setInt(2, xTimer.getSecondsSince1970());

                accountStatement.executeUpdate();
                avatarsStatement.executeUpdate();
                homeStatement.executeUpdate();

                connection.commit();
            } catch (SQLException e) {
                connection.rollback();
                throw e;
            }
        }
    }


    public static LogicClientAvatar get(long accountId) throws SQLException {
        String sql = """
                SELECT
                    account_id,
                    name,
                    exp_level,
                    reputation,
                    cumulative_reputation,
                    cumulative_valley_reputation,
                    banner,
                    name_set_by_user,
                    exp_points,
                    diamonds,
                    free_diamonds,
                    score,
                    on_strike,
                    last_seen_time,
                    is_time_zone_offset_set,
                    time_zone_offset,
                    name_change_locked_time_seconds
                FROM homes
                WHERE account_id = ?
                """;

        try (Connection connection = Database.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setLong(1, accountId);

            try (ResultSet result = statement.executeQuery()) {

                if (!result.next()) {
                    throw new SQLException(
                            "Avatar not found for account " + accountId
                    );
                }

                LogicClientAvatar avatar = new LogicClientAvatar();
                avatar.accountId = result.getLong("account_id");
                avatar.name = result.getString("name");
                avatar.expLevel = result.getInt("exp_level");
                avatar.reputation = result.getInt("reputation");
                avatar.cumulativeReputation = result.getInt("cumulative_reputation");
                avatar.cumulativeValleyReputation = result.getInt("cumulative_valley_reputation");
                avatar.banner = result.getInt("banner");
                avatar.nameSetByUser = result.getBoolean("name_set_by_user");
                avatar.expPoints = result.getInt("exp_points");
                avatar.diamonds = result.getInt("diamonds");
                avatar.freeDiamonds = result.getInt("free_diamonds");
                avatar.score = result.getInt("score");
                avatar.onStrike = result.getBoolean("on_strike");
                avatar.lastSeenTime = result.getInt("last_seen_time");
                avatar.isTimeZoneOffsetSet = result.getBoolean("is_time_zone_offset_set");
                avatar.timeZoneOffset = result.getInt("time_zone_offset");
                avatar.nameChangeLockedTimeSeconds = result.getLong("name_change_locked_time_seconds");

                avatar.scene = new LogicScene(accountId);

                avatar.nation = NationsManager.getByPlayer(accountId);
                avatar.village = getVillage(accountId, avatar.scene, avatar.nation);

                return avatar;
            }
        }
    }

    private static LogicVillage getVillage(long accountId, LogicScene scene, LogicNation nation) {
        LogicVillage village = new LogicVillage(scene, nation);
        return village;
    }

    public static void incXpAndLevelIfNeeded(long accountId) throws SQLException {
        String sql = """
            UPDATE homes
            SET exp_points = exp_points + 1
            WHERE account_id = ?
            RETURNING exp_points;
            """;

        try (Connection connection = Database.getDataSource().getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setLong(1, accountId);

            try (ResultSet result = statement.executeQuery()) {
                if (!result.next()) {
                    throw new SQLException("Avatar not found for account " + accountId);
                }

                int newXp = result.getInt("exp_points");
                int newLevel = LogicDataTables.getLevelFromPoints(newXp);

                // Now update only the level
                updateLevel(connection, accountId, newLevel);
            }
        }
    }

    private static void updateLevel(
            Connection connection,
            long accountId,
            int level
    ) throws SQLException {

        String sql = """
            UPDATE homes
            SET exp_level = ?
            WHERE account_id = ?;
            """;

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, level);
            statement.setLong(2, accountId);

            statement.executeUpdate();
        }
    }

    public static void setName(long accountId, String name) throws SQLException {
        String sql = """
            UPDATE homes
            SET name = ?
            WHERE account_id = ?;
            """;

        try (Connection connection = Database.getDataSource().getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, name);
            statement.setLong(2, accountId);

            statement.executeUpdate();
        }
    }
}
