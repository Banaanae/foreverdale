package com.banaanae.foreverdale.logic.data.TablesData;

import com.banaanae.foreverdale.logic.data.LogicData;
import com.banaanae.foreverdale.logic.data.LogicDataTable;
import com.banaanae.foreverdale.titan.csv.CSVRow;

public class LogicResourceRecipeData extends LogicData {
    public String name;
    public String nationbuilding;
    public int buildinglevel;
    public String targetresource;
    public int targetamount;
    public String tid;
    public String swf;
    public String exportname;
    public String bgexportname;
    public int durationseconds;
    public String inputresource1;
    public int inputamount1;
    public String inputresource2;
    public int inputamount2;
    public String inputresource3;
    public int inputamount3;
    public String inputresource4;
    public int inputamount4;
    
    public LogicResourceRecipeData(CSVRow row, LogicDataTable table) {
        super(row, table);
    }
    
    @Override
    public void createReferences() {
        super.createReferences();
        final int arrSize = row.getBiggestArraySize();
        this.name = this.getStringValue("Name");
        this.nationbuilding = this.getStringValue("NationBuilding");
        this.buildinglevel = this.getIntValue("BuildingLevel");
        this.targetresource = this.getStringValue("TargetResource");
        this.targetamount = this.getIntValue("TargetAmount");
        this.tid = this.getStringValue("TID");
        this.swf = this.getStringValue("SWF");
        this.exportname = this.getStringValue("ExportName");
        this.bgexportname = this.getStringValue("BgExportName");
        this.durationseconds = this.getIntValue("DurationSeconds");
        this.inputresource1 = this.getStringValue("InputResource1");
        this.inputamount1 = this.getIntValue("InputAmount1");
        this.inputresource2 = this.getStringValue("InputResource2");
        this.inputamount2 = this.getIntValue("InputAmount2");
        this.inputresource3 = this.getStringValue("InputResource3");
        this.inputamount3 = this.getIntValue("InputAmount3");
        this.inputresource4 = this.getStringValue("InputResource4");
        this.inputamount4 = this.getIntValue("InputAmount4");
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
}
