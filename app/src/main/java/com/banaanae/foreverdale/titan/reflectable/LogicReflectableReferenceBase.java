package com.banaanae.foreverdale.titan.reflectable;

import com.banaanae.foreverdale.titan.GlobalID;

public class LogicReflectableReferenceBase {
    private int id;
    private LogicReflectable internal;
    
    public LogicReflectableReferenceBase() {
        id = 0;
    }
    
    public LogicReflectableReferenceBase(int id) {
        this.id = id;
    }
    
    public LogicReflectableReferenceBase(LogicReflectable reflectable) {
        this.id = -1;
        if (reflectable != null) {
            setInternal(reflectable);
            setId(reflectable.getReflectableId());
        }
    }

    public boolean isValid() {
        return internal != null || id > 0;
    }
    
    public void setId(int newId) {
        this.id = newId;
    }
    
    public int getId() {
        return id;
    }

    public int getClassId() {
        if (!isValid())
            return -1;

        return GlobalID.getClassId(id);
    }

    public void setInternal(LogicReflectable internal) {
        this.internal = internal;
    }

    public LogicReflectable getInternal() {
        return this.internal;
    }

    public void clear() {
        id = -1;
        internal = null;
    }
}
