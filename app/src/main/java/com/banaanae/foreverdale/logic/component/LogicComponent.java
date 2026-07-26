package com.banaanae.foreverdale.logic.component;

import com.banaanae.foreverdale.logic.reflectable.LogicGameObject;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

public abstract class LogicComponent {
    LogicGameObject object;
    boolean enabled;

    public LogicComponent(LogicGameObject object) {
        this.object = object;
        enabled = true;
    }

    public void update() {

    }

    public abstract int getComponentType();

    public void setEnabled(boolean status) {
        enabled = status;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void reflect(LogicReflector reflector) {

    }

    // loadFixup
    // postLoad
    // removeGameObject
}
