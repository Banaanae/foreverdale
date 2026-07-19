package com.banaanae.foreverdale.logic.data.TablesData;

import com.banaanae.foreverdale.logic.data.LogicData;
import com.banaanae.foreverdale.logic.data.LogicDataTable;
import com.banaanae.foreverdale.titan.csv.CSVRow;

public class LogicNationBuildingLocationData extends LogicData {
    public String name;
    public int positionx;
    public int positiony;
    public String building;
    public int castlelevel;
    public boolean generated;
    public String placementnode;
    
    public LogicNationBuildingLocationData(CSVRow row, LogicDataTable table) {
        super(row, table);
    }
    
    @Override
    public void createReferences() {
        super.createReferences();
        final int arrSize = row.getBiggestArraySize();
        this.name = this.getStringValue("Name");
        this.positionx = this.getIntValue("PositionX");
        this.positiony = this.getIntValue("PositionY");
        this.building = this.getStringValue("Building");
        this.castlelevel = this.getIntValue("CastleLevel");
        this.generated = this.getBoolValue("Generated");
        this.placementnode = this.getStringValue("PlacementNode");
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
