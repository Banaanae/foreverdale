package com.banaanae.foreverdale.logic.data.TablesData;

import com.banaanae.foreverdale.logic.data.LogicData;
import com.banaanae.foreverdale.logic.data.LogicDataTable;
import com.banaanae.foreverdale.titan.csv.CSVRow;

public class LogicExperienceLevelData extends LogicData {
    public String name;
    public int expPoints;
    public String reward1;
    public int rewardAmount1;
    public String reward2;
    public int rewardAmount2;
    public String rewardChest;
    public String villageTraderChest;
    
    public LogicExperienceLevelData(CSVRow row, LogicDataTable table) {
        super(row, table);
    }
    
    @Override
    public void createReferences() {
        super.createReferences();
        final int arrSize = row.getBiggestArraySize();
        this.name = this.getStringValue("Name");
        this.expPoints = this.getIntValue("ExpPoints");
        this.reward1 = this.getStringValue("Reward1");
        this.rewardAmount1 = this.getIntValue("RewardAmount1");
        this.reward2 = this.getStringValue("Reward2");
        this.rewardAmount2 = this.getIntValue("RewardAmount2");
        this.rewardChest = this.getStringValue("RewardChest");
        this.villageTraderChest = this.getStringValue("VillageTraderChest");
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
}
