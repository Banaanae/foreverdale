package com.banaanae.foreverdale.logic.data.TablesData;

import com.banaanae.foreverdale.logic.data.LogicData;
import com.banaanae.foreverdale.logic.data.LogicDataTable;
import com.banaanae.foreverdale.titan.csv.CSVRow;
import java.util.ArrayList;
import java.util.List;

public class LogicDeviceProfileData extends LogicData {
    public String name;
    public List<String> devicetype = new ArrayList<>();
    public List<String> systemversion = new ArrayList<>();
    public String gputype;
    public int memorylimitandroid;
    public int maxframerate;
    public String halfresscreen;
    public String disableshadow;
    public String halfrestex;
    public String quarterrestex;
    public String halfresui;
    public String cullvalleybg;
    public String offsetlods;
    public String reduceanimations;
    public String lowqualityparticlesimulation;
    public String reduceworkeruianims;
    public String disablemovie;
    public int reducetexturevillageimpostor;
    public int reducetextureprerenderedicons;
    public String disablephotosave;
    public String disablenoninstancedrendering;
    public int probability;
    
    public LogicDeviceProfileData(CSVRow row, LogicDataTable table) {
        super(row, table);
    }
    
    @Override
    public void createReferences() {
        super.createReferences();
        final int arrSize = row.getBiggestArraySize();
        this.name = this.getStringValue("Name");
        this.gputype = this.getStringValue("GpuType");
        this.memorylimitandroid = this.getIntValue("MemoryLimitAndroid");
        this.maxframerate = this.getIntValue("MaxFramerate");
        this.halfresscreen = this.getStringValue("HalfResScreen");
        this.disableshadow = this.getStringValue("DisableShadow");
        this.halfrestex = this.getStringValue("HalfResTex");
        this.quarterrestex = this.getStringValue("QuarterResTex");
        this.halfresui = this.getStringValue("HalfResUi");
        this.cullvalleybg = this.getStringValue("CullValleyBg");
        this.offsetlods = this.getStringValue("OffsetLODs");
        this.reduceanimations = this.getStringValue("ReduceAnimations");
        this.lowqualityparticlesimulation = this.getStringValue("LowQualityParticleSimulation");
        this.reduceworkeruianims = this.getStringValue("ReduceWorkerUiAnims");
        this.disablemovie = this.getStringValue("DisableMovie");
        this.reducetexturevillageimpostor = this.getIntValue("ReduceTextureVillageImpostor");
        this.reducetextureprerenderedicons = this.getIntValue("ReduceTexturePrerenderedIcons");
        this.disablephotosave = this.getStringValue("DisablePhotoSave");
        this.disablenoninstancedrendering = this.getStringValue("DisableNonInstancedRendering");
        this.probability = this.getIntValue("Probability");
        for (int i = 0; i < arrSize; i++) {
            this.devicetype.add(this.getStringArrayValue("DeviceType", i));
            this.systemversion.add(this.getStringArrayValue("SystemVersion", i));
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
