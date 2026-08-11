package com.banaanae.foreverdale.logic.containers;

import com.banaanae.foreverdale.database.managers.BuildingsManager;
import com.banaanae.foreverdale.database.managers.GameObjectsManager;
import com.banaanae.foreverdale.logic.LogicGameDefines;
import com.banaanae.foreverdale.logic.component.LogicResidenceComponent;
import com.banaanae.foreverdale.logic.component.LogicResourceStorageComponent;
import com.banaanae.foreverdale.logic.data.LogicData;
import com.banaanae.foreverdale.logic.data.LogicDataTables;
import com.banaanae.foreverdale.logic.data.TablesData.LogicResourceData;
import com.banaanae.foreverdale.logic.reflectable.*;
import com.banaanae.foreverdale.logic.reflectable.scene.LogicBuilding;
import com.banaanae.foreverdale.logic.reflectable.scene.LogicCart;
import com.banaanae.foreverdale.logic.reflectable.scene.LogicObstacle;
import com.banaanae.foreverdale.logic.reflectable.scene.LogicWorker;
import com.banaanae.foreverdale.titan.reflectable.LogicReflectable;
import com.banaanae.foreverdale.titan.reflectable.LogicReflectableContainerBase;
import com.banaanae.foreverdale.titan.reflectable.LogicReflectableReferenceBase;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Map;

public class LogicScene {
    LogicGameObjectManager objMan;
    long accountId;

