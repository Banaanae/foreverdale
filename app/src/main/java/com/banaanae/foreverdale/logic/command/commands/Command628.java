package com.banaanae.foreverdale.logic.command.commands;

import com.banaanae.foreverdale.logic.command.LogicCommand;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

public class Command628 extends LogicCommand {
    @Override
    public void execute() {

    }

    @Override
    public int getCommandType() {
        return 628;
    }

    @Override
    public void reflect(LogicReflector reflector) {
        reflector.reflectInt(0,"m_workerReflectableId", 0);
        super.reflect(reflector);
    }
}
