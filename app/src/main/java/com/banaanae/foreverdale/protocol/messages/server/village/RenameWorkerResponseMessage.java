package com.banaanae.foreverdale.protocol.messages.server.village;

import com.banaanae.foreverdale.Server;
import com.banaanae.foreverdale.protocol.PiranhaMessage;
import com.banaanae.foreverdale.titan.datastream.DataStream;

public class RenameWorkerResponseMessage extends PiranhaMessage {
    public String newName = "Villager";

    public RenameWorkerResponseMessage(Server.Client session) {
        super(session);
        this.stream = DataStream.getByteStream(new byte[64]);
    }

    @Override
    public void encode() {
        this.stream.writeVInt(0); // TODO: This is all assumed
        this.stream.writeString(this.newName);
    }

    @Override
    public int getMessageType() {
        return 99999;
    }
}
