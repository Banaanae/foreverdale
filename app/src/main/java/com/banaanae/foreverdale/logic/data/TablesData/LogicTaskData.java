package com.banaanae.foreverdale.logic.data.TablesData;

import com.banaanae.foreverdale.logic.data.LogicData;
import com.banaanae.foreverdale.logic.data.LogicDataTable;
import com.banaanae.foreverdale.titan.csv.CSVRow;

public class LogicTaskData extends LogicData {
    public String name;
    public String tid;
    public String requireddata;
    public int requiredamount;
    public String primaryreward;
    public int primaryamount;
    public String secondaryreward;
    public int secondaryamount;
    public int nationknowledgereward;
    public int reputationreward;
    public int reputationcancelcost;
    public int countinautogeneration;
    public int tier;
    public String tag1;
    public String tag2;
    public String tag3;
    public String tag4;
    public String tag5;
    
    public LogicTaskData(CSVRow row, LogicDataTable table) {
        super(row, table);
    }
    
    @Override
    public void createReferences() {
        super.createReferences();
        final int arrSize = row.getBiggestArraySize();
        this.name = this.getStringValue("Name");
        this.tid = this.getStringValue("TID");
        this.requireddata = this.getStringValue("RequiredData");
        this.requiredamount = this.getIntValue("RequiredAmount");
        this.primaryreward = this.getStringValue("PrimaryReward");
        this.primaryamount = this.getIntValue("PrimaryAmount");
        this.secondaryreward = this.getStringValue("SecondaryReward");
        this.secondaryamount = this.getIntValue("SecondaryAmount");
        this.nationknowledgereward = this.getIntValue("NationKnowledgeReward");
        this.reputationreward = this.getIntValue("ReputationReward");
        this.reputationcancelcost = this.getIntValue("ReputationCancelCost");
        this.countinautogeneration = this.getIntValue("CountInAutoGeneration");
        this.tier = this.getIntValue("Tier");
        this.tag1 = this.getStringValue("Tag1");
        this.tag2 = this.getStringValue("Tag2");
        this.tag3 = this.getStringValue("Tag3");
        this.tag4 = this.getStringValue("Tag4");
        this.tag5 = this.getStringValue("Tag5");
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
