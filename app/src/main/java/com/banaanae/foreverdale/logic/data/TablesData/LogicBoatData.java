package com.banaanae.foreverdale.logic.data.TablesData;

import com.banaanae.foreverdale.logic.data.LogicData;
import com.banaanae.foreverdale.logic.data.LogicDataTable;
import com.banaanae.foreverdale.titan.csv.CSVRow;
import java.util.ArrayList;
import java.util.List;

public class LogicBoatData extends LogicData {
    public String name;
    public String iconswf;
    public String iconexportname;
    public String iconprofileexportname;
    public String tid;
    public String infotid;
    public String infotitletid;
    public String scw;
    public String collisionshape;
    public int taskcount;
    public int mintasktier;
    public int maxtasktier;
    public int mintechtier;
    public int maxtechtier;
    public int completionnationknowledge;
    public int completionrelationgain;
    public int durationhours;
    public String spawntonation;
    public List<String> rewardtype = new ArrayList<>();
    public List<Integer> rewardtypeminweight = new ArrayList<>();
    public List<Integer> rewardtypemaxweight = new ArrayList<>();
    public int requiredamountpercentage;
    public int resourcerewardsizepercentage;
    public int knowledgerewardsizepercentage;
    public int reputationrewardsizepercentage;
    public int gempricetopurchase;
    public String tag1;
    public String tag2;
    public String tag3;
    public String tag4;
    public String tag5;
    
    public LogicBoatData(CSVRow row, LogicDataTable table) {
        super(row, table);
    }
    
    @Override
    public void createReferences() {
        super.createReferences();
        final int arrSize = row.getBiggestArraySize();
        this.name = this.getStringValue("Name");
        this.iconswf = this.getStringValue("IconSWF");
        this.iconexportname = this.getStringValue("IconExportName");
        this.iconprofileexportname = this.getStringValue("IconProfileExportName");
        this.tid = this.getStringValue("TID");
        this.infotid = this.getStringValue("InfoTID");
        this.infotitletid = this.getStringValue("InfoTitleTID");
        this.scw = this.getStringValue("SCW");
        this.collisionshape = this.getStringValue("CollisionShape");
        this.taskcount = this.getIntValue("TaskCount");
        this.mintasktier = this.getIntValue("MinTaskTier");
        this.maxtasktier = this.getIntValue("MaxTaskTier");
        this.mintechtier = this.getIntValue("MinTechTier");
        this.maxtechtier = this.getIntValue("MaxTechTier");
        this.completionnationknowledge = this.getIntValue("CompletionNationKnowledge");
        this.completionrelationgain = this.getIntValue("CompletionRelationGain");
        this.durationhours = this.getIntValue("DurationHours");
        this.spawntonation = this.getStringValue("SpawnToNation");
        this.requiredamountpercentage = this.getIntValue("RequiredAmountPercentage");
        this.resourcerewardsizepercentage = this.getIntValue("ResourceRewardSizePercentage");
        this.knowledgerewardsizepercentage = this.getIntValue("KnowledgeRewardSizePercentage");
        this.reputationrewardsizepercentage = this.getIntValue("ReputationRewardSizePercentage");
        this.gempricetopurchase = this.getIntValue("GemPriceToPurchase");
        this.tag1 = this.getStringValue("Tag1");
        this.tag2 = this.getStringValue("Tag2");
        this.tag3 = this.getStringValue("Tag3");
        this.tag4 = this.getStringValue("Tag4");
        this.tag5 = this.getStringValue("Tag5");
        for (int i = 0; i < arrSize; i++) {
            this.rewardtype.add(this.getStringArrayValue("RewardType", i));
            this.rewardtypeminweight.add(this.getIntArrayValue("RewardTypeMinWeight", i));
            this.rewardtypemaxweight.add(this.getIntArrayValue("RewardTypeMaxWeight", i));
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
