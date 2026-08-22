package com.banaanae.foreverdale.database.managers;

import com.banaanae.foreverdale.database.Database;
import com.banaanae.foreverdale.database.managers.components.ComponentsManager;
import com.banaanae.foreverdale.logic.data.LogicDataTables;
import com.banaanae.foreverdale.logic.reflectable.LogicGameObject;
import com.banaanae.foreverdale.logic.reflectable.LogicGameObjectData;
import com.banaanae.foreverdale.titan.Debugger;
import com.banaanae.foreverdale.titan.GlobalID;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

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

    public static ArrayList<LogicGameObject> getAllObjects(long accountId) {
        String getAll = """
                SELECT
                    go.id,
                    go.global_id,
                    go.data,
                    go.x,
                    go.y,
                    go.lvl,
                
                    -- building
                    b.state,
                    b.sites,
                    b.orientation,
                    b.roofc,
                    b.stored,
                    b.skin,
                
                    -- obstacle
                    o.clear_t,
                    o.timer_g,
                    o.grow_t,
                    o.harv_p,
                    o.fade,
                    o.harv_l,
                    o.qid,
                
                    -- worker
                    w.name_idx,
                    w.custom_name,
                    w.xp,
                    w.lvl_claim,
                    w.prof,
                    w.prof_a,
                    w._join,
                    w.hunger,
                    w.hunger_max,
                    w.eat,
                    w.sleep_t,
                    w.at_sleep,
                    w.reason,
                    w.targ_x,
                    w.targ_y,
                    w.awayv,
                    w.aways,
                    w.awayt,
                    w.visit,
                    w.visitw,
                    w.visitf,
                    w.cdata,
                    w.spclevel,
                    w.spcxp,
                    w.cspc,
                    w.cres,
                    w.cresn,
                    w.skin,
                    w.skin2,
                    w.skinv,
                    w.qid,
                    w.hire,
                    w.hires,
                    w.hangout,
                
                    -- carts
                    c.attached_to_building,
                    c.create_tick,
                    c.complete_tick
                
                FROM game_objects go
                LEFT JOIN buildings b ON b.id = go.id
                LEFT JOIN obstacles o ON o.id = go.id
                LEFT JOIN workers w ON w.id = go.id
                LEFT JOIN carts c ON c.id = go.id
                WHERE go.owner_id = ?
                """;

        ArrayList<LogicGameObject> objects = new ArrayList<>();

        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(getAll)) {

            stmt.setLong(1, accountId);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    LogicGameObjectData object;

                    int type = GlobalID.getClassId(rs.getInt("global_id"));
                    object = switch (type) {
                        case 1001 -> BuildingsManager.load(rs);
                        case 1002 -> ObstaclesManager.load(rs);
                        case 1003 -> WorkersManager.load(rs);
                        // resources
                        // challenges
                        // boats
                        case 1007 -> CartsManager.load(rs);
                        default -> null;
                    };

                    if (object == null) {
                        Debugger.warning("GameObject is null! a: " + accountId + " o: " + type);
                        continue;
                    }

                    loadBaseObject(rs, object);
                    ComponentsManager.addComponents(conn, rs.getLong("id"), object);


                    objects.add(object);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to load game objects for account " + accountId, e);
        }

        return objects;
    }

    private static void loadBaseObject(
            ResultSet rs,
            LogicGameObjectData object
    ) throws SQLException {
        object.x = rs.getInt("x");
        object.y = rs.getInt("y");
        object.lvl = rs.getInt("lvl");

        object.setReflectableId(rs.getInt("global_id"));
        object.data = LogicDataTables.getDataById(rs.getInt("data"));
    }

    public static long createGameObject(Connection connection, long accountId, LogicGameObjectData object) throws SQLException {
        String createObjectSql = """
            INSERT INTO game_objects (owner_id, global_id, data, x, y)
            VALUES (?, ?, ?, ?, ?)
            RETURNING id
            """;

        try (PreparedStatement statement = connection.prepareStatement(createObjectSql)) {
            GameObjectsManager.setNextGlobalID(connection, accountId, object);

            statement.setLong(1, accountId);
            statement.setInt(2, object.getReflectableId());
            statement.setInt(3, object.getData().getGlobalId());
            statement.setInt(4, object.x);
            statement.setInt(5, object.y);

            try (ResultSet result = statement.executeQuery()) {
                if (!result.next()) {
                    throw new SQLException("Failed to create game object");
                }

                return result.getLong("id");
            }
        }
    }

    public static void setNextGlobalID(Connection connection, long accountId, LogicGameObject object)
            throws SQLException {

        int type = object.getReflectableType();

        String sql = """
            SELECT COALESCE(MAX(global_id % 100000), 0) + 1
            FROM game_objects
            WHERE owner_id = ?
              AND global_id / 100000 = ?
            """;

        if (object.getReflectableId() == 0) {
            try (PreparedStatement statement = connection.prepareStatement(sql)) {
                statement.setLong(1, accountId);
                statement.setInt(2, type);

                try (ResultSet rs = statement.executeQuery()) {
                    if (!rs.next()) {
                        throw new SQLException("Failed to generate global ID");
                    }

                    int nextId = rs.getInt(1);
                    object.setReflectableId(type * 100000 + nextId);
                }
            }
        }
    }
}
