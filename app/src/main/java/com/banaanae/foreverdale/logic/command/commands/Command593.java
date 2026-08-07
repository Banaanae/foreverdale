package com.banaanae.foreverdale.logic.command.commands;

import com.banaanae.foreverdale.logic.command.LogicCommand;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

public class Command593 extends LogicCommand {
    @Override
    public void execute() {

    }

    @Override
    public int getCommandType() {
        return 593;
    }

    @Override
    public void reflect(LogicReflector reflector) {
        super.reflect(reflector);
        reflector.reflectReflectablePointerBase(null, "m_pMilestone", 64);
    }
}
