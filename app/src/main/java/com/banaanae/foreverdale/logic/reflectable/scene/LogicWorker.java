package com.banaanae.foreverdale.logic.reflectable.scene;

import com.banaanae.foreverdale.logic.data.TablesData.*;
import com.banaanae.foreverdale.logic.reflectable.LogicGameObjectData;
import com.banaanae.foreverdale.titan.reflectable.LogicReflectable;
import com.banaanae.foreverdale.titan.reflectable.LogicReflectableReferenceBase;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

import java.util.ArrayList;

public class LogicWorker extends LogicGameObjectData {
    public int nameIdx = 0;
    public String customName = LogicReflector.DEFAULT_STRING;
    public int xp = 0;
    public boolean lvl_claim = false;
    public LogicProfessionData prof;
    public LogicProfessionData prof_a;
    public long join = 0;
    public int hunger = 0;
    public int hunger_max = 10000;
    public int eat = 0;
    public int sleep_t = 0;
    public boolean at_sleep = false;
    public LogicReflectableReferenceBase move;
    public LogicReflectableReferenceBase visit_object;
    public int reason = 0;
    public int targ_x = -1;
    public int targ_y = -1;
    // TODO: movementSystem
    // TODO: tools2
    public long awayv = 0;
    public int aways = 0;
    public int awayt = 0;
    public long visit = 0;
    public int visitw = 0;
    public boolean visitf = false;
    public LogicReflectable cdata;
    public ArrayList<Integer> spclevel = new ArrayList<>();
    public ArrayList<Integer> spcxp = new ArrayList<>();
    public LogicSpecialtyData cspc;
    public LogicResourceData cres;
    public int cresn = 0;
    public LogicCharacterGfxModData skin;
    public LogicCharacterSkinData skin2;
    public int skinv = 0;
    public int qid = -1;
    public int hire = 0;
    public int hires = 0;
    public LogicReflectableReferenceBase hangout;

    public LogicWorker() {
        super();
    }

    @Override
    public void reflect(LogicReflector reflector) {
        super.reflect(reflector);
        reflector.reflectInt(nameIdx, "nameIdx", 0);
        reflector.reflectString(customName, "customName", LogicReflector.DEFAULT_STRING);
        reflector.reflectInt(xp, "xp", 0);
        reflector.reflectBool(lvl_claim, "lvl_claim", false);
        reflector.reflectReflectablePointerBase(prof, "prof", 32);
        reflector.reflectReflectablePointerBase(prof_a, "prof_a", 32);
        reflector.reflectLong(join, "join", 0);
        reflector.reflectInt(hunger, "hunger", 0);
        reflector.reflectInt(hunger_max, "hunger_max", 10000);
        reflector.reflectInt(eat, "eat", 0);
        reflector.reflectInt(sleep_t, "sleep_t", 0);
        reflector.reflectBool(at_sleep, "at_sleep", false);
        reflector.reflectReflectableReferenceBase(move, "move", -1);
        reflector.reflectReflectableReferenceBase(visit_object, "visit_object", -1);
        reflector.reflectInt(reason, "reason", 0);
        reflector.reflectInt(targ_x, "targ_x", -1);
        reflector.reflectInt(targ_y, "targ_y", -1);
        // reflector.reflectObject("movementSystem");
        // sub_A6DFFC
        // reflector.reflectExitObject();
        // reflector.reflectArray(0, "tools2");
        reflector.reflectLong(awayv, "awayv", 0);
        reflector.reflectInt(aways, "aways", 0);
        reflector.reflectInt(awayt, "awayt", 0);
        reflector.reflectLong(visit, "visit", 0);
        reflector.reflectInt(visitw, "visitw", 0);
        reflector.reflectBool(visitf, "visitf", false);
        reflector.reflectReflectablePointerBase(cdata, "cdata", -1);
        reflector.reflectIntArray(spclevel, "spclevel");
        reflector.reflectIntArray(spcxp, "spcxp");
        reflector.reflectReflectablePointerBase(cspc, "cspc", 57);
        reflector.reflectReflectablePointerBase(cres, "cres", 3);
        reflector.reflectInt(cresn, "cresn", 0); // collected resource number
        reflector.reflectReflectablePointerBase(skin, "skin", 66);
        reflector.reflectReflectablePointerBase(skin2, "skin2", 81);
        reflector.reflectInt(skinv, "skinv", 0);
        reflector.reflectInt(qid, "qid", -1);
        reflector.reflectInt(hire, "hire", 0);
        reflector.reflectInt(hires, "hires", 0);
        reflector.reflectReflectableReferenceBase(hangout, "hangout", 1001);
    }

    @Override
    public int getType() {
        return 1003;
    }
}
