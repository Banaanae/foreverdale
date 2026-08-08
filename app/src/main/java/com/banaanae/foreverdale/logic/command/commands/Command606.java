package com.banaanae.foreverdale.logic.command.commands;

import com.banaanae.foreverdale.Server;
import com.banaanae.foreverdale.logic.command.LogicCommand;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

public class Command606 extends LogicCommand {
    public Command606(Server.Client client) {
        super(client);
    }

    @Override
    public void execute() {

    }

    @Override
    public int getCommandType() {
        return 606;
    }

    @Override
    public void reflect(LogicReflector reflector) {
        reflector.reflectReflectablePointerBase(null, "o", 26);
        super.reflect(reflector);
    }
}
