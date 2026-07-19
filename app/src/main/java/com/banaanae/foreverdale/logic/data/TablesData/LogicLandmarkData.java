package com.banaanae.foreverdale.logic.data.TablesData;

import com.banaanae.foreverdale.logic.data.LogicData;
import com.banaanae.foreverdale.logic.data.LogicDataTable;
import com.banaanae.foreverdale.titan.csv.CSVRow;
import java.util.ArrayList;
import java.util.List;

public class LogicLandmarkData extends LogicData {
    public String name;
    public List<String> seedgroup = new ArrayList<>();
    public List<String> scw = new ArrayList<>();
    public List<Integer> scale = new ArrayList<>();
    public boolean shadowvisible;
    public int seedradius;
    public int seedprobability;
    public List<Integer> propagateradius = new ArrayList<>();
    public List<Integer> variationprobability = new ArrayList<>();
    public boolean canbatch;
    public List<Integer> zoffset = new ArrayList<>();
    public List<Boolean> randomizerotation = new ArrayList<>();
    public int absolutex;
    public int absolutey;
    public int shapex;
    public int shapey;
    public int offsetx;
    public int offsety;
    public int rectanglewidth;
    public int rectangleheight;
    public boolean rotate90;
    public boolean rotate180;
    public boolean rotate270;
    public int randomyaw;
    public int randompitch;
    public int randomscale;
    
    public LogicLandmarkData(CSVRow row, LogicDataTable table) {
        super(row, table);
    }
    
    @Override
    public void createReferences() {
        super.createReferences();
        final int arrSize = row.getBiggestArraySize();
        this.name = this.getStringValue("Name");
        this.shadowvisible = this.getBoolValue("ShadowVisible");
        this.seedradius = this.getIntValue("SeedRadius");
        this.seedprobability = this.getIntValue("SeedProbability");
        this.canbatch = this.getBoolValue("CanBatch");
        this.absolutex = this.getIntValue("AbsoluteX");
        this.absolutey = this.getIntValue("AbsoluteY");
        this.shapex = this.getIntValue("ShapeX");
        this.shapey = this.getIntValue("ShapeY");
        this.offsetx = this.getIntValue("OffsetX");
        this.offsety = this.getIntValue("OffsetY");
        this.rectanglewidth = this.getIntValue("RectangleWidth");
        this.rectangleheight = this.getIntValue("RectangleHeight");
        this.rotate90 = this.getBoolValue("Rotate90");
        this.rotate180 = this.getBoolValue("Rotate180");
        this.rotate270 = this.getBoolValue("Rotate270");
        this.randomyaw = this.getIntValue("RandomYaw");
        this.randompitch = this.getIntValue("RandomPitch");
        this.randomscale = this.getIntValue("RandomScale");
        for (int i = 0; i < arrSize; i++) {
            this.seedgroup.add(this.getStringArrayValue("SeedGroup", i));
            this.scw.add(this.getStringArrayValue("SCW", i));
            this.scale.add(this.getIntArrayValue("Scale", i));
            this.propagateradius.add(this.getIntArrayValue("PropagateRadius", i));
            this.variationprobability.add(this.getIntArrayValue("VariationProbability", i));
            this.zoffset.add(this.getIntArrayValue("ZOffset", i));
            this.randomizerotation.add(this.getBoolArrayValue("RandomizeRotation", i));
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
