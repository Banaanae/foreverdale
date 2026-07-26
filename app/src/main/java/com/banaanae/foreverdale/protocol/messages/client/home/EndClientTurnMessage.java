package com.banaanae.foreverdale.protocol.messages.client.home;

import com.banaanae.foreverdale.Server;
import com.banaanae.foreverdale.logic.command.LogicCommandManager;
import com.banaanae.foreverdale.protocol.PiranhaMessage;
import com.banaanae.foreverdale.protocol.messages.server.home.VerifyTimeResponseMessage;
import com.banaanae.foreverdale.titan.LogicCompressedString;
import com.banaanae.foreverdale.titan.datastream.DataStream;
import com.banaanae.foreverdale.titan.reflector.LogicRawInReflector;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

import java.util.Arrays;

public class EndClientTurnMessage extends PiranhaMessage {
    LogicCompressedString string = null;

    String string1;

    private int count;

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

        boolean hasCommands = true;
        if (hasCommands) {
            final int count = stream.readVInt();
            for (int i = 0; i < count; i++) {
                LogicCommandManager.decodeCommand(stream);
            }
        } else {
            stream.readInt(); // Always 0
        }

        // I think this is the same as above, so it's not used.
        /*boolean hasRaw = true;
        if (hasRaw) {
            count = stream.readVInt();

            final LogicRawInReflector reflector = new LogicRawInReflector(stream);

            reflector.destruct();
        } else {
            stream.readInt(); // Always 0
        }*/
    }

    public void reflect(LogicReflector reflector) {
        final int length = reflector.reflectArray(count, "action_list");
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
