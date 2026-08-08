package com.banaanae.foreverdale.logic.command.commands.server;

import com.banaanae.foreverdale.Server;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

public class Command8 extends LogicServerCommand {
    public Command8(Server.Client client) {
        super(client);
    }

    @Override
    public void execute() {

    }

    @Override
    public int getCommandType() {
        return 8;
    }

    @Override
    public void reflect(LogicReflector reflector) {
        super.reflect(reflector);
        reflector.reflectInt(0, "leaveReason", 0);
    }
}
