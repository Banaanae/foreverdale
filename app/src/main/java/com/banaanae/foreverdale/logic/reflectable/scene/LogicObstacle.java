package com.banaanae.foreverdale.logic.reflectable.scene;

import com.banaanae.foreverdale.logic.data.LogicData;
import com.banaanae.foreverdale.logic.data.LogicDataTables;
import com.banaanae.foreverdale.logic.data.TablesData.LogicObstacleData;
import com.banaanae.foreverdale.logic.reflectable.LogicGameObjectData;
import com.banaanae.foreverdale.titan.LogicMath;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

import java.util.ArrayList;

public class LogicObstacle extends LogicGameObjectData {
    public long clear_t = -2;
    public long timer_g = -2;
    public int grow_t = 0;
    public boolean harv_p = false;
    public int harv = 0;
    public int fade = 0;
    public ArrayList<Integer> harv_l = new ArrayList<>();
    public int qid = -1;

    public LogicObstacle() {
        super();
    }

    public void reflect(LogicReflector reflector) {
        super.reflect(reflector);
        reflector.reflectLong(clear_t, "clear_t", -2);
        reflector.reflectLong(timer_g, "timer_g", -2);
        reflector.reflectInt(grow_t, "grow_t", 0);
        reflector.reflectBool(harv_p, "harv_p", false);
        reflector.reflectInt(harv, "harv", 0);
        reflector.reflectInt(fade, "fade", 0);
        reflector.reflectIntArray(harv_l, "harv_l");
        reflector.reflectInt(qid, "qid", -1);
    }

    public int getType() {
        return 1002;
    }

    @Override
    public void init(LogicData data) {
        super.init(data);

        LogicObstacleData oData = (LogicObstacleData) getData();

        if (!oData.subObjects.getFirst().isEmpty()) {
            for (String obj : oData.subObjects) {
                LogicObstacleData subData = (LogicObstacleData) LogicDataTables.getDataByName(obj, 5);
                if (subData != null)
                    harv_l.add(subData.harvestCount);
            }
        } else {
            harv_l.add(oData.harvestCount);
        }
    }
}
