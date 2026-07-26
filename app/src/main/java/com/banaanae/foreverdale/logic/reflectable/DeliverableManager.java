package com.banaanae.foreverdale.logic.reflectable;

import com.banaanae.foreverdale.titan.reflectable.LogicReflectable;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

public class DeliverableManager extends LogicReflectable {
    @Override
    public int getReflectableType() {
        return 2207;
    }

    @Override
    public void reflect(LogicReflector reflector) {
        reflector.reflectArray(0, "dm");
    }
}
