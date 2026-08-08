package com.banaanae.foreverdale.protocol.messages.client.home;

import com.banaanae.foreverdale.Server;
import com.banaanae.foreverdale.logic.command.LogicCommandManager;
import com.banaanae.foreverdale.protocol.PiranhaMessage;
import com.banaanae.foreverdale.protocol.messages.server.home.Message24326;
import com.banaanae.foreverdale.titan.LogicCompressedString;
import com.banaanae.foreverdale.titan.datastream.DataStream;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

public class EndClientTurnMessage extends PiranhaMessage {
    LogicCompressedString string = null;

    String string1;

    private int count;

    public EndClientTurnMessage(byte[] payload, Server.Client session) {
        super(session);
        this.stream = DataStream.getByteStream(payload);
    }

    @Override
    public void decode() {
        final LogicCompressedString compressedString = new LogicCompressedString();
        compressedString.decode(stream);
        this.string1 = compressedString.getString();
        System.out.println(string1);
        stream.readLongLong();
        stream.readLongLong();
        stream.readInt();
        stream.readBoolean();

        boolean hasCommands = true;
        if (hasCommands) {
            final int count = stream.readVInt();
            for (int i = 0; i < count; i++) {
                LogicCommandManager.decodeCommand(stream, session);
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
        new Message24326(session).send();
    }

    @Override
    public int getMessageType() {
        return 16543;
    }
}
