package com.banaanae.foreverdale.logic.data.TablesData;

import com.banaanae.foreverdale.logic.data.LogicData;
import com.banaanae.foreverdale.logic.data.LogicDataTable;
import com.banaanae.foreverdale.titan.csv.CSVRow;
import java.util.ArrayList;
import java.util.List;

public class LogicSpecialtyData extends LogicData {
    public String name;
    public String tid;
    public String description;
    public String iconswf;
    public String iconexportname;
    public List<Integer> boostincrease = new ArrayList<>();
    public List<Integer> studyseconds = new ArrayList<>();
    public List<Integer> goldcost = new ArrayList<>();
    public List<Integer> xpneededminutes = new ArrayList<>();
    public boolean disabled;
    
    public LogicSpecialtyData(CSVRow row, LogicDataTable table) {
        super(row, table);
    }
    
    @Override
    public void createReferences() {
        super.createReferences();
        final int arrSize = row.getBiggestArraySize();
        this.name = this.getStringValue("Name");
        this.tid = this.getStringValue("TID");
        this.description = this.getStringValue("Description");
        this.iconswf = this.getStringValue("IconSWF");
        this.iconexportname = this.getStringValue("IconExportName");
        this.disabled = this.getBoolValue("Disabled");
        for (int i = 0; i < arrSize; i++) {
            this.boostincrease.add(this.getIntArrayValue("BoostIncrease", i));
            this.studyseconds.add(this.getIntArrayValue("StudySeconds", i));
            this.goldcost.add(this.getIntArrayValue("GoldCost", i));
            this.xpneededminutes.add(this.getIntArrayValue("XPNeededMinutes", i));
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
