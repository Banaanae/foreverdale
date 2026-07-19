package com.banaanae.foreverdale.logic.data.TablesData;

import com.banaanae.foreverdale.logic.data.LogicData;
import com.banaanae.foreverdale.logic.data.LogicDataTable;
import com.banaanae.foreverdale.titan.csv.CSVRow;
import java.util.ArrayList;
import java.util.List;

public class LogicCycleData extends LogicData {
    public String name;
    public List<Integer> intervals = new ArrayList<>();
    public List<String> obstacles = new ArrayList<>();
    public String workers;
    public String challenges;
    public String boats;
    public String quests;
    public int contentlimit;
    public boolean randomizeintervalstart;
    public boolean randomizecontentstart;
    public boolean randomizedirection;
    public boolean randomizeeachcycle;
    
    public LogicCycleData(CSVRow row, LogicDataTable table) {
        super(row, table);
    }
    
    @Override
    public void createReferences() {
        super.createReferences();
        final int arrSize = row.getBiggestArraySize();
        this.name = this.getStringValue("Name");
        this.workers = this.getStringValue("Workers");
        this.challenges = this.getStringValue("Challenges");
        this.boats = this.getStringValue("Boats");
        this.quests = this.getStringValue("Quests");
        this.contentlimit = this.getIntValue("ContentLimit");
        this.randomizeintervalstart = this.getBoolValue("RandomizeIntervalStart");
        this.randomizecontentstart = this.getBoolValue("RandomizeContentStart");
        this.randomizedirection = this.getBoolValue("RandomizeDirection");
        this.randomizeeachcycle = this.getBoolValue("RandomizeEachCycle");
        for (int i = 0; i < arrSize; i++) {
            this.intervals.add(this.getIntArrayValue("Intervals", i));
            this.obstacles.add(this.getStringArrayValue("Obstacles", i));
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
