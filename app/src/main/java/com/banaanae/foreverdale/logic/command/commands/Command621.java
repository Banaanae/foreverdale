package com.banaanae.foreverdale.logic.command.commands;

import com.banaanae.foreverdale.Server;
import com.banaanae.foreverdale.logic.command.LogicCommand;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

public class Command621 extends LogicCommand {
    public Command621(Server.Client client) {
        super(client);
    }

    @Override
    public void execute() {

    }

    @Override
    public int getCommandType() {
        return 621;
    }

    @Override
    public void reflect(LogicReflector reflector) {
        super.reflect(reflector);
        reflector.reflectInt(0, "building", 0);
        reflector.reflectInt(0, "aid", 0);
        reflector.reflectString(null, "name", LogicReflector.DEFAULT_STRING);
    }
}
