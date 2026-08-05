package com.banaanae.foreverdale.logic.reflectable.scene;

import com.banaanae.foreverdale.logic.reflectable.LogicGameObjectData;
import com.banaanae.foreverdale.titan.reflector.LogicJSONOutReflector;

public class LogicBoat extends LogicGameObjectData {
    public String attachedToBuilding = "";
    public long leaveTicks = 0;
    public long arriveTicks = 0;
    public long summo = 0;

    public LogicBoat() {
        super();
    }

    public void reflect(LogicJSONOutReflector reflector) {
        super.reflect(reflector);

        reflector.reflectString(attachedToBuilding, "attachedToBuilding", "");
        reflector.reflectLong(leaveTicks, "leaveTicks", 0);
        reflector.reflectLong(arriveTicks, "arriveTicks", 0);
        reflector.reflectLong(summo, "summo", 0);
    }

    public int getType() {
        return 1006;
    }
}
