package com.banaanae.foreverdale.protocol.messages.server.home;

import com.banaanae.foreverdale.Server.Client;
import com.banaanae.foreverdale.logic.avatar.LogicClientAvatar;
import com.banaanae.foreverdale.protocol.PiranhaMessage;
import com.banaanae.foreverdale.titan.datastream.DataStream;
import com.banaanae.foreverdale.titan.reflector.LogicRawOutReflector;

import java.util.HexFormat;

public class OwnHomeDataMessage extends PiranhaMessage {
    public OwnHomeDataMessage(Client session) {
        super(session);
        this.stream = DataStream.getByteStream(new byte[0]);
    }

    @Override
    public void encode() {
        this.stream.writeInt(0);
        this.stream.writeLongLong(1);

        new LogicClientAvatar().encode(stream); // TODO

        this.stream.writeInt(1);

        LogicRawOutReflector chronosEvents = new LogicRawOutReflector(stream);
        chronosEvents.reflectArray(0, "chronosEvents");
        chronosEvents.destruct();

        System.out.println(HexFormat.of().formatHex(this.stream.buffer));
    }

    @Override
    public int getMessageType() {
        return 24548;
    }
}
