package com.banaanae.foreverdale.logic.data.TablesData;

import com.banaanae.foreverdale.logic.data.LogicData;
import com.banaanae.foreverdale.logic.data.LogicDataTable;
import com.banaanae.foreverdale.titan.csv.CSVRow;

public class LogicEventEntryData extends LogicData {
    public String name;
    public String itemswf;
    public String itemexportname;
    public String upcomingitemexportname;
    public boolean loadswf;
    public String titletid;
    public String infotid;
    public String upcomingtitletid;
    public String iconswf;
    public String iconexportname;
    public String buttontid;
    public String buttonaction;
    public String buttonactiondata;
    public String button2tid;
    public String button2action;
    public String button2actiondata;
    public String buttonlanguage;
    
    public LogicEventEntryData(CSVRow row, LogicDataTable table) {
        super(row, table);
    }
    
    @Override
    public void createReferences() {
        super.createReferences();
        final int arrSize = row.getBiggestArraySize();
        this.name = this.getStringValue("Name");
        this.itemswf = this.getStringValue("ItemSWF");
        this.itemexportname = this.getStringValue("ItemExportName");
        this.upcomingitemexportname = this.getStringValue("UpcomingItemExportName");
        this.loadswf = this.getBoolValue("LoadSWF");
        this.titletid = this.getStringValue("TitleTID");
        this.infotid = this.getStringValue("InfoTID");
        this.upcomingtitletid = this.getStringValue("UpcomingTitleTID");
        this.iconswf = this.getStringValue("IconSWF");
        this.iconexportname = this.getStringValue("IconExportName");
        this.buttontid = this.getStringValue("ButtonTID");
        this.buttonaction = this.getStringValue("ButtonAction");
        this.buttonactiondata = this.getStringValue("ButtonActionData");
        this.button2tid = this.getStringValue("Button2TID");
        this.button2action = this.getStringValue("Button2Action");
        this.button2actiondata = this.getStringValue("Button2ActionData");
        this.buttonlanguage = this.getStringValue("ButtonLanguage");
        for (int i = 0; i < arrSize; i++) {

        }
    }

    public String getStringValue(String name) {
        return (String) this.getValue(name, 0);
    }
    
    public String getStringArrayValue(String name, int index) {
        return (String) this.getValue(name, index);
    }

    public boolean getBoolValue(String name) {
        return this.getBooleanValue(name, 0);
    }
    
    public boolean getBoolArrayValue(String name, int index) {
        return this.getBooleanValue(name, index);
    }
}
