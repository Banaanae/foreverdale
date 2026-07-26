package com.banaanae.foreverdale.logic.component;

import com.banaanae.foreverdale.logic.reflectable.LogicGameObject;
import com.banaanae.foreverdale.titan.reflectable.LogicReflectable;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

import java.util.ArrayList;
import java.util.HashMap;

public class LogicUnknownWorkerComponent extends LogicGameComponent {
    public HashMap<Integer, LogicReflectable> m_workers = new HashMap<>();

    public LogicUnknownWorkerComponent(LogicGameObject object) {
        super(object);
    }

    @Override
    public int getComponentType() {
        return 18;
    }

    @Override
    public void reflect(LogicReflector reflector) {
        super.reflect(reflector);

        reflector.reflectReflectableReferenceArrayInternal(
                new ArrayList<>(m_workers.keySet()),
                new ArrayList<>(m_workers.values()),
                "workers", -1
        );
    }
}
