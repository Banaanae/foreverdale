package com.banaanae.foreverdale.logic.command.commands;

import com.banaanae.foreverdale.Server;
import com.banaanae.foreverdale.logic.command.LogicCommand;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

public class LogicSeenStateCommand extends LogicCommand {
    public LogicSeenStateCommand(Server.Client client) {
        super(client);
    }

    @Override
    public int getCommandType() {
        return 521;
    }

    @Override
    public void execute() {

    }

    @Override
    public void reflect(LogicReflector reflector) {
        super.reflect(reflector);
        reflector.reflectInt(0, "m_index", 0);
        reflector.reflectBool(false, "m_value", false);
    }
}
