package com.banaanae.foreverdale.protocol.messages.client.home;

import com.banaanae.foreverdale.Server;
import com.banaanae.foreverdale.protocol.PiranhaMessage;
import com.banaanae.foreverdale.titan.datastream.DataStream;

import java.util.HexFormat;

public class Message18467 extends PiranhaMessage {
    public Message18467(byte[] payload, Server.Client session) {
        super(session);
        this.stream = DataStream.getByteStream(payload);
    }

    @Override
    public void decode() {
        System.out.println(HexFormat.of().formatHex(stream.buffer));
        System.out.println(HexFormat.of().formatHex(stream.readBytes(stream.readBytesLength())));
        System.out.println(stream.readInt());
    }

    @Override
    public int getMessageType() {
        return 18467;
    }
}
