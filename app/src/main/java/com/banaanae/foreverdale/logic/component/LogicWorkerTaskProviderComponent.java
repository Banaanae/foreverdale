package com.banaanae.foreverdale.logic.component;

import com.banaanae.foreverdale.logic.reflectable.LogicGameObject;
import com.banaanae.foreverdale.titan.LogicLong;
import com.banaanae.foreverdale.titan.reflectable.LogicReflectable;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

import java.util.ArrayList;
import java.util.HashMap;

public class LogicWorkerTaskProviderComponent extends LogicGameComponent {
    public HashMap<Integer, LogicReflectable> slot;
    public ArrayList<Integer> slot_t;
    public ArrayList<Integer> slot_p;
    public ArrayList<LogicLong> slot_c;

    public LogicWorkerTaskProviderComponent(LogicGameObject object) {
        super(object);
    }

    @Override
    public int getComponentType() {
        return 15;
    }

    @Override
    public void reflect(LogicReflector reflector) {
        super.reflect(reflector);

        reflector.reflectReflectableReferenceArrayInternal(
                new ArrayList<>(slot.keySet()),
                new ArrayList<>(slot.values()),
                "slot", 1003);
        reflector.reflectIntArray(slot_t, "slot_t");
        reflector.reflectIntArray(slot_p, "slot_p");
        reflector.reflectLogicLongArray(slot_c, "slot_c");
    }
}
