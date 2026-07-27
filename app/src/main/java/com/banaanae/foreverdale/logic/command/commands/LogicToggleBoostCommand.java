package com.banaanae.foreverdale.logic.command.commands;

import com.banaanae.foreverdale.logic.command.LogicCommand;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

public class LogicToggleBoostCommand extends LogicCommand {
    @Override
    public void execute() {

    }

    @Override
    public int getCommandType() {
        return 581;
    }

    @Override
    public void reflect(LogicReflector reflector) {
        super.reflect(reflector);
        reflector.reflectBool(false, "activate", false);
    }
}
