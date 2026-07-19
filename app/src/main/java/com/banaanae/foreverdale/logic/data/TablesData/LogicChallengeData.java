package com.banaanae.foreverdale.logic.data.TablesData;

import com.banaanae.foreverdale.logic.data.LogicData;
import com.banaanae.foreverdale.logic.data.LogicDataTable;
import com.banaanae.foreverdale.titan.csv.CSVRow;
import java.util.ArrayList;
import java.util.List;

public class LogicChallengeData extends LogicData {
    public String name;
    public String tid;
    public String npc;
    public String cart;
    public int scale;
    public String collisionshape;
    public String spawntobuilding;
    public String spawntoobstacle;
    public String spawntonation;
    public int maxcompletions;
    public int cooldownseconds;
    public int minnationlevel;
    public int maxnationlevel;
    public String buildingneeded;
    public int buildinglevelneeded;
    public String techneeded;
    public String otherchallengeneeded;
    public int otherchallengestagescompleteneeded;
    public List<Integer> stage = new ArrayList<>();
    public String availabletid;
    public String availablescw;
    public String availableiconswf;
    public String availableiconexportname;
    public int availableseconds;
    public String availablebgexportname;
    public List<String> activetid = new ArrayList<>();
    public List<String> activescw = new ArrayList<>();
    public List<String> activeiconswf = new ArrayList<>();
    public List<String> activeiconexportname = new ArrayList<>();
    public List<Integer> activeseconds = new ArrayList<>();
    public List<String> activebgexportname = new ArrayList<>();
    public List<Integer> taskcount = new ArrayList<>();
    public List<Integer> cointaskminpercentage = new ArrayList<>();
    public List<Integer> cointaskmaxpercentage = new ArrayList<>();
    public List<Integer> requiredamountpercentage = new ArrayList<>();
    public List<Integer> coinrewardsizepercentage = new ArrayList<>();
    public List<Integer> knowledgerewardsizepercentage = new ArrayList<>();
    public List<Integer> reputationrewardsizepercentage = new ArrayList<>();
    public List<String> resourceortag1 = new ArrayList<>();
    public List<String> resourceortag2 = new ArrayList<>();
    public List<String> resourceortag3 = new ArrayList<>();
    public List<Integer> workerjobseconds = new ArrayList<>();
    public List<String> workerjobtid = new ArrayList<>();
    public List<String> workerjobbgexportname = new ArrayList<>();
    public List<String> workerjobprofession = new ArrayList<>();
    public List<String> workerjobrewarddata1 = new ArrayList<>();
    public List<Integer> workerjobrewardamount1 = new ArrayList<>();
    public List<String> workerjobrewarddata2 = new ArrayList<>();
    public List<Integer> workerjobrewardamount2 = new ArrayList<>();
    public List<Integer> workerjobrewardreputation = new ArrayList<>();
    public int workerjobrewardnationknowledge;
    public String wintid;
    public String winscw;
    public String winiconswf;
    public String winiconexportname;
    public String winbgexportname;
    public List<String> losetid = new ArrayList<>();
    public List<String> losescw = new ArrayList<>();
    public List<String> loseiconswf = new ArrayList<>();
    public List<String> loseiconexportname = new ArrayList<>();
    public List<String> losebgexportname = new ArrayList<>();
    public int reviewseconds;
    public String rewardperk;
    public int rewardperkseconds;
    public int rewardnationknowledge;
    public String rewardtradepartner;
    public boolean preventtaskgemming;
    public List<Boolean> notaskfiltering = new ArrayList<>();
    public List<Boolean> eventaskrequirementdistribution = new ArrayList<>();
    public List<Integer> fixedvillagelevelfortasks = new ArrayList<>();
    public String pool;
    public List<String> oncompletionstartchallenges = new ArrayList<>();
    public String rewardicons;
    public String rewardicontooltips;
    
    public LogicChallengeData(CSVRow row, LogicDataTable table) {
        super(row, table);
    }
    
