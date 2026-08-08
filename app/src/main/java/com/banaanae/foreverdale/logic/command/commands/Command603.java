package com.banaanae.foreverdale.logic.command.commands;

import com.banaanae.foreverdale.Server;
import com.banaanae.foreverdale.logic.command.LogicCommand;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

public class Command603 extends LogicCommand {
    public Command603(Server.Client client) {
        super(client);
    }

    @Override
    public void execute() {

    }

    @Override
    public int getCommandType() {
        return 603;
    }

    @Override
    public void reflect(LogicReflector reflector) {
        reflector.reflectInt(0, "pgid", 0);
        reflector.reflectBool(false, "isv", false);
        super.reflect(reflector);
    }
}
