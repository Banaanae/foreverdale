package com.banaanae.foreverdale.logic.reflectable.scene;

import com.banaanae.foreverdale.logic.reflectable.LogicGameObjectData;
import com.banaanae.foreverdale.titan.reflectable.LogicReflectableReferenceBase;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

public class LogicCart extends LogicGameObjectData {
    public LogicReflectableReferenceBase attachedToBuilding;
    public long m_createTick = 0;
    public long m_completeTick = 0;

    public LogicCart() {
        super();
    }

    public void reflect(LogicReflector reflector) {
        super.reflect(reflector);
        reflector.reflectReflectableReferenceBase(attachedToBuilding, "attachedToBuilding", -1);
        reflector.reflectLong(m_createTick, "m_createTick", 0);
        reflector.reflectLong(m_completeTick, "m_completeTick", 0);
    }

    public int getType() {
        return 1007;
    }
}
