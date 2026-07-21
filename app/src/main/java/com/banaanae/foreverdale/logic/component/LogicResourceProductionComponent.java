package com.banaanae.foreverdale.logic.component;

import com.banaanae.foreverdale.logic.reflectable.LogicGameObject;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

public class LogicResourceProductionComponent extends LogicGameComponent {
    public long prod_ms = 0;
    public int auto_n = 0;
    public int m_numBatchesProduced = 0;
    public int m_maxBatchesProducable = 0;

    public LogicResourceProductionComponent(LogicGameObject object) {
        super(object);
    }

    @Override
    public int getComponentType() {
        return 0;
    }

    @Override
    public void reflect(LogicReflector reflector) {
        super.reflect(reflector);

        reflector.reflectLong(prod_ms, "prod_ms", 0);
        reflector.reflectInt(auto_n, "auto_n", 0);
        reflector.reflectInt(m_numBatchesProduced, "m_numBatchesProduced", 0);
        reflector.reflectInt(m_maxBatchesProducable, "m_maxBatchesProducable", 0);
    }
}
