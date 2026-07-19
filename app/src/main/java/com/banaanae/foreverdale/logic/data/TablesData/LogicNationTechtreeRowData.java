package com.banaanae.foreverdale.logic.data.TablesData;

import com.banaanae.foreverdale.logic.data.LogicData;
import com.banaanae.foreverdale.logic.data.LogicDataTable;
import com.banaanae.foreverdale.titan.csv.CSVRow;

public class LogicNationTechtreeRowData extends LogicData {
    public String type;
    public int explevel;
    public String column1;
    public String column2;
    public String column3;
    public String column4;
    
    public LogicNationTechtreeRowData(CSVRow row, LogicDataTable table) {
        super(row, table);
    }
    
    @Override
    public void createReferences() {
        super.createReferences();
        final int arrSize = row.getBiggestArraySize();
        this.type = this.getStringValue("Type");
        this.explevel = this.getIntValue("ExpLevel");
        this.column1 = this.getStringValue("Column1");
        this.column2 = this.getStringValue("Column2");
        this.column3 = this.getStringValue("Column3");
        this.column4 = this.getStringValue("Column4");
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
}
