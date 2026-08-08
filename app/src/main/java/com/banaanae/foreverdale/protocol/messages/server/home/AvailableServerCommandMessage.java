package com.banaanae.foreverdale.protocol.messages.server.home;

import com.banaanae.foreverdale.Server;
import com.banaanae.foreverdale.logic.command.LogicCommandManager;
import com.banaanae.foreverdale.logic.command.commands.server.LogicServerCommand;
import com.banaanae.foreverdale.protocol.PiranhaMessage;
import com.banaanae.foreverdale.titan.datastream.DataStream;

public class AvailableServerCommandMessage extends PiranhaMessage {
    LogicServerCommand command;

    public AvailableServerCommandMessage(Server.Client session) {
        super(session);
        this.stream = DataStream.getByteStream(new byte[40]);
    }

    @Override
    public void encode() {
        LogicCommandManager.reflectServerCommand(command, stream);
    }

    @Override
    public int getMessageType() {
        return 24549;
    }

    public void setServerCommand(LogicServerCommand command) {
        this.command = command;
    }
}
