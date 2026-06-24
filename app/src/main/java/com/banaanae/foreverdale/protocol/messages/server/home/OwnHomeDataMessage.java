package com.banaanae.foreverdale.protocol.messages.server.home;

import com.banaanae.foreverdale.Server.Client;
import com.banaanae.foreverdale.logic.data.LogicData;
import com.banaanae.foreverdale.logic.data.LogicDataTable;
import com.banaanae.foreverdale.logic.data.LogicDataTables;
import com.banaanae.foreverdale.logic.reflectable.LogicDataSlot;
import com.banaanae.foreverdale.protocol.PiranhaMessage;
import com.banaanae.foreverdale.titan.csv.CSVRow;
import com.banaanae.foreverdale.titan.csv.CSVTable;
import com.banaanae.foreverdale.titan.datastream.DataStream;
import com.banaanae.foreverdale.titan.json.LogicJSONObject;
import com.banaanae.foreverdale.titan.json.LogicJSONParser;
import com.banaanae.foreverdale.titan.random.LogicRandom;
import com.banaanae.foreverdale.titan.reflectable.LogicReflectable;
import com.banaanae.foreverdale.titan.reflectable.LogicReflectableReferenceBase;
import com.banaanae.foreverdale.titan.reflector.LogicJSONOutReflector;

import java.util.ArrayList;
import java.util.HexFormat;
import java.util.List;

public class OwnHomeDataMessage extends PiranhaMessage {
    public OwnHomeDataMessage(Client session) {
        super(session);
        this.stream = DataStream.getByteStream(new byte[0]);
    }

