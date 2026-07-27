package com.banaanae.foreverdale.logic.command;

import com.banaanae.foreverdale.titan.json.LogicJSONHelper;
import com.banaanae.foreverdale.titan.json.LogicJSONNode;
import com.banaanae.foreverdale.titan.json.LogicJSONObject;
import com.banaanae.foreverdale.titan.reflector.LogicJSONInReflector;
import com.banaanae.foreverdale.titan.reflector.LogicJSONOutReflector;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

public abstract class LogicCommand {
    long t;
    long nid;

    public LogicCommand() {
        t = 0;
        nid = 0;
    }

    public abstract void execute();
    public abstract int getCommandType();

    public void reflect(LogicReflector reflector) {
        t = reflector.reflectLong(t, "t", 0);
        nid = reflector.reflectLong(nid, "nid", 0);
    }

    public LogicJSONObject encode() {
        LogicJSONObject obj = new LogicJSONObject();
        LogicJSONHelper.setInt(obj, "ct", getCommandType(), 0);

        LogicJSONOutReflector reflector = new LogicJSONOutReflector(obj);
        reflect(reflector);
        reflector.destruct();

        return obj;
    }

    public void decode(LogicJSONNode node) {
        LogicJSONInReflector reflector = new LogicJSONInReflector(node);
        reflect(reflector);
        reflector.destruct();
    }
 }
