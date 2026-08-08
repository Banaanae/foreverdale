package com.banaanae.foreverdale.logic.command.commands;

import com.banaanae.foreverdale.Server;
import com.banaanae.foreverdale.logic.command.LogicCommand;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

public class LogicFulfillVillageTaskCommand extends LogicCommand {
    public LogicFulfillVillageTaskCommand(Server.Client client) {
        super(client);
    }

    @Override
    public void execute() {

    }

    @Override
    public int getCommandType() {
        return 597;
    }

    @Override
    public void reflect(LogicReflector reflector) {
        reflector.reflectInt(0, "object", 0);
        reflector.reflectInt(0, "task", 0);
        reflector.reflectBool(false, "purch", false);
        super.reflect(reflector);
    }
}
