package com.banaanae.foreverdale.logic.data.TablesData;

import com.banaanae.foreverdale.logic.data.LogicData;
import com.banaanae.foreverdale.logic.data.LogicDataTable;
import com.banaanae.foreverdale.titan.csv.CSVRow;
import java.util.ArrayList;
import java.util.List;

public class LogicNewsData extends LogicData {
    public int articleid;
    public boolean disabled;
    public String title;
    public String message;
    public String actionbuttontexts;
    public String actions;
    public boolean urgent;
    public int minaccountage;
    public int minxplevel;
    public int abmod;
    public int abgroup;
    public String countries;
    
    public LogicNewsData(CSVRow row, LogicDataTable table) {
        super(row, table);
    }
    
    @Override
    public void createReferences() {
        super.createReferences();
        final int arrSize = row.getBiggestArraySize();
        this.articleid = this.getIntValue("ArticleId");
        this.disabled = this.getBoolValue("Disabled");
        this.title = this.getStringValue("Title");
        this.message = this.getStringValue("Message");
        this.actionbuttontexts = this.getStringValue("ActionButtonTexts");
        this.actions = this.getStringValue("Actions");
        this.urgent = this.getBoolValue("Urgent");
        this.minaccountage = this.getIntValue("MinAccountAge");
        this.minxplevel = this.getIntValue("MinXPLevel");
        this.abmod = this.getIntValue("ABMod");
        this.abgroup = this.getIntValue("ABGroup");
        this.countries = this.getStringValue("Countries");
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
