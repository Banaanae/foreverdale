package com.banaanae.foreverdale.logic.data.TablesData;

import com.banaanae.foreverdale.logic.data.LogicData;
import com.banaanae.foreverdale.logic.data.LogicDataTable;
import com.banaanae.foreverdale.titan.csv.CSVRow;

public class LogicTownhallLevelData extends LogicData {
    public String name;
    public int woodstorage;
    public int restaurant;
    public int house;
    public int flourmill;
    public int wheatfield;
    public int pumpkinfield;
    public int bakery;
    public int guardtower;
    public int stonestorage;
    public int road;
    public int library;
    public int chickencoop;
    public int ironstorage;
    public int potionstorage;
    public int fountain;
    
    public LogicTownhallLevelData(CSVRow row, LogicDataTable table) {
        super(row, table);
    }
    
    @Override
    public void createReferences() {
        super.createReferences();
        final int arrSize = row.getBiggestArraySize();
        this.name = this.getStringValue("Name");
        this.woodstorage = this.getIntValue("WoodStorage");
        this.restaurant = this.getIntValue("Restaurant");
        this.house = this.getIntValue("House");
        this.flourmill = this.getIntValue("FlourMill");
        this.wheatfield = this.getIntValue("WheatField");
        this.pumpkinfield = this.getIntValue("PumpkinField");
        this.bakery = this.getIntValue("Bakery");
        this.guardtower = this.getIntValue("GuardTower");
        this.stonestorage = this.getIntValue("StoneStorage");
        this.road = this.getIntValue("Road");
        this.library = this.getIntValue("Library");
        this.chickencoop = this.getIntValue("ChickenCoop");
        this.ironstorage = this.getIntValue("IronStorage");
        this.potionstorage = this.getIntValue("PotionStorage");
        this.fountain = this.getIntValue("Fountain");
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
