package com.banaanae.foreverdale.logic.command;

import com.banaanae.foreverdale.titan.reflectable.LogicReflectable;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

public abstract class LogicCommand extends LogicReflectable {
    public LogicCommand() {

    }

    abstract void execute();
    abstract int getCommandType();

    public void encode(LogicReflector reflector) {
        reflector.reflectLong(0, "t", 0);
        reflector.reflectLong(0, "nid", 0);
    }
 }
