package com.banaanae.foreverdale.logic.data.TablesData;

import com.banaanae.foreverdale.logic.data.LogicData;
import com.banaanae.foreverdale.logic.data.LogicDataTable;
import com.banaanae.foreverdale.titan.csv.CSVRow;
import java.util.ArrayList;
import java.util.List;

public class LogicTradePartnerData extends LogicData {
    public String name;
    public String boats;
    public String premiumboat;
    public String tid;
    public String infotid;
    public String greetingtid;
    public String iconswf;
    public String iconexportname;
    public String npc;
    public String backgroundswf;
    public String backgroundexportname;
    public int cooldown;
    public List<Integer> tradepoints = new ArrayList<>();
    public List<String> perkrewardtype = new ArrayList<>();
    public List<Integer> perkrewardvalue = new ArrayList<>();
    public List<String> perktid = new ArrayList<>();
    public List<String> perktooltip = new ArrayList<>();
    public List<String> perkexportname = new ArrayList<>();
    public List<String> perkbackgroundexportname = new ArrayList<>();
    public int repeatingperkpoints;
    public String repeatingperk;
    public int repeatingperkseconds;
    public String repeatingperkbackground;
    public String repeatingperktooltip;
    public boolean autounlocked;
    public int relationgainpertask;
    public List<Boolean> rewardsknowledgeandreputation = new ArrayList<>();
    public List<Boolean> rewardspotioningredients = new ArrayList<>();
    public List<String> rewardsresource1 = new ArrayList<>();
    public List<String> rewardsresource2 = new ArrayList<>();
    public List<String> likesresource1 = new ArrayList<>();
    public List<String> likesresource2 = new ArrayList<>();
    
    public LogicTradePartnerData(CSVRow row, LogicDataTable table) {
        super(row, table);
    }
    
    @Override
    public void createReferences() {
        super.createReferences();
        final int arrSize = row.getBiggestArraySize();
        this.name = this.getStringValue("Name");
        this.boats = this.getStringValue("Boats");
        this.premiumboat = this.getStringValue("PremiumBoat");
        this.tid = this.getStringValue("TID");
        this.infotid = this.getStringValue("InfoTID");
        this.greetingtid = this.getStringValue("GreetingTID");
        this.iconswf = this.getStringValue("IconSWF");
        this.iconexportname = this.getStringValue("IconExportName");
        this.npc = this.getStringValue("NPC");
        this.backgroundswf = this.getStringValue("BackgroundSWF");
        this.backgroundexportname = this.getStringValue("BackgroundExportName");
        this.cooldown = this.getIntValue("Cooldown");
        this.repeatingperkpoints = this.getIntValue("RepeatingPerkPoints");
        this.repeatingperk = this.getStringValue("RepeatingPerk");
        this.repeatingperkseconds = this.getIntValue("RepeatingPerkSeconds");
        this.repeatingperkbackground = this.getStringValue("RepeatingPerkBackground");
        this.repeatingperktooltip = this.getStringValue("RepeatingPerkTooltip");
        this.autounlocked = this.getBoolValue("AutoUnlocked");
        this.relationgainpertask = this.getIntValue("RelationGainPerTask");
        for (int i = 0; i < arrSize; i++) {
            this.tradepoints.add(this.getIntArrayValue("TradePoints", i));
            this.perkrewardtype.add(this.getStringArrayValue("PerkRewardType", i));
            this.perkrewardvalue.add(this.getIntArrayValue("PerkRewardValue", i));
            this.perktid.add(this.getStringArrayValue("PerkTID", i));
            this.perktooltip.add(this.getStringArrayValue("PerkTooltip", i));
            this.perkexportname.add(this.getStringArrayValue("PerkExportName", i));
            this.perkbackgroundexportname.add(this.getStringArrayValue("PerkBackgroundExportName", i));
            this.rewardsknowledgeandreputation.add(this.getBoolArrayValue("RewardsKnowledgeAndReputation", i));
            this.rewardspotioningredients.add(this.getBoolArrayValue("RewardsPotionIngredients", i));
            this.rewardsresource1.add(this.getStringArrayValue("RewardsResource1", i));
            this.rewardsresource2.add(this.getStringArrayValue("RewardsResource2", i));
            this.likesresource1.add(this.getStringArrayValue("LikesResource1", i));
            this.likesresource2.add(this.getStringArrayValue("LikesResource2", i));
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
