package com.banaanae.foreverdale.logic.command.commands;

import com.banaanae.foreverdale.Server;
import com.banaanae.foreverdale.logic.command.LogicCommand;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

public class Command556 extends LogicCommand {
    public Command556(Server.Client client) {
        super(client);
    }

    @Override
    public void execute() {

    }

    @Override
    public int getCommandType() {
        return 556;
    }

    @Override
    public void reflect(LogicReflector reflector) {
        reflector.reflectInt(0, "m_toolIndex", 0);
        super.reflect(reflector);
    }
}
