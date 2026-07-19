package com.banaanae.foreverdale.logic.data.TablesData;

import com.banaanae.foreverdale.logic.data.LogicData;
import com.banaanae.foreverdale.logic.data.LogicDataTable;
import com.banaanae.foreverdale.titan.csv.CSVRow;

public class LogicNpcData extends LogicData {
    public String name;
    public String exportname;
    public String exportnamesmall;
    public String uiworkergfx;
    public String tid;
    public String worldworkergfx;
    public String emoteswf;
    public String emotewave;
    
    public LogicNpcData(CSVRow row, LogicDataTable table) {
        super(row, table);
    }
    
    @Override
    public void createReferences() {
        super.createReferences();
        final int arrSize = row.getBiggestArraySize();
        this.name = this.getStringValue("Name");
        this.exportname = this.getStringValue("ExportName");
        this.exportnamesmall = this.getStringValue("ExportNameSmall");
        this.uiworkergfx = this.getStringValue("UiWorkerGfx");
        this.tid = this.getStringValue("TID");
        this.worldworkergfx = this.getStringValue("WorldWorkerGfx");
        this.emoteswf = this.getStringValue("EmoteSWF");
        this.emotewave = this.getStringValue("EmoteWave");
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
