package com.banaanae.foreverdale.logic.data.TablesData;

import com.banaanae.foreverdale.logic.data.LogicData;
import com.banaanae.foreverdale.logic.data.LogicDataTable;
import com.banaanae.foreverdale.titan.csv.CSVRow;

public class LogicMatchmakingActivityScoreData extends LogicData {
    public int numberOfPlayersInValley;
    public int 0ActivePlayers;
    public int 1ActivePlayers;
    public int 2ActivePlayers;
    public int 3ActivePlayers;
    public int 4ActivePlayers;
    public int 5ActivePlayers;
    public int 6ActivePlayers;
    public int 7ActivePlayers;
    public int 8ActivePlayers;
    public int 9ActivePlayers;
    public int 10ActivePlayers;
    
    public LogicMatchmakingActivityScoreData(CSVRow row, LogicDataTable table) {
        super(row, table);
    }
    
    @Override
    public void createReferences() {
        super.createReferences();
        final int arrSize = row.getBiggestArraySize();
        this.numberOfPlayersInValley = this.getIntValue("number of players in valley");
        this.0ActivePlayers = this.getIntValue("0 active players");
        this.1ActivePlayers = this.getIntValue("1 active players");
        this.2ActivePlayers = this.getIntValue("2 active players");
        this.3ActivePlayers = this.getIntValue("3 active players");
        this.4ActivePlayers = this.getIntValue("4 active players");
        this.5ActivePlayers = this.getIntValue("5 active players");
        this.6ActivePlayers = this.getIntValue("6 active players");
        this.7ActivePlayers = this.getIntValue("7 active players");
        this.8ActivePlayers = this.getIntValue("8 active players");
        this.9ActivePlayers = this.getIntValue("9 active players");
        this.10ActivePlayers = this.getIntValue("10 active players");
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
