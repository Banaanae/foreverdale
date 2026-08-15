package com.banaanae.foreverdale.database.managers.components;

import com.banaanae.foreverdale.logic.component.LogicComponent;
import com.banaanae.foreverdale.logic.component.LogicResourceStorageComponent;
import com.banaanae.foreverdale.logic.reflectable.LogicGameObject;

public class StoredResourcesManager {
    public static void createOrAddResource(long accountId, int res, int amount) {

    }

    public static LogicResourceStorageComponent get(long accountId, LogicGameObject obj) {
        LogicResourceStorageComponent comp = new LogicResourceStorageComponent(obj);
        return comp;
    }
}
