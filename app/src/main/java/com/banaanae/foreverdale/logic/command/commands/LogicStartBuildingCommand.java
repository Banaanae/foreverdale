package com.banaanae.foreverdale.logic.command.commands;

import com.banaanae.foreverdale.Server;
import com.banaanae.foreverdale.logic.command.LogicCommand;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

public class LogicStartBuildingCommand extends LogicCommand {
    public LogicStartBuildingCommand(Server.Client client) {
        super(client);
    }

    @Override
    public void execute() {

    }

    @Override
    public int getCommandType() {
        return 500;
    }

    @Override
    public void reflect(LogicReflector reflector) {
        reflector.reflectInt(0, "m_tileX", 0);
        reflector.reflectInt(0, "m_tileY", 0);
        reflector.reflectInt(0, "m_orientation", 0);
        reflector.reflectReflectablePointerBase(null, "m_pBuildingData", 1);
        reflector.reflectBool(false, "dbg", false);
        super.reflect(reflector);
    }
}
