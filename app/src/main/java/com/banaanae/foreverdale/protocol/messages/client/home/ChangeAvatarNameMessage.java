package com.banaanae.foreverdale.protocol.messages.client.home;

import com.banaanae.foreverdale.Server.Client;
import com.banaanae.foreverdale.database.managers.AvatarsManager;
import com.banaanae.foreverdale.protocol.PiranhaMessage;
import com.banaanae.foreverdale.protocol.messages.server.home.NationJoinedMessage;
import com.banaanae.foreverdale.titan.datastream.DataStream;

import java.sql.SQLException;

public class ChangeAvatarNameMessage extends PiranhaMessage {
    String name;

    public ChangeAvatarNameMessage(byte[] payload, Client session) {
        super(session);
        this.stream = DataStream.getByteStream(payload);
    }

    @Override
    public void decode() {
        super.decode();

        name = stream.readString();
        stream.readBoolean();
    }

    @Override
    public void execute() {
        super.execute();

        try {
            AvatarsManager.setName(session.accountId.toLong(), name);
        } catch (SQLException e) {
            System.out.println("FAILED");
        }
        new NationJoinedMessage(session).encode();
    }

    @Override
    public int getMessageType() {
        return 17582;
    }
}
