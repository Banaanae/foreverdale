package com.banaanae.foreverdale.logic.command.commands;

import com.banaanae.foreverdale.logic.command.LogicCommand;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

public class Command626 extends LogicCommand {
    @Override
    public void execute() {

    }

    @Override
    public int getCommandType() {
        return 626;
    }

    @Override
    public void reflect(LogicReflector reflector) {
        super.reflect(reflector);
        reflector.reflectInt(0, "id", 0);
    }
}
