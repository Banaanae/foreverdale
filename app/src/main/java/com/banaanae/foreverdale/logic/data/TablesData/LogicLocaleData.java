package com.banaanae.foreverdale.logic.data.TablesData;

import com.banaanae.foreverdale.logic.data.LogicData;
import com.banaanae.foreverdale.logic.data.LogicDataTable;
import com.banaanae.foreverdale.titan.csv.CSVRow;

public class LogicLocaleData extends LogicData {
    public String name;
    public String localizedname;
    public String description;
    public boolean hasevenspacecharacters;
    public boolean isrtl;
    public String usedsystemfont;
    public String helpshiftsdklanguage;
    public String helpshiftsdklanguageandroid;
    public int sortorder;
    public boolean testlanguage;
    public String testexcludes;
    public boolean boomboxenabled;
    public String boomboxurl;
    public String boomboxstagingurl;
    public String helpshiftlanguagetagoverride;
    public String forcedfontname;
    public String selfhelpurl;
    
    public LogicLocaleData(CSVRow row, LogicDataTable table) {
        super(row, table);
    }
    
    @Override
    public void createReferences() {
        super.createReferences();
        final int arrSize = row.getBiggestArraySize();
        this.name = this.getStringValue("Name");
        this.localizedname = this.getStringValue("LocalizedName");
        this.description = this.getStringValue("Description");
        this.hasevenspacecharacters = this.getBoolValue("HasEvenSpaceCharacters");
        this.isrtl = this.getBoolValue("isRTL");
        this.usedsystemfont = this.getStringValue("UsedSystemFont");
        this.helpshiftsdklanguage = this.getStringValue("HelpshiftSDKLanguage");
        this.helpshiftsdklanguageandroid = this.getStringValue("HelpshiftSDKLanguageAndroid");
        this.sortorder = this.getIntValue("SortOrder");
        this.testlanguage = this.getBoolValue("TestLanguage");
        this.testexcludes = this.getStringValue("TestExcludes");
        this.boomboxenabled = this.getBoolValue("BoomboxEnabled");
        this.boomboxurl = this.getStringValue("BoomboxUrl");
        this.boomboxstagingurl = this.getStringValue("BoomboxStagingUrl");
        this.helpshiftlanguagetagoverride = this.getStringValue("HelpshiftLanguageTagOverride");
        this.forcedfontname = this.getStringValue("ForcedFontName");
        this.selfhelpurl = this.getStringValue("SelfHelpUrl");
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
