package com.banaanae.foreverdale.logic.reflectable.scene;

import com.banaanae.foreverdale.logic.reflectable.LogicGameObjectData;
import com.banaanae.foreverdale.titan.reflectable.LogicReflectable;
import com.banaanae.foreverdale.titan.reflectable.LogicReflectableReferenceBase;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

import java.util.ArrayList;

public class LogicChallenge extends LogicGameObjectData {
    boolean unk200 = false;

    public String attachedToBuilding = "";
    public LogicReflectable loc;
    public int stage = 0;
    public LogicReflectableReferenceBase site;
    public int state = 0;
    public boolean prize = false;
    public boolean won = false;
    public int potent = 0;
    public int points = 0;
    public int secur = 0;
    public int claims = 0;
    public ArrayList<Long> reviewed = new ArrayList<>();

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