    @Override
    public void encode() {
        // TODO: Split this up into different files
        //       I'm just keeping it this way to make it easier to debug
        //       Once we get in then I'll clean up

        this.stream.writeInt(0);
        this.stream.writeLongLong(1);

        // LogicClientAvatar::encode
        // 7AB9E8

        this.stream.writeLongLong(1);
        this.stream.writeStringReference(""); // Likely  name
        this.stream.writeInt(0); // reg state
        this.stream.writeVInt(0);
        this.stream.writeVInt(0);
        this.stream.writeVInt(0);
        this.stream.writeVInt(0);

        // 683D00
        // todo - how does code go from reflactable id to vtable, and why is this home so hidden

        // reflectNextReflectable
        this.stream.writeByte((byte) 0x00); // bool false - cant get bit packed with bool below

        if (true) { // maybe something to do with is new?
            this.stream.writeBoolean(true);
            this.stream.writeLongLong(1);
        } else {
            this.stream.writeBoolean(false);
        }

        this.stream.writeBoolean(false);
        this.stream.writeString("");
        this.stream.writeInt(0);
        this.stream.writeInt(0);
        this.stream.writeInt(0);
        this.stream.writeInt(0);
        this.stream.writeInt(0);

        final boolean isCompressed = false;
        this.stream.writeBoolean(isCompressed);
        if (isCompressed) {
            // TODO
            //final String compressed = zlib.deflateSync(JSON.stringify((this.reflect()).jsonData));
            //this.stream.writeBytes(compressed);
        } else {
            final LogicJSONOutReflector r = new LogicJSONOutReflector(new LogicJSONObject());
            // r.reflectBool(true, "is_new", false);
            this.stream.writeString(LogicJSONParser.createJSONString(this.reflect().currentObject, 64));
        }

        this.stream.writeLongLong(1);
        this.stream.writeLongLong(1);
        this.stream.writeBoolean(false);
        this.stream.writeInt(0);
        this.stream.writeInt(0);
        this.stream.writeBoolean(false);
        this.stream.writeInt(0);
        this.stream.writeLongLong(1);
        this.stream.writeVInt(0);
        this.stream.writeLongLong(1);
        this.stream.writeVInt(0);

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

    public LogicJSONOutReflector reflect() {
        final LogicJSONOutReflector reflector = new LogicJSONOutReflector(new LogicJSONObject(1024));
        reflector.reflectBool(true, "is_new", false);
        reflector.reflectInt(11, "version", 0);
        reflector.reflectInt(0, "debug_a", 0);
        reflector.reflectLong(0, "check_tok", 0);

        if (false) { // is not new
            reflector.reflectObject("home");
            reflector.reflectLong(1, "id", 0);
            reflector.reflectString("Banaanae", "name", ""); //todo last arg
            reflector.reflectInt(1, "m_expLevel", 0);
            reflector.reflectInt(1, "m_reputation", 0);
            reflector.reflectInt(1, "m_cumulativeReputation", 0);
            reflector.reflectInt(1, "m_cumulativeValleyReputation", 0);
            reflector.reflectLong(0, "allianceId", 0);
            reflector.reflectInt(0, "Banner", 0); // only if alliance?
            reflector.reflectString("", "m_facebookId", null);
            reflector.reflectBool(true, "m_nameSetByUser", false);
            reflector.reflectInt(1, "m_expPoints", 0);
            reflector.reflectInt(1, "m_diamonds", 0);
            reflector.reflectInt(1, "m_freeDiamonds", 0);
            reflector.reflectInt(1, "m_score", 0);
            reflector.reflectInt(0, "m_cumulativePurchasedDiamonds", 0);
            reflector.reflectLong(0, "m_onStrike", 0);
            reflector.reflectInt(1000, "m_lastSeenTime", 0);
            reflector.reflectInt(0, "m_surveyState", 0);
            reflector.reflectBool(false, "m_isTimeZoneOffsetSet", false);
            reflector.reflectInt(0, "m_isTimeZoneOffset", 0);
            reflector.reflectLong(0, "nameChangeLockedTimeSeconds", 0);
            reflector.reflectInt(0, "m_totalSpendUsdCents", 0);
            reflector.reflectLong(0, "m_lastPurchaseTime", 0);
            reflector.reflectInt(0, "m_totalPurchaseCount", 0);
            reflector.reflectExitObject();
        }

        // sub_446B94
        // (a1 + 352) + 16LL
        reflector.reflectIntArray(new ArrayList<>(), "missionhash");
        reflector.reflectArray(0, "achievements");
        // ^ if 0 goto LABEL_28
        reflector.reflectArray(0, "progress");
        /*reflector.reflectNextReflectable(reflectable, 1001);
        reflector.reflectExitObject();
        reflector.reflectExitArray();*/

        reflector.reflectArray(0, "variables"); // also 1001
        reflector.reflectArray(0, "techs");
        reflector.reflectInt(0, "townhall", 0);

        // sub_359F8C
        // (a1 + 16) + 64LL
        reflector.reflectString("", "rlnk", "");
        reflector.reflectInt(-1, "ivs", -1);
        reflector.reflectInt(-1, "rfs", -1);
        reflector.reflectLong(0, "rfaid", 0);
        reflector.reflectString("", "rname", "");
        reflector.reflectInt(0, "jivsct", 0);
        reflector.reflectLongArray(new ArrayList<>(), "jivlst");
        reflector.reflectLongArray(new ArrayList<>(), "tclst");
        reflector.reflectArray(0, "tcivnmlst");
        reflector.reflectLongArray(new ArrayList<>(), "rfprzcmdlst");

        reflector.reflectInt(0, "buildingsNextId", 0);
        reflector.reflectArray(0, "buildings");

        /*final LogicData townHallData = LogicDataTables.getDataByName("Town Hall", 1);
        Building townHall = new Building(0, townHallData, 0, 33, 33, 4, 4);
        townHall.t = new ArrayList<>(List.of(0, 26, 22, 1, 20, 23, 7, 8, 11, 24, 25, 27, 30, 31, 65, 33, 34, 35, 36, 65, 66, 67, 68, 78, 80, 83, 84, 85, 86, 87, 88, 89, 90, 91, 92, 93, 94, 95));
        townHall.c = new ArrayList<>(List.of(5, 0, 2, 250, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0));
        townHall.queue = new ArrayList<>();
        this.reflectBuilding(reflector, townHall, null);

        final LogicData fountainData = LogicDataTables.getDataByName("Fountain", 1);
        Building fountain = new Building(1, fountainData, 0, 40, 23, 3, 3);
        fountain.state = 1;
        fountain.prod_ms = 14400000;
        this.reflectBuilding(reflector, fountain, null);

        final LogicData houseData = LogicDataTables.getDataByName("House", 1);
        Building house = new Building(2, houseData, 0, 38, 29, 2, 2);
        this.reflectBuilding(reflector, house, null);

        final LogicData woodStorageData = LogicDataTables.getDataByName("WoodStorage", 1);
        Building woodStorage = new Building(3, woodStorageData, 0, 39, 39, 2, 2);
        woodStorage.t = new ArrayList<>(List.of(3));
        woodStorage.c = new ArrayList<>(List.of(2));
        woodStorage.queue = new ArrayList<>();
        this.reflectBuilding(reflector, woodStorage, null);

        final LogicData pumpkinFieldData = LogicDataTables.getDataByName("PumpkinField", 1);
        Building pumpkinField = new Building(4, pumpkinFieldData, 0, 38, 33, 4, 4);
        pumpkinField.spawn_progress = new ArrayList<>(List.of(1));
        this.reflectBuilding(reflector, pumpkinField, null);

        final LogicData villageTraderData = LogicDataTables.getDataByName("VillageTrader", 1);
        Building villageTrader = new Building(5, villageTraderData, 0, 52, 38, 2, 2);
        this.reflectBuilding(reflector, villageTrader, null);

        final LogicData cartPositionVillageData = LogicDataTables.getDataByName("CartPositionVillage", 1);
        Building cartPositionVillage = new Building(6, cartPositionVillageData, 0, 58, 39, 2, 2);
        this.reflectBuilding(reflector, cartPositionVillage, null);

        final LogicData cartPositionNationData = LogicDataTables.getDataByName("CartPositionNation", 1);
        Building cartPositionNation = new Building(7, cartPositionNationData, 0, 53, 32, 4, 3);
        //cartPositionNation.sites = new ArrayList<>(List.of(0));
        this.reflectBuilding(reflector, cartPositionNation, null);

        final LogicData cartPositionChallengeData = LogicDataTables.getDataByName("CartPositionChallenge", 1);
        Building cartPositionChallenge = new Building(8, cartPositionChallengeData, 0, 49, 32, 2, 2);
        //cartPositionChallenge.sites = new ArrayList<>(List.of(0));
        this.reflectBuilding(reflector, cartPositionChallenge, null);

        final LogicData moonGateData = LogicDataTables.getDataByName("MoonGate", 1);
        Building moonGate = new Building(9, moonGateData, 0, 64, 36, 2, 2);
        this.reflectBuilding(reflector, moonGate, null);

        final LogicData cartPositionConstructionData = LogicDataTables.getDataByName("CartPositionConstruction", 1);
        Building cartPositionConstruction = new Building(10, cartPositionConstructionData, 0, 59, 32, 4, 3);
        this.reflectBuilding(reflector, cartPositionConstruction, null);

        final LogicData clayPitData = LogicDataTables.getDataByName("ClayPit", 1);
        Building clayPit1 = new Building(11, clayPitData, 0, 41, 48, 4, 4);
        clayPit1.prod_ms = 14400000;
        this.reflectBuilding(reflector, clayPit1, null);

        final LogicData stoneMineData = LogicDataTables.getDataByName("StoneMine", 1);
        Building stoneMine1 = new Building(12, stoneMineData, 0, 50, 15, 4, 4);
        stoneMine1.prod_ms = 14400000;
        this.reflectBuilding(reflector, stoneMine1, null);

        Building stoneMine2 = new Building(13, stoneMineData, 0, 12, 54, 4, 4);
        stoneMine2.prod_ms = 14400000;
        this.reflectBuilding(reflector, stoneMine2, null);

        Building clayPit2 = new Building(14, clayPitData, 0, 17, 16, 4, 4);
        clayPit2.prod_ms = 14400000;
        this.reflectBuilding(reflector, clayPit2, null);

        final LogicData managedForestData = LogicDataTables.getDataByName("ManagedForest", 1);
        Building managedForest1 = new Building(15, managedForestData, 0, 27, 54, 5, 5);
        managedForest1.spawn_progress = new ArrayList<>(List.of(1));
        this.reflectBuilding(reflector, managedForest1, null);

        Building managedForest2 = new Building(16, managedForestData, 0, 12, 33, 5, 5);
        managedForest2.spawn_progress = new ArrayList<>(List.of(1));
        this.reflectBuilding(reflector, managedForest2, null);

        Building managedForest3 = new Building(17, managedForestData, 0, 36, 10, 5, 5);
        managedForest3.spawn_progress = new ArrayList<>(List.of(1));
        this.reflectBuilding(reflector, managedForest3, null);
        reflector.reflectExitArray();*/

        reflector.reflectInt(0, "obstaclesNextId", 0);
        reflector.reflectArray(0, "obstacles");

        /*final LogicData tradingAreaGroundData = LogicDataTables.getDataByName("TradingAreaGround", 5);
        Obstacle tradingAreaGround = new Obstacle(0, tradingAreaGroundData, 0, 55, 36, 12, 4);
        this.reflectObstacle(reflector, tradingAreaGround);

        final LogicData mushroomsFtueData = LogicDataTables.getDataByName("Mushrooms_ftue", 5);
        Obstacle mushroomsFtue1 = new Obstacle(1, mushroomsFtueData, 0, 48, 27, 1, 1);
        this.reflectObstacle(reflector, mushroomsFtue1);

        Obstacle mushroomsFtue2 = new Obstacle(2, mushroomsFtueData, 0, 46, 26, 1, 1);
        this.reflectObstacle(reflector, mushroomsFtue2);

        Obstacle mushroomsFtue3 = new Obstacle(3, mushroomsFtueData, 0, 47, 26, 1, 1);
        this.reflectObstacle(reflector, mushroomsFtue3);

        Obstacle mushroomsFtue4 = new Obstacle(4, mushroomsFtueData, 0, 47, 39, 1, 1);
        this.reflectObstacle(reflector, mushroomsFtue4);

        Obstacle mushroomsFtue5 = new Obstacle(5, mushroomsFtueData, 0, 46, 42, 1, 1);
        this.reflectObstacle(reflector, mushroomsFtue5);

        Obstacle mushroomsFtue6 = new Obstacle(6, mushroomsFtueData, 0, 46, 40, 1, 1);
        this.reflectObstacle(reflector, mushroomsFtue6);

        final LogicData berryClumpFtueData = LogicDataTables.getDataByName("BerryClump_ftue", 5);
        Obstacle berryClumpFtue1 = new Obstacle(7, berryClumpFtueData, 0, 45, 38, 2, 2);
        this.reflectObstacle(reflector, berryClumpFtue1);

        Obstacle berryClumpFtue2 = new Obstacle(8, berryClumpFtueData, 0, 47, 41, 2, 2);
        this.reflectObstacle(reflector, berryClumpFtue2);

        final LogicData largeClay1Ftue1Data = LogicDataTables.getDataByName("LargeClay1_ftue1", 5);
        Obstacle largeClay1Ftue1 = new Obstacle(9, largeClay1Ftue1Data, 0, 41, 44, 2, 2);
        this.reflectObstacle(reflector, largeClay1Ftue1);

        Obstacle largeClay1Ftue2 = new Obstacle(10, largeClay1Ftue1Data, 0, 44, 43, 2, 2);
        this.reflectObstacle(reflector, largeClay1Ftue2);
        reflector.reflectExitArray();*/

        reflector.reflectInt(0, "workersNextId", 0);
        reflector.reflectArray(0, "workers");
        /*final LogicData workerData = LogicDataTables.getDataByName("carolina_worker_01", 31);
        Worker worker1 = new Worker(0, workerData);
        worker1.hunger = 5000;
        this.reflectWorker(reflector, worker1);
        reflector.reflectExitArray();*/

        reflector.reflectInt(0, "itemsNextId", 0);
        reflector.reflectArray(0, "items");/* remember set 1
        reflector.reflectNextObject();
        reflector.reflectInt(0, "id", null);
        reflector.reflectInt(-100000, "data", 0);
        reflector.reflectExitObject();
        reflector.reflectExitArray()*/

        reflector.reflectInt(0, "challengesNextId", 0);
        reflector.reflectArray(0, "challenges");

        reflector.reflectInt(0, "boatsNextId", 0);
        reflector.reflectArray(0, "boats");

        reflector.reflectInt(0, "cartsNextId", 0);
        reflector.reflectArray(0, "carts");
        /*this.reflectCart(reflector, {id: 0, data: 600000});
        this.reflectCart(reflector, {id: 1, data: 600001});
        this.reflectCart(reflector, {id: 2, data: 600002});
        this.reflectCart(reflector, {id: 3, data: 600003});
        reflector.reflectExitArray();*/

        reflector.reflectRandom(new LogicRandom(1 + (int) Math.floor(Math.random() * 10)), "goRandom");

        reflector.reflectInt(0, "jobsNextId", 0);
        reflector.reflectArray(0, "jobs");
        /*reflector.reflectNextObject();
        reflector.reflectInt(100100001, "id", -1);
        reflector.reflectInt(0, "state", 0);
        reflector.reflectInt(0, "next", 0);
        //reflector.reflectReflectablePointerBase prof default: 0x20
        reflector.reflectInt(3200000, "prof", -1);
        reflector.reflectLong(1234567890, "create", 0);
        reflector.reflectInt(1, "type", 0); // 1 or 2; 2 = production building
        reflector.reflectInt(4, "block", 0);
        //reflector.reflectReflectablePointerBase inres default: 0x3
        reflector.reflectInt(300000, "inres", -1);
        reflector.reflectInt(1, "inrestype", 0);
        reflector.reflectInt(1, "inrescount", 0);
        reflector.reflectInt(1, "inresstock", 0);
        //reflector.reflectReflectablePointerBase harv default: 0x3
        reflector.reflectInt(300001, "harv", -1);
        reflector.reflectInt(1, "time", 0);
        reflector.reflectInt(1, "queuenum", 0);
        //reflector.reflectReflectableReferenceBase owner default: 0xffffffff
        //reflector.reflectReflectableReferenceBase item default: 0x3ec
        //reflector.reflectReflectableReferenceBase target default: 0xffffffff
        //reflector.reflectReflectableReferenceBase worker default: 0x3eb
        reflector.reflectBool(false, "paused", false);
        reflector.reflectBool(false, "resuming", false);
        reflector.reflectBool(false, "resumed", false);
        reflector.reflectBool(false, "resumeReady", false);
        reflector.reflectBool(true, "completed", false);
        reflector.reflectLong(1234567890, "state_begin", 0);
        //reflector.reflectReflectablePointerBase tech_d default: 0x24
        reflector.reflectInt(3600000, "tech_d", -1);
        //reflector.reflectReflectablePointerBase tool_d default: 0x2a
        reflector.reflectInt(4200000, "tool_d", -1);
        reflector.reflectInt(-1, "tool_l", -1);
        reflector.reflectInt(-1, "slot", -1);
        reflector.reflectExitObject();
        reflector.reflectExitArray();*/

        reflector.reflectInt(0, "sitesNextId", 0);
        reflector.reflectArray(0, "sites");
        /*reflector.reflectNextObject();
        reflector.reflectInt(0, "id", -1);
        //reflector.reflectReflectablePointerBase prof default: 0x20
        reflector.reflectInt(3200000, "prof", -1);
        reflector.reflectLong(1234567890, "create", 0);
        reflector.reflectInt(1, "type", 0);
        //reflector.reflectReflectablePointerBase harv default: 0x3
        reflector.reflectInt(300001, "harv", -1);
        reflector.reflectInt(1, "x", 0);
        reflector.reflectInt(1, "y", 0);
        reflector.reflectInt(1, "r", 0);
        reflector.reflectBool(false, "completed", false);
        //reflector.reflectReflectableReferenceBase "owner", -1);
        reflector.reflectInt(1, "owner", -1);
        //reflector.reflectReflectableReferenceBase "ownerC", -1);
        reflector.reflectInt(1, "ownerC", -1);
        reflector.reflectReflectableReferenceArrayInternal(new ArrayList<>(), new ArrayList<>(), "j", 1013);
        reflector.reflectReflectableReferenceArrayInternal(new ArrayList<>(), new ArrayList<>(), "w", 1003);
        reflector.reflectReflectableReferenceArrayInternal(new ArrayList<>(), new ArrayList<>(), "t", 1002);
        reflector.reflectInt(5, "maxw", 0);
        reflector.reflectInt(5, "maxr", 0);
        reflector.reflectInt(3, "prevr", 0);
        reflector.reflectBool(false, "walkedTo", false);
        reflector.reflectBool(false, "locked", false);
        reflector.reflectInt(-1, "qid", -1);
        reflector.reflectExitObject();
        reflector.reflectExitArray();*/

        // sub_33E848
        reflector.reflectArray(0, "instances");
        /*reflector.reflectNextObject();
        reflector.reflectExitObject();
        reflector.reflectExitArray();*/

        // sub_6042D0
        //reflector.reflectObject("offerManager");
        //reflector.reflectExitObject();

        // sub_AC87D8
        reflector.reflectObject("techTree");
        reflector.reflectArray(0, "progress");
        reflector.reflectArray(0, "completed");
        reflector.reflectArray(0, "notif");
        reflector.reflectInt(0, "kpoints", 0);
        reflector.reflectExitObject();

        // if (a4 & 1) != 0
        // sub_8E9EDC
        reflector.reflectArray(0, "events");

        // wnotes 1004
        // worker notes?
        reflector.reflectArray(0, "wnotes");/*
        reflector.reflectNextObject();
        reflector.reflectLong(1, "home", 0);
        reflector.reflectBool(false, "res", false);
        reflector.reflectInt(0, "cdata", 0);
        reflector.reflectExitObject();
        reflector.reflectExitArray();*/

        reflector.reflectLong(0, "boost_timer", 0);
        reflector.reflectBool(false, "boost_pause", false);
        reflector.reflectLong(0, "boosts_regen", 0);
        reflector.reflectLong(0, "boosts_spent", 0);
        reflector.reflectInt(0, "boost_fills", 0);
        reflector.reflectInt(0, "last_alliance_level", 1);

        // mail manager

        reflector.reflectInt(0, "leave_reason", 0);
        reflector.reflectIntArray(new ArrayList<>(), "challenge_seen");
        reflector.reflectIntArray(new ArrayList<>(), "challenge_page_seen");
        reflector.reflectArray(0, "respawnCycles");
        reflector.reflectRandom(new LogicRandom(1 + (int) Math.floor(Math.random() * 10)), "respawnRandom");
        reflector.reflectRandom(new LogicRandom(1 + (int) Math.floor(Math.random() * 10)), "mapRandom");
        reflector.reflectRandom(new LogicRandom(1 + (int) Math.floor(Math.random() * 10)), "workerRandom");
        reflector.reflectRandom(new LogicRandom(1 + (int) Math.floor(Math.random() * 10)), "lvlRandom");
        reflector.reflectBool(false, "on_strike", false);
        reflector.reflectBool(false, "joined_nation", false);
        reflector.reflectInt(0, "own_act_c", 0);

        reflector.reflectBool(false, "help_opened", false);
        reflector.reflectBool(false, "map_visited", false);
        reflector.reflectBool(false, "time_estimation_seen", false);
        reflector.reflectBool(false, "photo_mode_seen", false);

        // sub_4BCCB0
        /*reflector.reflectObject("questMan");
        reflector.reflectArray(0, "qarr");
        reflector.reflectRandom(new LogicRandom(1 + Math.floor(Math.random() * 10)), "random");
        reflector.reflectInt(1, "qid", 1);
        reflector.reflectExitObject();
        reflector.reflectObject("cycle");
        reflector.reflectInt(34, "data", 34);
        reflector.reflectInt(0, "id", 0);
        reflector.reflectInt(0, "cd", 0);
        reflector.reflectInt(0, "is", 0);
        reflector.reflectInt(0, "cs", 0);
        reflector.reflectInt(0, "ii", 0);
        reflector.reflectInt(0, "ci", 0);
        reflector.reflectInt(0, "t ", 0);
        reflector.reflectBool(false, "l", false);
        //reflector.reflectReflectablePointerBase(100000, "p", -1);
        reflector.reflectInt(0, "ntt", 0);
        reflector.reflectExitObject()*/

        // sub_9734D8
        reflector.reflectObject("toolInv");
        reflector.reflectArray(0, "tools");
        reflector.reflectRandom(new LogicRandom(4), "random"); // todo
        reflector.reflectInt(30, "cap", 30);
        reflector.reflectExitObject();

        //sub_3C36A0
        reflector.reflectObject("reputation_manager");
        reflector.reflectArray(0, "claimed");
        reflector.reflectArray(0, "income");
        reflector.reflectInt(0, "income_cnt", 0);
        reflector.reflectInt(0, "lsr", 0);
        reflector.reflectInt(0, "mlmr", 0);
        reflector.reflectExitObject();

        //sub_4460F8
        reflector.reflectObject("missionManager");
        reflector.reflectString("", "mn", "");
        reflector.reflectInt(0, "s", 0);
        reflector.reflectBool(false, "r", false);
        reflector.reflectIntArray(new ArrayList<>(List.of(1, 2, 3, 4)), "et");
        reflector.reflectArray(0, "ed");
        reflector.reflectIntArray(new ArrayList<>(), "ev");
        reflector.reflectExitObject();

        //sub_927EB4
        /*reflector.reflectObject("ttphelp");
        // idk what this does/is for
        reflector.reflectExitObject()*/

        // LogicJsonOutReflector::fixReferences

        reflector.reflectInt(3, "boat_energy", 3);
        reflector.reflectInt(0, "boat_energy_reg", 0);
        reflector.reflectInt(3, "chall_energy", 3);
        reflector.reflectInt(0, "chall_energy_reg", 0);
        reflector.reflectInt(3, "constr_energy", 3);
        reflector.reflectInt(0, "constr_energy_reg", 0);
        reflector.reflectInt(0, "move_energy", 0);
        reflector.reflectInt(0, "move_energy_reg", 0);
        reflector.reflectArray(0, "known");
        // ^ if 0 goto LABEL_51

        final boolean playerHasJoinedValley = false; // temp for now
        if (playerHasJoinedValley) {
            // sub_3A6DFC
            reflector.reflectObject("nation");
            reflector.reflectLong(0, "ff_lock", 0);
            reflector.reflectInt(11, "version", 0);
            reflector.reflectObject("time");
            // sub_82D054
            reflector.reflectLong((long) Math.floor(System.currentTimeMillis() / 1000), "tick", 0);
            reflector.reflectExitObject();
            reflector.reflectLong(0, "offset_time", 0);
            // sub_868744
            reflector.reflectLong(1, "id", 0);
            reflector.reflectLong(0, "createdTime", 0);
            reflector.reflectInt(0, "badgeInfo", 0);
            reflector.reflectInt(0, "expLevel", 0);
            reflector.reflectInt(0, "expPoints", 0);
            reflector.reflectInt(0, "challengeScore", 0);
            reflector.reflectString("nation name", "name", "");
            reflector.reflectInt(1, "memberCount", 0);
            reflector.reflectInt(10, "maxMemberCount", 0);
            reflector.reflectInt(0, "castleLevel", 0);
            reflector.reflectInt(0, "monumentLevel", 0);
            reflector.reflectInt(0, "lastMemberJoinedTick", 0);
            reflector.reflectInt(1, "preferredLanguageId", 0);
            reflector.reflectString("description lol", "desc", "");
            reflector.reflectInt(1, "minLevel", 0);
            reflector.reflectInt(1, "minRep", 0);
            reflector.reflectInt(1, "type", 0);
            reflector.reflectInt(1, "createType", 0);
            reflector.reflectInt(1, "accessType", 0);
            reflector.reflectInt(1, "matchType", 1);
            reflector.reflectString("English", "chatLocale", "");
            reflector.reflectArray(0, "tags");
            // ^ if 0 return

            reflector.reflectInt(1, "rand_index", 0);
            reflector.reflectInt(1, "rand_gen", 0);
            // members 1005
            reflector.reflectInt(0, "vote_c", 0);
            // votes 1200
            reflector.reflectArray(0, "perks");
            // ^ if 0 goto LABEL_34
            //reflector.reflectInt(0, "perks_end", 0);
            //reflector.reflectArray(0, "perks_end") // LogicLongArray
            // object techTree
            reflector.reflectInt(0, "request_id", 0);
            // request 1007
            //reflector.reflectObject("objects");
            // TODO
            //reflector.reflectExitObject();
            // Dynamic reflectNextReflectable (a1 + 31) + 24
            // log 1010
            reflector.reflectInt(0, "nlog", 0);
            reflector.reflectInt(0, "colorIndex", 0);
            // trel 1001
            reflector.reflectExitObject();
        }
        reflector.reflectArray(1, "ntfs");
        reflector.reflectNextObject();
        reflector.reflectInt(0, "gid", 0);
        reflector.reflectBool(false, "e", false);
        reflector.reflectInt(0, "ev", 0);
        reflector.reflectLong(0, "tck", 0);
        reflector.reflectLong(0, "nid", 0);
        reflector.reflectExitObject();
        reflector.reflectExitArray();
        // ^ if 0 goto LABEL_106

        // sub_69FF44

        reflector.reflectInt(1, "ntf_chat_pref", 1);
        reflector.reflectBool(true, "ntf_valley", true);
        reflector.reflectBool(true, "ntf_village", true);

        // TODO: sub_3D11B0
        // Array (a1 + 696) + 12

        reflector.reflectIntArray(new ArrayList<>(List.of(0)), "ftue_events");
        reflector.reflectInt(0, "valley_tasks", 0);

        // TODO: sub_BB2548
        reflector.reflectArray(0, "animals");/*
        reflector.reflectNextObject();
        reflector.reflectInt(34, "data", 34);
        reflector.reflectInt(0, "home_id", 0);
        reflector.reflectInt(0, "animal_id", 0);
        reflector.reflectInt("", "name", "");
        reflector.reflectExitObject();
        reflector.reflectExitArray()*/
        // TODO: sub_B17594
        reflector.reflectArray(0, "ures");
        // int d -1
        // long c 0
        // TODO: sub_B17594
        reflector.reflectArray(0, "purchd_prod_bldns");

        reflector.reflectObject("eventManager");
        // sub_5700FC
        reflector.reflectArray(0, "upcoming");
        reflector.reflectArray(0, "active");
        reflector.reflectArray(0, "activeTransientEvents");
        reflector.reflectInt(0, "pendingChronosOfferId", 0);
        reflector.reflectObject("purchaseCounts");
        reflector.reflectIntArray(new ArrayList<>(), "ids");
        reflector.reflectIntArray(new ArrayList<>(), "values");
        reflector.reflectExitObject();
        reflector.reflectObject("seenActiveEventIds");
        reflector.reflectIntArray(new ArrayList<>(), "ids");
        reflector.reflectIntArray(new ArrayList<>(), "values");
        reflector.reflectExitObject();
        reflector.reflectExitObject();
        /* reflector.reflectObject("history");
        // past_members
        reflector.reflectExitObject()*/
        reflector.reflectInt(0, "known_pc", 0);
        reflector.reflectLong(1, "ch_hash", 0); // TODO

        return reflector;
    }

    public class Base {
        public int id = -1;
        public LogicData data = null;
        public int lvl = 0;
        public int x = 0;
        public int y = 0;
        public int lx = 0;
        public int ly = 0;

        public Base(int id, LogicData data, int lvl, int x, int y, int lx, int ly) {
            this.id = id;
            this.data = data;
            this.lvl = lvl;
            this.x = x;
            this.y = y;
            this.lx = lx;
            this.ly = ly;
        }
    }

    public class Building extends Base {
        public ArrayList<Integer> t = null;
        public ArrayList<Integer> c = null;
        public ArrayList<Integer> queue = null;

        public ArrayList<Integer> m_workers = new ArrayList<>();
        public int state = 0;
        public ArrayList<Integer> sites = new ArrayList<>();
        public int orientation = 0;
        public int roofc = 0;
        public boolean stored = false;

        public long prod_ms = 0;
        public ArrayList<Integer> spawn_progress = null;

        public Building(int id, LogicData data, int lvl, int x, int y, int lx, int ly) {
            super(id, data, lvl, x, y, lx, ly);
        }
    }

    public void reflectBuilding(LogicJSONOutReflector reflector, Building data, Object stored) {
        reflector.reflectNextObject();
        reflector.reflectInt(data.id, "id", -1);
        reflector.reflectReflectablePointerBase(data.data, "data", 0);
        reflector.reflectInt(data.lvl, "lvl", 0);
        reflector.reflectInt(data.x, "x", 0);
        reflector.reflectInt(data.y, "y", 0);
        reflector.reflectInt(data.lx, "lx", 0);
        reflector.reflectInt(data.ly, "ly", 0);
        if (data.data.getInstanceId() == 3 || data.data.getInstanceId() == 28) {
            reflector.reflectIntArray(data.spawn_progress, "spawn_progress");
        } else if (data.data.getInstanceId() == 14
                || data.data.getInstanceId() == 7
                || data.data.getInstanceId() == 10) {
            reflector.reflectLong(data.prod_ms, "prod_ms", 0);
            reflector.reflectInt(0, "auto_n", 0);
            reflector.reflectInt(1, "m_numBatchesProduced", 0);
            reflector.reflectInt(1, "m_maxBatchesProducable", 0);
        } else if (data.data.getInstanceId() == 2) {
            reflector.reflectIntArray(new ArrayList<>(List.of(0)), "workers");
            reflector.reflectIntArray(new ArrayList<>(), "new_workers");
        } else if (data.data.getInstanceId() == 15) {
            // optional object in
            /*reflector.reflectObject("TaskP");
            reflector.reflectExitObject()*/
        } else if (data.data.getInstanceId() == 0 ||
                data.data.getInstanceId() == 1) {
            if (reflector.reflectArray(data.t.size(), "t") != 0) { // item id
                for (int i : data.t) {
                    // LogicReflectable o = new LogicResource(i);
                    // reflector.reflectNextReflectablePointer(o, 3);
                    reflector.reflectNextInt(300000 + i);
                }
                reflector.reflectExitArray();
            }
            reflector.reflectIntArray(data.c, "c"); // count
            reflector.reflectReflectableReferenceArrayInternal(data.queue, new ArrayList<>(), "queue", 1003);
        }
        if (stored != null) {
            reflector.reflectBool(false, "auto", false);
            reflector.reflectBool(true, "man", false); // TODO CHECL ME
            reflector.reflectArray(0, "t");
            reflector.reflectIntArray(new ArrayList<>(), "c");
            reflector.reflectIntArray(new ArrayList<>(), "n");
        }
        reflector.reflectReflectableReferenceArrayInternal(data.m_workers, new ArrayList<>(), "m_workers", -1);
        tempRef(reflector, 0,0 ,0);
        reflector.reflectInt(data.state, "state", 0);
        reflector.reflectIntArray(data.sites, "sites");
        reflector.reflectInt(data.orientation, "orientation", 0);
        reflector.reflectInt(data.roofc, "roofc", 0); // ..colour?
        reflector.reflectBool(data.stored, "stored", false);
        // pointer base skin
        reflector.reflectExitObject();
    }

    public class Obstacle extends Base {
        public long clear_t = -2;
        public long timer_g = -2;
        public int grow_t = 0;
        public boolean harv_p = false;
        public int harv = 0;
        public int fade = 0;
        public ArrayList<Integer> harv_l = new ArrayList<>();
        public int qid = -1;

        public Obstacle(int id, LogicData data, int lvl, int x, int y, int lx, int ly) {
            super(id, data, lvl, x, y, lx, ly);
        }
    }

    public void reflectObstacle(LogicJSONOutReflector reflector, Obstacle data) {
        reflector.reflectNextObject();
        reflector.reflectInt(data.id, "id", -1);
        reflector.reflectReflectablePointerBase(data.data, "data", -1);
        reflector.reflectInt(data.lvl, "lvl", 0);
        reflector.reflectInt(data.x, "x", 0);
        reflector.reflectInt(data.y, "y", 0);
        reflector.reflectInt(data.lx, "lx", 0);
        reflector.reflectInt(data.ly, "ly", 0);
        reflector.reflectLong(data.clear_t, "clear_t", -2);
        reflector.reflectLong(data.timer_g, "timer_g", -2);
        reflector.reflectInt(data.grow_t, "grow_t", 0);
        reflector.reflectBool(data.harv_p, "harv_p", false);
        reflector.reflectInt(data.harv, "harv", 0);
        reflector.reflectInt(data.fade, "fade", 0);
        reflector.reflectIntArray(data.harv_l, "harv_l");
        reflector.reflectInt(data.qid, "qid", -1);
        reflector.reflectExitObject();
    }

    public class Worker extends Base {
        public int nameIdx = 0;
        String customName = "";
        int xp = 0;
        boolean lvl_claim = false;
        int prof = 3200000; // TODO
        int prof_a = 3200000;
        long join = 0;
        int hunger = 0;
        int hunger_max = 10000;
        int eat = 0;
        int sleep_t = 0;
        boolean at_sleep = false;
        int reason = 0;
        int targ_x = -1;
        int targ_y = -1;
        long awayv = 0;
        int away = 0;
        int awayt = 0;
        long visit = 0;
        int visitw = 0;
        boolean visitf = false;
        ArrayList<Integer> spclevel = new ArrayList<>();
        ArrayList<Integer> spcxp = new ArrayList<>();
        int cresn = 0;
        int skinv = 0;
        int qid = -1;
        int hire = 0;
        int hires = 0;

        public Worker(int id, LogicData data) {
            super(id, data, 0, 0, 0, 0, 0);
        }
    }

    public void reflectWorker(LogicJSONOutReflector reflector, Worker data) {
        reflector.reflectNextObject();
        reflector.reflectInt(data.id, "id", -1);
        reflector.reflectReflectablePointerBase(data.data, "data", -1);
        reflector.reflectInt(0, "lvl", 0);
        reflector.reflectInt(0, "x", 0);
        reflector.reflectInt(0, "y", 0);
        reflector.reflectInt(0, "lx", 0);
        reflector.reflectInt(0, "ly", 0);
        //reflector.reflectNextReflectable(new LogicDataSlot(), 1001);
        reflector.reflectInt(data.nameIdx, "nameIdx", 0);
        reflector.reflectString(data.customName, "customName", "");
        reflector.reflectInt(data.xp, "xp", 0);
        reflector.reflectBool(data.lvl_claim, "lvl_claim", false);
        // pointer base prof
        reflector.reflectInt(3200000, "prof", 32);
        reflector.reflectInt(3200000, "prof_a", 32);
        // pointer base prof_a
        reflector.reflectLong(data.join, "join", 0);
        reflector.reflectInt(data.hunger, "hunger", 0);
        reflector.reflectInt(data.hunger_max, "hunger_max", 10000);
        reflector.reflectInt(data.eat, "eat", 0);
        reflector.reflectInt(data.sleep_t, "sleep_t", 0);
        reflector.reflectBool(data.at_sleep, "at_sleep", false);
        // +344LL move
        // +344LL visit_object
        reflector.reflectInt(data.reason, "reason", 0);
        reflector.reflectInt(data.targ_x, "targ_x", -1);
        reflector.reflectInt(data.targ_y, "targ_y", -1);
        //reflector.reflectObject("movementSystem");
        // sub_A6DFFC
        //reflector.reflectExitObject();
        reflector.reflectArray(0, "tools2");
        reflector.reflectLong(data.awayv, "awayv", 0);
        reflector.reflectInt(data.away, "away", 0);
        reflector.reflectInt(data.awayt, "awayt", 0);
        reflector.reflectLong(data.visit, "visit", 0);
        reflector.reflectInt(data.visitw, "visitw", 0);
        reflector.reflectBool(data.visitf, "visitf", false);
        // pointer base cdata
        reflector.reflectIntArray(data.spclevel, "spclevel");
        reflector.reflectIntArray(data.spcxp, "spcxp");
        // pointer base cspc
        // pointer base cres - collected resource
        reflector.reflectInt(data.cresn, "cresn", 0); // collected resource number
        // pointer base skin
        // pointer base skin2
        reflector.reflectInt(data.skinv, "skinv", 0);
        reflector.reflectInt(data.qid, "qid", -1);
        reflector.reflectInt(data.hire, "hire", 0);
        reflector.reflectInt(data.hires, "hires", 0);
        // +344LL hangout
        reflector.reflectExitObject();
    }

    private void tempRef(LogicJSONOutReflector reflector, int challV, int boatV, int cartV) {
        System.out.println("A");
        LogicReflectableReferenceBase chall = new LogicReflectableReferenceBase(100500000 + challV);
        reflector.reflectReflectableReferenceBase(chall, "chall", 1005);
        System.out.println("B");
        LogicReflectableReferenceBase boat = new LogicReflectableReferenceBase(100600000 + boatV);
        reflector.reflectReflectableReferenceBase(boat, "boat", 1006);
        System.out.println("C");
        LogicReflectableReferenceBase cart = new LogicReflectableReferenceBase(100700000 + cartV);
        reflector.reflectReflectableReferenceBase(cart, "cart", 1007);
        System.out.println("D");
    }

    @Override
    public int getMessageType() {
        return 24548;
    }
}
