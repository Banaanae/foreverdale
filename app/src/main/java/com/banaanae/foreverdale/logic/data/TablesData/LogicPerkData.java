package com.banaanae.foreverdale.logic.data.TablesData;

import com.banaanae.foreverdale.logic.data.LogicData;
import com.banaanae.foreverdale.logic.data.LogicDataTable;
import com.banaanae.foreverdale.titan.csv.CSVRow;
import java.util.ArrayList;
import java.util.List;

public class LogicPerkData extends LogicData {
    public String name;
    public String tid;
    public String infotid;
    public String iconswf;
    public String iconexportname;
    public List<String> boostprofession = new ArrayList<>();
    public List<Integer> boostprofessionamount = new ArrayList<>();
    public List<String> boostbuilding = new ArrayList<>();
    public List<Integer> boostbuildingamount = new ArrayList<>();
    public List<String> boostnationbuilding = new ArrayList<>();
    public List<Integer> boostnationbuildingamount = new ArrayList<>();
    public int walkspeedboost;
    public int hungerpercentage;
    
    public LogicPerkData(CSVRow row, LogicDataTable table) {
        super(row, table);
    }
    
    @Override
    public void createReferences() {
        super.createReferences();
        final int arrSize = row.getBiggestArraySize();
        this.name = this.getStringValue("Name");
        this.tid = this.getStringValue("TID");
        this.infotid = this.getStringValue("InfoTID");
        this.iconswf = this.getStringValue("IconSWF");
        this.iconexportname = this.getStringValue("IconExportName");
        this.walkspeedboost = this.getIntValue("WalkSpeedBoost");
        this.hungerpercentage = this.getIntValue("HungerPercentage");
        for (int i = 0; i < arrSize; i++) {
            this.boostprofession.add(this.getStringArrayValue("BoostProfession", i));
            this.boostprofessionamount.add(this.getIntArrayValue("BoostProfessionAmount", i));
            this.boostbuilding.add(this.getStringArrayValue("BoostBuilding", i));
            this.boostbuildingamount.add(this.getIntArrayValue("BoostBuildingAmount", i));
            this.boostnationbuilding.add(this.getStringArrayValue("BoostNationBuilding", i));
            this.boostnationbuildingamount.add(this.getIntArrayValue("BoostNationBuildingAmount", i));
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
