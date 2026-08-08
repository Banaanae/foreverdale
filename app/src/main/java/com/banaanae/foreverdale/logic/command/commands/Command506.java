package com.banaanae.foreverdale.logic.command.commands;

import com.banaanae.foreverdale.Server;
import com.banaanae.foreverdale.logic.command.LogicCommand;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

public class Command506 extends LogicCommand {
    public Command506(Server.Client client) {
        super(client);
    }

    @Override
    public void execute() {

    }

    @Override
    public int getCommandType() {
        return 506;
    }

    @Override
    public void reflect(LogicReflector reflector) {
        reflector.reflectInt(0, "m_obstacleGlobalID", 0);
        super.reflect(reflector);
    }
}
