package com.banaanae.foreverdale.logic.data.TablesData;

import com.banaanae.foreverdale.logic.data.LogicData;
import com.banaanae.foreverdale.logic.data.LogicDataTable;
import com.banaanae.foreverdale.titan.csv.CSVRow;

public class LogicResourceData extends LogicData {
    public String name;
    public String tid;
    public String infotid;
    public String tooltiptid;
    public String shopinfotid;
    public String storagetid;
    public String storetype;
    public String type;
    public boolean hideininfoscreens;
    public boolean potioningredient;
    public boolean predict;
    public String swf;
    public String exportname;
    public String scw;
    public int scale;
    public int scale2d;
    public String datagainedanimation;
    public String collecteffect;
    public String depositeffect;
    public boolean premiumcurrency;
    public int displayindex;
    public String hudbarexportname;
    public String fillbarexportname;
    public int startingamount;
    public int red;
    public int green;
    public int blue;
    public String capfulltid;
    public int textred;
    public int textgreen;
    public int textblue;
    public boolean requestintasks;
    public boolean requestinvillagetasks;
    public boolean isshopautoresource;
    public int taskrequirementpercentage;
    public int reputationrewardpercentage;
    public int knowledgerewardpercentage;
    public int coinsrewardpercentage;
    public int rawvalue;
    public int offerproductcountpercentage;
    public int gemcostpercentage;
    public String converttoresource;
    public int convertvalue;
    public boolean giftable;
    public int giftamountpercentage;
    public String taskresourcegroup;
    public String category;
    public String tag1;
    public String tag2;
    public String tag3;
    public String tag4;
    public String needsvillagetech;
    public String needsvillagetech2;
    public String needsvillagebuilding;
    public int needsvillagebuildinglevel;
    public String needsvillagebuilding2;
    public int needsvillagebuildinglevel2;
    public String needsnationtech;
    public String needsnationtech2;
    public String needsnationbuilding;
    public int needsnationbuildinglevel;
    public String needsnationbuilding2;
    public int needsnationbuildinglevel2;
    public String offergroup;
    public boolean showinmainhudonlywhenhasresource;
    public boolean isunrestrictedstorage;
    public boolean isinchronos;
    public String marketresource;
    public int marketsellprice;
    public int marketbuyprice;
    public String graphicsnodename;
    public String productiontype;
    public boolean iscommodity;
    public String resourceiconexportname;
    public String shopiconexportname;
    
    public LogicResourceData(CSVRow row, LogicDataTable table) {
        super(row, table);
    }
    
