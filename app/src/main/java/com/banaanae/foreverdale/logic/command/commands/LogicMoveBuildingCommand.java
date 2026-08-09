package com.banaanae.foreverdale.logic.command.commands;

import com.banaanae.foreverdale.Server;
import com.banaanae.foreverdale.database.managers.BuildingsManager;
import com.banaanae.foreverdale.logic.LogicGameDefines;
import com.banaanae.foreverdale.logic.command.LogicCommand;
import com.banaanae.foreverdale.titan.LogicLong;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

import java.sql.SQLException;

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

        try {
            BuildingsManager.move(id.toLong(), m_buildingGlobalID, m_tileX * LogicGameDefines.TILE_SIZE, m_tileY * LogicGameDefines.TILE_SIZE, m_orientation);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public int getCommandType() {
        return 501;
    }

    @Override
    public void reflect(LogicReflector reflector) {
        m_tileX = reflector.reflectInt(m_tileX, "m_tileX", 0);
        m_tileY = reflector.reflectInt(m_tileY, "m_tileY", 0);
        m_buildingGlobalID = reflector.reflectInt(m_buildingGlobalID, "m_buildingGlobalID", 0);
        m_orientation = reflector.reflectInt(m_orientation, "m_orientation", 0);
        super.reflect(reflector);
    }
}
