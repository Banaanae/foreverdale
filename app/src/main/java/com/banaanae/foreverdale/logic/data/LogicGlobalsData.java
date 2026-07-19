package com.banaanae.foreverdale.logic.data;

import com.banaanae.foreverdale.titan.csv.CSVRow;
import java.util.ArrayList;
import java.util.List;

public class LogicGlobalsData extends LogicData {
    public String name;
    public int numbervalue;
    public boolean booleanvalue;
    public String textvalue;
    public List<Integer> numberarray = new ArrayList<>();
    public List<Integer> altnumberarray = new ArrayList<>();
    public List<String> stringarray = new ArrayList<>();
    public String altstringarray;
    public String hexarray;
    
    public LogicGlobalsData(CSVRow row, LogicDataTable table) {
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
        this.altstringarray = this.getStringValue("AltStringArray");
        this.hexarray = this.getStringValue("HexArray");
        for (int i = 0; i < arrSize; i++) {
            this.numberarray.add(this.getIntArrayValue("NumberArray", i));
            this.altnumberarray.add(this.getIntArrayValue("AltNumberArray", i));
            this.stringarray.add(this.getStringArrayValue("StringArray", i));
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
