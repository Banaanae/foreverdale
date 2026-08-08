package com.banaanae.foreverdale.logic.command.commands.server;

import com.banaanae.foreverdale.Server;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

public class Command3 extends LogicServerCommand {
    public Command3(Server.Client client) {
        super(client);
    }

    @Override
    public void execute() {

    }

    @Override
    public int getCommandType() {
        return 3;
    }

    @Override
    public void reflect(LogicReflector reflector) {
        super.reflect(reflector);
        reflector.reflectStringPtr(null, "homeName");
        reflector.reflectInt(0, "nameChangeState", 0);
    }
}
