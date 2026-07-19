package com.banaanae.foreverdale.logic.data.TablesData;

import com.banaanae.foreverdale.logic.data.LogicData;
import com.banaanae.foreverdale.logic.data.LogicDataTable;
import com.banaanae.foreverdale.titan.csv.CSVRow;
import java.util.ArrayList;
import java.util.List;

public class LogicMissionData extends LogicData {
    public String name;
    public List<String> comments = new ArrayList<>();
    public boolean deprecated;
    public boolean restrict;
    public String dependencies;
    public String parent;
    public int priority;
    public String action;
    public String actiondata;
    public int actionvalue;
    public boolean lastofflow;
    public String event;
    public String eventdata;
    public int eventvalue;
    public boolean nation;
    public boolean accelerateworkers;
    public int hungermultiplier;
    public String outofresource;
    public String requiredresource;
    public int requiredresourcecount;
    public int minvillagelevel;
    public int maxvillagelevel;
    public String unlockedtech;
    public String villagetaskbatch;
    public String challengetocomplete;
    public String unlockedtradepartner;
    public int showdelayms;
    public int textboxdelayms;
    public boolean allowtextbox;
    public boolean scrolltotargetobject;
    public String cameratype;
    public int camerax;
    public int cameray;
    public int camerazoom;
    public int cameratransitiondelay;
    public boolean lockcamera;
    public boolean resetcamera;
    public int highlightworker;
    public boolean darken;
    public String highlight;
    public String character;
    public String bubbletype;
    public String tid;
    public String buildingmenufilter;
    public boolean hideworkerbutton;
    public boolean hideoffersui;
    public boolean hidebuildingui;
    public boolean hideresearchui;
    public boolean hideboostui;
    public boolean hidealliancebutton;
    public boolean hidetooliventorybutton;
    public boolean hidequestbutton;
    public boolean hidemapbutton;
    public boolean hidepredictionui;
    public boolean hideclaimableresources;
    public boolean hidehud;
    public int x;
    public int y;
    public boolean friendreferralcompletion;
    
    public LogicMissionData(CSVRow row, LogicDataTable table) {
        super(row, table);
    }
    
    @Override
    public void createReferences() {
        super.createReferences();
        final int arrSize = row.getBiggestArraySize();
        this.name = this.getStringValue("Name");
        this.deprecated = this.getBoolValue("Deprecated");
        this.restrict = this.getBoolValue("Restrict");
        this.dependencies = this.getStringValue("Dependencies");
        this.parent = this.getStringValue("Parent");
        this.priority = this.getIntValue("Priority");
        this.action = this.getStringValue("Action");
        this.actiondata = this.getStringValue("ActionData");
        this.actionvalue = this.getIntValue("ActionValue");
        this.lastofflow = this.getBoolValue("LastOfFlow");
        this.event = this.getStringValue("Event");
        this.eventdata = this.getStringValue("EventData");
        this.eventvalue = this.getIntValue("EventValue");
        this.nation = this.getBoolValue("Nation");
        this.accelerateworkers = this.getBoolValue("AccelerateWorkers");
        this.hungermultiplier = this.getIntValue("HungerMultiplier");
        this.outofresource = this.getStringValue("OutOfResource");
        this.requiredresource = this.getStringValue("RequiredResource");
        this.requiredresourcecount = this.getIntValue("RequiredResourceCount");
        this.minvillagelevel = this.getIntValue("MinVillageLevel");
        this.maxvillagelevel = this.getIntValue("MaxVillageLevel");
        this.unlockedtech = this.getStringValue("UnlockedTech");
        this.villagetaskbatch = this.getStringValue("VillageTaskBatch");
        this.challengetocomplete = this.getStringValue("ChallengeToComplete");
        this.unlockedtradepartner = this.getStringValue("UnlockedTradePartner");
        this.showdelayms = this.getIntValue("ShowDelayMs");
        this.textboxdelayms = this.getIntValue("TextBoxDelayMs");
        this.allowtextbox = this.getBoolValue("AllowTextBox");
        this.scrolltotargetobject = this.getBoolValue("ScrollToTargetObject");
        this.cameratype = this.getStringValue("CameraType");
        this.camerax = this.getIntValue("CameraX");
        this.cameray = this.getIntValue("CameraY");
        this.camerazoom = this.getIntValue("CameraZoom");
        this.cameratransitiondelay = this.getIntValue("CameraTransitionDelay");
        this.lockcamera = this.getBoolValue("LockCamera");
        this.resetcamera = this.getBoolValue("ResetCamera");
        this.highlightworker = this.getIntValue("HighlightWorker");
        this.darken = this.getBoolValue("Darken");
        this.highlight = this.getStringValue("Highlight");
        this.character = this.getStringValue("Character");
        this.bubbletype = this.getStringValue("BubbleType");
        this.tid = this.getStringValue("TID");
        this.buildingmenufilter = this.getStringValue("BuildingMenuFilter");
        this.hideworkerbutton = this.getBoolValue("HideWorkerButton");
        this.hideoffersui = this.getBoolValue("HideOffersUI");
        this.hidebuildingui = this.getBoolValue("HideBuildingUI");
        this.hideresearchui = this.getBoolValue("HideResearchUI");
        this.hideboostui = this.getBoolValue("HideBoostUI");
        this.hidealliancebutton = this.getBoolValue("HideAllianceButton");
        this.hidetooliventorybutton = this.getBoolValue("HideToolIventoryButton");
        this.hidequestbutton = this.getBoolValue("HideQuestButton");
        this.hidemapbutton = this.getBoolValue("HideMapButton");
        this.hidepredictionui = this.getBoolValue("HidePredictionUI");
        this.hideclaimableresources = this.getBoolValue("HideClaimableResources");
        this.hidehud = this.getBoolValue("HideHUD");
        this.x = this.getIntValue("X");
        this.y = this.getIntValue("Y");
        this.friendreferralcompletion = this.getBoolValue("FriendReferralCompletion");
        for (int i = 0; i < arrSize; i++) {
            this.comments.add(this.getStringArrayValue("Comments", i));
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
