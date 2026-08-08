package com.banaanae.foreverdale.logic.command.commands;

import com.banaanae.foreverdale.Server;
import com.banaanae.foreverdale.logic.command.LogicCommand;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

public class Command602 extends LogicCommand {
    public Command602(Server.Client client) {
        super(client);
    }

    @Override
    public void execute() {

    }

    @Override
    public int getCommandType() {
        return 602;
    }

    @Override
    public void reflect(LogicReflector reflector) {
        super.reflect(reflector);
        reflector.reflectInt(0, "ntf_t", 0);
        reflector.reflectBool(false, "set", false);
        reflector.reflectInt(0, "gid", 0);
        reflector.reflectInt(0, "ev", 0);
        reflector.reflectLong(0, "tck", 0);
    }
}
