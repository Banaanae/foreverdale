package com.banaanae.foreverdale.logic.command.commands;

import com.banaanae.foreverdale.Server;
import com.banaanae.foreverdale.logic.command.LogicCommand;
import com.banaanae.foreverdale.titan.LogicLong;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

public class LogicMoveBuildingCommand extends LogicCommand {
    int m_tileX = 0;
    int m_tileY = 0;
    int m_buildingGlobalID = 0;
    int m_orientation = 0;

    public LogicMoveBuildingCommand(Server.Client client) {
        super(client);
    }

    @Override
    public void execute() {
        LogicLong id = client.accountId;
        // pk is ^
        // layout is accounts > avatars
        // then game_objects, which fk is accountId, but primary is m_buildingGlobalId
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
