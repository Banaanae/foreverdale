package com.banaanae.foreverdale.logic.data.TablesData;

import com.banaanae.foreverdale.logic.data.LogicData;
import com.banaanae.foreverdale.logic.data.LogicDataTable;
import com.banaanae.foreverdale.titan.csv.CSVRow;
import java.util.ArrayList;
import java.util.List;

public class LogicToolData extends LogicData {
    public String name;
    public List<String> tid = new ArrayList<>();
    public String description;
    public List<String> iconswf = new ArrayList<>();
    public List<String> iconexportname = new ArrayList<>();
    public String scw;
    public List<String> recipeswf = new ArrayList<>();
    public List<String> recipeexportname = new ArrayList<>();
    public String smalliconswf;
    public String smalliconexportname;
    public List<String> bgexportname = new ArrayList<>();
    public int potionstorageorder;
    public List<Integer> buildinglevel = new ArrayList<>();
    public List<Integer> boostincrease = new ArrayList<>();
    public List<String> boostincreasetid = new ArrayList<>();
    public int preservedfood;
    public List<Integer> hungerpercentage = new ArrayList<>();
    public List<Integer> speedincrease = new ArrayList<>();
    public List<Integer> scraprefund = new ArrayList<>();
    public List<Integer> durabilitysec = new ArrayList<>();
    public List<Integer> creationphaseseconds = new ArrayList<>();
    public int creationscrapcost;
    public String workanimation1;
    public String workanimation2;
    public String workanimation3;
    public List<String> ingredient1 = new ArrayList<>();
    public List<Integer> ingredient1count = new ArrayList<>();
    public List<String> ingredient2 = new ArrayList<>();
    public List<Integer> ingredient2count = new ArrayList<>();
    public List<String> ingredient3 = new ArrayList<>();
    public List<Integer> ingredient3count = new ArrayList<>();
    public List<String> ingredient4 = new ArrayList<>();
    public List<Integer> ingredient4count = new ArrayList<>();
    public List<Integer> researchfreebiecount = new ArrayList<>();
    public List<String> activeeffect = new ArrayList<>();
    public List<String> uiassigneffect = new ArrayList<>();
    
    public LogicToolData(CSVRow row, LogicDataTable table) {
        super(row, table);
    }
    
    @Override
    public void createReferences() {
        super.createReferences();
        final int arrSize = row.getBiggestArraySize();
        this.name = this.getStringValue("Name");
        this.description = this.getStringValue("Description");
        this.scw = this.getStringValue("SCW");
        this.smalliconswf = this.getStringValue("SmallIconSWF");
        this.smalliconexportname = this.getStringValue("SmallIconExportName");
        this.potionstorageorder = this.getIntValue("PotionStorageOrder");
        this.preservedfood = this.getIntValue("PreservedFood");
        this.creationscrapcost = this.getIntValue("CreationScrapCost");
        this.workanimation1 = this.getStringValue("WorkAnimation1");
        this.workanimation2 = this.getStringValue("WorkAnimation2");
        this.workanimation3 = this.getStringValue("WorkAnimation3");
        for (int i = 0; i < arrSize; i++) {
            this.tid.add(this.getStringArrayValue("TID", i));
            this.iconswf.add(this.getStringArrayValue("IconSWF", i));
            this.iconexportname.add(this.getStringArrayValue("IconExportName", i));
            this.recipeswf.add(this.getStringArrayValue("RecipeSWF", i));
            this.recipeexportname.add(this.getStringArrayValue("RecipeExportName", i));
            this.bgexportname.add(this.getStringArrayValue("BgExportName", i));
            this.buildinglevel.add(this.getIntArrayValue("BuildingLevel", i));
            this.boostincrease.add(this.getIntArrayValue("BoostIncrease", i));
            this.boostincreasetid.add(this.getStringArrayValue("BoostIncreaseTID", i));
            this.hungerpercentage.add(this.getIntArrayValue("HungerPercentage", i));
            this.speedincrease.add(this.getIntArrayValue("SpeedIncrease", i));
            this.scraprefund.add(this.getIntArrayValue("ScrapRefund", i));
            this.durabilitysec.add(this.getIntArrayValue("DurabilitySec", i));
            this.creationphaseseconds.add(this.getIntArrayValue("CreationPhaseSeconds", i));
            this.ingredient1.add(this.getStringArrayValue("Ingredient1", i));
            this.ingredient1count.add(this.getIntArrayValue("Ingredient1Count", i));
            this.ingredient2.add(this.getStringArrayValue("Ingredient2", i));
            this.ingredient2count.add(this.getIntArrayValue("Ingredient2Count", i));
            this.ingredient3.add(this.getStringArrayValue("Ingredient3", i));
            this.ingredient3count.add(this.getIntArrayValue("Ingredient3Count", i));
            this.ingredient4.add(this.getStringArrayValue("Ingredient4", i));
            this.ingredient4count.add(this.getIntArrayValue("Ingredient4Count", i));
            this.researchfreebiecount.add(this.getIntArrayValue("ResearchFreebieCount", i));
            this.activeeffect.add(this.getStringArrayValue("ActiveEffect", i));
            this.uiassigneffect.add(this.getStringArrayValue("UiAssignEffect", i));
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
}
