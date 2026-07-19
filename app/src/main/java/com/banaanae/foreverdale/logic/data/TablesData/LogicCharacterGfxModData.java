package com.banaanae.foreverdale.logic.data.TablesData;

import com.banaanae.foreverdale.logic.data.LogicData;
import com.banaanae.foreverdale.logic.data.LogicDataTable;
import com.banaanae.foreverdale.titan.csv.CSVRow;
import java.util.ArrayList;
import java.util.List;

public class LogicCharacterGfxModData extends LogicData {
    public String name;
    public String tid;
    public String infotid;
    public String iconswf;
    public List<String> iconexportname = new ArrayList<>();
    public boolean unlockeddefault;
    public List<String> compatiblegfx = new ArrayList<>();
    public List<String> addlayers = new ArrayList<>();
    public List<String> removelayers = new ArrayList<>();
    public List<String> materialnamefilter = new ArrayList<>();
    public String materialdiffusetex;
    public List<Integer> materialcolorize = new ArrayList<>();
    public List<Integer> materialemission = new ArrayList<>();
    
    public LogicCharacterGfxModData(CSVRow row, LogicDataTable table) {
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
        this.unlockeddefault = this.getBoolValue("UnlockedDefault");
        this.materialdiffusetex = this.getStringValue("MaterialDiffuseTex");
        for (int i = 0; i < arrSize; i++) {
            this.iconexportname.add(this.getStringArrayValue("IconExportName", i));
            this.compatiblegfx.add(this.getStringArrayValue("CompatibleGfx", i));
            this.addlayers.add(this.getStringArrayValue("AddLayers", i));
            this.removelayers.add(this.getStringArrayValue("RemoveLayers", i));
            this.materialnamefilter.add(this.getStringArrayValue("MaterialNameFilter", i));
            this.materialcolorize.add(this.getIntArrayValue("MaterialColorize", i));
            this.materialemission.add(this.getIntArrayValue("MaterialEmission", i));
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
