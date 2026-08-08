package com.banaanae.foreverdale.logic.command.commands.server;

import com.banaanae.foreverdale.Server;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

public class Command27 extends LogicServerCommand {
    public Command27(Server.Client client) {
        super(client);
    }

    @Override
    public void execute() {

    }

    @Override
    public int getCommandType() {
        return 27;
    }

    @Override
    public void reflect(LogicReflector reflector) {
        super.reflect(reflector);
        reflector.reflectLong(0, "referrerAccountId", 0); // TODO: LogicLong
        reflector.reflectString(null, "referrerName", LogicReflector.DEFAULT_STRING);
    }
}
