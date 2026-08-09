package com.banaanae.foreverdale.logic.command;

import com.banaanae.foreverdale.Server;
import com.banaanae.foreverdale.logic.command.commands.*;
import com.banaanae.foreverdale.logic.command.commands.server.*;
import com.banaanae.foreverdale.titan.Debugger;
import com.banaanae.foreverdale.titan.datastream.bytestream.ByteStream;
import com.banaanae.foreverdale.titan.reflector.LogicRawInReflector;
import com.banaanae.foreverdale.titan.reflector.LogicRawOutReflector;

public class LogicCommandManager {
    public static void encodeCommand(ByteStream stream, LogicCommand command) {
        int type = command.getCommandType();
        stream.writeInt(type);
        reflectServerCommand(command, stream);
    }

    public static LogicCommand decodeCommand(ByteStream stream, Server.Client client) {
        int id = stream.readInt();
        LogicCommand cmd = createCommand(id, client);
        if (cmd != null) {
            System.out.println(cmd.getClass().getSimpleName());
            reflectClientCommand(cmd, stream);
            cmd.execute();
        }
        return cmd;
    }

    public static void reflectServerCommand(LogicCommand command, ByteStream stream) {
        LogicRawOutReflector reflector = new LogicRawOutReflector(stream);
        command.reflect(reflector);
        reflector.destruct();
    }

    public static void reflectClientCommand(LogicCommand command, ByteStream stream) {
        LogicRawInReflector reflector = new LogicRawInReflector(stream);
        command.reflect(reflector);
        reflector.destruct();
    }

    public static LogicCommand createCommand(int id, Server.Client client) {
        switch (id) {
            case 1: return new Command1(client);
            case 2: return new Command2(client);
            case 3: return new Command3(client);
            case 7: return new Command7(client);
            case 8: return new Command8(client);
            case 12: return new Command12(client);
            case 26: return new Command26(client);
            case 27: return new Command27(client);
            /*case 29: return new Command29(client);
            case 31: return new Command31(client);
            case 33: return new Command33(client);
            case 34: return new Command34(client);
            case 36: return new Command36(client);
            case 37: return new Command37(client);
            case 38: return new Command38(client);
            case 39: return new Command39(client);
            case 40: return new Command40(client);*/
            case 500: return new LogicStartBuildingCommand(client);
            case 501: return new LogicMoveBuildingCommand(client);
            case 502: return new LogicUpgradeBuildingCommand(client);
            case 504: return new LogicConsumeElixirCommand(client); // might be more broad?
            case 505: return new Command505(client);
            case 506: return new Command506(client);
            case 508: return new Command508(client); // possibly consume soup
            case 509: return new Command509(client);
            case 510: return new LogicProgressMissionCommand(client);
            case 511: return new Command511(client);
            case 513: return new Command513(client);
            case 515: return new Command515(client);
            case 517: return new Command517(client);
            case 519: return new Command519(client);
            case 521: return new LogicSeenStateCommand(client);
            case 522: return new Command522(client);
            case 523: return new Command523(client);
            case 532: return new Command532(client);
            case 533: return new Command533(client);
            case 534: return new LogicFinishBuildingCommand(client);
            case 537: return new Command537(client);
            case 538: return new Command538(client);
            case 539: return new LogicAssignWorkerToBuildCommand(client);
            case 540: return new Command540(client);
            case 541: return new Command541(client);
            case 543: return new LogicAssignWorkerToObstacleCommand(client);
            case 544: return new Command544(client);
            case 545: return new Command545(client);
            case 546: return new LogicRemoveWorkerCommand(client);
            case 547: return new LogicAssignWorkerHouseCommand(client);
            case 548: return new LogicSelectTechCommand(client);
            case 549: return new Command549(client);
            case 551: return new Command551(client);
            case 553: return new Command553(client);
            case 554: return new LogicFinishTechCommand(client);
            case 555: return new Command555(client);
            case 556: return new Command556(client);
            case 557: return new Command557(client);
            // case 558: return new Command558(client);
            // case 559: return new Command559(client);
            case 564: return new Command564(client);
            case 572: return new Command572(client);
            case 573: return new Command573(client);
            case 574: return new Command574(client);
            case 575: return new LogicCollectResourcesCommand(client); // only tested elixir
            case 580: return new Command580(client);
            case 581: return new LogicToggleBoostCommand(client);
            case 582: return new Command582(client);
            case 583: return new Command583(client);
            case 584: return new Command584(client);
            case 585: return new Command585(client);
            case 586: return new Command586(client);
            case 587: return new LogicChangeBuildingColourCommand(client);
            case 588: return new Command588(client);
            case 589: return new Command589(client);
            case 590: return new LogicDepositToTaskCommand(client);
            case 591: return new Command591(client);
            case 592: return new Command592(client); // Make soup
            case 593: return new Command593(client);
            case 594: return new LogicEditBadgeCommand(client);
            case 595: return new Command595(client);
            case 596: return new Command596(client);
            case 597: return new LogicFulfillVillageTaskCommand(client);
            case 598: return new Command598(client);
            case 599: return new Command599(client);
            case 600: return new LogicChangeWorkerSkinCommand(client);
            case 601: return new Command601(client);
            case 602: return new Command602(client);
            case 603: return new Command603(client);
            case 604: return new Command604(client);
            case 605: return new Command605(client);
            case 606: return new Command606(client); // Shop offers seen
            case 607: return new Command607(client);
            case 608: return new Command608(client); // on build state change, events?
            case 609: return new Command609(client);
            case 610: return new Command610(client);
            case 611: return new Command611(client);
            case 612: return new Command612(client);
            case 613: return new Command613(client);
            case 614: return new Command614(client);
            case 615: return new Command615(client);
            case 616: return new Command616(client); // assign to deco
            case 618: return new Command618(client); // only at start
            case 621: return new Command621(client);
            case 623: return new Command623(client);
            case 624: return new Command624(client);
            case 625: return new Command625(client);
            case 626: return new Command626(client);
            case 627: return new Command627(client);
            case 628: return new Command628(client);
            case 629: return new Command629(client);
            case 630: return new Command630(client);
            // case 800: return new Command800(client);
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
