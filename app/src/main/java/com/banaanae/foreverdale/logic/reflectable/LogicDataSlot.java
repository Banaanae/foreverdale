package com.banaanae.foreverdale.logic.reflectable;

import com.banaanae.foreverdale.titan.reflectable.LogicReflectable;
import com.banaanae.foreverdale.titan.reflector.LogicJSONOutReflector;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

public class LogicDataSlot extends LogicReflectable {
    LogicReflectable d;
    long c;
    
    public LogicDataSlot(LogicReflectable d, long c) {
        this.d = d;
        this.c = c;
    }

    @Override
    public int getReflectableType() {
        return 1001;
    }

    @Override
    public void reflect(LogicReflector reflector) {
        reflector.reflectReflectablePointerBase(d, "d", -1);
        reflector.reflectLong(c, "c", 0);
    }
}
