package com.banaanae.foreverdale.logic.data;

import com.banaanae.foreverdale.titan.csv.CSVRow;
import java.util.ArrayList;
import java.util.List;

public class LogicClientGlobalsData extends LogicData {
    public String name;
    public int numbervalue;
    public boolean booleanvalue;
    public String textvalue;
    public int numberarray;
    public int altnumberarray;
    public List<String> stringarray = new ArrayList<>();
    public String altstringarray;
    public List<String> hexarray = new ArrayList<>();
    
    public LogicClientGlobalsData(CSVRow row, LogicDataTable table) {
        super(row, table);
    }
    
    @Override
    public void createReferences() {
        super.createReferences();
        final int arrSize = row.getBiggestArraySize();
        this.name = this.getStringValue("Name");
        this.numbervalue = this.getIntValue("NumberValue");
        this.booleanvalue = this.getBoolValue("BooleanValue");
        this.textvalue = this.getStringValue("TextValue");
        this.numberarray = this.getIntValue("NumberArray");
        this.altnumberarray = this.getIntValue("AltNumberArray");
        this.altstringarray = this.getStringValue("AltStringArray");
        for (int i = 0; i < arrSize; i++) {
            this.stringarray.add(this.getStringArrayValue("StringArray", i));
            this.hexarray.add(this.getStringArrayValue("HexArray", i));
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
