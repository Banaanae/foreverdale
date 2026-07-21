package com.banaanae.foreverdale.logic.containers;

import com.banaanae.foreverdale.logic.component.LogicResourceStorageComponent;
import com.banaanae.foreverdale.logic.data.LogicData;
import com.banaanae.foreverdale.logic.data.LogicDataTables;
import com.banaanae.foreverdale.logic.data.TablesData.LogicResourceData;
import com.banaanae.foreverdale.logic.reflectable.LogicBuilding;
import com.banaanae.foreverdale.logic.reflectable.LogicGameObjectManager;
import com.banaanae.foreverdale.titan.random.LogicRandom;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

import java.util.Map;

public class LogicScene {
    LogicGameObjectManager objMan;

    public LogicScene() {
        objMan = new LogicGameObjectManager(1001, 7);
        objMan.initGameObjectContainers();
        initDefaultObjects();
    }

    public void reflect(LogicReflector reflector) {
        objMan.reflect(reflector);
    }

    public void initDefaultObjects() {
        LogicBuilding townhall = new LogicBuilding();
        LogicData townhallData = LogicDataTables.getDataByName("Town Hall", 1);
        townhall.init(townhallData);
        // TODO:
        townhall.addComponent(new LogicResourceStorageComponent(townhall));
        LogicResourceStorageComponent rsc = (LogicResourceStorageComponent) townhall.components.get(1);
        rsc.storedResources.putAll(Map.of(
                (LogicResourceData) LogicDataTables.getDataByName("Food", 3), 5,
                (LogicResourceData) LogicDataTables.getDataByName("Coins", 3), 350
        ));
        objMan.addGameObject(townhall, -1);

        /*final LogicData fountainData = LogicDataTables.getDataByName("Fountain", 1);
        Building fountain = new Building(1, fountainData, 0, 40, 23, 3, 3);
        fountain.state = 1;
        fountain.prod_ms = 14400000;
        objMan.addGameObject(fountain, -1);

        final LogicData houseData = LogicDataTables.getDataByName("House", 1);
        Building house = new Building(2, houseData, 0, 38, 29, 2, 2);
        objMan.addGameObject(house, -1);

        final LogicData woodStorageData = LogicDataTables.getDataByName("WoodStorage", 1);
        Building woodStorage = new Building(3, woodStorageData, 0, 39, 39, 2, 2);
        woodStorage.t = new ArrayList<>(List.of(3));
        woodStorage.c = new ArrayList<>(List.of(2));
        woodStorage.queue = new ArrayList<>();
        objMan.addGameObject(woodStorage, -1);

        final LogicData pumpkinFieldData = LogicDataTables.getDataByName("PumpkinField", 1);
        Building pumpkinField = new Building(4, pumpkinFieldData, 0, 38, 33, 4, 4);
        pumpkinField.spawn_progress = new ArrayList<>(List.of(1));
        objMan.addGameObject(pumpkinField, -1);

        final LogicData villageTraderData = LogicDataTables.getDataByName("VillageTrader", 1);
        Building villageTrader = new Building(5, villageTraderData, 0, 52, 38, 2, 2);
        objMan.addGameObject(villageTrader, -1);

        final LogicData cartPositionVillageData = LogicDataTables.getDataByName("CartPositionVillage", 1);
        Building cartPositionVillage = new Building(6, cartPositionVillageData, 0, 58, 39, 2, 2);
        objMan.addGameObject(cartPositionVillage, -1);

        final LogicData cartPositionNationData = LogicDataTables.getDataByName("CartPositionNation", 1);
        Building cartPositionNation = new Building(7, cartPositionNationData, 0, 53, 32, 4, 3);
        //cartPositionNation.sites = new ArrayList<>(List.of(0));
        objMan.addGameObject(cartPositionNation, -1);

        final LogicData cartPositionChallengeData = LogicDataTables.getDataByName("CartPositionChallenge", 1);
        Building cartPositionChallenge = new Building(8, cartPositionChallengeData, 0, 49, 32, 2, 2);
        //cartPositionChallenge.sites = new ArrayList<>(List.of(0));
        objMan.addGameObject(cartPositionChallenge, -1);

        final LogicData moonGateData = LogicDataTables.getDataByName("MoonGate", 1);
        Building moonGate = new Building(9, moonGateData, 0, 64, 36, 2, 2);
        objMan.addGameObject(moonGate, -1);

        final LogicData cartPositionConstructionData = LogicDataTables.getDataByName("CartPositionConstruction", 1);
        Building cartPositionConstruction = new Building(10, cartPositionConstructionData, 0, 59, 32, 4, 3);
        objMan.addGameObject(cartPositionConstruction, -1);

        final LogicData clayPitData = LogicDataTables.getDataByName("ClayPit", 1);
        Building clayPit1 = new Building(11, clayPitData, 0, 41, 48, 4, 4);
        clayPit1.prod_ms = 14400000;
        objMan.addGameObject(clayPit1, -1);

        final LogicData stoneMineData = LogicDataTables.getDataByName("StoneMine", 1);
        Building stoneMine1 = new Building(12, stoneMineData, 0, 50, 15, 4, 4);
        stoneMine1.prod_ms = 14400000;
        objMan.addGameObject(stoneMine1, -1);

        Building stoneMine2 = new Building(13, stoneMineData, 0, 12, 54, 4, 4);
        stoneMine2.prod_ms = 14400000;
        objMan.addGameObject(stoneMine2, -1);

        Building clayPit2 = new Building(14, clayPitData, 0, 17, 16, 4, 4);
        clayPit2.prod_ms = 14400000;
        objMan.addGameObject(clayPit2, -1);

        final LogicData managedForestData = LogicDataTables.getDataByName("ManagedForest", 1);
        Building managedForest1 = new Building(15, managedForestData, 0, 27, 54, 5, 5);
        managedForest1.spawn_progress = new ArrayList<>(List.of(1));
        objMan.addGameObject(managedForest1, -1);

        Building managedForest2 = new Building(16, managedForestData, 0, 12, 33, 5, 5);
        managedForest2.spawn_progress = new ArrayList<>(List.of(1));
        objMan.addGameObject(managedForest2, -1);

        Building managedForest3 = new Building(17, managedForestData, 0, 36, 10, 5, 5);
        managedForest3.spawn_progress = new ArrayList<>(List.of(1));
        objMan.addGameObject(managedForest3, -1);

        //reflector.reflectInt(0, "buildingsNextId", 0);
        //reflector.reflectArray(0, "buildings");

        /*final LogicData townHallData = LogicDataTables.getDataByName("Town Hall", 1);
        Building townHall = new Building(0, townHallData, 0, 33, 33, 4, 4);
        townHall.t = new ArrayList<>(List.of(0, 26, 22, 1, 20, 23, 7, 8, 11, 24, 25, 27, 30, 31, 65, 33, 34, 35, 36, 65, 66, 67, 68, 78, 80, 83, 84, 85, 86, 87, 88, 89, 90, 91, 92, 93, 94, 95));
        townHall.c = new ArrayList<>(List.of(5, 0, 2, 250, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0));
        townHall.queue = new ArrayList<>();
        objMan.addGameObject(townHall, -1);

        final LogicData fountainData = LogicDataTables.getDataByName("Fountain", 1);
        Building fountain = new Building(1, fountainData, 0, 40, 23, 3, 3);
        fountain.state = 1;
        fountain.prod_ms = 14400000;
        objMan.addGameObject(fountain, -1);

        final LogicData houseData = LogicDataTables.getDataByName("House", 1);
        Building house = new Building(2, houseData, 0, 38, 29, 2, 2);
        objMan.addGameObject(house, -1);

        final LogicData woodStorageData = LogicDataTables.getDataByName("WoodStorage", 1);
        Building woodStorage = new Building(3, woodStorageData, 0, 39, 39, 2, 2);
        woodStorage.t = new ArrayList<>(List.of(3));
        woodStorage.c = new ArrayList<>(List.of(2));
        woodStorage.queue = new ArrayList<>();
        objMan.addGameObject(woodStorage, -1);

        final LogicData pumpkinFieldData = LogicDataTables.getDataByName("PumpkinField", 1);
        Building pumpkinField = new Building(4, pumpkinFieldData, 0, 38, 33, 4, 4);
        pumpkinField.spawn_progress = new ArrayList<>(List.of(1));
        objMan.addGameObject(pumpkinField, -1);

        final LogicData villageTraderData = LogicDataTables.getDataByName("VillageTrader", 1);
        Building villageTrader = new Building(5, villageTraderData, 0, 52, 38, 2, 2);
        objMan.addGameObject(villageTrader, -1);

        final LogicData cartPositionVillageData = LogicDataTables.getDataByName("CartPositionVillage", 1);
        Building cartPositionVillage = new Building(6, cartPositionVillageData, 0, 58, 39, 2, 2);
        objMan.addGameObject(cartPositionVillage, -1);

        final LogicData cartPositionNationData = LogicDataTables.getDataByName("CartPositionNation", 1);
        Building cartPositionNation = new Building(7, cartPositionNationData, 0, 53, 32, 4, 3);
        //cartPositionNation.sites = new ArrayList<>(List.of(0));
        objMan.addGameObject(cartPositionNation, -1);

        final LogicData cartPositionChallengeData = LogicDataTables.getDataByName("CartPositionChallenge", 1);
        Building cartPositionChallenge = new Building(8, cartPositionChallengeData, 0, 49, 32, 2, 2);
        //cartPositionChallenge.sites = new ArrayList<>(List.of(0));
        objMan.addGameObject(cartPositionChallenge, -1);

        final LogicData moonGateData = LogicDataTables.getDataByName("MoonGate", 1);
        Building moonGate = new Building(9, moonGateData, 0, 64, 36, 2, 2);
        objMan.addGameObject(moonGate, -1);

        final LogicData cartPositionConstructionData = LogicDataTables.getDataByName("CartPositionConstruction", 1);
        Building cartPositionConstruction = new Building(10, cartPositionConstructionData, 0, 59, 32, 4, 3);
        objMan.addGameObject(cartPositionConstruction, -1);

        final LogicData clayPitData = LogicDataTables.getDataByName("ClayPit", 1);
        Building clayPit1 = new Building(11, clayPitData, 0, 41, 48, 4, 4);
        clayPit1.prod_ms = 14400000;
        objMan.addGameObject(clayPit1, -1);

        final LogicData stoneMineData = LogicDataTables.getDataByName("StoneMine", 1);
        Building stoneMine1 = new Building(12, stoneMineData, 0, 50, 15, 4, 4);
        stoneMine1.prod_ms = 14400000;
        objMan.addGameObject(stoneMine1, -1);

        Building stoneMine2 = new Building(13, stoneMineData, 0, 12, 54, 4, 4);
        stoneMine2.prod_ms = 14400000;
        objMan.addGameObject(stoneMine2, -1);

        Building clayPit2 = new Building(14, clayPitData, 0, 17, 16, 4, 4);
        clayPit2.prod_ms = 14400000;
        objMan.addGameObject(clayPit2, -1);

        final LogicData managedForestData = LogicDataTables.getDataByName("ManagedForest", 1);
        Building managedForest1 = new Building(15, managedForestData, 0, 27, 54, 5, 5);
        managedForest1.spawn_progress = new ArrayList<>(List.of(1));
        objMan.addGameObject(managedForest1, -1);

        Building managedForest2 = new Building(16, managedForestData, 0, 12, 33, 5, 5);
        managedForest2.spawn_progress = new ArrayList<>(List.of(1));
        objMan.addGameObject(managedForest2, -1);

        Building managedForest3 = new Building(17, managedForestData, 0, 36, 10, 5, 5);
        managedForest3.spawn_progress = new ArrayList<>(List.of(1));
        objMan.addGameObject(managedForest3, -1);
        reflector.reflectExitArray();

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
        reflector.reflectExitArray();

        reflector.reflectInt(0, "workersNextId", 0);
        reflector.reflectArray(0, "workers");
        LogicData workerData = LogicDataTables.getDataByName("carolina_worker_01", 31);
        Worker worker1 = new Worker(0, workerData);
        worker1.hunger = 5000;
        this.reflectWorker(reflector, worker1);
        reflector.reflectExitArray();

        //reflector.reflectInt(0, "itemsNextId", 0);
        //reflector.reflectArray(0, "items");
        // remember set 1
        reflector.reflectNextObject();
        reflector.reflectInt(0, "id", null);
        reflector.reflectInt(-100000, "data", 0);
        reflector.reflectExitObject();
        reflector.reflectExitArray()

        //reflector.reflectInt(0, "challengesNextId", 0);
        //reflector.reflectArray(0, "challenges");

        //reflector.reflectInt(0, "boatsNextId", 0);
        //reflector.reflectArray(0, "boats");

        //reflector.reflectInt(0, "cartsNextId", 0);
        //reflector.reflectArray(0, "carts");
        /*this.reflectCart(reflector, {id: 0, data: 600000});
        this.reflectCart(reflector, {id: 1, data: 600001});
        this.reflectCart(reflector, {id: 2, data: 600002});
        this.reflectCart(reflector, {id: 3, data: 600003});
        reflector.reflectExitArray();*/

        //reflector.reflectRandom(new LogicRandom(1 + (int) Math.floor(Math.random() * 10)), "goRandom");

        //reflector.reflectInt(0, "jobsNextId", 0);
        //reflector.reflectArray(0, "jobs");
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

        //reflector.reflectInt(0, "sitesNextId", 0);
        //reflector.reflectArray(0, "sites");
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
    }
}
