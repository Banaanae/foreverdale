package com.banaanae.foreverdale.logic.data.TablesData;

import com.banaanae.foreverdale.logic.data.LogicData;
import com.banaanae.foreverdale.logic.data.LogicDataTable;
import com.banaanae.foreverdale.titan.csv.CSVRow;
import java.util.ArrayList;
import java.util.List;

public class LogicObstacleData extends LogicData {
    public String name;
    public String tid;
    public String infoTid;
    public String scw;
    public String scwLod2;
    public String scwLod3;
    public String baseScw;
    public String growingScw;
    public String collisionShape;
    public int scale;
    public int clearTimeSeconds;
    public int clearXp;
    public int width;
    public int height;
    public boolean passable;
    public List<String> subObjects = new ArrayList<>();
    public List<Integer> subObjectX = new ArrayList<>();
    public List<Integer> subObjectY = new ArrayList<>();
    public boolean autoGrow;
    public int growthTime;
    public String respawnNeighbor;
    public String clearResource;
    public int clearCost;
    public String lootResource;
    public int lootCount;
    public String clearEffect;
    public String pickUpEffect;
    public int spawnWeight;
    public int respawnWeight;
    public boolean clearOnTouch;
    public int clearGroup;
    public int lootMultiplierForVersion2;
    public int appearancePeriodHours;
    public int minRespawnTimeHours;
    public String spawnResourceData;
    public int spawnResourcePlantSeconds;
    public int spawnResourceAverageSeconds;
    public int spawnResourceHarvestSeconds;
    public int spawnCount;
    public int lootDefensePercentage;
    public int redMul;
    public int greenMul;
    public int blueMul;
    public int redAdd;
    public int greenAdd;
    public int blueAdd;
    public boolean lightsOn;
    public int villageType;
    public int village2RespawnCount;
    public int variationCount;
    public boolean tallGrass;
    public boolean tallGrassSpawnPoint;
    public int harvestCount;
    public boolean infiniteHarvest;
    public int harvestTimeScale;
    public String harvestResource;
    public int harvestAmount;
    public int harvestTime;
    public String harvestProfession;
    public String harvestLeftovers;
    public int randomYaw;
    public int randomPitch;
    public int randomScale;
    public boolean fallAnimation;
    public boolean spawnSpirit;
    public boolean hideInValleyLod;
    public String uiBackgroundExportName;
    public String touchEffect;
    public boolean deprecated;
    
    public LogicObstacleData(CSVRow row, LogicDataTable table) {
        super(row, table);
    }
    
