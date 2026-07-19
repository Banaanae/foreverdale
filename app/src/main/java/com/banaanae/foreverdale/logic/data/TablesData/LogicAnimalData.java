package com.banaanae.foreverdale.logic.data.TablesData;

import com.banaanae.foreverdale.logic.data.LogicData;
import com.banaanae.foreverdale.logic.data.LogicDataTable;
import com.banaanae.foreverdale.titan.csv.CSVRow;

public class LogicAnimalData extends LogicData {
    public String name;
    public String tid;
    public String infotid;
    public String iconswf;
    public String iconexportname;
    public String gfxdata;
    public int scale;
    public int speed;
    public String behaviour;
    public boolean randomspawn;
    public int randomspawnminvillagelevel;
    public int maxdistfromhome;
    public int mindistfromcurrpos;
    public int deltafromcurrpos;
    public int idletime;
    public int runspeedmultiplier;
    public int rotateslowness;
    public int rotateslownessrun;
    public int movementsuntilchangehomemin;
    public int movementsuntilchangehomemax;
    public String toucheffect;
    public boolean selectable;
    public boolean nameable;
    
    public LogicAnimalData(CSVRow row, LogicDataTable table) {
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
        this.gfxdata = this.getStringValue("GfxData");
        this.scale = this.getIntValue("Scale");
        this.speed = this.getIntValue("Speed");
        this.behaviour = this.getStringValue("Behaviour");
        this.randomspawn = this.getBoolValue("RandomSpawn");
        this.randomspawnminvillagelevel = this.getIntValue("RandomSpawnMinVillageLevel");
        this.maxdistfromhome = this.getIntValue("MaxDistFromHome");
        this.mindistfromcurrpos = this.getIntValue("MinDistFromCurrPos");
        this.deltafromcurrpos = this.getIntValue("DeltaFromCurrPos");
        this.idletime = this.getIntValue("Idletime");
        this.runspeedmultiplier = this.getIntValue("RunSpeedMultiplier");
        this.rotateslowness = this.getIntValue("RotateSlowness");
        this.rotateslownessrun = this.getIntValue("RotateSlownessRun");
        this.movementsuntilchangehomemin = this.getIntValue("MovementsUntilChangeHomeMin");
        this.movementsuntilchangehomemax = this.getIntValue("MovementsUntilChangeHomeMax");
        this.toucheffect = this.getStringValue("TouchEffect");
        this.selectable = this.getBoolValue("Selectable");
        this.nameable = this.getBoolValue("Nameable");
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
