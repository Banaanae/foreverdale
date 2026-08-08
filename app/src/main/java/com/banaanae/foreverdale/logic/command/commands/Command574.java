package com.banaanae.foreverdale.logic.command.commands;

import com.banaanae.foreverdale.Server;
import com.banaanae.foreverdale.logic.command.LogicCommand;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

public class Command574 extends LogicCommand {
    public Command574(Server.Client client) {
        super(client);
    }

    @Override
    public void execute() {

    }

    @Override
    public int getCommandType() {
        return 574;
    }

    @Override
    public void reflect(LogicReflector reflector) {
        super.reflect(reflector);
        reflector.reflectInt(0, "worker", 0);
        reflector.reflectString(null, "name", LogicReflector.DEFAULT_STRING);
    }
}
