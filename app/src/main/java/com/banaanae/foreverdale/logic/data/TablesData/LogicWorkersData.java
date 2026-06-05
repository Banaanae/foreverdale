package com.banaanae.foreverdale.logic.data.TablesData;

import com.banaanae.foreverdale.logic.data.LogicData;
import com.banaanae.foreverdale.logic.data.LogicDataTable;
import com.banaanae.foreverdale.titan.csv.CSVRow;
import java.util.ArrayList;
import java.util.List;

public class LogicWorkersData extends LogicData {
    public String name;
    public String tid;
    public String infotid;
    public int speed;
    public boolean hardcodedarrival;
    public int townhalllevel;
    public String requiredbuilding;
    public int levelupxp;
    public String nameset;
    public String gfxid;
    public int scale;
    public String collisionshape;
    public boolean isvillager;
    public String defaultskin;
    public int defaultskinvariation;
    public List<String> basemodifiers = new ArrayList<>();
    public String boosteffect;
    public String boostmoveeffect;
    public String iconswf;
    public String iconexportname;
    public boolean istaskprovider;
    public String npc;
    public List<String> speciality = new ArrayList<>();
    public List<Integer> specialitylevel = new ArrayList<>();
    public String toucheffect;
    public String offergroup;
    
    public LogicWorkersData(CSVRow row, LogicDataTable table) {
        super(row, table);
    }
    
    @Override
    public void createReferences() {
        super.createReferences();
        final int arrSize = row.getBiggestArraySize();
        this.name = this.getStringValue("Name");
        this.tid = this.getStringValue("TID");
        this.infotid = this.getStringValue("InfoTID");
        this.speed = this.getIntValue("Speed");
        this.hardcodedarrival = this.getBoolValue("HardcodedArrival");
        this.townhalllevel = this.getIntValue("TownHallLevel");
        this.requiredbuilding = this.getStringValue("RequiredBuilding");
        this.levelupxp = this.getIntValue("LevelUpXp");
        this.nameset = this.getStringValue("NameSet");
        this.gfxid = this.getStringValue("GfxId");
        this.scale = this.getIntValue("Scale");
        this.collisionshape = this.getStringValue("CollisionShape");
        this.isvillager = this.getBoolValue("IsVillager");
        this.defaultskin = this.getStringValue("DefaultSkin");
        this.defaultskinvariation = this.getIntValue("DefaultSkinVariation");
        this.boosteffect = this.getStringValue("BoostEffect");
        this.boostmoveeffect = this.getStringValue("BoostMoveEffect");
        this.iconswf = this.getStringValue("IconSWF");
        this.iconexportname = this.getStringValue("IconExportName");
        this.istaskprovider = this.getBoolValue("IsTaskProvider");
        this.npc = this.getStringValue("NPC");
        this.toucheffect = this.getStringValue("TouchEffect");
        this.offergroup = this.getStringValue("OfferGroup");
        for (int i = 0; i < arrSize; i++) {
            this.basemodifiers.add(this.getStringArrayValue("BaseModifiers", i));
            this.speciality.add(this.getStringArrayValue("Speciality", i));
            this.specialitylevel.add(this.getIntArrayValue("SpecialityLevel", i));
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
