package com.banaanae.foreverdale.logic.data.TablesData;

import com.banaanae.foreverdale.logic.data.LogicData;
import com.banaanae.foreverdale.logic.data.LogicDataTable;
import com.banaanae.foreverdale.titan.csv.CSVRow;

public class LogicMatchmakingActivityScoreData extends LogicData {
    public int numberOfPlayersInValley;
    public int _0ActivePlayers;
    public int _1ActivePlayers;
    public int _2ActivePlayers;
    public int _3ActivePlayers;
    public int _4ActivePlayers;
    public int _5ActivePlayers;
    public int _6ActivePlayers;
    public int _7ActivePlayers;
    public int _8ActivePlayers;
    public int _9ActivePlayers;
    public int _10ActivePlayers;
    
    public LogicMatchmakingActivityScoreData(CSVRow row, LogicDataTable table) {
        super(row, table);
    }
    
    @Override
    public void createReferences() {
        super.createReferences();
        final int arrSize = row.getBiggestArraySize();
        this.numberOfPlayersInValley = this.getIntValue("number of players in valley");
        this._0ActivePlayers = this.getIntValue("0 active players");
        this._1ActivePlayers = this.getIntValue("1 active players");
        this._2ActivePlayers = this.getIntValue("2 active players");
        this._3ActivePlayers = this.getIntValue("3 active players");
        this._4ActivePlayers = this.getIntValue("4 active players");
        this._5ActivePlayers = this.getIntValue("5 active players");
        this._6ActivePlayers = this.getIntValue("6 active players");
        this._7ActivePlayers = this.getIntValue("7 active players");
        this._8ActivePlayers = this.getIntValue("8 active players");
        this._9ActivePlayers = this.getIntValue("9 active players");
        this._10ActivePlayers = this.getIntValue("10 active players");
        for (int i = 0; i < arrSize; i++) {

        }
    }

    public int getIntValue(String name) {
        return this.getIntegerValue(name, 0);
    }
    
    public int getIntArrayValue(String name, int index) {
        return this.getIntegerValue(name, index);
    }
}
