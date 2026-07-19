package com.banaanae.foreverdale.logic.data.TablesData;

import com.banaanae.foreverdale.logic.data.LogicData;
import com.banaanae.foreverdale.logic.data.LogicDataTable;
import com.banaanae.foreverdale.titan.csv.CSVRow;
import java.util.ArrayList;
import java.util.List;

public class LogicVillageLocationData extends LogicData {
    public String name;
    public List<Integer> positionx = new ArrayList<>();
    public List<Integer> positiony = new ArrayList<>();
    public List<Integer> positionz = new ArrayList<>();
    public boolean iscastle;
    public List<Integer> castlelevel = new ArrayList<>();
    
    public LogicVillageLocationData(CSVRow row, LogicDataTable table) {
        super(row, table);
    }
    
    @Override
    public void createReferences() {
        super.createReferences();
        final int arrSize = row.getBiggestArraySize();
        this.name = this.getStringValue("Name");
        this.iscastle = this.getBoolValue("IsCastle");
        for (int i = 0; i < arrSize; i++) {
            this.positionx.add(this.getIntArrayValue("PositionX", i));
            this.positiony.add(this.getIntArrayValue("PositionY", i));
            this.positionz.add(this.getIntArrayValue("PositionZ", i));
            this.castlelevel.add(this.getIntArrayValue("CastleLevel", i));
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
