package com.banaanae.foreverdale.titan.reflectable;

import com.banaanae.foreverdale.logic.data.LogicDataTable;
import com.banaanae.foreverdale.logic.data.LogicDataTables;
import com.banaanae.foreverdale.titan.Debugger;
import com.banaanae.foreverdale.titan.GlobalID;

public class LogicReflectableFactory {
    public static LogicReflectable createReflectable(int id) {
        int type = GlobalID.getClassId(id);
        LogicDataTable table = LogicDataTables.getTable(type);
        if (table != null) {
            return table.getItemById(id);
        }

        Debugger.warning("Unknown ID: " + id);
        return null;
    }
}
