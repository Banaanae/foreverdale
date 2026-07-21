package com.banaanae.foreverdale.logic.component;

import com.banaanae.foreverdale.logic.reflectable.LogicGameObject;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

import java.util.ArrayList;

public class LogicSpawnerComponent extends LogicGameComponent {
    public ArrayList<Integer> spawn_progress;

    public LogicSpawnerComponent(LogicGameObject object) {
        super(object);
    }

    @Override
    public int getComponentType() {
        return 2;
    }

    @Override
    public void reflect(LogicReflector reflector) {
        super.reflect(reflector);

        reflector.reflectIntArray(spawn_progress, "spawn_progress");
    }
}
