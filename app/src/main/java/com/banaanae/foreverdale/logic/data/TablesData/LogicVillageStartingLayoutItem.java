package com.banaanae.foreverdale.logic.data.TablesData;

import com.banaanae.foreverdale.logic.data.LogicData;
import com.banaanae.foreverdale.logic.data.LogicDataTable;
import com.banaanae.foreverdale.titan.csv.CSVRow;

public class LogicVillageStartingLayoutItem extends LogicData {
    public String data;
    public String type;
    public int fixedX;
    public int fixedY;
    public boolean ignorePlacementRules;
    public int minDistanceFromCenter;
    public int maxDistanceFromCenter;
    public String state;
    public int storedWood;
    public int storedFood;
    public int storedCoins;
    public int storedBerry;
    public int storedMushroom;
    public int automaticallyProducedAmount;

    public LogicVillageStartingLayoutItem(CSVRow row, LogicDataTable table) {
        super(row, table);
    }

    @Override
    public void createReferences() {
        super.createReferences();
        this.data = this.getStringValue("Data");
        this.type = this.getStringValue("Type");
        this.fixedX = this.getIntValue("FixedX");
        this.fixedY = this.getIntValue("FixedY");
        this.ignorePlacementRules = this.getBoolValue("ignorePlacementRules");
        this.minDistanceFromCenter = this.getIntValue("MinDistanceFromCenter");
        this.maxDistanceFromCenter = this.getIntValue("MaxDistanceFromCenter");
        this.state = this.getStringValue("State");
        this.storedWood = this.getIntValue("StoredWood");
        this.storedFood = this.getIntValue("StoredFood");
        this.storedCoins = this.getIntValue("StoredCoins");
        this.storedBerry = this.getIntValue("StoredBerry");
        this.storedMushroom = this.getIntValue("StoredMushroom");
        this.automaticallyProducedAmount = this.getIntValue("AutomaticallyProducedAmount");
    }

    public String getStringValue(String name) {
        return this.getValue(name, 0);
    }

    public String getStringArrayValue(String name, int index) {
        return this.getValue(name, index);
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
