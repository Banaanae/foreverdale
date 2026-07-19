package com.banaanae.foreverdale.logic.data.TablesData;

import com.banaanae.foreverdale.logic.data.LogicData;
import com.banaanae.foreverdale.logic.data.LogicDataTable;
import com.banaanae.foreverdale.titan.csv.CSVRow;

public class LogicTechData extends LogicData {
    public String name;
    public String tid;
    public String tidDescription;
    public int value;
    public String category;
    public int hours;
    public int minutes;
    public int seconds;
    public String type;
    public String building;
    public String tradepartner;
    public String skill;
    public String tool;
    public String toolprob;
    public String iconswf;
    public String iconexportname;
    public String recipe;
    public String requiredbuilding;
    public int requiredbuildingcount;
    public boolean revealedbydefault;
    
    public LogicTechData(CSVRow row, LogicDataTable table) {
        super(row, table);
    }
    
    @Override
    public void createReferences() {
        super.createReferences();
        final int arrSize = row.getBiggestArraySize();
        this.name = this.getStringValue("Name");
        this.tid = this.getStringValue("TID");
        this.tidDescription = this.getStringValue("TID_DESCRIPTION");
        this.value = this.getIntValue("Value");
        this.category = this.getStringValue("Category");
        this.hours = this.getIntValue("Hours");
        this.minutes = this.getIntValue("Minutes");
        this.seconds = this.getIntValue("Seconds");
        this.type = this.getStringValue("Type");
        this.building = this.getStringValue("Building");
        this.tradepartner = this.getStringValue("TradePartner");
        this.skill = this.getStringValue("Skill");
        this.tool = this.getStringValue("Tool");
        this.toolprob = this.getStringValue("ToolProb");
        this.iconswf = this.getStringValue("IconSWF");
        this.iconexportname = this.getStringValue("IconExportName");
        this.recipe = this.getStringValue("Recipe");
        this.requiredbuilding = this.getStringValue("RequiredBuilding");
        this.requiredbuildingcount = this.getIntValue("RequiredBuildingCount");
        this.revealedbydefault = this.getBoolValue("RevealedByDefault");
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
