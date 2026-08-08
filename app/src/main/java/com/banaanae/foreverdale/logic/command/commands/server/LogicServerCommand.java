package com.banaanae.foreverdale.logic.command.commands.server;

import com.banaanae.foreverdale.Server;
import com.banaanae.foreverdale.logic.command.LogicCommand;
import com.banaanae.foreverdale.titan.Debugger;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

public abstract class LogicServerCommand extends LogicCommand {
    int id;

    public LogicServerCommand(Server.Client client) {
        super(client);
        id = -1;
    }

    @Override
    public void reflect(LogicReflector reflector) {
        super.reflect(reflector);
        id = reflector.reflectInt(id, "id", 0);

        if (id == -1)
            Debugger.error("LogicServerCommand::reflect() id is not set!");
    }
}
