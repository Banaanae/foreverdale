package com.banaanae.foreverdale.logic.reflectable;

import com.banaanae.foreverdale.logic.data.TablesData.LogicAnimalData;
import com.banaanae.foreverdale.titan.reflectable.LogicReflectable;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

public class LogicAnimal extends LogicReflectable {
    public LogicAnimalData data;
    public int home_id = 0;
    public int animal_id = 0;
    public String name = LogicReflector.DEFAULT_STRING;

    @Override
    public int getReflectableType() {
        return 1023;
    }

    @Override
    public void reflect(LogicReflector reflector) {
        reflector.reflectReflectablePointerBase(data, "data", 52);
        reflector.reflectInt(home_id, "home_id", 0);
        reflector.reflectInt(animal_id, "animal_id", 0);
        reflector.reflectString(name, "name", LogicReflector.DEFAULT_STRING);
    }
}