    @Override
    public void createReferences() {
        super.createReferences();
        final int arrSize = row.getBiggestArraySize();
        this.name = this.getStringValue("Name");
        this.tid = this.getStringValue("TID");
        this.npc = this.getStringValue("NPC");
        this.cart = this.getStringValue("Cart");
        this.scale = this.getIntValue("Scale");
        this.collisionshape = this.getStringValue("CollisionShape");
        this.spawntobuilding = this.getStringValue("SpawnToBuilding");
        this.spawntoobstacle = this.getStringValue("SpawnToObstacle");
        this.spawntonation = this.getStringValue("SpawnToNation");
        this.maxcompletions = this.getIntValue("MaxCompletions");
        this.cooldownseconds = this.getIntValue("CooldownSeconds");
        this.minnationlevel = this.getIntValue("MinNationLevel");
        this.maxnationlevel = this.getIntValue("MaxNationLevel");
        this.buildingneeded = this.getStringValue("BuildingNeeded");
        this.buildinglevelneeded = this.getIntValue("BuildingLevelNeeded");
        this.techneeded = this.getStringValue("TechNeeded");
        this.otherchallengeneeded = this.getStringValue("OtherChallengeNeeded");
        this.otherchallengestagescompleteneeded = this.getIntValue("OtherChallengeStagesCompleteNeeded");
        this.availabletid = this.getStringValue("AvailableTID");
        this.availablescw = this.getStringValue("AvailableSCW");
        this.availableiconswf = this.getStringValue("AvailableIconSWF");
        this.availableiconexportname = this.getStringValue("AvailableIconExportName");
        this.availableseconds = this.getIntValue("AvailableSeconds");
        this.availablebgexportname = this.getStringValue("AvailableBGExportName");
        this.workerjobrewardnationknowledge = this.getIntValue("WorkerJobRewardNationKnowledge");
        this.wintid = this.getStringValue("WinTID");
        this.winscw = this.getStringValue("WinSCW");
        this.winiconswf = this.getStringValue("WinIconSWF");
        this.winiconexportname = this.getStringValue("WinIconExportName");
        this.winbgexportname = this.getStringValue("WinBGExportName");
        this.reviewseconds = this.getIntValue("ReviewSeconds");
        this.rewardperk = this.getStringValue("RewardPerk");
        this.rewardperkseconds = this.getIntValue("RewardPerkSeconds");
        this.rewardnationknowledge = this.getIntValue("RewardNationKnowledge");
        this.rewardtradepartner = this.getStringValue("RewardTradePartner");
        this.preventtaskgemming = this.getBoolValue("PreventTaskGemming");
        this.pool = this.getStringValue("Pool");
        this.rewardicons = this.getStringValue("RewardIcons");
        this.rewardicontooltips = this.getStringValue("RewardIconTooltips");
        for (int i = 0; i < arrSize; i++) {
            this.stage.add(this.getIntArrayValue("Stage", i));
            this.activetid.add(this.getStringArrayValue("ActiveTID", i));
            this.activescw.add(this.getStringArrayValue("ActiveSCW", i));
            this.activeiconswf.add(this.getStringArrayValue("ActiveIconSWF", i));
            this.activeiconexportname.add(this.getStringArrayValue("ActiveIconExportName", i));
            this.activeseconds.add(this.getIntArrayValue("ActiveSeconds", i));
            this.activebgexportname.add(this.getStringArrayValue("ActiveBGExportName", i));
            this.taskcount.add(this.getIntArrayValue("TaskCount", i));
            this.cointaskminpercentage.add(this.getIntArrayValue("CoinTaskMinPercentage", i));
            this.cointaskmaxpercentage.add(this.getIntArrayValue("CoinTaskMaxPercentage", i));
            this.requiredamountpercentage.add(this.getIntArrayValue("RequiredAmountPercentage", i));
            this.coinrewardsizepercentage.add(this.getIntArrayValue("CoinRewardSizePercentage", i));
            this.knowledgerewardsizepercentage.add(this.getIntArrayValue("KnowledgeRewardSizePercentage", i));
            this.reputationrewardsizepercentage.add(this.getIntArrayValue("ReputationRewardSizePercentage", i));
            this.resourceortag1.add(this.getStringArrayValue("ResourceOrTag1", i));
            this.resourceortag2.add(this.getStringArrayValue("ResourceOrTag2", i));
            this.resourceortag3.add(this.getStringArrayValue("ResourceOrTag3", i));
            this.workerjobseconds.add(this.getIntArrayValue("WorkerJobSeconds", i));
            this.workerjobtid.add(this.getStringArrayValue("WorkerJobTID", i));
            this.workerjobbgexportname.add(this.getStringArrayValue("WorkerJobBGExportName", i));
            this.workerjobprofession.add(this.getStringArrayValue("WorkerJobProfession", i));
            this.workerjobrewarddata1.add(this.getStringArrayValue("WorkerJobRewardData1", i));
            this.workerjobrewardamount1.add(this.getIntArrayValue("WorkerJobRewardAmount1", i));
            this.workerjobrewarddata2.add(this.getStringArrayValue("WorkerJobRewardData2", i));
            this.workerjobrewardamount2.add(this.getIntArrayValue("WorkerJobRewardAmount2", i));
            this.workerjobrewardreputation.add(this.getIntArrayValue("WorkerJobRewardReputation", i));
            this.losetid.add(this.getStringArrayValue("LoseTID", i));
            this.losescw.add(this.getStringArrayValue("LoseSCW", i));
            this.loseiconswf.add(this.getStringArrayValue("LoseIconSWF", i));
            this.loseiconexportname.add(this.getStringArrayValue("LoseIconExportName", i));
            this.losebgexportname.add(this.getStringArrayValue("LoseBGExportName", i));
            this.notaskfiltering.add(this.getBoolArrayValue("NoTaskFiltering", i));
            this.eventaskrequirementdistribution.add(this.getBoolArrayValue("EvenTaskRequirementDistribution", i));
            this.fixedvillagelevelfortasks.add(this.getIntArrayValue("FixedVillageLevelForTasks", i));
            this.oncompletionstartchallenges.add(this.getStringArrayValue("OnCompletionStartChallenges", i));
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
