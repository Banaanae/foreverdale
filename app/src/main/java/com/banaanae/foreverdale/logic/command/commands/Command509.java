package com.banaanae.foreverdale.logic.command.commands;

import com.banaanae.foreverdale.Server;
import com.banaanae.foreverdale.logic.command.LogicCommand;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

public class Command509 extends LogicCommand {
    public Command509(Server.Client client) {
        super(client);
    }

    @Override
    public void execute() {

    }

    @Override
    public int getCommandType() {
        return 509;
    }

    @Override
    public void reflect(LogicReflector reflector) {
        // TODO
        super.reflect(reflector);
    }
}
