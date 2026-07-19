package com.banaanae.foreverdale.logic.reflectable;

import com.banaanae.foreverdale.titan.reflectable.LogicReflectable;
import com.banaanae.foreverdale.titan.reflectable.LogicReflectableReferenceBase;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

import java.util.ArrayList;

public class LogicChallenge extends LogicGameObjectData {
    boolean unk200 = false;

    String attachedToBuilding = "";
    LogicReflectable loc;
    int stage = 0;
    LogicReflectableReferenceBase site;
    int state = 0;
    boolean prize = false;
    boolean won = false;
    int potent = 0;
    int points = 0;
    int secur = 0;
    int claims = 0;
    ArrayList<Long> reviewed;

    public LogicChallenge() {
        super();
    }

    @Override
    public void reflect(LogicReflector reflector) {
        super.reflect(reflector);

        reflector.reflectString(attachedToBuilding, "attachedToBuilding", "");
        reflector.reflectReflectablePointerBase(loc, "loc", 85);
        reflector.reflectInt(stage, "stage", 0);
        reflector.reflectReflectableReferenceBase(site, "site", -1);
        reflector.reflectInt(state, "state", 0);
        // state_t -1
        reflector.reflectBool(prize, "prize", false);
        reflector.reflectBool(won, "won", false);
        reflector.reflectObjectOptional("in", unk200);

        reflector.reflectInt(potent, "potent", 0);
        reflector.reflectInt(points, "points", 0);
        reflector.reflectInt(secur, "secur", 0);
        reflector.reflectLongArray(reviewed, "reviewed");
    }

    @Override
    public int getType() {
        return 1005;
    }
}
