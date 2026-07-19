package com.banaanae.foreverdale.titan.reflectable;

import com.banaanae.foreverdale.titan.reflector.LogicReflector;

import java.util.ArrayList;

public class LogicReflectableContainerBase {
    String containerName;
    String nextIdName;
    int nextId = 0;

    public ArrayList<LogicReflectable> reflectables;

    public LogicReflectableContainerBase(Object a2, String containerName) {
        this.containerName = containerName;
        nextIdName = containerName + "NextId";
    }

    public void reflect(LogicReflector reflector) {
        reflector.reflectInt(nextId, nextIdName, 0);

        if (reflector.reflectArray(reflectables.size(), containerName) > 0) {
            for (int i = 0; i < reflectables.size(); i++) {
                LogicReflectable reflectable = reflectables.get(i);

                reflector.reflectNextObject();
                int id = reflector.reflectInt(i, "id", -1);
                if (id == -1) {
                    createItem(reflectable, reflector);
                } else {
                    existingItem(reflectable, reflector);
                }

                reflectable.reflect(reflector); // TODO

                reflector.reflectExitObject();
            }
        }
    }

    public LogicReflectable createItem(LogicReflectable item, LogicReflector reflector) {

    }

    public LogicReflectable existingItem(LogicReflectable item, LogicReflector reflector) {

    }
}
