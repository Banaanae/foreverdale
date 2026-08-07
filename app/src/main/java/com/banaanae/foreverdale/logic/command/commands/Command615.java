package com.banaanae.foreverdale.logic.command.commands;

import com.banaanae.foreverdale.logic.command.LogicCommand;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

public class Command615 extends LogicCommand {
    @Override
    public void execute() {

    }

    @Override
    public int getCommandType() {
        return 615;
    }

    @Override
    public void reflect(LogicReflector reflector) {
        reflector.reflectInt(0, "pgid", 0);
        reflector.reflectBool(false, "isv", false);
        super.reflect(reflector);
    }
}
