package com.banaanae.foreverdale.titan.reflectable;

import com.banaanae.foreverdale.titan.GlobalID;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

import java.util.ArrayList;

public class LogicReflectableContainerBase {
    int type = 0;
    String containerName;
    String nextIdName;
    int nextId = 0;

    public ArrayList<LogicReflectable> reflectables = new ArrayList<>();

    public LogicReflectableContainerBase(int type, String containerName) {
        this.type = type;
        this.containerName = containerName;
        nextIdName = containerName + "NextId";
    }

    public void reflect(LogicReflector reflector) {
        reflector.reflectInt(reflectables.size(), nextIdName, 0);
        // reflector.reflectInt(GlobalID.createGlobalId(type, reflectables.size()), nextIdName, 0);

        if (reflector.reflectArray(reflectables.size(), containerName) > 0) {
            for (LogicReflectable reflectable : reflectables) {
                reflector.reflectNextObject();
                int id = reflector.reflectInt(reflectable.getReflectableId(), "id", -1);
                if (id == -1) {
                    createItem(reflectable, reflector);
                } else {
                    existingItem(reflectable, reflector);
                }

                reflectable.reflect(reflector); // TODO

                reflector.reflectExitObject();
            }

            reflector.reflectExitArray();
        }
    }

    public LogicReflectable createItem(LogicReflectable item, LogicReflector reflector) {
        return null; // TODO
    }

    public LogicReflectable existingItem(LogicReflectable item, LogicReflector reflector) {
        return null;
    }

    public void add(LogicReflectable reflectable, int globalId) {
        int id = GlobalID.getInstanceId(globalId);
        reflectables.ensureCapacity(id);
        reflectables.add(id, reflectable);
    }

    public void add(LogicReflectable reflectable) {
        reflectables.add(reflectable);
    }
}
