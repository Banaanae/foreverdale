package com.banaanae.foreverdale.logic.data.TablesData;

import com.banaanae.foreverdale.logic.data.LogicData;
import com.banaanae.foreverdale.logic.data.LogicDataTable;
import com.banaanae.foreverdale.titan.csv.CSVRow;

public class LogicReputationMilestoneData extends LogicData {
    public String name;
    public boolean disabled;
    public String tid;
    public String infotid;
    public int reputation;
    public boolean repeating;
    public int maxguildlevel;
    public int extraboattasks;
    public int extrachallengetasks;
    public int extraconstructiontasks;
    public int extraproductionslots;
    public int extracraftingslots;
    public int extravotepower;
    public int extraboattaskenergy;
    public int extrachallengetaskenergy;
    public int extraconstructiontaskenergy;
    public String rewardchest;
    public String iconswf;
    public String iconexportname;
    
    public LogicReputationMilestoneData(CSVRow row, LogicDataTable table) {
        super(row, table);
    }
    
    @Override
    public void createReferences() {
        super.createReferences();
        final int arrSize = row.getBiggestArraySize();
        this.name = this.getStringValue("Name");
        this.disabled = this.getBoolValue("Disabled");
        this.tid = this.getStringValue("TID");
        this.infotid = this.getStringValue("InfoTID");
        this.reputation = this.getIntValue("Reputation");
        this.repeating = this.getBoolValue("Repeating");
        this.maxguildlevel = this.getIntValue("MaxGuildLevel");
        this.extraboattasks = this.getIntValue("ExtraBoatTasks");
        this.extrachallengetasks = this.getIntValue("ExtraChallengeTasks");
        this.extraconstructiontasks = this.getIntValue("ExtraConstructionTasks");
        this.extraproductionslots = this.getIntValue("ExtraProductionSlots");
        this.extracraftingslots = this.getIntValue("ExtraCraftingSlots");
        this.extravotepower = this.getIntValue("ExtraVotePower");
        this.extraboattaskenergy = this.getIntValue("ExtraBoatTaskEnergy");
        this.extrachallengetaskenergy = this.getIntValue("ExtraChallengeTaskEnergy");
        this.extraconstructiontaskenergy = this.getIntValue("ExtraConstructionTaskEnergy");
        this.rewardchest = this.getStringValue("RewardChest");
        this.iconswf = this.getStringValue("IconSWF");
        this.iconexportname = this.getStringValue("IconExportName");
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

    public boolean getBoolValue(String name) {
        return this.getBooleanValue(name, 0);
    }
    
    public boolean getBoolArrayValue(String name, int index) {
        return this.getBooleanValue(name, index);
    }
}
