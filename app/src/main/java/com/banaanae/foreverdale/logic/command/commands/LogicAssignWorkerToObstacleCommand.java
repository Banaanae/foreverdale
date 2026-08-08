package com.banaanae.foreverdale.logic.command.commands;

import com.banaanae.foreverdale.Server;
import com.banaanae.foreverdale.logic.command.LogicCommand;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

public class LogicAssignWorkerToObstacleCommand extends LogicCommand {
    public LogicAssignWorkerToObstacleCommand(Server.Client client) {
        super(client);
    }

    @Override
    public void execute() {

    }

    @Override
    public int getCommandType() {
        return 543;
    }

    @Override
    public void reflect(LogicReflector reflector) {
        reflector.reflectBool(false, "m_allowCancel", false);
        reflector.reflectInt(0, "m_workerId", 0);
        reflector.reflectInt(0, "m_professionGlobalID", 0);
        reflector.reflectInt(0, "m_resourceGlobalID", 0);
        reflector.reflectInt(0, "m_x", 0);
        reflector.reflectInt(0, "m_y", 0);
        reflector.reflectInt(0, "m_radius", 0);
        reflector.reflectInt(-1, "m_questId", -1);
        reflector.reflectIntArray(null, "m_x");
        super.reflect(reflector);
    }
}
