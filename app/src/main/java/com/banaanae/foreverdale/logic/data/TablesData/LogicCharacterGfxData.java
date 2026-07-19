package com.banaanae.foreverdale.logic.data.TablesData;

import com.banaanae.foreverdale.logic.data.LogicData;
import com.banaanae.foreverdale.logic.data.LogicDataTable;
import com.banaanae.foreverdale.titan.csv.CSVRow;
import java.util.ArrayList;
import java.util.List;

public class LogicCharacterGfxData extends LogicData {
    public String name;
    public String animationset;
    public String animationsetshop;
    public String toolbone;
    public String toolbonesecondary;
    public String carrybone;
    public String basemodel;
    public List<String> baselayer = new ArrayList<>();
    public List<Boolean> layervisible = new ArrayList<>();
    public String colorizableclothingmaterials;
    public int skincolorize;
    public int skinemission;
    public int haircolorize;
    public int hairemission;
    public List<Integer> clothingcolorize = new ArrayList<>();
    public List<Integer> clothingemission = new ArrayList<>();
    public String skincoloredmaterials;
    public String haircoloredmaterials;
    public String facecamera;
    public String bustcamera;
    public String bodycamera;
    public String workcamera;
    public String facebusyanimation;
    public String faceidleanimation;
    public String faceblockedanimation;
    public String facehungryanimation;
    public String facepermblockedanimation;
    public String faceintroanimation;
    
    public LogicCharacterGfxData(CSVRow row, LogicDataTable table) {
        super(row, table);
    }
    
    @Override
    public void createReferences() {
        super.createReferences();
        final int arrSize = row.getBiggestArraySize();
        this.name = this.getStringValue("Name");
        this.animationset = this.getStringValue("AnimationSet");
        this.animationsetshop = this.getStringValue("AnimationSetShop");
        this.toolbone = this.getStringValue("ToolBone");
        this.toolbonesecondary = this.getStringValue("ToolBoneSecondary");
        this.carrybone = this.getStringValue("CarryBone");
        this.basemodel = this.getStringValue("BaseModel");
        this.colorizableclothingmaterials = this.getStringValue("ColorizableClothingMaterials");
        this.skincolorize = this.getIntValue("SkinColorize");
        this.skinemission = this.getIntValue("SkinEmission");
        this.haircolorize = this.getIntValue("HairColorize");
        this.hairemission = this.getIntValue("HairEmission");
        this.skincoloredmaterials = this.getStringValue("SkinColoredMaterials");
        this.haircoloredmaterials = this.getStringValue("HairColoredMaterials");
        this.facecamera = this.getStringValue("FaceCamera");
        this.bustcamera = this.getStringValue("BustCamera");
        this.bodycamera = this.getStringValue("BodyCamera");
        this.workcamera = this.getStringValue("WorkCamera");
        this.facebusyanimation = this.getStringValue("FaceBusyAnimation");
        this.faceidleanimation = this.getStringValue("FaceIdleAnimation");
        this.faceblockedanimation = this.getStringValue("FaceBlockedAnimation");
        this.facehungryanimation = this.getStringValue("FaceHungryAnimation");
        this.facepermblockedanimation = this.getStringValue("FacePermBlockedAnimation");
        this.faceintroanimation = this.getStringValue("FaceIntroAnimation");
        for (int i = 0; i < arrSize; i++) {
            this.baselayer.add(this.getStringArrayValue("BaseLayer", i));
            this.layervisible.add(this.getBoolArrayValue("LayerVisible", i));
            this.clothingcolorize.add(this.getIntArrayValue("ClothingColorize", i));
            this.clothingemission.add(this.getIntArrayValue("ClothingEmission", i));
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
