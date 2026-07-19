package com.banaanae.foreverdale.logic.data.TablesData;

import com.banaanae.foreverdale.logic.data.LogicData;
import com.banaanae.foreverdale.logic.data.LogicDataTable;
import com.banaanae.foreverdale.titan.csv.CSVRow;
import java.util.ArrayList;
import java.util.List;

public class LogicChestData extends LogicData {
    public String name;
    public List<String> rewardprobabilities = new ArrayList<>();
    public String iconswf;
    public String iconexportname;
    public String rewardopeningswf;
    public String rewardopeningexportname;
    
    public LogicChestData(CSVRow row, LogicDataTable table) {
        super(row, table);
    }
    
    @Override
    public void createReferences() {
        super.createReferences();
        final int arrSize = row.getBiggestArraySize();
        this.name = this.getStringValue("Name");
        this.iconswf = this.getStringValue("IconSWF");
        this.iconexportname = this.getStringValue("IconExportName");
        this.rewardopeningswf = this.getStringValue("RewardOpeningSWF");
        this.rewardopeningexportname = this.getStringValue("RewardOpeningExportName");
        for (int i = 0; i < arrSize; i++) {
            this.rewardprobabilities.add(this.getStringArrayValue("RewardProbabilities", i));
        }
    }

    public String getStringValue(String name) {
        return (String) this.getValue(name, 0);
    }
    
    public String getStringArrayValue(String name, int index) {
        return (String) this.getValue(name, index);
    }
}
