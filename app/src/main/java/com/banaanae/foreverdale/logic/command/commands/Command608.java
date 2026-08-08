package com.banaanae.foreverdale.logic.command.commands;

import com.banaanae.foreverdale.Server;
import com.banaanae.foreverdale.logic.command.LogicCommand;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

public class Command608 extends LogicCommand {
    int ev_gid = 0;

    public Command608(Server.Client client) {
        super(client);
    }

    @Override
    public int getCommandType() {
        return 608;
    }

    @Override
    public void execute() {

    }

    @Override
    public void reflect(LogicReflector reflector) {
        reflector.reflectInt(ev_gid, "ev_gid", 0);
        super.reflect(reflector);
    }
}
