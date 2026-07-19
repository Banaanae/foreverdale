package com.banaanae.foreverdale.logic.data.TablesData;

import com.banaanae.foreverdale.logic.data.LogicData;
import com.banaanae.foreverdale.logic.data.LogicDataTable;
import com.banaanae.foreverdale.titan.csv.CSVRow;
import java.util.ArrayList;
import java.util.List;

public class LogicDeeplinkData extends LogicData {
    public String name;
    public List<String> description = new ArrayList<>();
    public boolean _public;
    public List<String> parametertype = new ArrayList<>();
    public List<String> parametername = new ArrayList<>();
    public List<Boolean> parameteroptional = new ArrayList<>();
    public List<String> parameterdescription = new ArrayList<>();
    
    public LogicDeeplinkData(CSVRow row, LogicDataTable table) {
        super(row, table);
    }
    
    @Override
    public void createReferences() {
        super.createReferences();
        final int arrSize = row.getBiggestArraySize();
        this.name = this.getStringValue("Name");
        this._public = this.getBoolValue("Public");
        for (int i = 0; i < arrSize; i++) {
            this.description.add(this.getStringArrayValue("Description", i));
            this.parametertype.add(this.getStringArrayValue("ParameterType", i));
            this.parametername.add(this.getStringArrayValue("ParameterName", i));
            this.parameteroptional.add(this.getBoolArrayValue("ParameterOptional", i));
            this.parameterdescription.add(this.getStringArrayValue("ParameterDescription", i));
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
