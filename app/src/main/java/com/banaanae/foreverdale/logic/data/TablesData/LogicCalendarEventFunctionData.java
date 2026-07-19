package com.banaanae.foreverdale.logic.data.TablesData;

import com.banaanae.foreverdale.logic.data.LogicData;
import com.banaanae.foreverdale.logic.data.LogicDataTable;
import com.banaanae.foreverdale.titan.csv.CSVRow;

public class LogicCalendarEventFunctionData extends LogicData {
    public String name;
    public String parametertype;
    public String parametername;
    public String description;
    public int minvalue;
    public int maxvalue;
    public boolean targetingsupported;
    public String category;
    
    public LogicCalendarEventFunctionData(CSVRow row, LogicDataTable table) {
        super(row, table);
    }
    
    @Override
    public void createReferences() {
        super.createReferences();
        final int arrSize = row.getBiggestArraySize();
        this.name = this.getStringValue("Name");
        this.parametertype = this.getStringValue("ParameterType");
        this.parametername = this.getStringValue("ParameterName");
        this.description = this.getStringValue("Description");
        this.minvalue = this.getIntValue("MinValue");
        this.maxvalue = this.getIntValue("MaxValue");
        this.targetingsupported = this.getBoolValue("TargetingSupported");
        this.category = this.getStringValue("Category");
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
