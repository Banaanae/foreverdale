package com.banaanae.foreverdale.database.managers;

import com.banaanae.foreverdale.database.Database;
import com.banaanae.foreverdale.logic.avatar.LogicClientAvatar;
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
                VALUES (?, 1, 8, 5, 5, ?);
                """;

        try (Connection connection = Database.getConnection()) {
            PreparedStatement accountStatement = connection.prepareStatement(account);
            accountStatement.setLong(1, accountId);

            PreparedStatement avatarsStatement = connection.prepareStatement(avatars);
            avatarsStatement.setLong(1, accountId);

            PreparedStatement homeStatement = connection.prepareStatement(home);
            homeStatement.setLong(1, accountId);
            homeStatement.setInt(6, xTimer.getSecondsSince1970());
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
                    is_time_zone_offset,
                    name_change_locked_time_seconds
                FROM home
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
                avatar.nameChangeLockedTimeSeconds = result.getLong("name_change_locked_in_seconds");

                avatar.nation = null; // TODO

                return avatar;
            }
        }
    }
}
