package com.banaanae.foreverdale.logic.command.commands;

import com.banaanae.foreverdale.logic.command.LogicCommand;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

public class LogicMoveBuildingCommand extends LogicCommand {
    @Override
    public void execute() {

    }

    @Override
    public int getCommandType() {
        return 501;
    }

    @Override
    public void reflect(LogicReflector reflector) {
        reflector.reflectInt(0, "m_tileX", 0);
        reflector.reflectInt(0, "m_tileY", 0);
        reflector.reflectInt(0, "m_buildingGlobalID", 0);
        reflector.reflectInt(0, "m_orientation", 0);
        super.reflect(reflector);
    }
}