    public LogicScene(long accountId) {
        this.accountId = accountId;

        objMan = new LogicGameObjectManager(1001, 7);
        objMan.initGameObjectContainers();
        if (!GameObjectsManager.hasGameObjects(accountId)) {
            try {
                initDefaultObjects();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        } else {
            loadObjects();
        }
    }

    public void reflect(LogicReflector reflector) {
        objMan.reflect(reflector);
        LogicReflectableContainerBase a = new LogicReflectableContainerBase(1014, "sites");
        // LogicSite s = new LogicSite();
        // a.add(s);
        a.reflect(reflector);
        LogicReflectableContainerBase b = new LogicReflectableContainerBase(1013, "jobs");
        // LogicJob j = new LogicJob();
        // b.add(j);
        b.reflect(reflector);
    }

    public void initDefaultObjects() throws SQLException {
        int TILE_SIZE = LogicGameDefines.TILE_SIZE;

        LogicBuilding townhall = new LogicBuilding();
        LogicData townhallData = LogicDataTables.getDataByName("Town Hall", 1);
        townhall.init(townhallData);
        townhall.setPositionXY(33 * TILE_SIZE, 33 * TILE_SIZE);
        LogicResourceStorageComponent rsc = (LogicResourceStorageComponent) townhall.components.get(1);
        rsc.storedResources.putAll(Map.of(
                (LogicResourceData) LogicDataTables.getDataByName("Food", 3), 5,
                (LogicResourceData) LogicDataTables.getDataByName("Coins", 3), 350
        ));
        objMan.addGameObject(townhall, -1);
        BuildingsManager.create(accountId, townhall.getReflectableId(), townhall.getData(), townhall.x, townhall.y, 0);

        final LogicData fountainData = LogicDataTables.getDataByName("Fountain", 1);
        LogicBuilding fountain = new LogicBuilding();
        fountain.init(fountainData);
        fountain.setPositionXY(40 * TILE_SIZE, 23 * TILE_SIZE);
        fountain.state = LogicGameDefines.BUILDING_STATES.UNCONSTRUCTED;
        //fountain.prod_ms = 14400000;
        objMan.addGameObject(fountain, -1);
        BuildingsManager.create(accountId, fountain.getReflectableId(), fountain.getData(), fountain.x, fountain.y, 7);

        final LogicData houseData = LogicDataTables.getDataByName("House", 1);
        LogicBuilding house = new LogicBuilding();
        house.init(houseData);
        house.setPositionXY(38 * TILE_SIZE, 29 * TILE_SIZE);
        objMan.addGameObject(house, -1);
        BuildingsManager.create(accountId, house.getReflectableId(), house.getData(), house.x, house.y, 0);

        final LogicData woodStorageData = LogicDataTables.getDataByName("WoodStorage", 1);
        LogicBuilding woodStorage = new LogicBuilding();
        woodStorage.init(woodStorageData);
        woodStorage.setPositionXY(39 * TILE_SIZE, 39 * TILE_SIZE);
        LogicResourceStorageComponent rsc2 = (LogicResourceStorageComponent) woodStorage.components.get(1);
        rsc2.storedResources.put((LogicResourceData) LogicDataTables.getDataByName("Wood", 3), 2);
        objMan.addGameObject(woodStorage, -1);
        BuildingsManager.create(accountId, woodStorage.getReflectableId(), woodStorage.getData(), woodStorage.x, woodStorage.y, 0);

        final LogicData pumpkinFieldData = LogicDataTables.getDataByName("PumpkinField", 1);
        LogicBuilding pumpkinField = new LogicBuilding();
        pumpkinField.init(pumpkinFieldData);
        pumpkinField.setPositionXY(38 * TILE_SIZE, 33 * TILE_SIZE);
        //pumpkinField.spawn_progress = new ArrayList<>(List.of(1));
        objMan.addGameObject(pumpkinField, -1);
        BuildingsManager.create(accountId, pumpkinField.getReflectableId(), pumpkinField.getData(), pumpkinField.x, pumpkinField.y, 0);

        final LogicData villageTraderData = LogicDataTables.getDataByName("VillageTrader", 1);
        LogicBuilding villageTrader = new LogicBuilding();
        villageTrader.init(villageTraderData);
        villageTrader.setPositionXY(52 * TILE_SIZE, 38 * TILE_SIZE);
        objMan.addGameObject(villageTrader, -1);
        BuildingsManager.create(accountId, villageTrader.getReflectableId(), villageTrader.getData(), villageTrader.x, villageTrader.y, 0);

        final LogicData cartPositionVillageData = LogicDataTables.getDataByName("CartPositionVillage", 1);
        LogicBuilding cartPositionVillage = new LogicBuilding();
        cartPositionVillage.init(cartPositionVillageData);
        cartPositionVillage.setPositionXY(58 * TILE_SIZE, 39 * TILE_SIZE);
        objMan.addGameObject(cartPositionVillage, -1);
        BuildingsManager.create(accountId, cartPositionVillage.getReflectableId(), cartPositionVillage.getData(), cartPositionVillage.x, cartPositionVillage.y, 0);

        final LogicData cartPositionNationData = LogicDataTables.getDataByName("CartPositionNation", 1);
        LogicBuilding cartPositionNation = new LogicBuilding();
        cartPositionNation.init(cartPositionNationData);
        cartPositionNation.setPositionXY(53 * TILE_SIZE, 32 * TILE_SIZE);
        //cartPositionNation.sites = new ArrayList<>(List.of(0));
        objMan.addGameObject(cartPositionNation, -1);
        BuildingsManager.create(accountId, cartPositionNation.getReflectableId(), cartPositionNation.getData(), cartPositionNation.x, cartPositionNation.y, 0);

        final LogicData cartPositionChallengeData = LogicDataTables.getDataByName("CartPositionChallenge", 1);
        LogicBuilding cartPositionChallenge = new LogicBuilding();
        cartPositionChallenge.init(cartPositionChallengeData);
        cartPositionChallenge.setPositionXY(49 * TILE_SIZE, 32 * TILE_SIZE);
        //cartPositionChallenge.sites = new ArrayList<>(List.of(0));
        objMan.addGameObject(cartPositionChallenge, -1);
        BuildingsManager.create(accountId, cartPositionChallenge.getReflectableId(), cartPositionChallenge.getData(), cartPositionChallenge.x, cartPositionChallenge.y, 0);

        final LogicData moonGateData = LogicDataTables.getDataByName("MoonGate", 1);
        LogicBuilding moonGate = new LogicBuilding();
        moonGate.init(moonGateData);
        moonGate.setPositionXY(64 * TILE_SIZE, 36 * TILE_SIZE);
        objMan.addGameObject(moonGate, -1);
        BuildingsManager.create(accountId, moonGate.getReflectableId(), moonGate.getData(), moonGate.x, moonGate.y, 0);

        final LogicData cartPositionConstructionData = LogicDataTables.getDataByName("CartPositionConstruction", 1);
        LogicBuilding cartPositionConstruction = new LogicBuilding();
        cartPositionConstruction.init(cartPositionConstructionData);
        cartPositionConstruction.setPositionXY(59 * TILE_SIZE, 32 * TILE_SIZE);
        objMan.addGameObject(cartPositionConstruction, -1);
        BuildingsManager.create(accountId, cartPositionConstruction.getReflectableId(), cartPositionConstruction.getData(), cartPositionConstruction.x, cartPositionConstruction.y, 0);

        final LogicData clayPitData = LogicDataTables.getDataByName("ClayPit", 1);
        LogicBuilding clayPit1 = new LogicBuilding();
        clayPit1.init(clayPitData);
        clayPit1.setPositionXY(41 * TILE_SIZE, 48 * TILE_SIZE);
        clayPit1.state = LogicGameDefines.BUILDING_STATES.UNCONSTRUCTED;
        //clayPit1.prod_ms = 14400000;
        objMan.addGameObject(clayPit1, -1);
        BuildingsManager.create(accountId, clayPit1.getReflectableId(), clayPit1.getData(), clayPit1.x, clayPit1.y, 7);

        final LogicData stoneMineData = LogicDataTables.getDataByName("StoneMine", 1);
        LogicBuilding stoneMine1 = new LogicBuilding();
        stoneMine1.init(stoneMineData);
        stoneMine1.setPositionXY(50 * TILE_SIZE, 15 * TILE_SIZE);
        stoneMine1.state = LogicGameDefines.BUILDING_STATES.UNCONSTRUCTED;
        //stoneMine1.prod_ms = 14400000;
        objMan.addGameObject(stoneMine1, -1);
        BuildingsManager.create(accountId, stoneMine1.getReflectableId(), stoneMine1.getData(), stoneMine1.x, stoneMine1.y, 7);

        LogicBuilding stoneMine2 = new LogicBuilding();
        stoneMine2.init(stoneMineData);
        stoneMine2.setPositionXY(12 * TILE_SIZE, 54 * TILE_SIZE);
        stoneMine2.state = LogicGameDefines.BUILDING_STATES.UNCONSTRUCTED;
        //stoneMine2.prod_ms = 14400000;
        objMan.addGameObject(stoneMine2, -1);
        BuildingsManager.create(accountId, stoneMine2.getReflectableId(), stoneMine2.getData(), stoneMine2.x, stoneMine2.y, 7);

        LogicBuilding clayPit2 = new LogicBuilding();
        clayPit2.init(clayPitData);
        clayPit2.setPositionXY(17 * TILE_SIZE, 16 * TILE_SIZE);
        clayPit2.state = LogicGameDefines.BUILDING_STATES.UNCONSTRUCTED;
        //clayPit2.prod_ms = 14400000;
        objMan.addGameObject(clayPit2, -1);
        BuildingsManager.create(accountId, clayPit2.getReflectableId(), clayPit2.getData(), clayPit2.x, clayPit2.y, 7);

        final LogicData managedForestData = LogicDataTables.getDataByName("ManagedForest", 1);
        LogicBuilding managedForest1 = new LogicBuilding();
        managedForest1.init(managedForestData);
        managedForest1.setPositionXY(27 * TILE_SIZE, 54 * TILE_SIZE);
        managedForest1.state = LogicGameDefines.BUILDING_STATES.UNCONSTRUCTED;
        //managedForest1.spawn_progress = new ArrayList<>(List.of(1));
        objMan.addGameObject(managedForest1, -1);
        BuildingsManager.create(accountId, managedForest1.getReflectableId(), managedForest1.getData(), managedForest1.x, managedForest1.y, 7);

        LogicBuilding managedForest2 = new LogicBuilding();
        managedForest2.init(managedForestData);
        managedForest2.setPositionXY(12 * TILE_SIZE, 33 * TILE_SIZE);
        managedForest2.state = LogicGameDefines.BUILDING_STATES.UNCONSTRUCTED;
        //managedForest2.spawn_progress = new ArrayList<>(List.of(1));
        objMan.addGameObject(managedForest2, -1);
        BuildingsManager.create(accountId, managedForest2.getReflectableId(), managedForest2.getData(), managedForest2.x, managedForest2.y, 7);

        LogicBuilding managedForest3 = new LogicBuilding();
        managedForest3.init(managedForestData);
        managedForest3.setPositionXY(36 * TILE_SIZE, 10 * TILE_SIZE);
        managedForest3.state = LogicGameDefines.BUILDING_STATES.UNCONSTRUCTED;
        //managedForest3.spawn_progress = new ArrayList<>(List.of(1));
        objMan.addGameObject(managedForest3, -1);
        BuildingsManager.create(accountId, managedForest3.getReflectableId(), managedForest3.getData(), managedForest3.x, managedForest3.y, 7);
        
        // townHall.t = new ArrayList<>(List.of(0, 26, 22, 1, 20, 23, 7, 8, 11, 24, 25, 27, 30, 31, 65, 33, 34, 35, 36, 65, 66, 67, 68, 78, 80, 83, 84, 85, 86, 87, 88, 89, 90, 91, 92, 93, 94, 95));
        // townHall.c = new ArrayList<>(List.of(5, 0, 2, 250, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0));
        

        final LogicData tradingAreaGroundData = LogicDataTables.getDataByName("TradingAreaGround", 5);
        LogicObstacle tradingAreaGround = new LogicObstacle();
        tradingAreaGround.init(tradingAreaGroundData);
        tradingAreaGround.setPositionXY(55 * TILE_SIZE, 36 * TILE_SIZE);
        objMan.addGameObject(tradingAreaGround, -1);

        final LogicData mushroomsFtueData = LogicDataTables.getDataByName("Mushrooms_ftue", 5);
        LogicObstacle mushroomsFtue1 = new LogicObstacle();
        mushroomsFtue1.init(mushroomsFtueData);
        mushroomsFtue1.setPositionXY(48 * TILE_SIZE, 27 * TILE_SIZE);
        objMan.addGameObject(mushroomsFtue1, -1);

        LogicObstacle mushroomsFtue2 = new LogicObstacle();
        mushroomsFtue2.init(mushroomsFtueData);
        mushroomsFtue2.setPositionXY(46 * TILE_SIZE, 26 * TILE_SIZE);
        objMan.addGameObject(mushroomsFtue2, -1);

        LogicObstacle mushroomsFtue3 = new LogicObstacle();
        mushroomsFtue3.init(mushroomsFtueData);
        mushroomsFtue3.setPositionXY(47 * TILE_SIZE, 26 * TILE_SIZE);
        objMan.addGameObject(mushroomsFtue3, -1);

        LogicObstacle mushroomsFtue4 = new LogicObstacle();
        mushroomsFtue4.init(mushroomsFtueData);
        mushroomsFtue4.setPositionXY(47 * TILE_SIZE, 39 * TILE_SIZE);
        objMan.addGameObject(mushroomsFtue4, -1);

        LogicObstacle mushroomsFtue5 = new LogicObstacle();
        mushroomsFtue5.init(mushroomsFtueData);
        mushroomsFtue5.setPositionXY(46 * TILE_SIZE, 42 * TILE_SIZE);
        objMan.addGameObject(mushroomsFtue5, -1);

        LogicObstacle mushroomsFtue6 = new LogicObstacle();
        mushroomsFtue6.init(mushroomsFtueData);
        mushroomsFtue6.setPositionXY(46 * TILE_SIZE, 40 * TILE_SIZE);
        objMan.addGameObject(mushroomsFtue6, -1);

        final LogicData berryClumpFtueData = LogicDataTables.getDataByName("BerryClump_ftue", 5);
        LogicObstacle berryClumpFtue1 = new LogicObstacle();
        berryClumpFtue1.init(berryClumpFtueData);
        berryClumpFtue1.setPositionXY(45 * TILE_SIZE, 38 * TILE_SIZE);
        objMan.addGameObject(berryClumpFtue1, -1);

        LogicObstacle berryClumpFtue2 = new LogicObstacle();
        berryClumpFtue2.init(berryClumpFtueData);
        berryClumpFtue2.setPositionXY(47 * TILE_SIZE, 41 * TILE_SIZE);
        objMan.addGameObject(berryClumpFtue2, -1);

        final LogicData largeClay1Ftue1Data = LogicDataTables.getDataByName("LargeClay1_ftue1", 5);
        LogicObstacle largeClay1Ftue1 = new LogicObstacle();
        largeClay1Ftue1.init(largeClay1Ftue1Data);
        largeClay1Ftue1.setPositionXY(41 * TILE_SIZE, 44 * TILE_SIZE);
        objMan.addGameObject(largeClay1Ftue1, -1);

        LogicObstacle largeClay1Ftue2 = new LogicObstacle();
        largeClay1Ftue2.init(largeClay1Ftue1Data);
        largeClay1Ftue2.setPositionXY(44 * TILE_SIZE, 43 * TILE_SIZE);
        objMan.addGameObject(largeClay1Ftue2, -1);

        // ==========

        LogicWorker carolina = new LogicWorker();
        LogicData wData = LogicDataTables.getDataByName("carolina_worker_01", 31);
        carolina.init(wData);
        carolina.setPositionXY(house.x - 200, house.y - 200);
        LogicResidenceComponent rc = (LogicResidenceComponent) house.components.get(3);
        rc.workers.put(100300000, carolina);
        objMan.addGameObject(carolina, -1);

        // ==============

        /*LogicResource diamonds = new LogicResource();
        diamonds.init(LogicDataTables.getDataByName("Diamonds", 3));
        diamonds.count = 5;
        objMan.addGameObject(diamonds, -1);*/

        // ========

        /*LogicChallenge challenge = new LogicChallenge();
        challenge.init(LogicDataTables.getDataByName("Challenge001_ValleyFeast", LogicData.LogicDataType.CHALLENGES));
        objMan.addGameObject(challenge, -1);*/

        // ======

        /*LogicBoat boat = new LogicBoat();
        boat.init(LogicDataTables.getDataByName("Boat_Normal_GlimmeringDales_01", LogicData.LogicDataType.BOATS));
        objMan.addGameObject(boat, -1);*/

        // =======

        LogicCart cart1 = new LogicCart();
        LogicData c1Data = LogicDataTables.getDataByName("VillageTraderCart", LogicData.LogicDataType.CARTS);
        cart1.init(c1Data);
        cart1.setPositionXY(58 * TILE_SIZE, 39 * TILE_SIZE);
        cart1.attachedToBuilding = new LogicReflectableReferenceBase(cartPositionVillage);
        objMan.addGameObject(cart1, -1);

        LogicCart cart2 = new LogicCart();
        LogicData c2Data = LogicDataTables.getDataByName("BoatCart", 6);
        cart2.init(c2Data);
        cart2.setPositionXY(53 * TILE_SIZE, 32 * TILE_SIZE);
        cart2.attachedToBuilding = new LogicReflectableReferenceBase(cartPositionNation);
        objMan.addGameObject(cart2, -1);

        LogicCart cart3 = new LogicCart();
        LogicData c3Data = LogicDataTables.getDataByName("ChallengeCart", 6);
        cart3.init(c3Data);
        cart3.setPositionXY(49 * TILE_SIZE, 32 * TILE_SIZE);
        cart3.attachedToBuilding = new LogicReflectableReferenceBase(cartPositionChallenge);
        objMan.addGameObject(cart3, -1);



        /*reflector.reflectInt(0, "workersNextId", 0);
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

    public void loadObjects() {
        ArrayList<LogicGameObject> objects = GameObjectsManager.getAllObjects(accountId);
        objects.sort(Comparator.comparingInt(LogicReflectable::getReflectableId));
        for (LogicGameObject obj : objects) {
            objMan.addGameObject(obj, obj.getReflectableId());
        }
    }
}
