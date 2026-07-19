package com.banaanae.foreverdale.logic.component;

import com.banaanae.foreverdale.logic.data.TablesData.LogicResourceData;
import com.banaanae.foreverdale.logic.reflectable.LogicGameObject;
import com.banaanae.foreverdale.titan.reflectable.LogicReflectable;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

import java.util.ArrayList;
import java.util.HashMap;

public class LogicResourceStorageComponent extends LogicGameComponent {
    HashMap<LogicResourceData, Integer> storedResources = new HashMap<>();
    HashMap<Integer, LogicReflectable> queue;

    public LogicResourceStorageComponent(LogicGameObject object) {
        super(object);
    }

    @Override
    public int getComponentType() {
        return 1;
    }

    @Override
    public void reflect(LogicReflector reflector) {
        super.reflect(reflector);

        if (reflector.reflectArray(storedResources.size(), "t") > 0) {
            for (LogicResourceData res : storedResources.keySet()) {
                reflector.reflectNextReflectablePointer(res, 3);
            }
            reflector.reflectExitArray();
        }
        reflector.reflectIntArray(new ArrayList<>(storedResources.values()), "c");
        reflector.reflectReflectableReferenceArrayInternal(
                new ArrayList<>(queue.keySet()),
                new ArrayList<>(queue.values()),
                "queue", 1003
        );
    }
}
