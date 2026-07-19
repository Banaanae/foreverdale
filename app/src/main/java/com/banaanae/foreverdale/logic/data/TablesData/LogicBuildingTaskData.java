package com.banaanae.foreverdale.logic.data.TablesData;

import com.banaanae.foreverdale.logic.data.LogicData;
import com.banaanae.foreverdale.logic.data.LogicDataTable;
import com.banaanae.foreverdale.titan.csv.CSVRow;

public class LogicBuildingTaskData extends LogicData {
    public int resourcecount;
    public int t1;
    public int t2;
    public int t3;
    public int t4;
    public int t5;
    public int t6;
    public int t7;
    public int t8;
    public int t9;
    public int t10;
    public int t11;
    public int t12;
    public int t13;
    public int t14;
    public int t15;
    public int t16;
    public int t17;
    public int t18;
    public int t19;
    public int t20;
    public int t21;
    public int t22;
    public int t23;
    public int t24;
    public int t25;
    public int t26;
    public int t27;
    public int t28;
    public int t29;
    public int t30;
    public int t31;
    public int t32;
    public int t33;
    public int t34;
    public int t35;
    public int t36;
    public int t37;
    public int t38;
    public int t39;
    public int t40;
    public int t41;
    public int t42;
    public int t43;
    public int t44;
    public int t45;
    public int t46;
    public int t47;
    public int t48;
    public int t49;
    public int t50;
    public int t51;
    public int t52;
    public int t53;
    public int t54;
    public int t55;
    public int t56;
    public int t57;
    public int t58;
    public int t59;
    public int t60;
    
    public LogicBuildingTaskData(CSVRow row, LogicDataTable table) {
        super(row, table);
    }
    
    @Override
    public void createReferences() {
        super.createReferences();
        final int arrSize = row.getBiggestArraySize();
        this.resourcecount = this.getIntValue("ResourceCount");
        this.t1 = this.getIntValue("T1");
        this.t2 = this.getIntValue("T2");
        this.t3 = this.getIntValue("T3");
        this.t4 = this.getIntValue("T4");
        this.t5 = this.getIntValue("T5");
        this.t6 = this.getIntValue("T6");
        this.t7 = this.getIntValue("T7");
        this.t8 = this.getIntValue("T8");
        this.t9 = this.getIntValue("T9");
        this.t10 = this.getIntValue("T10");
        this.t11 = this.getIntValue("T11");
        this.t12 = this.getIntValue("T12");
        this.t13 = this.getIntValue("T13");
        this.t14 = this.getIntValue("T14");
        this.t15 = this.getIntValue("T15");
        this.t16 = this.getIntValue("T16");
        this.t17 = this.getIntValue("T17");
        this.t18 = this.getIntValue("T18");
        this.t19 = this.getIntValue("T19");
        this.t20 = this.getIntValue("T20");
        this.t21 = this.getIntValue("T21");
        this.t22 = this.getIntValue("T22");
        this.t23 = this.getIntValue("T23");
        this.t24 = this.getIntValue("T24");
        this.t25 = this.getIntValue("T25");
        this.t26 = this.getIntValue("T26");
        this.t27 = this.getIntValue("T27");
        this.t28 = this.getIntValue("T28");
        this.t29 = this.getIntValue("T29");
        this.t30 = this.getIntValue("T30");
        this.t31 = this.getIntValue("T31");
        this.t32 = this.getIntValue("T32");
        this.t33 = this.getIntValue("T33");
        this.t34 = this.getIntValue("T34");
        this.t35 = this.getIntValue("T35");
        this.t36 = this.getIntValue("T36");
        this.t37 = this.getIntValue("T37");
        this.t38 = this.getIntValue("T38");
        this.t39 = this.getIntValue("T39");
        this.t40 = this.getIntValue("T40");
        this.t41 = this.getIntValue("T41");
        this.t42 = this.getIntValue("T42");
        this.t43 = this.getIntValue("T43");
        this.t44 = this.getIntValue("T44");
        this.t45 = this.getIntValue("T45");
        this.t46 = this.getIntValue("T46");
        this.t47 = this.getIntValue("T47");
        this.t48 = this.getIntValue("T48");
        this.t49 = this.getIntValue("T49");
        this.t50 = this.getIntValue("T50");
        this.t51 = this.getIntValue("T51");
        this.t52 = this.getIntValue("T52");
        this.t53 = this.getIntValue("T53");
        this.t54 = this.getIntValue("T54");
        this.t55 = this.getIntValue("T55");
        this.t56 = this.getIntValue("T56");
        this.t57 = this.getIntValue("T57");
        this.t58 = this.getIntValue("T58");
        this.t59 = this.getIntValue("T59");
        this.t60 = this.getIntValue("T60");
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
