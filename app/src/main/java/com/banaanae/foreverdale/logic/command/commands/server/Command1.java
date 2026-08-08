package com.banaanae.foreverdale.logic.command.commands.server;

import com.banaanae.foreverdale.Server;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

public class Command1 extends LogicServerCommand {
    public Command1(Server.Client client) {
        super(client);
    }

    @Override
    public void execute() {

    }

    @Override
    public int getCommandType() {
        return 1;
    }

    @Override
    public void reflect(LogicReflector reflector) {
        super.reflect(reflector);
        reflector.reflectCompressedString(null, "json");
        reflector.reflectCompressedString(null, "cmds");
        reflector.reflectLong(0, "previousNationId", 0);
        reflector.reflectLong(0, "newNationTick", 0);
    }
}
