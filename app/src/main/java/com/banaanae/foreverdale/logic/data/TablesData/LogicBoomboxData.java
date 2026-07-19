package com.banaanae.foreverdale.logic.data.TablesData;

import com.banaanae.foreverdale.logic.data.LogicData;
import com.banaanae.foreverdale.logic.data.LogicDataTable;
import com.banaanae.foreverdale.titan.csv.CSVRow;
import java.util.ArrayList;
import java.util.List;

public class LogicBoomboxData extends LogicData {
    public String name;
    public boolean enabled;
    public boolean enabledlowmem;
    public boolean preloading;
    public boolean preloadinglowmem;
    public List<String> supportedplatforms = new ArrayList<>();
    public List<String> alloweddomains = new ArrayList<>();
    public List<String> allowedurls = new ArrayList<>();
    
    public LogicBoomboxData(CSVRow row, LogicDataTable table) {
        super(row, table);
    }
    
    @Override
    public void createReferences() {
        super.createReferences();
        final int arrSize = row.getBiggestArraySize();
        this.name = this.getStringValue("Name");
        this.enabled = this.getBoolValue("Enabled");
        this.enabledlowmem = this.getBoolValue("EnabledLowMem");
        this.preloading = this.getBoolValue("PreLoading");
        this.preloadinglowmem = this.getBoolValue("PreLoadingLowMem");
        for (int i = 0; i < arrSize; i++) {
            this.supportedplatforms.add(this.getStringArrayValue("SupportedPlatforms", i));
            this.alloweddomains.add(this.getStringArrayValue("AllowedDomains", i));
            this.allowedurls.add(this.getStringArrayValue("AllowedUrls", i));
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
