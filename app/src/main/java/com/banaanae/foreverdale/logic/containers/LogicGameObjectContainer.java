package com.banaanae.foreverdale.logic.containers;

import com.banaanae.foreverdale.logic.reflectable.LogicGameObjectManager;
import com.banaanae.foreverdale.titan.reflectable.LogicReflectable;
import com.banaanae.foreverdale.titan.reflectable.LogicReflectableContainerBase;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

public class LogicGameObjectContainer extends LogicReflectableContainerBase {
    Object a2;
    LogicGameObjectManager objMan;
    String containerName;

    public LogicGameObjectContainer(Object a2, LogicGameObjectManager objMan, String containerName) {
        super(a2, containerName);
        this.objMan = objMan;
    }

    @Override
    public LogicReflectable createItem(LogicReflectable item, LogicReflector reflector) {
        return reflector.reflectReflectablePointerBase(item, "data", -1);
    }

    @Override
    public LogicReflectable existingItem(LogicReflectable item, LogicReflector reflector) {
        return reflector.reflectReflectablePointerBase(item, "data", -1);
    }
}
