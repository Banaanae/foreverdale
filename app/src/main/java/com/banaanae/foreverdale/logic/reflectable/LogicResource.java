package com.banaanae.foreverdale.logic.reflectable;

import com.banaanae.foreverdale.titan.reflectable.LogicReflectable;
import com.banaanae.foreverdale.titan.reflectable.LogicReflectableReferenceBase;
import com.banaanae.foreverdale.titan.reflector.LogicJSONOutReflector;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

public class LogicResource extends LogicGameObjectData {
    public LogicReflectableReferenceBase carrier;
    public int count = 0;
    public boolean done = false;
    public int dt = 0;

    public LogicResource() {
        super();
    }

    @Override
    public void reflect(LogicReflector reflector) {
        super.reflect(reflector);

        reflector.reflectReflectableReferenceBase(carrier, "carrier", 1003);
        reflector.reflectInt(count, "count", 0);
        reflector.reflectBool(done, "done", false);
        reflector.reflectInt(dt, "dt", 0);
    }
    
    @Override
    public int getType() {
        return 1004;
    }
}
