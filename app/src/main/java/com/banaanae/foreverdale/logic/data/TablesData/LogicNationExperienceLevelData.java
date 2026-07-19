package com.banaanae.foreverdale.logic.data.TablesData;

import com.banaanae.foreverdale.logic.data.LogicData;
import com.banaanae.foreverdale.logic.data.LogicDataTable;
import com.banaanae.foreverdale.titan.csv.CSVRow;

public class LogicNationExperienceLevelData extends LogicData {
    public String name;
    public int exppoints;
    public String reward1;
    public int rewardamount1;
    public String reward2;
    public int rewardamount2;
    public String rewardchest;
    public String villagetraderchest;
    
    public LogicNationExperienceLevelData(CSVRow row, LogicDataTable table) {
        super(row, table);
    }
    
    @Override
    public void createReferences() {
        super.createReferences();
        final int arrSize = row.getBiggestArraySize();
        this.name = this.getStringValue("Name");
        this.exppoints = this.getIntValue("ExpPoints");
        this.reward1 = this.getStringValue("Reward1");
        this.rewardamount1 = this.getIntValue("RewardAmount1");
        this.reward2 = this.getStringValue("Reward2");
        this.rewardamount2 = this.getIntValue("RewardAmount2");
        this.rewardchest = this.getStringValue("RewardChest");
        this.villagetraderchest = this.getStringValue("VillageTraderChest");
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
