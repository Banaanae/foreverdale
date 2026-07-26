package com.banaanae.foreverdale.logic.containers;

import com.banaanae.foreverdale.logic.reflectable.LogicGameObject;
import com.banaanae.foreverdale.logic.reflectable.LogicGameObjectManager;
import com.banaanae.foreverdale.titan.reflectable.LogicReflectable;
import com.banaanae.foreverdale.titan.reflectable.LogicReflectableContainerBase;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

public class LogicGameObjectContainer extends LogicReflectableContainerBase {
    LogicGameObjectManager objMan;
    String containerName;

    public LogicGameObjectContainer(int type, LogicGameObjectManager objMan, String containerName) {
        super(type, containerName);
        this.objMan = objMan;
    }

    @Override
    public LogicReflectable createItem(LogicReflectable item, LogicReflector reflector) {
        return reflector.reflectReflectablePointerBase(((LogicGameObject) item).getData(), "data", -1);
    }

    @Override
    public LogicReflectable existingItem(LogicReflectable item, LogicReflector reflector) {
        return reflector.reflectReflectablePointerBase(((LogicGameObject) item).getData(), "data", -1);
    }
}
