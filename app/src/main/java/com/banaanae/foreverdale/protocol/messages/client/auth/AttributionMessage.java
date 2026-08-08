package com.banaanae.foreverdale.protocol.messages.client.auth;

import com.banaanae.foreverdale.Server.Client;
import com.banaanae.foreverdale.protocol.PiranhaMessage;
import com.banaanae.foreverdale.protocol.messages.server.auth.KeepAliveServerMessage;
import com.banaanae.foreverdale.titan.datastream.DataStream;

import java.util.HexFormat;

public class AttributionMessage extends PiranhaMessage {

    public AttributionMessage(byte[] payload, Client session) {
        super(session);
        this.stream = DataStream.getByteStream(payload);
    }

    @Override
    public void decode() {
        System.out.println(HexFormat.of().formatHex(stream.buffer));
        stream.readStringReference();
        stream.readStringReference();
        stream.readStringReference();
        stream.readStringReference();
        stream.readStringReference();
        stream.readStringReference();
        stream.readStringReference();
        stream.readStringReference();
        stream.readStringReference();
        stream.readStringReference();
        stream.readStringReference();
        stream.readStringReference();
        stream.readVInt();
        stream.readLongLong();
        stream.readLongLong();
        stream.readBoolean();
        stream.readBoolean();
        stream.readBoolean();
        stream.readBoolean();
        stream.readStringReference();
        stream.readStringReference();
        stream.readStringReference();
        stream.readStringReference();
        stream.readStringReference();
        stream.readStringReference();
        stream.readStringReference();
        stream.readStringReference();
        stream.readStringReference();
        stream.readStringReference();
        stream.readStringReference();
        stream.readStringReference();
        stream.readStringReference();
        stream.readStringReference();
        stream.readStringReference();
        stream.readStringReference();
        stream.readStringReference();
    }

    @Override
    public void execute() {

    }

    @Override
    public int getMessageType() {
        return 30000;
    }
}
