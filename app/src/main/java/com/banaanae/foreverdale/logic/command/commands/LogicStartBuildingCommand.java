package com.banaanae.foreverdale.logic.command.commands;

import com.banaanae.foreverdale.Server;
import com.banaanae.foreverdale.database.managers.BuildingsManager;
import com.banaanae.foreverdale.database.managers.components.StoredResourcesManager;
import com.banaanae.foreverdale.logic.LogicGameDefines;
import com.banaanae.foreverdale.logic.command.LogicCommand;
import com.banaanae.foreverdale.logic.data.TablesData.LogicBuildingData;
import com.banaanae.foreverdale.logic.reflectable.scene.LogicBuilding;
import com.banaanae.foreverdale.titan.reflectable.LogicReflectable;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

import java.sql.SQLException;

public class LogicStartBuildingCommand extends LogicCommand {
    int m_tileX;
    int m_tileY;
    int m_orientation;
    LogicBuildingData m_pBuildingData;

    public LogicStartBuildingCommand(Server.Client client) {
        super(client);
    }

    @Override
    public void execute() {
        try {
            LogicBuilding construction = new LogicBuilding();
            construction.data = m_pBuildingData;
            construction.setPositionXY(m_tileX * LogicGameDefines.TILE_SIZE, m_tileY * LogicGameDefines.TILE_SIZE);
            construction.state = 7;

            BuildingsManager.create(client.id, construction);
            StoredResourcesManager.removeCoins(client.id, m_pBuildingData.beginBuildCost.getFirst());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public int getCommandType() {
        return 500;
    }

    @Override
    public void reflect(LogicReflector reflector) {
        m_tileX = reflector.reflectInt(m_tileX, "m_tileX", 0);
        m_tileY = reflector.reflectInt(m_tileY, "m_tileY", 0);
        m_orientation = reflector.reflectInt(m_orientation, "m_orientation", 0);
        m_pBuildingData = (LogicBuildingData) reflector.reflectReflectablePointerBase(m_pBuildingData, "m_pBuildingData", 1);
        reflector.reflectBool(false, "dbg", false);
        super.reflect(reflector);
    }
}
