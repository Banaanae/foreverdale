package com.banaanae.foreverdale.logic.data.TablesData;

import com.banaanae.foreverdale.logic.data.LogicData;
import com.banaanae.foreverdale.logic.data.LogicDataTable;
import com.banaanae.foreverdale.titan.csv.CSVRow;

public class LogicOfferCycleData extends LogicData {
    public String name;
    public String tid;
    public String tidInfo;
    public boolean enabled;
    public String offergroup;
    public String offertag1;
    public String offertag2;
    public String context;
    public String activeweekday;
    public int weekdaycyclelength;
    public int intervallength;
    public int intervalactiveoffset;
    public int intervalactivelength;
    public String begindate;
    public String enddate;
    public String offerselecttype;
    public int numoffers;
    public String icondefault;
    public boolean hideofferwhenpurchased;
    public boolean allowsameoffersonconsecutivecycles;
    
    public LogicOfferCycleData(CSVRow row, LogicDataTable table) {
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
        this.offergroup = this.getStringValue("OfferGroup");
        this.offertag1 = this.getStringValue("OfferTag1");
        this.offertag2 = this.getStringValue("OfferTag2");
        this.context = this.getStringValue("Context");
        this.activeweekday = this.getStringValue("ActiveWeekday");
        this.weekdaycyclelength = this.getIntValue("WeekdayCycleLength");
        this.intervallength = this.getIntValue("IntervalLength");
        this.intervalactiveoffset = this.getIntValue("IntervalActiveOffset");
        this.intervalactivelength = this.getIntValue("IntervalActiveLength");
        this.begindate = this.getStringValue("BeginDate");
        this.enddate = this.getStringValue("EndDate");
        this.offerselecttype = this.getStringValue("OfferSelectType");
        this.numoffers = this.getIntValue("NumOffers");
        this.icondefault = this.getStringValue("IconDefault");
        this.hideofferwhenpurchased = this.getBoolValue("HideOfferWhenPurchased");
        this.allowsameoffersonconsecutivecycles = this.getBoolValue("AllowSameOffersOnConsecutiveCycles");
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
