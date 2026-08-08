package com.banaanae.foreverdale.logic.command.commands;

import com.banaanae.foreverdale.Server;
import com.banaanae.foreverdale.logic.command.LogicCommand;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

public class LogicProgressMissionCommand extends LogicCommand {
    public LogicProgressMissionCommand(Server.Client client) {
        super(client);
    }

    @Override
    public void execute() {

    }

    @Override
    public int getCommandType() {
        return 510;
    }

    @Override
    public void reflect(LogicReflector reflector) {
        reflector.reflectInt(0, "m_missionGlobalID", 0);
        reflector.reflectInt(0, "m_type", 0);
        reflector.reflectInt(0, "m_eventType", 0);
        reflector.reflectInt(0, "m_pEventData", 0);
        reflector.reflectReflectablePointerBase(null, "m_eventValue", -1);
        super.reflect(reflector);
    }
}
