package com.banaanae.foreverdale.database.managers;

import com.banaanae.foreverdale.database.Database;
import com.banaanae.foreverdale.database.managers.components.StoredResourcesManager;
import com.banaanae.foreverdale.logic.component.LogicComponent;
import com.banaanae.foreverdale.logic.component.LogicResidenceComponent;
import com.banaanae.foreverdale.logic.component.LogicResourceStorageComponent;
import com.banaanae.foreverdale.logic.data.LogicDataTables;
import com.banaanae.foreverdale.logic.data.TablesData.*;
import com.banaanae.foreverdale.logic.reflectable.scene.LogicWorker;
import com.banaanae.foreverdale.titan.reflectable.LogicReflectableReferenceBase;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

public class WorkersManager {
    public static void add(long accountId, LogicWorker worker) throws SQLException {
        String createWorkerSql = """
            INSERT INTO workers (id)
            VALUES (?)
            """;

        try (Connection connection = Database.getConnection()) {
            connection.setAutoCommit(false);

            try {
                long objectId = GameObjectsManager.createGameObject(connection, accountId, worker);

                // Create the building using the game object's ID.
                try (PreparedStatement statement = connection.prepareStatement(createWorkerSql)) {
                    statement.setLong(1, objectId);

                    statement.executeUpdate();
                }

                connection.commit();

            } catch (SQLException e) {
                connection.rollback();
                throw e;
            }
        }
    }

    public static LogicWorker load(ResultSet rs) throws SQLException {
        LogicWorker worker = new LogicWorker();

        worker.setReflectableId(rs.getInt("global_id"));

        worker.nameIdx = rs.getInt("name_idx");
        worker.customName = rs.getString("custom_name");
        worker.xp = rs.getInt("xp");
        worker.lvl_claim = rs.getBoolean("lvl_claim");
        worker.prof = (LogicProfessionData) LogicDataTables.getDataById(rs.getInt("prof"));
        worker.prof_a = (LogicProfessionData) LogicDataTables.getDataById(rs.getInt("prof_a"));
        worker.join = rs.getLong("_join");
        worker.hunger = rs.getInt("hunger");
        worker.hunger_max = rs.getInt("hunger_max");
        worker.eat = rs.getInt("eat");
        worker.sleep_t = rs.getInt("sleep_t");
        worker.at_sleep = rs.getBoolean("at_sleep");
        worker.reason = rs.getInt("reason");
        worker.targ_x = rs.getInt("targ_x");
        worker.targ_y = rs.getInt("targ_y");
        worker.awayv = rs.getLong("awayv");
        worker.aways = rs.getInt("aways");
        worker.awayt = rs.getInt("awayt");
        worker.visit = rs.getLong("visit");
        worker.visitw = rs.getInt("visitw");
        worker.visitf = rs.getBoolean("visitf");
        // TODO:
        // worker.cdata = rs.getInt("cdata");
        // worker.spclevel = rs.getInt("spclevel");
        // worker.spcxp = rs.getInt("spcxp");
        worker.cspc = (LogicSpecialtyData) LogicDataTables.getDataById(rs.getInt("cspc"));
        worker.cres = (LogicResourceData) LogicDataTables.getDataById(rs.getInt("cres"));
        worker.cresn = rs.getInt("cresn");
        worker.skin = (LogicCharacterGfxModData) LogicDataTables.getDataById(rs.getInt("skin"));
        worker.skin2 = (LogicCharacterSkinData) LogicDataTables.getDataById(rs.getInt("skin2"));
        worker.skinv = rs.getInt("skinv");
        worker.qid = rs.getInt("qid");
        worker.hire = rs.getInt("hire");
        worker.hires = rs.getInt("hires");
        int hangout = rs.getInt("hangout");
        if (hangout != 0)
            worker.hangout = new LogicReflectableReferenceBase(hangout);

        return worker;
    }

    public static LogicWorker getWorker(Connection conn, long accountId, int workerGlobalId)
            throws SQLException {

        String sql = """
            SELECT go.*, w.*
            FROM game_objects go
            JOIN workers w ON w.id = go.id
            WHERE go.owner_id = ?
              AND go.global_id = ?
            """;

        try (PreparedStatement statement = conn.prepareStatement(sql)) {
            statement.setLong(1, accountId);
            statement.setInt(2, workerGlobalId);

            try (ResultSet rs = statement.executeQuery()) {
                if (!rs.next()) {
                    return null;
                }

                return WorkersManager.load(rs);
            }
        }
    }
}
