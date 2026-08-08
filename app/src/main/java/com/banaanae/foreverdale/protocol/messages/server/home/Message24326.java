package com.banaanae.foreverdale.protocol.messages.server.home;

import com.banaanae.foreverdale.Server;
import com.banaanae.foreverdale.logic.avatar.LogicClientAvatar;
import com.banaanae.foreverdale.protocol.PiranhaMessage;
import com.banaanae.foreverdale.titan.datastream.DataStream;

public class Message24326 extends PiranhaMessage {
    public Message24326(Server.Client session) {
        super(session);
        this.stream = DataStream.getByteStream(new byte[40]);
    }

    @Override
    public void encode() {
        super.encode();
        stream.writeLongLong(1);
        stream.writeLongLong(1);
        stream.writeLongLong(1);
        new LogicClientAvatar().encode(stream);
        stream.writeLongLong(1);
        stream.writeInt(0);
        stream.writeInt(0);
    }

    @Override
    public int getMessageType() {
        return 24326;
    }
}
