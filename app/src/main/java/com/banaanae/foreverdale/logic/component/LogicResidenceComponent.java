package com.banaanae.foreverdale.logic.component;

import com.banaanae.foreverdale.logic.reflectable.LogicGameObject;
import com.banaanae.foreverdale.logic.reflectable.scene.LogicWorker;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

import java.util.ArrayList;
import java.util.HashMap;

public class LogicResidenceComponent extends LogicGameComponent {
    public HashMap<Integer, LogicWorker> workers = new HashMap<>();
    public ArrayList<Integer> new_workers = new ArrayList<>();

    public LogicResidenceComponent(LogicGameObject object) {
        super(object);
    }

    @Override
    public int getComponentType() {
        return 3;
    }

    @Override
    public void reflect(LogicReflector reflector) {
        super.reflect(reflector);

        reflector.reflectReflectableReferenceArrayInternal(
                new ArrayList<>(workers.keySet()),
                new ArrayList<>(workers.values()),
                "workers", 1003
        );
        reflector.reflectIntArray(new_workers, "new_workers"); // new house
    }
}
