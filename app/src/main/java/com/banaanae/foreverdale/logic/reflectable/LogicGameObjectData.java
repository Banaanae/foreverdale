package com.banaanae.foreverdale.logic.reflectable;

import com.banaanae.foreverdale.titan.reflectable.LogicReflectableReferenceBase;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

public abstract class LogicGameObjectData extends LogicGameObject {
    public int lvl = 0;
    public LogicReflectableReferenceBase chall;
    public LogicReflectableReferenceBase boat;
    public LogicReflectableReferenceBase cart;

    public LogicGameObjectData() {
        super();
    }

    @Override
    public void reflect(LogicReflector reflector) {
        reflector.reflectInt(lvl, "lvl", 0);
        super.reflect(reflector);

        reflector.reflectReflectableReferenceBase(chall, "chall", 1005);
        reflector.reflectReflectableReferenceBase(boat, "boat", 1006);
        reflector.reflectReflectableReferenceBase(cart, "cart", 1007);
    }
}
