package com.banaanae.foreverdale.logic.command.commands;

import com.banaanae.foreverdale.Server;
import com.banaanae.foreverdale.logic.command.LogicCommand;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

public class Command544 extends LogicCommand {
    public Command544(Server.Client client) {
        super(client);
    }

    @Override
    public void execute() {

    }

    @Override
    public int getCommandType() {
        return 544;
    }

    @Override
    public void reflect(LogicReflector reflector) {
        reflector.reflectInt(0, "m_workerId", 0);
        reflector.reflectInt(0, "m_destinationId", 0);
        reflector.reflectInt(0, "m_siteId", 0);
        super.reflect(reflector);
    }
}
