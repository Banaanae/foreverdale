package com.banaanae.foreverdale.logic.data.TablesData;

import com.banaanae.foreverdale.logic.data.LogicData;
import com.banaanae.foreverdale.logic.data.LogicDataTable;
import com.banaanae.foreverdale.titan.csv.CSVRow;

public class LogicCartData extends LogicData {
    public String name;
    public String iconswf;
    public String iconexportname;
    public String tid;
    public String infotid;
    public String scw;
    public String charactergfx;
    public String collisionshape;
    public String spawnto;
    public int arriveseconds;
    public int leaveseconds;
    
    public LogicCartData(CSVRow row, LogicDataTable table) {
        super(row, table);
    }
    
    @Override
    public void createReferences() {
        super.createReferences();
        final int arrSize = row.getBiggestArraySize();
        this.name = this.getStringValue("Name");
        this.iconswf = this.getStringValue("IconSWF");
        this.iconexportname = this.getStringValue("IconExportName");
        this.tid = this.getStringValue("TID");
        this.infotid = this.getStringValue("InfoTID");
        this.scw = this.getStringValue("SCW");
        this.charactergfx = this.getStringValue("CharacterGfx");
        this.collisionshape = this.getStringValue("CollisionShape");
        this.spawnto = this.getStringValue("SpawnTo");
        this.arriveseconds = this.getIntValue("ArriveSeconds");
        this.leaveseconds = this.getIntValue("LeaveSeconds");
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
