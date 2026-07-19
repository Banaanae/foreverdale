package com.banaanae.foreverdale.logic.data.TablesData;

import com.banaanae.foreverdale.logic.data.LogicData;
import com.banaanae.foreverdale.logic.data.LogicDataTable;
import com.banaanae.foreverdale.titan.csv.CSVRow;

public class LogicProfessionData extends LogicData {
    public String name;
    public String tid;
    public String verbtid;
    public String iconswf;
    public String iconexportname;
    public String iconframelabel;
    public String boostingtool;
    public String boostingspecialty;
    public boolean canharvest;
    public int hungerperminute;
    public int xpgenerated;
    public String workanimation1;
    public String workanimation2;
    public String workanimation3;
    public String attachmentscw1;
    public String attachmentscw2;
    public String attachmentscw3;
    
    public LogicProfessionData(CSVRow row, LogicDataTable table) {
        super(row, table);
    }
    
    @Override
    public void createReferences() {
        super.createReferences();
        final int arrSize = row.getBiggestArraySize();
        this.name = this.getStringValue("Name");
        this.tid = this.getStringValue("TID");
        this.verbtid = this.getStringValue("VerbTID");
        this.iconswf = this.getStringValue("IconSWF");
        this.iconexportname = this.getStringValue("IconExportName");
        this.iconframelabel = this.getStringValue("IconFrameLabel");
        this.boostingtool = this.getStringValue("BoostingTool");
        this.boostingspecialty = this.getStringValue("BoostingSpecialty");
        this.canharvest = this.getBoolValue("CanHarvest");
        this.hungerperminute = this.getIntValue("HungerPerMinute");
        this.xpgenerated = this.getIntValue("XPGenerated");
        this.workanimation1 = this.getStringValue("WorkAnimation1");
        this.workanimation2 = this.getStringValue("WorkAnimation2");
        this.workanimation3 = this.getStringValue("WorkAnimation3");
        this.attachmentscw1 = this.getStringValue("AttachmentSCW1");
        this.attachmentscw2 = this.getStringValue("AttachmentSCW2");
        this.attachmentscw3 = this.getStringValue("AttachmentSCW3");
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
