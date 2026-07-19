package com.banaanae.foreverdale.logic.data.TablesData;

import com.banaanae.foreverdale.logic.data.LogicData;
import com.banaanae.foreverdale.logic.data.LogicDataTable;
import com.banaanae.foreverdale.titan.csv.CSVRow;

public class LogicBillingPackageData extends LogicData {
    public String name;
    public String tid;
    public String infotid;
    public boolean disabled;
    public boolean existsapple;
    public boolean existsandroid;
    public int diamonds;
    public int usd;
    public String iconswf;
    public String iconexportname;
    public String shopitemexportname;
    public String offeritemexportname;
    public int order;
    public boolean red;
    public int rmb;
    public boolean kunlunonly;
    public int lenovoid;
    public String tencentid;
    public boolean isofferpackage;
    public boolean offeredbycalendar;
    public boolean isinchronos;
    
    public LogicBillingPackageData(CSVRow row, LogicDataTable table) {
        super(row, table);
    }
    
    @Override
    public void createReferences() {
        super.createReferences();
        final int arrSize = row.getBiggestArraySize();
        this.name = this.getStringValue("Name");
        this.tid = this.getStringValue("TID");
        this.infotid = this.getStringValue("InfoTID");
        this.disabled = this.getBoolValue("Disabled");
        this.existsapple = this.getBoolValue("ExistsApple");
        this.existsandroid = this.getBoolValue("ExistsAndroid");
        this.diamonds = this.getIntValue("Diamonds");
        this.usd = this.getIntValue("USD");
        this.iconswf = this.getStringValue("IconSWF");
        this.iconexportname = this.getStringValue("IconExportName");
        this.shopitemexportname = this.getStringValue("ShopItemExportName");
        this.offeritemexportname = this.getStringValue("OfferItemExportName");
        this.order = this.getIntValue("Order");
        this.red = this.getBoolValue("RED");
        this.rmb = this.getIntValue("RMB");
        this.kunlunonly = this.getBoolValue("KunlunOnly");
        this.lenovoid = this.getIntValue("LenovoID");
        this.tencentid = this.getStringValue("TencentID");
        this.isofferpackage = this.getBoolValue("isOfferPackage");
        this.offeredbycalendar = this.getBoolValue("OfferedByCalendar");
        this.isinchronos = this.getBoolValue("IsInChronos");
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

    public boolean getBoolValue(String name) {
        return this.getBooleanValue(name, 0);
    }
    
    public boolean getBoolArrayValue(String name, int index) {
        return this.getBooleanValue(name, index);
    }
}
