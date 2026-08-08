package com.banaanae.foreverdale.logic.command.commands;

import com.banaanae.foreverdale.Server;
import com.banaanae.foreverdale.logic.command.LogicCommand;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

public class LogicChangeBuildingColourCommand extends LogicCommand {
    public LogicChangeBuildingColourCommand(Server.Client client) {
        super(client);
    }

    @Override
    public void execute() {

    }

    @Override
    public int getCommandType() {
        return 587;
    }

    @Override
    public void reflect(LogicReflector reflector) {
        reflector.reflectInt(0, "m_buildingGlobalID", 0);
        reflector.reflectInt(0, "m_colorIndex", 0);
        super.reflect(reflector);
    }
}
