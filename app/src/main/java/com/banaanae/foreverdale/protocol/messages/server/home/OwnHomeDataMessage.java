package com.banaanae.foreverdale.protocol.messages.server.home;

import com.banaanae.foreverdale.Server.Client;
import com.banaanae.foreverdale.logic.avatar.LogicClientAvatar;
import com.banaanae.foreverdale.protocol.PiranhaMessage;
import com.banaanae.foreverdale.titan.datastream.DataStream;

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

        /*let rawOut = new LogicRawOutReflector(this.stream);
        rawOut.reflectArray(1, "chronosEvents");
        let base4 = Buffer.alloc(17);
        this.stream.buffer = Buffer.concat([this.stream.buffer, base4]);
        this.stream.offset += base4.length;*/
        //this.stream.writeBoolean(false);
        this.stream.writeVInt(0);

        System.out.println(HexFormat.of().formatHex(this.stream.buffer));
    }

    @Override
    public int getMessageType() {
        return 24548;
    }
}