    @Override
    public void createReferences() {
        super.createReferences();
        final int arrSize = row.getBiggestArraySize();
        this.name = this.getStringValue("Name");
        this.tid = this.getStringValue("TID");
        this.infoTid = this.getStringValue("InfoTID");
        this.scw = this.getStringValue("SCW");
        this.scwLod2 = this.getStringValue("SCWLod2");
        this.scwLod3 = this.getStringValue("SCWLod3");
        this.baseScw = this.getStringValue("BaseSCW");
        this.growingScw = this.getStringValue("GrowingSCW");
        this.collisionShape = this.getStringValue("CollisionShape");
        this.scale = this.getIntValue("Scale");
        this.clearTimeSeconds = this.getIntValue("ClearTimeSeconds");
        this.clearXp = this.getIntValue("ClearXP");
        this.width = this.getIntValue("Width");
        this.height = this.getIntValue("Height");
        this.passable = this.getBoolValue("Passable");
        this.autoGrow = this.getBoolValue("AutoGrow");
        this.growthTime = this.getIntValue("GrowthTime");
        this.respawnNeighbor = this.getStringValue("RespawnNeighbor");
        this.clearResource = this.getStringValue("ClearResource");
        this.clearCost = this.getIntValue("ClearCost");
        this.lootResource = this.getStringValue("LootResource");
        this.lootCount = this.getIntValue("LootCount");
        this.clearEffect = this.getStringValue("ClearEffect");
        this.pickUpEffect = this.getStringValue("PickUpEffect");
        this.spawnWeight = this.getIntValue("SpawnWeight");
        this.respawnWeight = this.getIntValue("RespawnWeight");
        this.clearOnTouch = this.getBoolValue("ClearOnTouch");
        this.clearGroup = this.getIntValue("ClearGroup");
        this.lootMultiplierForVersion2 = this.getIntValue("LootMultiplierForVersion2");
        this.appearancePeriodHours = this.getIntValue("AppearancePeriodHours");
        this.minRespawnTimeHours = this.getIntValue("MinRespawnTimeHours");
        this.spawnResourceData = this.getStringValue("SpawnResourceData");
        this.spawnResourcePlantSeconds = this.getIntValue("SpawnResourcePlantSeconds");
        this.spawnResourceAverageSeconds = this.getIntValue("SpawnResourceAverageSeconds");
        this.spawnResourceHarvestSeconds = this.getIntValue("SpawnResourceHarvestSeconds");
        this.spawnCount = this.getIntValue("SpawnCount");
        this.lootDefensePercentage = this.getIntValue("LootDefensePercentage");
        this.redMul = this.getIntValue("RedMul");
        this.greenMul = this.getIntValue("GreenMul");
        this.blueMul = this.getIntValue("BlueMul");
        this.redAdd = this.getIntValue("RedAdd");
        this.greenAdd = this.getIntValue("GreenAdd");
        this.blueAdd = this.getIntValue("BlueAdd");
        this.lightsOn = this.getBoolValue("LightsOn");
        this.villageType = this.getIntValue("VillageType");
        this.village2RespawnCount = this.getIntValue("Village2RespawnCount");
        this.variationCount = this.getIntValue("VariationCount");
        this.tallGrass = this.getBoolValue("TallGrass");
        this.tallGrassSpawnPoint = this.getBoolValue("TallGrassSpawnPoint");
        this.harvestCount = this.getIntValue("HarvestCount");
        this.infiniteHarvest = this.getBoolValue("InfiniteHarvest");
        this.harvestTimeScale = this.getIntValue("HarvestTimeScale");
        this.harvestResource = this.getStringValue("HarvestResource");
        this.harvestAmount = this.getIntValue("HarvestAmount");
        this.harvestTime = this.getIntValue("HarvestTime");
        this.harvestProfession = this.getStringValue("HarvestProfession");
        this.harvestLeftovers = this.getStringValue("HarvestLeftovers");
        this.randomYaw = this.getIntValue("RandomYaw");
        this.randomPitch = this.getIntValue("RandomPitch");
        this.randomScale = this.getIntValue("RandomScale");
        this.fallAnimation = this.getBoolValue("FallAnimation");
        this.spawnSpirit = this.getBoolValue("SpawnSpirit");
        this.hideInValleyLod = this.getBoolValue("HideInValleyLod");
        this.uiBackgroundExportName = this.getStringValue("UIBackgroundExportName");
        this.touchEffect = this.getStringValue("TouchEffect");
        this.deprecated = this.getBoolValue("Deprecated");
        for (int i = 0; i < arrSize; i++) {
            this.subObjects.add(this.getStringArrayValue("SubObjects", i));
            this.subObjectX.add(this.getIntArrayValue("SubObjectX", i));
            this.subObjectY.add(this.getIntArrayValue("SubObjectY", i));
        }
    }

    public String getStringValue(String name) {
        return this.getValue(name, 0);
    }
    
    public String getStringArrayValue(String name, int index) {
        return this.getValue(name, index);
    }

    public int getIntValue(String name) {
        return this.getIntegerValue(name, 0);
    }
    
    public int getIntArrayValue(String name, int index) {
        return this.getIntegerValue(name, index);
    }

    public boolean getBoolValue(String name) {
        return this.getBooleanValue(name, 0);
    }
    
    public boolean getBoolArrayValue(String name, int index) {
        return this.getBooleanValue(name, index);
    }
}
