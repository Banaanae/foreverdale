package com.banaanae.foreverdale.logic.command;

import com.banaanae.foreverdale.titan.Debugger;
import com.banaanae.foreverdale.titan.datastream.bytestream.ByteStream;
import com.banaanae.foreverdale.titan.reflector.LogicRawInReflector;

public class LogicCommandManager {
    public static void encodeCommand(ByteStream stream, LogicCommand command) {
        // TODO
    }

    public static LogicCommand decodeCommand(ByteStream stream) {
        int id = stream.readInt();
        LogicCommand cmd = createCommand(id);
        if (cmd != null)
            reflectCommand(cmd, stream);
        return cmd;
    }

    public static void reflectCommand(LogicCommand command, ByteStream stream) {
        LogicRawInReflector reflector = new LogicRawInReflector(stream);
        command.reflect(reflector);
        reflector.destruct();
    }

    public static LogicCommand createCommand(int id) {
        switch (id) {
            case 1000: {
                // Debug command
                return null;
            }
            default: {
                Debugger.warning("LogicCommandManager::createCommand() - Unknown command type: " + id);
            }
        }
    }
}
