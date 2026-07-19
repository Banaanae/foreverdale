package com.banaanae.foreverdale.logic.data.TablesData;

import com.banaanae.foreverdale.logic.data.LogicData;
import com.banaanae.foreverdale.logic.data.LogicDataTable;
import com.banaanae.foreverdale.titan.csv.CSVRow;

public class LogicTaskResourceGroupData extends LogicData {
    public String name;
    public int level1prob;
    public int level2prob;
    public int level3prob;
    public int level4prob;
    public int level5prob;
    public int level6prob;
    public int level7prob;
    public int level8prob;
    public int level9prob;
    public int level10prob;
    public int level11prob;
    public int level12prob;
    public int level13prob;
    public int level14prob;
    public int level15prob;
    public int level16prob;
    public int level17prob;
    public int level18prob;
    public int level19prob;
    public int level20prob;
    
    public LogicTaskResourceGroupData(CSVRow row, LogicDataTable table) {
        super(row, table);
    }
    
    @Override
    public void createReferences() {
        super.createReferences();
        final int arrSize = row.getBiggestArraySize();
        this.name = this.getStringValue("Name");
        this.level1prob = this.getIntValue("Level1Prob");
        this.level2prob = this.getIntValue("Level2Prob");
        this.level3prob = this.getIntValue("Level3Prob");
        this.level4prob = this.getIntValue("Level4Prob");
        this.level5prob = this.getIntValue("Level5Prob");
        this.level6prob = this.getIntValue("Level6Prob");
        this.level7prob = this.getIntValue("Level7Prob");
        this.level8prob = this.getIntValue("Level8Prob");
        this.level9prob = this.getIntValue("Level9Prob");
        this.level10prob = this.getIntValue("Level10Prob");
        this.level11prob = this.getIntValue("Level11Prob");
        this.level12prob = this.getIntValue("Level12Prob");
        this.level13prob = this.getIntValue("Level13Prob");
        this.level14prob = this.getIntValue("Level14Prob");
        this.level15prob = this.getIntValue("Level15Prob");
        this.level16prob = this.getIntValue("Level16Prob");
        this.level17prob = this.getIntValue("Level17Prob");
        this.level18prob = this.getIntValue("Level18Prob");
        this.level19prob = this.getIntValue("Level19Prob");
        this.level20prob = this.getIntValue("Level20Prob");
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
}
