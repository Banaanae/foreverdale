package com.banaanae.foreverdale.logic.reflectable.scene;

import com.banaanae.foreverdale.logic.reflectable.LogicGameObjectData;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

import java.util.ArrayList;

public class LogicObstacle extends LogicGameObjectData {
    long clear_t = -2;
    long timer_g = -2;
    int grow_t = 0;
    boolean harv_p = false;
    int harv = 0;
    int fade = 0;
    ArrayList<Integer> harv_l = new ArrayList<>();
    int qid = -1;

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
}
