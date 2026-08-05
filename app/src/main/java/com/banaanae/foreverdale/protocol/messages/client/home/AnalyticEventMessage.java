package com.banaanae.foreverdale.protocol.messages.client.home;

import com.banaanae.foreverdale.Server;
import com.banaanae.foreverdale.protocol.PiranhaMessage;
import com.banaanae.foreverdale.titan.datastream.DataStream;

public class AnalyticEventMessage extends PiranhaMessage {
    public AnalyticEventMessage(byte[] payload, Server.Client session) {
        super(session);
        this.stream = DataStream.getByteStream(payload);
    }

    @Override
    public void decode() {
        System.out.println(stream.readStringReference());
        System.out.println(stream.readString());
    }

    @Override
    public int getMessageType() {
        return 10100;
    }
}
