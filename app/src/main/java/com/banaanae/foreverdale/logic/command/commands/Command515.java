package com.banaanae.foreverdale.logic.command.commands;

import com.banaanae.foreverdale.logic.command.LogicCommand;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

public class Command515 extends LogicCommand {
    @Override
    public void execute() {

    }

    @Override
    public int getCommandType() {
        return 515;
    }

    @Override
    public void reflect(LogicReflector reflector) {
        reflector.reflectStringPtr(null, "m_message");
        super.reflect(reflector);
    }
}
