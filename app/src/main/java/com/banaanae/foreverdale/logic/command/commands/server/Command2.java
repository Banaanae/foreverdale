package com.banaanae.foreverdale.logic.command.commands.server;

import com.banaanae.foreverdale.Server;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

public class Command2 extends LogicServerCommand {
    public Command2(Server.Client client) {
        super(client);
    }

    @Override
    public void execute() {

    }

    @Override
    public int getCommandType() {
        return 2;
    }

    @Override
    public void reflect(LogicReflector reflector) {
        super.reflect(reflector);
        reflector.reflectLong(0, "allianceId", 0);
        reflector.reflectInt(0, "leaveReason", 0);
        reflector.reflectString(null, "inviteToken", LogicReflector.DEFAULT_STRING);
        reflector.reflectLong(0, "newNationId", 0);
        reflector.reflectInt(0, "reputation", 0);
    }
}
