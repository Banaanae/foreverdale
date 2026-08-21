package com.banaanae.foreverdale.logic.data;

import com.banaanae.foreverdale.logic.data.TablesData.LogicExperienceLevelData;
import com.banaanae.foreverdale.titan.Debugger;
import com.banaanae.foreverdale.titan.GlobalID;
import com.banaanae.foreverdale.titan.csv.CSVNode;
import com.banaanae.foreverdale.titan.csv.CSVTable;

import java.util.HashMap;
import java.util.Map;

public abstract class LogicDataTables {
    private static final Map<Integer, LogicDataTable> tables = new HashMap<>();

    public LogicDataTables() {
    }

    public void initDataTable(CSVNode node, int id) {
        final CSVTable table = node.getTable();

        if (table == null)
            Debugger.error("Unable to find table from", node.getFileName());

        if (LogicDataTables.tables.containsKey(id)) {
            LogicDataTables.tables.get(id).setTable(table);
        } else {
            // TODO: globals

            LogicDataTables.tables.put(id, createTable(node, id));
        }
    }

    public void createReferences() {
        for (int i = 0; i < tables.size(); i++) {
            if (LogicDataTables.tables.get(i) != null)
                LogicDataTables.tables.get(i).createReferences();
        }

        for (int i = 0; i < tables.size(); i++) {
            if (LogicDataTables.tables.get(i) != null)
                LogicDataTables.tables.get(i).createReferences2();
        }
    }

    public static LogicData getDataByName(String name, int tableId) {
        LogicDataTable table = LogicDataTables.tables.get(tableId);
        if (table != null)
            return table.getDataByName(name);

        return null;
    }

    public static LogicData getDataById(int id) {
        LogicDataTable table = LogicDataTables.tables.get(
                GlobalID.getClassId(id)
        );
        if (table != null)
            return table.getItemById(id);

        return null;
    }

    public LogicDataTable createTable(CSVNode node, int id) {
        final CSVTable table = node.getTable();
        return new LogicDataTable(table, id);
    }

    public static LogicDataTable getTable(int tableIdx) {
        if (!tables.containsKey(tableIdx))
            return null;
        return tables.get(tableIdx);
    }

    // Helpers

    public static int getLevelFromPoints(int points) {
        LogicDataTable table = getTable(LogicData.LogicDataType.EXPERIENCE_LEVELS);
        if (table == null)
            return 0;
        for (int level = 0; level < table.getItemCount(); level++) {
            points -= ((LogicExperienceLevelData) table.getItemAt(level)).expPoints;
            if (points < 0)
                return level + 1;
            else if (points == 0)
                return level + 2;
        }
        return 16;
    }
}