    @Override
    public void createReferences() {
        super.createReferences();
        final int arrSize = row.getBiggestArraySize();
        this.name = this.getStringValue("Name");
        this.tid = this.getStringValue("TID");
        this.infotid = this.getStringValue("InfoTID");
        this.tooltiptid = this.getStringValue("ToolTipTID");
        this.shopinfotid = this.getStringValue("ShopInfoTID");
        this.storagetid = this.getStringValue("StorageTID");
        this.storetype = this.getStringValue("StoreType");
        this.type = this.getStringValue("Type");
        this.hideininfoscreens = this.getBoolValue("HideInInfoScreens");
        this.potioningredient = this.getBoolValue("PotionIngredient");
        this.predict = this.getBoolValue("Predict");
        this.swf = this.getStringValue("SWF");
        this.exportname = this.getStringValue("ExportName");
        this.scw = this.getStringValue("SCW");
        this.scale = this.getIntValue("Scale");
        this.scale2d = this.getIntValue("Scale2D");
        this.datagainedanimation = this.getStringValue("DataGainedAnimation");
        this.collecteffect = this.getStringValue("CollectEffect");
        this.depositeffect = this.getStringValue("DepositEffect");
        this.premiumcurrency = this.getBoolValue("PremiumCurrency");
        this.displayindex = this.getIntValue("DisplayIndex");
        this.hudbarexportname = this.getStringValue("HudBarExportName");
        this.fillbarexportname = this.getStringValue("FillBarExportName");
        this.startingamount = this.getIntValue("StartingAmount");
        this.red = this.getIntValue("Red");
        this.green = this.getIntValue("Green");
        this.blue = this.getIntValue("Blue");
        this.capfulltid = this.getStringValue("CapFullTID");
        this.textred = this.getIntValue("TextRed");
        this.textgreen = this.getIntValue("TextGreen");
        this.textblue = this.getIntValue("TextBlue");
        this.requestintasks = this.getBoolValue("RequestInTasks");
        this.requestinvillagetasks = this.getBoolValue("RequestInVillageTasks");
        this.isshopautoresource = this.getBoolValue("IsShopAutoResource");
        this.taskrequirementpercentage = this.getIntValue("TaskRequirementPercentage");
        this.reputationrewardpercentage = this.getIntValue("ReputationRewardPercentage");
        this.knowledgerewardpercentage = this.getIntValue("KnowledgeRewardPercentage");
        this.coinsrewardpercentage = this.getIntValue("CoinsRewardPercentage");
        this.rawvalue = this.getIntValue("RawValue");
        this.offerproductcountpercentage = this.getIntValue("OfferProductCountPercentage");
        this.gemcostpercentage = this.getIntValue("GemCostPercentage");
        this.converttoresource = this.getStringValue("ConvertToResource");
        this.convertvalue = this.getIntValue("ConvertValue");
        this.giftable = this.getBoolValue("Giftable");
        this.giftamountpercentage = this.getIntValue("GiftAmountPercentage");
        this.taskresourcegroup = this.getStringValue("TaskResourceGroup");
        this.category = this.getStringValue("Category");
        this.tag1 = this.getStringValue("Tag1");
        this.tag2 = this.getStringValue("Tag2");
        this.tag3 = this.getStringValue("Tag3");
        this.tag4 = this.getStringValue("Tag4");
        this.needsvillagetech = this.getStringValue("NeedsVillageTech");
        this.needsvillagetech2 = this.getStringValue("NeedsVillageTech2");
        this.needsvillagebuilding = this.getStringValue("NeedsVillageBuilding");
        this.needsvillagebuildinglevel = this.getIntValue("NeedsVillageBuildingLevel");
        this.needsvillagebuilding2 = this.getStringValue("NeedsVillageBuilding2");
        this.needsvillagebuildinglevel2 = this.getIntValue("NeedsVillageBuildingLevel2");
        this.needsnationtech = this.getStringValue("NeedsNationTech");
        this.needsnationtech2 = this.getStringValue("NeedsNationTech2");
        this.needsnationbuilding = this.getStringValue("NeedsNationBuilding");
        this.needsnationbuildinglevel = this.getIntValue("NeedsNationBuildingLevel");
        this.needsnationbuilding2 = this.getStringValue("NeedsNationBuilding2");
        this.needsnationbuildinglevel2 = this.getIntValue("NeedsNationBuildingLevel2");
        this.offergroup = this.getStringValue("OfferGroup");
        this.showinmainhudonlywhenhasresource = this.getBoolValue("ShowInMainHUDOnlyWhenHasResource");
        this.isunrestrictedstorage = this.getBoolValue("IsUnrestrictedStorage");
        this.isinchronos = this.getBoolValue("IsInChronos");
        this.marketresource = this.getStringValue("MarketResource");
        this.marketsellprice = this.getIntValue("MarketSellPrice");
        this.marketbuyprice = this.getIntValue("MarketBuyPrice");
        this.graphicsnodename = this.getStringValue("GraphicsNodeName");
        this.productiontype = this.getStringValue("ProductionType");
        this.iscommodity = this.getBoolValue("IsCommodity");
        this.resourceiconexportname = this.getStringValue("ResourceIconExportName");
        this.shopiconexportname = this.getStringValue("ShopIconExportName");
        for (int i = 0; i < arrSize; i++) {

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
