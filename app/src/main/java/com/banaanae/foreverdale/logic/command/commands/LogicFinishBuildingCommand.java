package com.banaanae.foreverdale.logic.command.commands;

import com.banaanae.foreverdale.Server;
import com.banaanae.foreverdale.database.managers.AvatarsManager;
import com.banaanae.foreverdale.database.managers.BuildingsManager;
import com.banaanae.foreverdale.logic.command.LogicCommand;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

import java.sql.SQLException;

public class LogicFinishBuildingCommand extends LogicCommand {
    int m_flags;

    public LogicFinishBuildingCommand(Server.Client client) {
        super(client);
    }

    @Override
    public void execute() {
        try {
            BuildingsManager.setState(client.id, m_flags, 0);
            AvatarsManager.incXpAndLevelIfNeeded(client.id);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public int getCommandType() {
        return 534;
    }

    @Override
    public void reflect(LogicReflector reflector) {
        m_flags = reflector.reflectInt(m_flags, "m_flags", 0);
        super.reflect(reflector);
    }
}
