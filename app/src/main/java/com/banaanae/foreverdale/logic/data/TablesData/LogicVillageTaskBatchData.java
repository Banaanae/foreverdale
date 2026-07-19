package com.banaanae.foreverdale.logic.data.TablesData;

import com.banaanae.foreverdale.logic.data.LogicData;
import com.banaanae.foreverdale.logic.data.LogicDataTable;
import com.banaanae.foreverdale.titan.csv.CSVRow;
import java.util.ArrayList;
import java.util.List;

public class LogicVillageTaskBatchData extends LogicData {
    public String name;
    public List<String> requiredresource = new ArrayList<>();
    public List<Integer> requiredamount = new ArrayList<>();
    public List<String> rewardresource = new ArrayList<>();
    public List<Integer> rewardamount = new ArrayList<>();
    public int villagelevel;
    public String triggermission;
    public String triggerbuilding;
    public int triggerbuildinglevel;
    public String triggertech;
    public String rewardchest;
    
    public LogicVillageTaskBatchData(CSVRow row, LogicDataTable table) {
        super(row, table);
    }
    
    @Override
    public void createReferences() {
        super.createReferences();
        final int arrSize = row.getBiggestArraySize();
        this.name = this.getStringValue("Name");
        this.villagelevel = this.getIntValue("VillageLevel");
        this.triggermission = this.getStringValue("TriggerMission");
        this.triggerbuilding = this.getStringValue("TriggerBuilding");
        this.triggerbuildinglevel = this.getIntValue("TriggerBuildingLevel");
        this.triggertech = this.getStringValue("TriggerTech");
        this.rewardchest = this.getStringValue("RewardChest");
        for (int i = 0; i < arrSize; i++) {
            this.requiredresource.add(this.getStringArrayValue("RequiredResource", i));
            this.requiredamount.add(this.getIntArrayValue("RequiredAmount", i));
            this.rewardresource.add(this.getStringArrayValue("RewardResource", i));
            this.rewardamount.add(this.getIntArrayValue("RewardAmount", i));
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
