package com.banaanae.foreverdale.logic.command.commands;

import com.banaanae.foreverdale.Server;
import com.banaanae.foreverdale.logic.command.LogicCommand;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

public class Command629 extends LogicCommand {
    public Command629(Server.Client client) {
        super(client);
    }

    @Override
    public void execute() {

    }

    @Override
    public int getCommandType() {
        return 629;
    }

    @Override
    public void reflect(LogicReflector reflector) {
        reflector.reflectInt(0, "chronosEventId", 0);
        reflector.reflectInt(0, "impressionId", 0);
        super.reflect(reflector);
    }
}
