package com.banaanae.foreverdale.logic.reflectable.scene;

import com.banaanae.foreverdale.logic.data.TablesData.LogicProfessionData;
import com.banaanae.foreverdale.logic.data.TablesData.LogicResourceData;
import com.banaanae.foreverdale.titan.reflectable.LogicReflectable;
import com.banaanae.foreverdale.titan.reflectable.LogicReflectableReferenceBase;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

import java.util.ArrayList;
import java.util.HashMap;

public class LogicSite extends LogicReflectable {
    public LogicProfessionData prof;
    public long create = 0;
    public int type = 0;
    public LogicResourceData harv;
    public int x = 0;
    public int y = 0;
    public int r = 0;
    public boolean completed = false;
    public LogicReflectableReferenceBase owner;
    public LogicReflectableReferenceBase ownerC;
    public HashMap<Integer, LogicReflectable> j = new HashMap<>();
    public HashMap<Integer, LogicReflectable> w = new HashMap<>();
    public HashMap<Integer, LogicReflectable> t = new HashMap<>();
    public int maxw = 0;
    public int maxr = 0;
    public int prevr = 0;
    public boolean walkedTo = false;
    public boolean locked = false;
    public int qid = -1;

    public LogicSite() {
        super();
    }

    @Override
    public int getReflectableType() {
        return 1014;
    }

    @Override
    public void reflect(LogicReflector reflector) {
        reflector.reflectReflectablePointerBase(prof, "prof", 32);
        reflector.reflectLong(create, "create", 0);
        reflector.reflectInt(type, "type", 0);
        reflector.reflectReflectablePointerBase(harv, "harv", 3);
        reflector.reflectInt(x, "x", 0);
        reflector.reflectInt(y, "y", 0);
        reflector.reflectInt(r, "r", 0);
        reflector.reflectBool(completed, "completed", false);
        reflector.reflectReflectableReferenceBase(owner, "owner", -1);
        reflector.reflectReflectableReferenceBase(ownerC, "ownerC", -1);
        reflector.reflectReflectableReferenceArrayInternal(
                new ArrayList<>(j.keySet()), new ArrayList<>(j.values()),
                "j", 1013
        );
        reflector.reflectReflectableReferenceArrayInternal(
                new ArrayList<>(w.keySet()), new ArrayList<>(w.values()),
                "w", 1003
        );
        reflector.reflectReflectableReferenceArrayInternal(
                new ArrayList<>(t.keySet()), new ArrayList<>(t.values()),
                "t", 1002
        );
        reflector.reflectInt(maxw, "maxw", 0);
        reflector.reflectInt(maxr, "maxr", 0);
        reflector.reflectInt(prevr, "prevr", 0);
        reflector.reflectBool(walkedTo, "walkedTo", false);
        reflector.reflectBool(locked, "locked", false);
        reflector.reflectInt(qid, "qid", -1);
    }
}
