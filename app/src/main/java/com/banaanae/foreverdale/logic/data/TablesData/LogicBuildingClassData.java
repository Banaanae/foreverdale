package com.banaanae.foreverdale.logic.data.TablesData;

import com.banaanae.foreverdale.logic.data.LogicData;
import com.banaanae.foreverdale.logic.data.LogicDataTable;
import com.banaanae.foreverdale.titan.csv.CSVRow;

public class LogicBuildingClassData extends LogicData {
    public String name;
    public String tid;
    public boolean canbuy;
    public boolean shopcategoryresource;
    public boolean shopcategoryarmy;
    public boolean shopcategorydefense;
    public boolean decoration;
    
    public LogicBuildingClassData(CSVRow row, LogicDataTable table) {
        super(row, table);
    }
    
    @Override
    public void createReferences() {
        super.createReferences();
        final int arrSize = row.getBiggestArraySize();
        this.name = this.getStringValue("Name");
        this.tid = this.getStringValue("TID");
        this.canbuy = this.getBoolValue("CanBuy");
        this.shopcategoryresource = this.getBoolValue("ShopCategoryResource");
        this.shopcategoryarmy = this.getBoolValue("ShopCategoryArmy");
        this.shopcategorydefense = this.getBoolValue("ShopCategoryDefense");
        this.decoration = this.getBoolValue("Decoration");
        for (int i = 0; i < arrSize; i++) {

        }
    }

    public String getStringValue(String name) {
        return (String) this.getValue(name, 0);
    }
    
    public String getStringArrayValue(String name, int index) {
        return (String) this.getValue(name, index);
    }

    public boolean getBoolValue(String name) {
        return this.getBooleanValue(name, 0);
    }
    
    public boolean getBoolArrayValue(String name, int index) {
        return this.getBooleanValue(name, index);
    }
}
