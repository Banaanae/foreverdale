package com.banaanae.foreverdale.protocol.messages.server.village;

import com.banaanae.foreverdale.Server;
import com.banaanae.foreverdale.protocol.PiranhaMessage;
import com.banaanae.foreverdale.titan.datastream.DataStream;

public class RenameWorkerResponseMessage extends PiranhaMessage {
    public int errorCode = 0;
    public String newName;

    public RenameWorkerResponseMessage(Server.Client session) {
        super(session);
        this.stream = DataStream.getByteStream(new byte[64]);
    }

    @Override
    public void encode() {
        stream.writeBoolean(false);
        stream.writeInt(errorCode);
        stream.writeString(newName);
    }

    @Override
    public int getMessageType() {
        return 28350;
    }
}
