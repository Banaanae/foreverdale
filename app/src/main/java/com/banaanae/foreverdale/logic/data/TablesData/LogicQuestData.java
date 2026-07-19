package com.banaanae.foreverdale.logic.data.TablesData;

import com.banaanae.foreverdale.logic.data.LogicData;
import com.banaanae.foreverdale.logic.data.LogicDataTable;
import com.banaanae.foreverdale.titan.csv.CSVRow;
import java.util.ArrayList;
import java.util.List;

public class LogicQuestData extends LogicData {
    public String name;
    public String tid;
    public String infotid;
    public String completedtid;
    public String providerworker;
    public String questiconswf;
    public String questiconexportname;
    public List<String> beginevent = new ArrayList<>();
    public List<String> begineventdata = new ArrayList<>();
    public int begineventdatacount;
    public String requiredaction;
    public String requireddata;
    public int requiredamount;
    public int questpoints;
    public int countinautogeneration;
    public String prerequisitebuilding;
    public String triggeredbytech;
    public int generationtimer;
    public boolean addinitially;
    public String reward;
    public int rewardamount;
    public String workerselectioncontexttid;
    public String workerselectiontabtid;
    public int xprequirement;
    public String completedimage;
    
    public LogicQuestData(CSVRow row, LogicDataTable table) {
        super(row, table);
    }
    
    @Override
    public void createReferences() {
        super.createReferences();
        final int arrSize = row.getBiggestArraySize();
        this.name = this.getStringValue("Name");
        this.tid = this.getStringValue("TID");
        this.infotid = this.getStringValue("InfoTID");
        this.completedtid = this.getStringValue("CompletedTID");
        this.providerworker = this.getStringValue("ProviderWorker");
        this.questiconswf = this.getStringValue("QuestIconSWF");
        this.questiconexportname = this.getStringValue("QuestIconExportName");
        this.begineventdatacount = this.getIntValue("BeginEventDataCount");
        this.requiredaction = this.getStringValue("RequiredAction");
        this.requireddata = this.getStringValue("RequiredData");
        this.requiredamount = this.getIntValue("RequiredAmount");
        this.questpoints = this.getIntValue("QuestPoints");
        this.countinautogeneration = this.getIntValue("CountInAutoGeneration");
        this.prerequisitebuilding = this.getStringValue("PrerequisiteBuilding");
        this.triggeredbytech = this.getStringValue("TriggeredByTech");
        this.generationtimer = this.getIntValue("GenerationTimer");
        this.addinitially = this.getBoolValue("AddInitially");
        this.reward = this.getStringValue("Reward");
        this.rewardamount = this.getIntValue("RewardAmount");
        this.workerselectioncontexttid = this.getStringValue("WorkerSelectionContextTID");
        this.workerselectiontabtid = this.getStringValue("WorkerSelectionTabTID");
        this.xprequirement = this.getIntValue("XPRequirement");
        this.completedimage = this.getStringValue("CompletedImage");
        for (int i = 0; i < arrSize; i++) {
            this.beginevent.add(this.getStringArrayValue("BeginEvent", i));
            this.begineventdata.add(this.getStringArrayValue("BeginEventData", i));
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
