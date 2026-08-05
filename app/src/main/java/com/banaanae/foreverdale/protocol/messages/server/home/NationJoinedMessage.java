package com.banaanae.foreverdale.protocol.messages.server.home;

import com.banaanae.foreverdale.Server;
import com.banaanae.foreverdale.logic.avatar.LogicClientAvatar;
import com.banaanae.foreverdale.protocol.PiranhaMessage;
import com.banaanae.foreverdale.titan.datastream.DataStream;

public class NationJoinedMessage extends PiranhaMessage {
    public NationJoinedMessage(Server.Client session) {
        super(session);
        this.stream = DataStream.getByteStream(new byte[40]);
    }

    @Override
    public void encode() {
        stream.writeLongLong(0);
        new LogicClientAvatar().encode(stream);
    }

    @Override
    public int getMessageType() {
        return 24549;
    }
}
