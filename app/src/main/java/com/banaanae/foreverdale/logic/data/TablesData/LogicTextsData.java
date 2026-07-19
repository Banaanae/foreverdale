package com.banaanae.foreverdale.logic.data.TablesData;

import com.banaanae.foreverdale.logic.data.LogicData;
import com.banaanae.foreverdale.logic.data.LogicDataTable;
import com.banaanae.foreverdale.titan.csv.CSVRow;
import java.util.ArrayList;
import java.util.List;

public class LogicTextsData extends LogicData {
    public String tid;
    public String comment;
    public String en;
    public String jp;
    public String kr;
    public String fr;
    public String de;
    
    public LogicTextsData(CSVRow row, LogicDataTable table) {
        super(row, table);
    }
    
    @Override
    public void createReferences() {
        super.createReferences();
        final int arrSize = row.getBiggestArraySize();
        this.tid = this.getStringValue("TID");
        this.comment = this.getStringValue("Comment");
        this.en = this.getStringValue("EN");
        this.jp = this.getStringValue("JP");
        this.kr = this.getStringValue("KR");
        this.fr = this.getStringValue("FR");
        this.de = this.getStringValue("DE");
        for (int i = 0; i < arrSize; i++) {

        }
    }

    public String getStringValue(String name) {
        return (String) this.getValue(name, 0);
    }
    
    public String getStringArrayValue(String name, int index) {
        return (String) this.getValue(name, index);
    }
}
