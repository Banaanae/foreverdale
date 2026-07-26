package com.banaanae.foreverdale.logic.component;

import com.banaanae.foreverdale.logic.reflectable.LogicGameObject;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

public class LogicTaskFulfillingComponent extends LogicGameComponent {
    int unk32 = 0;

    public boolean resu = false;

    public LogicTaskFulfillingComponent(LogicGameObject object) {
        super(object);
    }

    @Override
    public int getComponentType() {
        return 11;
    }

    @Override
    public void reflect(LogicReflector reflector) {
        super.reflect(reflector);

        reflector.reflectBool(resu, "resu", unk32 != 0);
        if (resu) {
            // TODO
        }
    }
}
