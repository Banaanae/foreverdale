package com.banaanae.foreverdale.logic.command;

import com.banaanae.foreverdale.logic.command.commands.*;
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
        if (cmd != null) {
            System.out.println(cmd.getClass().getSimpleName());
            reflectCommand(cmd, stream);
        }
        return cmd;
    }

    public static void reflectCommand(LogicCommand command, ByteStream stream) {
        LogicRawInReflector reflector = new LogicRawInReflector(stream);
        command.reflect(reflector);
        reflector.destruct();
    }

    public static LogicCommand createCommand(int id) {
        switch (id) {
            case 500: return new LogicStartBuildingCommand();
            case 501: return new LogicMoveBuildingCommand();
            case 502: return new LogicUpgradeBuildingCommand();
            case 504: return new LogicConsumeElixirCommand(); // might be more broad?
            case 508: return new Command508(); // possibly consume soup
            case 510: return new LogicProgressMissionCommand();
            case 521: return new Command521(); // something flags
            case 534: return new LogicFinishBuildingCommand();
            case 539: return new LogicAssignWorkerCommand();
            case 546: return new LogicRemoveWorkerCommand();
            case 547: return new LogicAssignWorkerHouseCommand();
            case 548: return new LogicSelectTechCommand();
            case 554: return new LogicFinishTechCommand();
            case 575: return new LogicCollectResourcesCommand(); // only tested elixir
            case 581: return new LogicToggleBoostCommand();
            case 600: return new LogicChangeWorkerSkinCommand();
            case 608: return new Command608(); // on build state change, events?
            case 618: return new Command618(); // only at start
            case 1000: {
                // Debug command
                return null;
            }
            default: {
                Debugger.warning("LogicCommandManager::createCommand() - Unknown command type: " + id);
            }
        }

        return null;
    }
}
