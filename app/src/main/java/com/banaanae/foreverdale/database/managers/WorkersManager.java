package com.banaanae.foreverdale.database.managers;

import com.banaanae.foreverdale.logic.data.LogicDataTables;
import com.banaanae.foreverdale.logic.data.TablesData.*;
import com.banaanae.foreverdale.logic.reflectable.scene.LogicWorker;
import com.banaanae.foreverdale.titan.reflectable.LogicReflectableReferenceBase;

import java.sql.ResultSet;
import java.sql.SQLException;

public class WorkersManager {
    public static LogicWorker load(ResultSet rs) throws SQLException {
        LogicWorker worker = new LogicWorker();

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
        worker.hangout = new LogicReflectableReferenceBase(rs.getInt("hangout"));

        return worker;
    }
}
