package com.banaanae.foreverdale.logic.reflectable;

import com.banaanae.foreverdale.logic.containers.LogicGameObjectContainer;
import com.banaanae.foreverdale.logic.containers.LogicGameObjectFactory;
import com.banaanae.foreverdale.titan.GlobalID;
import com.banaanae.foreverdale.titan.random.LogicRandom;
import com.banaanae.foreverdale.titan.reflectable.LogicReflectableContainerBase;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

import java.util.ArrayList;
import java.util.HashMap;

public class LogicGameObjectManager {
    int firstClassId;
    int gameObjTypeCount;

    HashMap<Integer, LogicReflectableContainerBase> gameObjectContainers = new HashMap<>();
    LogicRandom goRandom;

    public LogicGameObjectManager(int firstClassId, int gameObjTypeCount) {
        this.firstClassId = firstClassId;
        this.gameObjTypeCount = gameObjTypeCount;

        goRandom = new LogicRandom(1248);
    }

    public void reflect(LogicReflector reflector) {
        for (int i = 0; i < gameObjTypeCount; i++) {
            gameObjectContainers.get(firstClassId + i).reflect(reflector);
        }
        reflector.reflectRandom(goRandom, "goRandom");
    }

    public void initGameObjectContainers() {
        for (int i = 0; i < gameObjTypeCount; i++) {
            LogicGameObjectContainer objContainer = createGameObjectContainer(firstClassId + i);
            gameObjectContainers.put(firstClassId + i, objContainer);
        }
    }

    public LogicGameObjectContainer createGameObjectContainer(int type) {
        String name = LogicGameObjectFactory.getSaveNameForType(type);
        return new LogicGameObjectContainer(type, this, name);
    }

    public void addGameObject(LogicGameObject obj, int id) {
        int type = obj.getType();
        LogicReflectableContainerBase container = gameObjectContainers.get(type);
        if (id == -1) {
            obj.setReflectableId(GlobalID.createGlobalId(type, container.reflectables.size()));
            container.add(obj);
        } else {
            container.add(obj, id);
        }
    }
}
