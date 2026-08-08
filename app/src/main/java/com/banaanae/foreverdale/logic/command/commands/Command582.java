package com.banaanae.foreverdale.logic.command.commands;

import com.banaanae.foreverdale.Server;
import com.banaanae.foreverdale.logic.command.LogicCommand;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

public class Command582 extends LogicCommand {
    public Command582(Server.Client client) {
        super(client);
    }

    @Override
    public void execute() {

    }

    @Override
    public int getCommandType() {
        return 582;
    }

    @Override
    public void reflect(LogicReflector reflector) {
        reflector.reflectInt(0, "m_buildingGlobalID", 0);
        reflector.reflectInt(0, "m_toolGlobalID", 0);
        reflector.reflectInt(0, "m_level", 0);
        super.reflect(reflector);
    }
}
