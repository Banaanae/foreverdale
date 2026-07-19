package com.banaanae.foreverdale.logic.reflectable;

import com.banaanae.foreverdale.logic.data.LogicData;
import com.banaanae.foreverdale.logic.data.TablesData.LogicBuildingData;
import com.banaanae.foreverdale.titan.reflectable.LogicReflectable;
import com.banaanae.foreverdale.titan.reflector.LogicJSONOutReflector;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

import java.util.ArrayList;

public class LogicBuilding extends LogicGameObjectData {
    int state = 0;
    ArrayList<Integer> sites;
    int orientation = 0;
    int roofc = 0;
    boolean stored = false;
    LogicReflectable skin;

    public LogicBuilding() {
        super();
    }

    public void reflect(LogicReflector reflector) {
        super.reflect(reflector);
        reflector.reflectInt(state, "state", 0);
        reflector.reflectIntArray(sites, "sites");
        reflector.reflectInt(orientation, "orientation", 0);
        reflector.reflectInt(roofc, "roofc", 0); // ..colour?
        reflector.reflectBool(stored, "stored", false);
        reflector.reflectReflectablePointerBase(skin, "skin", 0);
    }

    @Override
    public void init(LogicData data) {
        super.init(data);

    }

    public int getType() {
        return 1001;
    }

    // LogicBuilding overrides addComponent,
    // but it seems to just set memory, I'll see if it's needed
}
