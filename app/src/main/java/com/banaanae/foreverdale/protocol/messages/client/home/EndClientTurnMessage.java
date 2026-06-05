package com.banaanae.foreverdale.protocol.messages.client.home;

import com.banaanae.foreverdale.Server;
import com.banaanae.foreverdale.protocol.PiranhaMessage;
import com.banaanae.foreverdale.protocol.messages.server.home.VerifyTimeResponseMessage;
import com.banaanae.foreverdale.titan.LogicCompressedString;
import com.banaanae.foreverdale.titan.datastream.DataStream;
import com.banaanae.foreverdale.titan.xTimer;

import java.util.Arrays;
import java.util.logging.Logger;

public class EndClientTurnMessage extends PiranhaMessage {
    LogicCompressedString string = null;

    public EndClientTurnMessage(byte[] payload, Server.Client session) {
        super(session);
        System.out.println(Arrays.toString(payload));
        this.stream = DataStream.getByteStream(payload);
    }

    @Override
    public void decode() {
        /*this.string1 = new LogicCompressedString().decode(stream);
        stream.readLongLong();
        stream.readLongLong();
        stream.readInt();
        final boolean flag1 = stream.readBoolean();
        if (flag1) {
            final int count = stream.readVInt();

        }*/
    }

    @Override
    public void execute() {

    }

    @Override
    public int getMessageType() {
        return 16543;
    }
}
