package com.banaanae.foreverdale.logic.component;

import com.banaanae.foreverdale.logic.data.TablesData.LogicBoatData;
import com.banaanae.foreverdale.logic.data.TablesData.LogicChallengeData;
import com.banaanae.foreverdale.logic.data.TablesData.LogicNationBuildingData;
import com.banaanae.foreverdale.logic.data.TablesData.LogicTradePartnerData;
import com.banaanae.foreverdale.logic.reflectable.LogicGameObject;
import com.banaanae.foreverdale.titan.random.LogicRandom;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

public class LogicTaskProviderComponent extends LogicGameComponent {
    LogicBoatData boat;
    LogicChallengeData challenge;
    LogicNationBuildingData building;
    int blvl = 0;
    // open_t
    // qarr
    LogicRandom random;
    int qid = 1;
    int batch = 0;
    int compl = 0;
    // TODO: sub_ACC7A8 takes (a1 + 120)
    LogicTradePartnerData part;
    boolean done = false;



    public LogicTaskProviderComponent(LogicGameObject object) {
        super(object);
    }

    @Override
    public int getComponentType() {
        return 10;
    }

    @Override
    public void reflect(LogicReflector reflector) {
        super.reflect(reflector);

        reflector.reflectObject("TaskP");
        reflector.reflectReflectablePointerBase(boat, "boat", 2);
        reflector.reflectReflectablePointerBase(challenge, "challenge", 45);
        reflector.reflectReflectablePointerBase(building, "building", 51);
        reflector.reflectInt(blvl, "blvl", 0);
        // open_t
        // qarr
        reflector.reflectInt(qid, "qid", 1);
        reflector.reflectInt(batch, "batch", 0);
        reflector.reflectInt(compl, "compl", 0);
        // sub_ACC7A8
        reflector.reflectReflectablePointerBase(part, "partner", 82);
        reflector.reflectBool(done, "done", false);
        reflector.reflectExitObject();
    }
}
