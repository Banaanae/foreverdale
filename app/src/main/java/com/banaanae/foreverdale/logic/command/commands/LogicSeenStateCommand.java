package com.banaanae.foreverdale.logic.command.commands;

import com.banaanae.foreverdale.Server;
import com.banaanae.foreverdale.database.managers.AvatarsManager;
import com.banaanae.foreverdale.logic.command.LogicCommand;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

import java.sql.SQLException;

public class LogicSeenStateCommand extends LogicCommand {
    int m_index;
    boolean m_value;

    public LogicSeenStateCommand(Server.Client client) {
        super(client);
    }

    @Override
    public int getCommandType() {
        return 521;
    }

    @Override
    public void execute() {
        try {
            AvatarsManager.setState(client.id, m_index, m_value);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void reflect(LogicReflector reflector) {
        super.reflect(reflector);
        m_index = reflector.reflectInt(m_index, "m_index", 0);
        m_value =  reflector.reflectBool(m_value, "m_value", false);
    }
}
