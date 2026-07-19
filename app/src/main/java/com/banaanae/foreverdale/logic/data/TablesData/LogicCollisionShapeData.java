package com.banaanae.foreverdale.logic.data.TablesData;

import com.banaanae.foreverdale.logic.data.LogicData;
import com.banaanae.foreverdale.logic.data.LogicDataTable;
import com.banaanae.foreverdale.titan.csv.CSVRow;
import java.util.ArrayList;
import java.util.List;

public class LogicCollisionShapeData extends LogicData {
    public String name;
    public List<Integer> spherex = new ArrayList<>();
    public List<Integer> spherey = new ArrayList<>();
    public List<Integer> spherez = new ArrayList<>();
    public List<Integer> sphereradius = new ArrayList<>();
    public List<Integer> capsulex = new ArrayList<>();
    public List<Integer> capsuley = new ArrayList<>();
    public List<Integer> capsulez = new ArrayList<>();
    public List<Integer> capsuleradius = new ArrayList<>();
    public List<Integer> capsuleheight = new ArrayList<>();
    public List<Integer> boxminx = new ArrayList<>();
    public List<Integer> boxminy = new ArrayList<>();
    public List<Integer> boxminz = new ArrayList<>();
    public List<Integer> boxmaxx = new ArrayList<>();
    public List<Integer> boxmaxy = new ArrayList<>();
    public List<Integer> boxmaxz = new ArrayList<>();
    public List<Integer> conecenterx = new ArrayList<>();
    public List<Integer> conecentery = new ArrayList<>();
    public List<Integer> conecenterz = new ArrayList<>();
    public List<Integer> coneheight = new ArrayList<>();
    public List<Integer> conetopradius = new ArrayList<>();
    public List<Integer> conebottomradius = new ArrayList<>();
    
    public LogicCollisionShapeData(CSVRow row, LogicDataTable table) {
        super(row, table);
    }
    
    @Override
    public void createReferences() {
        super.createReferences();
        final int arrSize = row.getBiggestArraySize();
        this.name = this.getStringValue("Name");
        for (int i = 0; i < arrSize; i++) {
            this.spherex.add(this.getIntArrayValue("SphereX", i));
            this.spherey.add(this.getIntArrayValue("SphereY", i));
            this.spherez.add(this.getIntArrayValue("SphereZ", i));
            this.sphereradius.add(this.getIntArrayValue("SphereRadius", i));
            this.capsulex.add(this.getIntArrayValue("CapsuleX", i));
            this.capsuley.add(this.getIntArrayValue("CapsuleY", i));
            this.capsulez.add(this.getIntArrayValue("CapsuleZ", i));
            this.capsuleradius.add(this.getIntArrayValue("CapsuleRadius", i));
            this.capsuleheight.add(this.getIntArrayValue("CapsuleHeight", i));
            this.boxminx.add(this.getIntArrayValue("BoxMinX", i));
            this.boxminy.add(this.getIntArrayValue("BoxMinY", i));
            this.boxminz.add(this.getIntArrayValue("BoxMinZ", i));
            this.boxmaxx.add(this.getIntArrayValue("BoxMaxX", i));
            this.boxmaxy.add(this.getIntArrayValue("BoxMaxY", i));
            this.boxmaxz.add(this.getIntArrayValue("BoxMaxZ", i));
            this.conecenterx.add(this.getIntArrayValue("ConeCenterX", i));
            this.conecentery.add(this.getIntArrayValue("ConeCenterY", i));
            this.conecenterz.add(this.getIntArrayValue("ConeCenterZ", i));
            this.coneheight.add(this.getIntArrayValue("ConeHeight", i));
            this.conetopradius.add(this.getIntArrayValue("ConeTopRadius", i));
            this.conebottomradius.add(this.getIntArrayValue("ConeBottomRadius", i));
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
