package com.banaanae.foreverdale.logic.data.TablesData;

import com.banaanae.foreverdale.logic.data.LogicData;
import com.banaanae.foreverdale.logic.data.LogicDataTable;
import com.banaanae.foreverdale.titan.csv.CSVRow;

public class LogicOfferGroupData extends LogicData {
    public String name;
    public String tid;
    public String tidInfo;
    public boolean enabled;
    public String shoppage;
    public boolean hiddenfromshop;
    public int shoporder;
    public boolean shuffleoffers;
    public String headermovieclip;
    public String headerframelabel;
    public String alignheader;
    public boolean forceheadervisible;
    public String showtimer;
    public String layout;
    public String containermovieclip;
    public String timertid;
    public String timerunpurchasedtid;
    public boolean defaultbillingpackagegroup;
    public boolean chronosgroup;
    public boolean enablereroll;
    public int rerollgemprice;
    public int rerolllimitpercycle;
    public boolean leavepurchasepopupopen;
    
    public LogicOfferGroupData(CSVRow row, LogicDataTable table) {
        super(row, table);
    }
    
    @Override
    public void createReferences() {
        super.createReferences();
        final int arrSize = row.getBiggestArraySize();
        this.name = this.getStringValue("Name");
        this.tid = this.getStringValue("TID");
        this.tidInfo = this.getStringValue("TID_Info");
        this.enabled = this.getBoolValue("Enabled");
        this.shoppage = this.getStringValue("ShopPage");
        this.hiddenfromshop = this.getBoolValue("HiddenFromShop");
        this.shoporder = this.getIntValue("ShopOrder");
        this.shuffleoffers = this.getBoolValue("ShuffleOffers");
        this.headermovieclip = this.getStringValue("HeaderMovieClip");
        this.headerframelabel = this.getStringValue("HeaderFrameLabel");
        this.alignheader = this.getStringValue("AlignHeader");
        this.forceheadervisible = this.getBoolValue("ForceHeaderVisible");
        this.showtimer = this.getStringValue("ShowTimer");
        this.layout = this.getStringValue("Layout");
        this.containermovieclip = this.getStringValue("ContainerMovieClip");
        this.timertid = this.getStringValue("TimerTID");
        this.timerunpurchasedtid = this.getStringValue("TimerUnpurchasedTID");
        this.defaultbillingpackagegroup = this.getBoolValue("DefaultBillingPackageGroup");
        this.chronosgroup = this.getBoolValue("ChronosGroup");
        this.enablereroll = this.getBoolValue("EnableReroll");
        this.rerollgemprice = this.getIntValue("RerollGemPrice");
        this.rerolllimitpercycle = this.getIntValue("RerollLimitPerCycle");
        this.leavepurchasepopupopen = this.getBoolValue("LeavePurchasePopupOpen");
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
