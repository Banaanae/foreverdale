package com.banaanae.foreverdale.logic.reflectable;

import com.banaanae.foreverdale.logic.containers.LogicGameObjectContainer;
import com.banaanae.foreverdale.titan.random.LogicRandom;
import com.banaanae.foreverdale.titan.reflectable.LogicReflectableContainerBase;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

import java.util.ArrayList;

public class LogicGameObjectManager {
    int firstClassId;
    int gameObjTypeCount;

    ArrayList<LogicReflectableContainerBase> gameObjectContainers;
    LogicRandom goRandom;

    public LogicGameObjectManager(int firstClassId, int gameObjTypeCount) {
        this.firstClassId = firstClassId;
        this.gameObjTypeCount = gameObjTypeCount;
    }

    public void reflect(LogicReflector reflector) {
        for (int i = 0; i < gameObjTypeCount; i++) {
            gameObjectContainers.get(i).reflect(reflector);
        }
        reflector.reflectRandom(goRandom, "goRandom");
    }

    public LogicGameObjectContainer createGameObjectContainer() {

    }
}
