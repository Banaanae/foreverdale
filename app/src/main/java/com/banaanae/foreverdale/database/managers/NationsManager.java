package com.banaanae.foreverdale.database.managers;

import com.banaanae.foreverdale.database.Database;
import com.banaanae.foreverdale.logic.avatar.LogicNation;
import com.banaanae.foreverdale.logic.reflectable.nation.LogicNationMember;
import com.banaanae.foreverdale.titan.time.xTimer;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class NationsManager {
    public static long create() throws SQLException {
        String sql = """
                INSERT INTO nations (created_time, exp_level, exp_points, name, castle_level, monument_level, create_type)
                VALUES (?, 1, 2, 'New Valley', 1, 1, 1)
                RETURNING id
                """;

        try (Connection connection = Database.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, xTimer.getNativeTime());
            ResultSet result = statement.executeQuery();

            if (!result.next()) {
                throw new SQLException("Failed to create nation");
            }

            return result.getLong("id");
        }
    }

    public static LogicNation getByPlayer(long accountId) throws SQLException {
        String sql = """
                SELECT n.*
                FROM nations n
                INNER JOIN nation_members nm
                    ON nm.nation_id = n.id
                WHERE nm.account_id = ?
                """;

        try (Connection connection = Database.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setLong(1, accountId);

            try (ResultSet result = statement.executeQuery()) {

                if (!result.next()) {
                    return null;
                }

                LogicNation nation = new LogicNation();
                nation.id = result.getLong("id");

                nation.ffLock = result.getLong("ff_lock");
                nation.createdTime = result.getLong("created_time");
                nation.badgeInfo = result.getInt("badge_info");
                nation.expLevel = result.getInt("exp_level");
                nation.expPoints = result.getInt("exp_points");
                nation.challengeScore = result.getInt("challenge_score");
                nation.name = result.getString("name");
                nation.memberCount = result.getInt("member_count");
                nation.maxMemberCount = result.getInt("max_member_count");
                nation.castleLevel = result.getInt("castle_level");
                nation.monumentLevel = result.getInt("monument_level");
                nation.lastMemberJoinedTick = result.getInt("last_member_joined_tick");
                nation.preferredLanguageId = result.getInt("preferred_language_id");
                nation.desc = result.getString("_desc");
                nation.minLevel = result.getInt("min_level");
                nation.minRep = result.getInt("min_rep");
                nation.type = result.getInt("type");
                nation.createType = result.getInt("create_type");
                nation.accessType = result.getInt("access_type");
                nation.matchType = result.getInt("match_type");
                nation.chatLocale = result.getString("chat_locale");
                nation.colorIndex = result.getInt("color_index");

                // Now load all members of this nation.
                loadMembers(connection, nation);

                return nation;
            }
        }
    }

    private static void loadMembers(
            Connection connection,
            LogicNation nation
    ) throws SQLException {
        String sql = """
                SELECT *
                FROM nation_members
                WHERE nation_id = ?
                """;

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, nation.id);

            try (ResultSet result = statement.executeQuery()) {

                while (result.next()) {
                    LogicNationMember member = new LogicNationMember();
                    member.id = result.getLong("account_id");
                    member.join = result.getLong("join");
                    member.map_loc = result.getInt("map_loc");
                    member.elder = result.getBoolean("elder");
                    member.founder = result.getBoolean("founder");
                    member.rep = result.getInt("rep");
                    member.boost = result.getLong("boost");
                    member.hi_tech = result.getInt("hi_tech");
                    member.online = result.getLong("online");
                    member.inactive = result.getLong("inactive");
                    member._new = result.getBoolean("new");

                    nation.members.add(member);
                }
            }
        }
    }
}
