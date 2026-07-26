package com.banaanae.foreverdale.logic.containers;

import com.banaanae.foreverdale.titan.Debugger;

public class LogicGameObjectFactory {
    public static String getSaveNameForType(int type) {
        String name = tryToGetSaveNameForType(type);
        if (name.isEmpty())
            Debugger.error("getSaveNameForType - unknown id");
        return name;
    }

    public static String tryToGetSaveNameForType(int type) {
        return switch (type) {
            case 1001 -> "buildings";
            case 1002 -> "obstacles";
            case 1003 -> "workers";
            case 1004 -> "resource";
            case 1005 -> "challenges";
            case 1006 -> "boats";
            case 1007 -> "carts";
            default -> "";
        };
    }
}
