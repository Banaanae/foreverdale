package com.banaanae.foreverdale.logic.containers;

import com.banaanae.foreverdale.logic.reflectable.LogicBuilding;
import com.banaanae.foreverdale.logic.reflectable.LogicGameObjectManager;

public class LogicScene extends LogicGameObjectManager {
    LogicSceneObjectManager sceneObjMan;

    public LogicScene() {
        super(1001, 7);
        sceneObjMan = new LogicSceneObjectManager();
    }

    public void initDefaultObjects() {
        final LogicGameObjectContainer buildings = new LogicGameObjectContainer(null, this, "buildings");

        LogicBuilding townhall = new LogicBuilding();
        townhall.ini
        buildings.reflectables.add()
    }
}
