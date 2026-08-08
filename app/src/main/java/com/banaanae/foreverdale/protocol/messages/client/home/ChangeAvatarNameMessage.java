package com.banaanae.foreverdale.protocol.messages.client.home;

import com.banaanae.foreverdale.Server.Client;
import com.banaanae.foreverdale.protocol.PiranhaMessage;
import com.banaanae.foreverdale.protocol.messages.server.home.NationJoinedMessage;
import com.banaanae.foreverdale.titan.datastream.DataStream;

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

        new NationJoinedMessage(session).encode();
    }

    @Override
    public int getMessageType() {
        return 17582;
    }
}
