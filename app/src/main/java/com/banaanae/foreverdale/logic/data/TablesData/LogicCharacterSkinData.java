package com.banaanae.foreverdale.logic.data.TablesData;

import com.banaanae.foreverdale.logic.data.LogicData;
import com.banaanae.foreverdale.logic.data.LogicDataTable;
import com.banaanae.foreverdale.titan.csv.CSVRow;
import java.util.ArrayList;
import java.util.List;

public class LogicCharacterSkinData extends LogicData {
    public String name;
    public String tid;
    public String infotid;
    public List<String> iconswf = new ArrayList<>();
    public List<String> iconexportname = new ArrayList<>();
    public boolean unlockedbydefault;
    public List<String> basegfx = new ArrayList<>();
    public List<String> basemodifier = new ArrayList<>();
    public List<String> variationmodifier0 = new ArrayList<>();
    public List<String> variationmodifier1 = new ArrayList<>();
    public List<String> variationmodifier2 = new ArrayList<>();
    public List<String> variationmodifier3 = new ArrayList<>();
    public List<String> variationmodifier4 = new ArrayList<>();
    public List<String> variationmodifier5 = new ArrayList<>();
    public List<String> variationmodifier6 = new ArrayList<>();
    
    public LogicCharacterSkinData(CSVRow row, LogicDataTable table) {
        super(row, table);
    }
    
    @Override
    public void createReferences() {
        super.createReferences();
        final int arrSize = row.getBiggestArraySize();
        this.name = this.getStringValue("Name");
        this.tid = this.getStringValue("TID");
        this.infotid = this.getStringValue("InfoTID");
        this.unlockedbydefault = this.getBoolValue("UnlockedByDefault");
        for (int i = 0; i < arrSize; i++) {
            this.iconswf.add(this.getStringArrayValue("IconSWF", i));
            this.iconexportname.add(this.getStringArrayValue("IconExportName", i));
            this.basegfx.add(this.getStringArrayValue("BaseGfx", i));
            this.basemodifier.add(this.getStringArrayValue("BaseModifier", i));
            this.variationmodifier0.add(this.getStringArrayValue("VariationModifier0", i));
            this.variationmodifier1.add(this.getStringArrayValue("VariationModifier1", i));
            this.variationmodifier2.add(this.getStringArrayValue("VariationModifier2", i));
            this.variationmodifier3.add(this.getStringArrayValue("VariationModifier3", i));
            this.variationmodifier4.add(this.getStringArrayValue("VariationModifier4", i));
            this.variationmodifier5.add(this.getStringArrayValue("VariationModifier5", i));
            this.variationmodifier6.add(this.getStringArrayValue("VariationModifier6", i));
        }
    }

    public String getStringValue(String name) {
        return (String) this.getValue(name, 0);
    }
    
    public String getStringArrayValue(String name, int index) {
        return (String) this.getValue(name, index);
    }

    public boolean getBoolValue(String name) {
        return this.getBooleanValue(name, 0);
    }
    
    public boolean getBoolArrayValue(String name, int index) {
        return this.getBooleanValue(name, index);
    }
}
