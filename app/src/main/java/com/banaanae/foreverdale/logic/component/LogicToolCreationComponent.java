package com.banaanae.foreverdale.logic.component;

import com.banaanae.foreverdale.logic.reflectable.LogicGameObject;
import com.banaanae.foreverdale.titan.reflectable.LogicReflectable;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

public class LogicToolCreationComponent extends LogicGameComponent {
    int unk48 = 0;

    public LogicReflectable tool_data;
    public int level = 0;
    public long creation = 0;

    public LogicToolCreationComponent(LogicGameObject object) {
        super(object);
    }

    @Override
    public int getComponentType() {
        return 7;
    }

    @Override
    public void reflect(LogicReflector reflector) {
        super.reflect(reflector);

        reflector.reflectReflectablePointerBase(tool_data, "tool_data", 42);
        reflector.reflectInt(level, "level", 0);
        reflector.reflectLong(creation, "creation", 0);

        boolean hasObj = reflector.reflectObjectOptional("inp", unk48 != 0);
        if (hasObj) {
            // TODO
        }
    }
}
