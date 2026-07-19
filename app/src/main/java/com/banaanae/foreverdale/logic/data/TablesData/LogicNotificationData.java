package com.banaanae.foreverdale.logic.data.TablesData;

import com.banaanae.foreverdale.logic.data.LogicData;
import com.banaanae.foreverdale.logic.data.LogicDataTable;
import com.banaanae.foreverdale.titan.csv.CSVRow;

public class LogicNotificationData extends LogicData {
    public String name;
    public String tid;
    public String tidaggregated;
    public boolean enabledbydefault;
    public boolean aggregate;
    public int mindelayminutes;
    public String triggervillageevent;
    public String triggernationevent;
    public int triggergemsexpiringinminutes;
    public String androidchannel;
    public boolean onlyshowfirst;
    public boolean onlyshowlast;
    public boolean showonhud;
    public String notificationchannel;
    public boolean pushonlyfortargethome;
    
    public LogicNotificationData(CSVRow row, LogicDataTable table) {
        super(row, table);
    }
    
    @Override
    public void createReferences() {
        super.createReferences();
        final int arrSize = row.getBiggestArraySize();
        this.name = this.getStringValue("Name");
        this.tid = this.getStringValue("TID");
        this.tidaggregated = this.getStringValue("TIDAggregated");
        this.enabledbydefault = this.getBoolValue("EnabledByDefault");
        this.aggregate = this.getBoolValue("Aggregate");
        this.mindelayminutes = this.getIntValue("MinDelayMinutes");
        this.triggervillageevent = this.getStringValue("TriggerVillageEvent");
        this.triggernationevent = this.getStringValue("TriggerNationEvent");
        this.triggergemsexpiringinminutes = this.getIntValue("TriggerGemsExpiringInMinutes");
        this.androidchannel = this.getStringValue("AndroidChannel");
        this.onlyshowfirst = this.getBoolValue("OnlyShowFirst");
        this.onlyshowlast = this.getBoolValue("OnlyShowLast");
        this.showonhud = this.getBoolValue("ShowOnHUD");
        this.notificationchannel = this.getStringValue("NotificationChannel");
        this.pushonlyfortargethome = this.getBoolValue("PushOnlyForTargetHome");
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
