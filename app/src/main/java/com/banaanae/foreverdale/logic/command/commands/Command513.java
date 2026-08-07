package com.banaanae.foreverdale.logic.command.commands;

import com.banaanae.foreverdale.logic.command.LogicCommand;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

public class Command513 extends LogicCommand {
    @Override
    public void execute() {

    }

    @Override
    public int getCommandType() {
        return 513;
    }

    @Override
    public void reflect(LogicReflector reflector) {
        reflector.reflectStringPtr(null, "m_pMessage");
        super.reflect(reflector);
    }
}
