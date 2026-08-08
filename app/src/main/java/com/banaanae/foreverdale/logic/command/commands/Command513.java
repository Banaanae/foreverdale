package com.banaanae.foreverdale.logic.command.commands;

import com.banaanae.foreverdale.Server;
import com.banaanae.foreverdale.logic.command.LogicCommand;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

public class Command513 extends LogicCommand {
    public Command513(Server.Client client) {
        super(client);
    }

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
