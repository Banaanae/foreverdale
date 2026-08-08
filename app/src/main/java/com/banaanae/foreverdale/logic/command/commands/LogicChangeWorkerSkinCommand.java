package com.banaanae.foreverdale.logic.command.commands;

import com.banaanae.foreverdale.Server;
import com.banaanae.foreverdale.logic.command.LogicCommand;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

public class LogicChangeWorkerSkinCommand extends LogicCommand {
    public LogicChangeWorkerSkinCommand(Server.Client client) {
        super(client);
    }

    @Override
    public void execute() {

    }

    @Override
    public int getCommandType() {
        return 600;
    }

    @Override
    public void reflect(LogicReflector reflector) {
        reflector.reflectInt(0, "m_workerId", 0);
        reflector.reflectReflectablePointerBase(null, "m_pSkinData", 81);
        reflector.reflectInt(0, "m_skinVariation", 0);
        reflector.reflectInt(0, "m_buildingId", 0);
        reflector.reflectReflectablePointerBase(null, "m_pBuildingData", 88);
        super.reflect(reflector);
    }
}
