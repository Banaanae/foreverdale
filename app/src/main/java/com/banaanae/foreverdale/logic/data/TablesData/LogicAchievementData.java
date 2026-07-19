package com.banaanae.foreverdale.logic.data.TablesData;

import com.banaanae.foreverdale.logic.data.LogicData;
import com.banaanae.foreverdale.logic.data.LogicDataTable;
import com.banaanae.foreverdale.titan.csv.CSVRow;

public class LogicAchievementData extends LogicData {
    public String name;
    public int level;
    public int levelcount;
    public String tid;
    public String infotid;
    public String action;
    public int actioncount;
    public String actiondata;
    public int expreward;
    public int diamondreward;
    public String iconswf;
    public String iconexportname;
    public String completedtid;
    public boolean showvalue;
    public String androidid;
    
    public LogicAchievementData(CSVRow row, LogicDataTable table) {
        super(row, table);
    }
    
    @Override
    public void createReferences() {
        super.createReferences();
        final int arrSize = row.getBiggestArraySize();
        this.name = this.getStringValue("Name");
        this.level = this.getIntValue("Level");
        this.levelcount = this.getIntValue("LevelCount");
        this.tid = this.getStringValue("TID");
        this.infotid = this.getStringValue("InfoTID");
        this.action = this.getStringValue("Action");
        this.actioncount = this.getIntValue("ActionCount");
        this.actiondata = this.getStringValue("ActionData");
        this.expreward = this.getIntValue("ExpReward");
        this.diamondreward = this.getIntValue("DiamondReward");
        this.iconswf = this.getStringValue("IconSWF");
        this.iconexportname = this.getStringValue("IconExportName");
        this.completedtid = this.getStringValue("CompletedTID");
        this.showvalue = this.getBoolValue("ShowValue");
        this.androidid = this.getStringValue("AndroidID");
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
