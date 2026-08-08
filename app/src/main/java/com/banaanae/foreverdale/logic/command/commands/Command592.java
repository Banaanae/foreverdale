package com.banaanae.foreverdale.logic.command.commands;

import com.banaanae.foreverdale.Server;
import com.banaanae.foreverdale.logic.command.LogicCommand;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

public class Command592 extends LogicCommand {
    public Command592(Server.Client client) {
        super(client);
    }

    @Override
    public void execute() {

    }

    @Override
    public int getCommandType() {
        return 592;
    }

    @Override
    public void reflect(LogicReflector reflector) {
        reflector.reflectReflectablePointerBase(null, "res", 3);
        reflector.reflectInt(1, "count", 1);
        super.reflect(reflector);
    }
}
