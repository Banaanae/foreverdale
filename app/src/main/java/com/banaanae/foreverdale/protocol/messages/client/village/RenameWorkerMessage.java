package com.banaanae.foreverdale.protocol.messages.client.village;

import com.banaanae.foreverdale.Server;
import com.banaanae.foreverdale.protocol.PiranhaMessage;
import com.banaanae.foreverdale.protocol.messages.server.village.RenameWorkerResponseMessage;
import com.banaanae.foreverdale.titan.datastream.DataStream;

public class RenameWorkerMessage extends PiranhaMessage {
    String newName = "Villager";

    public RenameWorkerMessage(byte[] payload, Server.Client session) {
        super(session);
        this.stream = DataStream.getByteStream(payload);
    }

    @Override
    public void decode() {
        this.newName = this.stream.readString();
    }

    @Override
    public void execute() {
        final RenameWorkerResponseMessage response = new RenameWorkerResponseMessage(this.session);
        // TODO: Check if ok
        response.errorCode = 0;
        response.send();
    }

    @Override
    public int getMessageType() {
        return 13971;
    }
}
