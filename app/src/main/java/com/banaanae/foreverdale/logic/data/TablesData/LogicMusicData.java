package com.banaanae.foreverdale.logic.data.TablesData;

import com.banaanae.foreverdale.logic.data.LogicData;
import com.banaanae.foreverdale.logic.data.LogicDataTable;
import com.banaanae.foreverdale.titan.csv.CSVRow;
import java.util.ArrayList;
import java.util.List;

public class LogicMusicData extends LogicData {
    public String name;
    public List<String> filename = new ArrayList<>();
    public List<Integer> volume = new ArrayList<>();
    public List<Boolean> loop = new ArrayList<>();
    public List<Integer> playcount = new ArrayList<>();
    public int fadeouttimesec;
    public int durationsec;
    
    public LogicMusicData(CSVRow row, LogicDataTable table) {
        super(row, table);
    }
    
    @Override
    public void createReferences() {
        super.createReferences();
        final int arrSize = row.getBiggestArraySize();
        this.name = this.getStringValue("Name");
        this.fadeouttimesec = this.getIntValue("FadeOutTimeSec");
        this.durationsec = this.getIntValue("DurationSec");
        for (int i = 0; i < arrSize; i++) {
            this.filename.add(this.getStringArrayValue("FileName", i));
            this.volume.add(this.getIntArrayValue("Volume", i));
            this.loop.add(this.getBoolArrayValue("Loop", i));
            this.playcount.add(this.getIntArrayValue("PlayCount", i));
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
