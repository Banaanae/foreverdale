package com.banaanae.foreverdale.logic.data.TablesData;

import com.banaanae.foreverdale.logic.data.LogicData;
import com.banaanae.foreverdale.logic.data.LogicDataTable;
import com.banaanae.foreverdale.titan.csv.CSVRow;

public class LogicCarrierData extends LogicData {
    public String name;
    public String scw;
    public int scale;
    public String idleanimation;
    public String idle2animation;
    public String walkanimation;
    public String restanimation;
    public String carrybone;
    
    public LogicCarrierData(CSVRow row, LogicDataTable table) {
        super(row, table);
    }
    
    @Override
    public void createReferences() {
        super.createReferences();
        final int arrSize = row.getBiggestArraySize();
        this.name = this.getStringValue("Name");
        this.scw = this.getStringValue("SCW");
        this.scale = this.getIntValue("Scale");
        this.idleanimation = this.getStringValue("IdleAnimation");
        this.idle2animation = this.getStringValue("Idle2Animation");
        this.walkanimation = this.getStringValue("WalkAnimation");
        this.restanimation = this.getStringValue("RestAnimation");
        this.carrybone = this.getStringValue("CarryBone");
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
