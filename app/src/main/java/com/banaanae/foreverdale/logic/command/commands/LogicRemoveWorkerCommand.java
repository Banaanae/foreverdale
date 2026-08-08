package com.banaanae.foreverdale.logic.command.commands;

import com.banaanae.foreverdale.Server;
import com.banaanae.foreverdale.logic.command.LogicCommand;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

public class LogicRemoveWorkerCommand extends LogicCommand {
    public LogicRemoveWorkerCommand(Server.Client client) {
        super(client);
    }

    @Override
    public void execute() {

    }

    @Override
    public int getCommandType() {
        return 546;
    }

    @Override
    public void reflect(LogicReflector reflector) {
        reflector.reflectInt(0, "m_workerId", 0);
        super.reflect(reflector);
    }
}
