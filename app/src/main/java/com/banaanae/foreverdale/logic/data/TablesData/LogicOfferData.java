package com.banaanae.foreverdale.logic.data.TablesData;

import com.banaanae.foreverdale.logic.data.LogicData;
import com.banaanae.foreverdale.logic.data.LogicDataTable;
import com.banaanae.foreverdale.titan.csv.CSVRow;
import java.util.ArrayList;
import java.util.List;

public class LogicOfferData extends LogicData {
    public String name;
    public List<String> type = new ArrayList<>();
    public List<String> resource = new ArrayList<>();
    public List<Integer> amount = new ArrayList<>();
    public int maxownedamount;
    public String tid;
    public String infotid;
    public String tag1;
    public int expiretimeinhours;
    public boolean isinshop;
    public List<Boolean> highlightunseen = new ArrayList<>();
    public boolean hidewhenpurchased;
    public int randomselectionweight;
    public int order;
    public boolean showonlyonce;
    public int maxpurchasecount;
    public int maxpurchasecountalltime;
    public String valuetid;
    public String billingpackage;
    public int coincost;
    public int gemcost;
    public boolean purchaseablewithdecogems;
    public int autogemcostpct;
    public int autoamountpct;
    public List<String> worker = new ArrayList<>();
    public List<String> building = new ArrayList<>();
    public String offermovieclip;
    public List<String> potion = new ArrayList<>();
    public List<Integer> potionlevel = new ArrayList<>();
    public List<String> workerforskin = new ArrayList<>();
    public List<String> worker2forskin = new ArrayList<>();
    public List<String> skin = new ArrayList<>();
    public List<String> buildingskin = new ArrayList<>();
    public String groupoverride;
    public String iconswf;
    public String iconexportname;
    public String iconbackgroundframelabel;
    public List<String> producticonbackgroundframelabel = new ArrayList<>();
    public String characterframelabel;
    public String charactermovieclip;
    public String backgroundmovieclip;
    public String confirmpopupiconexportname;
    public String animatemovieclip;
    public boolean infixedcategory;
    public String requiredtech;
    public List<Integer> minvillagexplevel = new ArrayList<>();
    public int maxvillagexplevel;
    public List<Integer> unlockvillagexplevel = new ArrayList<>();
    public int villagexplevelremove;
    public boolean mustbeinvalley;
    public List<String> overrideproducticonmovieclip = new ArrayList<>();
    public String productinfotitletid;
    public String productinfotid;
    public String productinfoconfirmpopuptid;
    public List<String> comments = new ArrayList<>();
    
    public LogicOfferData(CSVRow row, LogicDataTable table) {
        super(row, table);
    }
    
    @Override
    public void createReferences() {
        super.createReferences();
        final int arrSize = row.getBiggestArraySize();
        this.name = this.getStringValue("Name");
        this.maxownedamount = this.getIntValue("MaxOwnedAmount");
        this.tid = this.getStringValue("TID");
        this.infotid = this.getStringValue("InfoTID");
        this.tag1 = this.getStringValue("Tag1");
        this.expiretimeinhours = this.getIntValue("ExpireTimeInHours");
        this.isinshop = this.getBoolValue("IsInShop");
        this.hidewhenpurchased = this.getBoolValue("HideWhenPurchased");
        this.randomselectionweight = this.getIntValue("RandomSelectionWeight");
        this.order = this.getIntValue("Order");
        this.showonlyonce = this.getBoolValue("ShowOnlyOnce");
        this.maxpurchasecount = this.getIntValue("MaxPurchaseCount");
        this.maxpurchasecountalltime = this.getIntValue("MaxPurchaseCountAllTime");
        this.valuetid = this.getStringValue("ValueTID");
        this.billingpackage = this.getStringValue("BillingPackage");
        this.coincost = this.getIntValue("CoinCost");
        this.gemcost = this.getIntValue("GemCost");
        this.purchaseablewithdecogems = this.getBoolValue("PurchaseableWithDecoGems");
        this.autogemcostpct = this.getIntValue("AutoGemCostPct");
        this.autoamountpct = this.getIntValue("AutoAmountPct");
        this.offermovieclip = this.getStringValue("OfferMovieClip");
        this.groupoverride = this.getStringValue("GroupOverride");
        this.iconswf = this.getStringValue("IconSWF");
        this.iconexportname = this.getStringValue("IconExportName");
        this.iconbackgroundframelabel = this.getStringValue("IconBackgroundFrameLabel");
        this.characterframelabel = this.getStringValue("CharacterFrameLabel");
        this.charactermovieclip = this.getStringValue("CharacterMovieClip");
        this.backgroundmovieclip = this.getStringValue("BackgroundMovieClip");
        this.confirmpopupiconexportname = this.getStringValue("ConfirmPopupIconExportName");
        this.animatemovieclip = this.getStringValue("AnimateMovieClip");
        this.infixedcategory = this.getBoolValue("InFixedCategory");
        this.requiredtech = this.getStringValue("RequiredTech");
        this.maxvillagexplevel = this.getIntValue("MaxVillageXPLevel");
        this.villagexplevelremove = this.getIntValue("VillageXPLevelRemove");
        this.mustbeinvalley = this.getBoolValue("MustBeInValley");
        this.productinfotitletid = this.getStringValue("ProductInfoTitleTID");
        this.productinfotid = this.getStringValue("ProductInfoTID");
        this.productinfoconfirmpopuptid = this.getStringValue("ProductInfoConfirmPopupTID");
        for (int i = 0; i < arrSize; i++) {
            this.type.add(this.getStringArrayValue("Type", i));
            this.resource.add(this.getStringArrayValue("Resource", i));
            this.amount.add(this.getIntArrayValue("Amount", i));
            this.highlightunseen.add(this.getBoolArrayValue("HighlightUnseen", i));
            this.worker.add(this.getStringArrayValue("Worker", i));
            this.building.add(this.getStringArrayValue("Building", i));
            this.potion.add(this.getStringArrayValue("Potion", i));
            this.potionlevel.add(this.getIntArrayValue("PotionLevel", i));
            this.workerforskin.add(this.getStringArrayValue("WorkerForSkin", i));
            this.worker2forskin.add(this.getStringArrayValue("Worker2ForSkin", i));
            this.skin.add(this.getStringArrayValue("Skin", i));
            this.buildingskin.add(this.getStringArrayValue("BuildingSkin", i));
            this.producticonbackgroundframelabel.add(this.getStringArrayValue("ProductIconBackgroundFrameLabel", i));
            this.minvillagexplevel.add(this.getIntArrayValue("MinVillageXPLevel", i));
            this.unlockvillagexplevel.add(this.getIntArrayValue("UnlockVillageXPLevel", i));
            this.overrideproducticonmovieclip.add(this.getStringArrayValue("OverrideProductIconMovieClip", i));
            this.comments.add(this.getStringArrayValue("Comments", i));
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
