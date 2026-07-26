package com.banaanae.foreverdale.logic.reflectable;

import com.banaanae.foreverdale.logic.component.LogicResourceStorageComponent;
import com.banaanae.foreverdale.logic.component.LogicTaskFulfillingComponent;
import com.banaanae.foreverdale.logic.component.LogicTaskProviderComponent;
import com.banaanae.foreverdale.logic.component.LogicUnknownWorkerComponent;
import com.banaanae.foreverdale.logic.data.LogicData;
import com.banaanae.foreverdale.logic.data.TablesData.LogicBuildingData;
import com.banaanae.foreverdale.logic.data.TablesData.LogicBuildingSkinData;
import com.banaanae.foreverdale.titan.reflectable.LogicReflectable;
import com.banaanae.foreverdale.titan.reflector.LogicJSONOutReflector;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

import java.util.ArrayList;

public class LogicBuilding extends LogicGameObjectData {
    public int state = 0;
    public ArrayList<Integer> sites = new ArrayList<>();
    public int orientation = 0;
    public int roofc = 0;
    public boolean stored = false;
    public LogicBuildingSkinData skin;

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
        LogicBuildingData bData = (LogicBuildingData) data;

        // Unknown 1

        if (bData.villageTaskFulfiller) {
            LogicTaskFulfillingComponent c = new LogicTaskFulfillingComponent(this);
            addComponent(c);
        }

        if (bData.villageTaskProvider) {
            LogicTaskProviderComponent c = new LogicTaskProviderComponent(this);
            addComponent(c);
        }

        if (bData.resourceMax.getLast() > 0 || bData.isStorage()) {
            LogicResourceStorageComponent c = new LogicResourceStorageComponent(this);
            addComponent(c);
        }

        LogicUnknownWorkerComponent c = new LogicUnknownWorkerComponent(this);
        addComponent(c);
    }

    public int getType() {
        return 1001;
    }

    // LogicBuilding overrides addComponent,
    // but it seems to just set memory, I'll see if it's needed
}
