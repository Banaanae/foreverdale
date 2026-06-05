package com.banaanae.foreverdale.logic.data.TablesData;

import com.banaanae.foreverdale.logic.data.LogicData;
import com.banaanae.foreverdale.logic.data.LogicDataTable;
import com.banaanae.foreverdale.titan.csv.CSVRow;
import java.util.ArrayList;
import java.util.List;

public class LogicObstaclesData extends LogicData {
    public String name;
    public String tid;
    public String infotid;
    public String scw;
    public String scwlod2;
    public String scwlod3;
    public String basescw;
    public String growingscw;
    public String collisionshape;
    public int scale;
    public int cleartimeseconds;
    public int clearxp;
    public int width;
    public int height;
    public boolean passable;
    public List<String> subobjects = new ArrayList<>();
    public List<Integer> subobjectx = new ArrayList<>();
    public List<Integer> subobjecty = new ArrayList<>();
    public boolean autogrow;
    public int growthtime;
    public String respawnneighbor;
    public String clearresource;
    public int clearcost;
    public String lootresource;
    public int lootcount;
    public String cleareffect;
    public String pickupeffect;
    public int spawnweight;
    public int respawnweight;
    public boolean clearontouch;
    public int cleargroup;
    public int lootmultiplierforversion2;
    public int appearanceperiodhours;
    public int minrespawntimehours;
    public String spawnresourcedata;
    public int spawnresourceplantseconds;
    public int spawnresourceaverageseconds;
    public int spawnresourceharvestseconds;
    public int spawncount;
    public int lootdefensepercentage;
    public int redmul;
    public int greenmul;
    public int bluemul;
    public int redadd;
    public int greenadd;
    public int blueadd;
    public boolean lightson;
    public int villagetype;
    public int village2respawncount;
    public int variationcount;
    public boolean tallgrass;
    public boolean tallgrassspawnpoint;
    public int harvestcount;
    public boolean infiniteharvest;
    public int harvesttimescale;
    public String harvestresource;
    public int harvestamount;
    public int harvesttime;
    public String harvestprofession;
    public String harvestleftovers;
    public int randomyaw;
    public int randompitch;
    public int randomscale;
    public boolean fallanimation;
    public boolean spawnspirit;
    public boolean hideinvalleylod;
    public String uibackgroundexportname;
    public String toucheffect;
    public boolean deprecated;
    
    public LogicObstaclesData(CSVRow row, LogicDataTable table) {
        super(row, table);
    }
    
    @Override
    public void createReferences() {
        super.createReferences();
        final int arrSize = row.getBiggestArraySize();
        this.name = this.getStringValue("Name");
        this.tid = this.getStringValue("TID");
        this.infotid = this.getStringValue("InfoTID");
        this.scw = this.getStringValue("SCW");
        this.scwlod2 = this.getStringValue("SCWLod2");
        this.scwlod3 = this.getStringValue("SCWLod3");
        this.basescw = this.getStringValue("BaseSCW");
        this.growingscw = this.getStringValue("GrowingSCW");
        this.collisionshape = this.getStringValue("CollisionShape");
        this.scale = this.getIntValue("Scale");
        this.cleartimeseconds = this.getIntValue("ClearTimeSeconds");
        this.clearxp = this.getIntValue("ClearXP");
        this.width = this.getIntValue("Width");
        this.height = this.getIntValue("Height");
        this.passable = this.getBoolValue("Passable");
        this.autogrow = this.getBoolValue("AutoGrow");
        this.growthtime = this.getIntValue("GrowthTime");
        this.respawnneighbor = this.getStringValue("RespawnNeighbor");
        this.clearresource = this.getStringValue("ClearResource");
        this.clearcost = this.getIntValue("ClearCost");
        this.lootresource = this.getStringValue("LootResource");
        this.lootcount = this.getIntValue("LootCount");
        this.cleareffect = this.getStringValue("ClearEffect");
        this.pickupeffect = this.getStringValue("PickUpEffect");
        this.spawnweight = this.getIntValue("SpawnWeight");
        this.respawnweight = this.getIntValue("RespawnWeight");
        this.clearontouch = this.getBoolValue("ClearOnTouch");
        this.cleargroup = this.getIntValue("ClearGroup");
        this.lootmultiplierforversion2 = this.getIntValue("LootMultiplierForVersion2");
        this.appearanceperiodhours = this.getIntValue("AppearancePeriodHours");
        this.minrespawntimehours = this.getIntValue("MinRespawnTimeHours");
        this.spawnresourcedata = this.getStringValue("SpawnResourceData");
        this.spawnresourceplantseconds = this.getIntValue("SpawnResourcePlantSeconds");
        this.spawnresourceaverageseconds = this.getIntValue("SpawnResourceAverageSeconds");
        this.spawnresourceharvestseconds = this.getIntValue("SpawnResourceHarvestSeconds");
        this.spawncount = this.getIntValue("SpawnCount");
        this.lootdefensepercentage = this.getIntValue("LootDefensePercentage");
        this.redmul = this.getIntValue("RedMul");
        this.greenmul = this.getIntValue("GreenMul");
        this.bluemul = this.getIntValue("BlueMul");
        this.redadd = this.getIntValue("RedAdd");
        this.greenadd = this.getIntValue("GreenAdd");
        this.blueadd = this.getIntValue("BlueAdd");
        this.lightson = this.getBoolValue("LightsOn");
        this.villagetype = this.getIntValue("VillageType");
        this.village2respawncount = this.getIntValue("Village2RespawnCount");
        this.variationcount = this.getIntValue("VariationCount");
        this.tallgrass = this.getBoolValue("TallGrass");
        this.tallgrassspawnpoint = this.getBoolValue("TallGrassSpawnPoint");
        this.harvestcount = this.getIntValue("HarvestCount");
        this.infiniteharvest = this.getBoolValue("InfiniteHarvest");
        this.harvesttimescale = this.getIntValue("HarvestTimeScale");
        this.harvestresource = this.getStringValue("HarvestResource");
        this.harvestamount = this.getIntValue("HarvestAmount");
        this.harvesttime = this.getIntValue("HarvestTime");
        this.harvestprofession = this.getStringValue("HarvestProfession");
        this.harvestleftovers = this.getStringValue("HarvestLeftovers");
        this.randomyaw = this.getIntValue("RandomYaw");
        this.randompitch = this.getIntValue("RandomPitch");
        this.randomscale = this.getIntValue("RandomScale");
        this.fallanimation = this.getBoolValue("FallAnimation");
        this.spawnspirit = this.getBoolValue("SpawnSpirit");
        this.hideinvalleylod = this.getBoolValue("HideInValleyLod");
        this.uibackgroundexportname = this.getStringValue("UIBackgroundExportName");
        this.toucheffect = this.getStringValue("TouchEffect");
        this.deprecated = this.getBoolValue("Deprecated");
        for (int i = 0; i < arrSize; i++) {
            this.subobjects.add(this.getStringArrayValue("SubObjects", i));
            this.subobjectx.add(this.getIntArrayValue("SubObjectX", i));
            this.subobjecty.add(this.getIntArrayValue("SubObjectY", i));
        }
    }

    public String getStringValue(String name) {
        return (String) this.getValue(name, 0);
    }
    
    public String getStringArrayValue(String name, int index) {
        return (String) this.getValue(name, index);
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
