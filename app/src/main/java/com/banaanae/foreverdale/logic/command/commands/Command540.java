package com.banaanae.foreverdale.logic.command.commands;

import com.banaanae.foreverdale.Server;
import com.banaanae.foreverdale.logic.command.LogicCommand;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

public class Command540 extends LogicCommand {
    public Command540(Server.Client client) {
        super(client);
    }

    @Override
    public void execute() {

    }

    @Override
    public int getCommandType() {
        return 540;
    }

    @Override
    public void reflect(LogicReflector reflector) {
        reflector.reflectInt(0, "m_buildingId", 0);
        reflector.reflectInt(0, "m_count", 0);
        reflector.reflectReflectablePointerBase(null, "m_pPointer", 3);
        super.reflect(reflector);
    }
}
