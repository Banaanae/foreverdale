package com.banaanae.foreverdale.logic.command.commands;

import com.banaanae.foreverdale.Server;
import com.banaanae.foreverdale.logic.command.LogicCommand;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

public class LogicCollectResourcesCommand extends LogicCommand {
    public LogicCollectResourcesCommand(Server.Client client) {
        super(client);
    }

    @Override
    public void execute() {

    }

    @Override
    public int getCommandType() {
        return 575;
    }

    @Override
    public void reflect(LogicReflector reflector) {
        reflector.reflectInt(0, "go", 0);
        reflector.reflectInt(0, "count", 0);
        super.reflect(reflector);
    }
}
