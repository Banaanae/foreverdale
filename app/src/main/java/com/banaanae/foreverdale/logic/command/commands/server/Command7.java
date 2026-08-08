package com.banaanae.foreverdale.logic.command.commands.server;

import com.banaanae.foreverdale.Server;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

public class Command7 extends LogicServerCommand {
    public Command7(Server.Client client) {
        super(client);
    }

    @Override
    public void execute() {

    }

    @Override
    public int getCommandType() {
        return 7;
    }

    @Override
    public void reflect(LogicReflector reflector) {
        super.reflect(reflector);
        reflector.reflectBool(false, "free", false);
        reflector.reflectInt(0, "amount", 0);
        reflector.reflectInt(0, "globalPackageId", 0);
        reflector.reflectInt(0, "globalPackageId", 0);
        reflector.reflectInt(0, "gemBundleId", 0);
        reflector.reflectInt(0, "gemType", 0);
        reflector.reflectStringPtr(null, "transactionId");
        reflector.reflectLong(-1, "purchaseTime", -1);
    }
}
