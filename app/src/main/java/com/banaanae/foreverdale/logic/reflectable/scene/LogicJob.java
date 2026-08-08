package com.banaanae.foreverdale.logic.reflectable.scene;

import com.banaanae.foreverdale.logic.data.TablesData.LogicProfessionData;
import com.banaanae.foreverdale.logic.data.TablesData.LogicResourceData;
import com.banaanae.foreverdale.logic.data.TablesData.LogicTechData;
import com.banaanae.foreverdale.logic.data.TablesData.LogicToolData;
import com.banaanae.foreverdale.titan.reflectable.LogicReflectable;
import com.banaanae.foreverdale.titan.reflectable.LogicReflectableReferenceBase;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

public class LogicJob extends LogicReflectable {
    public int state = 0;
    public int next = 0;
    public LogicProfessionData prof;
    public long create = 0;
    public int type = 0;
    public int block = 0;
    public LogicResourceData inres;
    public int inrestype = 0;
    public int inresstock = 0;
    public LogicResourceData harv;
    public int time = 0;
    public int queuenum = 0;
    public LogicReflectableReferenceBase owner;
    public LogicReflectableReferenceBase target;
    public LogicReflectableReferenceBase worker;
    public boolean paused = false;
    public boolean resuming = false;
    public boolean resumed = false;
    public boolean resumeReady = false;
    public boolean completed = false;
    public long state_begin = 0;
    public LogicTechData tech_d;
    public LogicToolData tool_d;
    public int tool_l = -1;
    public int slot = -1;

    public LogicJob() {
        super();
    }

    @Override
    public int getReflectableType() {
        return 1013;
    }

    @Override
    public void reflect(LogicReflector reflector) {
        reflector.reflectInt(state, "state", 0);
        reflector.reflectInt(next, "next", 0);
        reflector.reflectReflectablePointerBase(prof, "prof", 32);
        reflector.reflectLong(create, "create", 0);
        reflector.reflectInt(type, "type", 0);
        reflector.reflectInt(block, "block", 0);
        reflector.reflectReflectablePointerBase(inres, "inres", 3);
        reflector.reflectInt(inrestype, "inrestype", 0);
        reflector.reflectInt(inresstock, "inresstock", 0);
        reflector.reflectReflectablePointerBase(harv, "harv", 3);
        reflector.reflectInt(time, "time", 0);
        reflector.reflectInt(queuenum, "queuenum", 0);
        reflector.reflectReflectableReferenceBase(owner, "owner", -1);
        reflector.reflectReflectableReferenceBase(target, "target", -1);
        reflector.reflectReflectableReferenceBase(worker, "worker", 1003);
        reflector.reflectBool(paused, "paused", false);
        reflector.reflectBool(resumed, "resumed", false);
        reflector.reflectBool(resuming, "resuming", false);
        reflector.reflectBool(resumeReady, "resumeReady", false);
        reflector.reflectBool(completed, "completed", false);
        reflector.reflectLong(state_begin, "state_begin", 0);
        reflector.reflectReflectablePointerBase(tech_d, "tech_d", 36);
        reflector.reflectReflectablePointerBase(tool_d, "tool_d", 42);
        reflector.reflectInt(tool_l, "tool_l", -1);
        reflector.reflectInt(slot, "slot", -1);
    }
}
