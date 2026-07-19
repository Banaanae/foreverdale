package com.banaanae.foreverdale.logic.data.TablesData;

import com.banaanae.foreverdale.logic.data.LogicData;
import com.banaanae.foreverdale.logic.data.LogicDataTable;
import com.banaanae.foreverdale.titan.csv.CSVRow;
import java.util.ArrayList;
import java.util.List;

public class LogicPotionProbabilityData extends LogicData {
    public String name;
    public List<String> potionname = new ArrayList<>();
    public List<Integer> potionlevel = new ArrayList<>();
    public List<Integer> rewardamountmin = new ArrayList<>();
    public List<Integer> rewardamountmax = new ArrayList<>();
    public List<Integer> rewardprobability = new ArrayList<>();
    
    public LogicPotionProbabilityData(CSVRow row, LogicDataTable table) {
        super(row, table);
    }
    
    @Override
    public void createReferences() {
        super.createReferences();
        final int arrSize = row.getBiggestArraySize();
        this.name = this.getStringValue("Name");
        for (int i = 0; i < arrSize; i++) {
            this.potionname.add(this.getStringArrayValue("PotionName", i));
            this.potionlevel.add(this.getIntArrayValue("PotionLevel", i));
            this.rewardamountmin.add(this.getIntArrayValue("RewardAmountMin", i));
            this.rewardamountmax.add(this.getIntArrayValue("RewardAmountMax", i));
            this.rewardprobability.add(this.getIntArrayValue("RewardProbability", i));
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
