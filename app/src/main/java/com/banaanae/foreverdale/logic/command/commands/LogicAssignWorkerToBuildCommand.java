package com.banaanae.foreverdale.logic.command.commands;

import com.banaanae.foreverdale.Server;
import com.banaanae.foreverdale.logic.command.LogicCommand;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

public class LogicAssignWorkerToBuildCommand extends LogicCommand {
    public LogicAssignWorkerToBuildCommand(Server.Client client) {
        super(client);
    }

    @Override
    public void execute() {

    }

    @Override
    public int getCommandType() {
        return 539;
    }

    @Override
    public void reflect(LogicReflector reflector) {
        reflector.reflectBool(false, "m_allowCancel", false);
        reflector.reflectInt(0, "m_workerId", 0);
        reflector.reflectInt(0, "m_destinationId", 0);
        reflector.reflectInt(0, "m_siteId", 0);
        super.reflect(reflector);
    }
}
