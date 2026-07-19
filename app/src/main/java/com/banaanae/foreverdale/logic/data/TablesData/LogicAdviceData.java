package com.banaanae.foreverdale.logic.data.TablesData;

import com.banaanae.foreverdale.logic.data.LogicData;
import com.banaanae.foreverdale.logic.data.LogicDataTable;
import com.banaanae.foreverdale.titan.csv.CSVRow;

public class LogicAdviceData extends LogicData {
    public String name;
    public String comments;
    public boolean deprecated;
    public String type;
    public int priority;
    public int minvillagelevel;
    public int maxvillagelevel;
    public String requiredmission;
    public boolean valley;
    public String character;
    public String tid;
    public String infotid;
    public String forcediconexportname;
    public String uibackgroundexportname;
    
    public LogicAdviceData(CSVRow row, LogicDataTable table) {
        super(row, table);
    }
    
    @Override
    public void createReferences() {
        super.createReferences();
        final int arrSize = row.getBiggestArraySize();
        this.name = this.getStringValue("Name");
        this.comments = this.getStringValue("Comments");
        this.deprecated = this.getBoolValue("Deprecated");
        this.type = this.getStringValue("Type");
        this.priority = this.getIntValue("Priority");
        this.minvillagelevel = this.getIntValue("MinVillageLevel");
        this.maxvillagelevel = this.getIntValue("MaxVillageLevel");
        this.requiredmission = this.getStringValue("RequiredMission");
        this.valley = this.getBoolValue("Valley");
        this.character = this.getStringValue("Character");
        this.tid = this.getStringValue("TID");
        this.infotid = this.getStringValue("InfoTID");
        this.forcediconexportname = this.getStringValue("ForcedIconExportName");
        this.uibackgroundexportname = this.getStringValue("UIBackgroundExportName");
        for (int i = 0; i < arrSize; i++) {

        }
    }

    public String getStringValue(String name) {
        return (String) this.getValue(name, 0);
    }
    
    public String getStringArrayValue(String name, int index) {
        return (String) this.getValue(name, index);
    }

    public int getIntValue(String name) {
        return this.getIntegerValue(name, 0);
    }
    
    public int getIntArrayValue(String name, int index) {
        return this.getIntegerValue(name, index);
    }

    public boolean getBoolValue(String name) {
        return this.getBooleanValue(name, 0);
    }
    
    public boolean getBoolArrayValue(String name, int index) {
        return this.getBooleanValue(name, index);
    }
}
