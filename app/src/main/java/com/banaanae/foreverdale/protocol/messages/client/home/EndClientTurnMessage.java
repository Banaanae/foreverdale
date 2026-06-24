package com.banaanae.foreverdale.protocol.messages.client.home;

import com.banaanae.foreverdale.Server;
import com.banaanae.foreverdale.protocol.PiranhaMessage;
import com.banaanae.foreverdale.protocol.messages.server.home.VerifyTimeResponseMessage;
import com.banaanae.foreverdale.titan.LogicCompressedString;
import com.banaanae.foreverdale.titan.datastream.DataStream;
import com.banaanae.foreverdale.titan.reflector.LogicRawInReflector;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;
import com.banaanae.foreverdale.titan.xTimer;

import java.util.Arrays;
import java.util.logging.Logger;

public class EndClientTurnMessage extends PiranhaMessage {
    LogicCompressedString string = null;

    String string1;

    public EndClientTurnMessage(byte[] payload, Server.Client session) {
        super(session);
        System.out.println(Arrays.toString(payload));
        this.stream = DataStream.getByteStream(payload);
    }

    @Override
    public void decode() {
        final LogicCompressedString compressedString = new LogicCompressedString();
        compressedString.decode(stream);
        this.string1 = compressedString.getString();
        stream.readLongLong();
        stream.readLongLong();
        stream.readInt();
        stream.readBoolean();

        boolean hasCommands = false;
        if (hasCommands) {
            final int count = stream.readVInt();
            if (count > 0)
                System.out.println("ECT used CommandManager, count:" + count);
        } else {
            stream.readInt(); // Always 0
        }

        boolean hasRaw = true;
        if (hasRaw) {
            final int count = stream.readVInt();

            final LogicRawInReflector reflector = new LogicRawInReflector(stream);

            reflector.destruct();
        } else {
            stream.readInt(); // Always 0
        }
    }

    public void reflect(LogicReflector reflector) {
        final int length = reflector.reflectArray(0, "action_list");
        for (int i = 0; i < length; i++) {
            reflector.reflectNextReflectable(null, -1);
        }
        reflector.reflectExitArray();
    }

    @Override
    public void execute() {
        // todo: db
    }

    @Override
    public int getMessageType() {
        return 16543;
    }
}
