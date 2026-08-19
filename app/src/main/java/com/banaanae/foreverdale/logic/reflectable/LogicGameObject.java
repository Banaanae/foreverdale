package com.banaanae.foreverdale.logic.reflectable;

import com.banaanae.foreverdale.logic.LogicGameDefines;
import com.banaanae.foreverdale.logic.component.LogicComponent;
import com.banaanae.foreverdale.logic.data.LogicData;
import com.banaanae.foreverdale.titan.Debugger;
import com.banaanae.foreverdale.titan.GlobalID;
import com.banaanae.foreverdale.titan.reflectable.LogicReflectable;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

import java.util.HashMap;

public abstract class LogicGameObject extends LogicReflectable {
    public LogicData data;
    public int id = 0;
    public HashMap<Integer, LogicComponent> components = new HashMap<>();

    public int x = 0;
    public int y = 0;

    public LogicGameObject() {

    }

    public int getReflectableType() {
        return getType();
    }

    public void reflect(LogicReflector reflector) {
        reflector.reflectInt(this.x / LogicGameDefines.TILE_SIZE, "x", 0);
        reflector.reflectInt(this.y / LogicGameDefines.TILE_SIZE, "y", 0);
        reflector.reflectInt(this.x % LogicGameDefines.TILE_SIZE, "lx", 0);
        reflector.reflectInt(this.y % LogicGameDefines.TILE_SIZE, "ly", 0);

        components.forEach((id, component) -> {
            if (component != null)
                component.reflect(reflector);
        });
    }

    @Override
    public int getReflectableId() {
        return id;
    }

    @Override
    public void setReflectableId(int newId) {
        this.id = newId;
    }

    public void init(LogicData data) {
        this.data = data;
    }

    public boolean setPositionXY(int x, int y) {
        if (this.x == x && this.y == y)
            return false;

        this.x = x;
        this.y = y;
        return true;
    }

    public LogicData getData() {
        return data;
    }

    public abstract int getType();

    public void addComponent(LogicComponent component) {
        final int type = component.getComponentType();
        if (components.containsKey(type)) {
            Debugger.error("LogicGameObject::addComponent - Component is already added.");
        } else {
            // LogicGameObjectContext::getComponentManager
            // we might? not need
            components.put(type, component);
        }
    }

    public HashMap<Integer, LogicComponent> getComponents() {
        return components;
    }

    public LogicComponent getComponent(int index) {
        return components.get(index);
    }
}
