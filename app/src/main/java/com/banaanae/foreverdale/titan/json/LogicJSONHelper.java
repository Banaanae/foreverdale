package com.banaanae.foreverdale.titan.json;

import com.banaanae.foreverdale.titan.datastream.bytestream.ByteStream;

public class LogicJSONHelper {
    public static boolean getBool(LogicJSONArray arr, int idx) {
        LogicJSONBoolean bool = arr.getJSONBoolean(idx);
        if (bool != null)
            return bool.isTrue();
        return false;
    }

    public static boolean getBool(LogicJSONObject obj, String objName, boolean defaultVal) {
        LogicJSONBoolean bool = obj.getJSONBoolean(objName);
        if (bool != null)
            return bool.isTrue();
        return defaultVal;
    }

    public static ByteStream getByteStream(LogicJSONObject obj, String objName) {
        // TODO
        return null;
    }

    public static int getInt(LogicJSONArray arr, int idx, int defaultVal) {
        LogicJSONNumber number = arr.getJSONNumber(idx);
        if (number != null)
            return number.getIntValue();
        return defaultVal;
    }

    public static int getInt(LogicJSONObject obj, String objName, int defaultVal) {
        LogicJSONNumber number = obj.getJSONNumber(objName);
        if (number != null)
            return number.getIntValue();
        return defaultVal;
    }

    //getIntArray(LogicJSONArray arr, int)
    //getIntArray(LogicJSONArray arr, int,LogicIntArrayList *)
    //getIntArray(LogicJSONObject obj, String const&)
    //getIntArray(LogicJSONObject obj, String const&,LogicIntArrayList *)
    //getLogicData(int,int)
    //getLogicData(LogicJSONArray arr, int,int)
    //getLogicData(LogicJSONObject obj, String const&,int)
    //getLogicDataAsString(LogicJSONObject obj, String const&,int)
    //getLogicGameObject(LogicJSONArray arr, int,LogicGameObjectManager const*,int)
    //getLogicGameObject(LogicJSONObject obj, String const&,LogicGameObjectManager const*,int)
    //getLogicLong(LogicJSONObject obj, String const&)
    //getLogicLong(LogicJSONObject obj, String const&,LogicLong *)

    public static long getLong(LogicJSONArray arr, int idx, long defaultVal) {
        LogicJSONNumber number = arr.getJSONNumber(idx);
        if (number != null)
            return number.getIntValue();
        return defaultVal;
    }

    public static long getLong(LogicJSONObject obj, String objName, long defaultVal) {
        LogicJSONNumber number = obj.getJSONNumber(objName);
        if (number != null)
            return number.getIntValue();
        return defaultVal;
    }

    //getLongArray(LogicJSONArray arr, int)
    //getLongArray(LogicJSONArray arr, int,LogicLongArrayList *)
    //getLongArray(LogicJSONObject obj, String const&)
    //getLongArray(LogicJSONObject obj, String const&,LogicLongArrayList *)

    //getString(LogicJSONArray arr, int idx, String defaultVal)
    //getString(LogicJSONObject obj, String const&)
    //getString(LogicJSONObject obj, String const&,String const&)

    //setBool(LogicJSONArray arr, boolean newVal)
    //setBool(LogicJSONObject obj, String const&,bool)
    //setByteStream(LogicJSONObject obj, String const&,ByteStream &)
    //setInt(LogicJSONArray arr, int)

    public static void setInt(LogicJSONObject obj, String objKey, int value, int defaultVal) {
        if (value != defaultVal) {
            LogicJSONNumber num = new LogicJSONNumber(value);
            obj.put(objKey, num);
        }
    }

    //setIntArray(LogicJSONArray arr, LogicIntArrayList const*)
    //setIntArray(LogicJSONObject obj, String const&,LogicIntArrayList const*)
    //setLogicData(LogicJSONArray arr, LogicData const*)
    //setLogicData(LogicJSONObject obj, String const&,LogicData const*)
    //setLogicGameObject(LogicJSONArray arr, LogicGameObject const*,bool)
    //setLogicGameObject(LogicJSONObject obj, String const&,LogicGameObject const*)
    //setLogicLong(LogicJSONObject obj, String const&,LogicLong const*)
    //setLong(LogicJSONArray arr, long newVal)
    //setLong(LogicJSONObject obj, String objName, long newVal)
    //setLongArray(LogicJSONArray arr, LogicLongArrayList const*)
    //setLongArray(LogicJSONObject obj, String const&,LogicLongArrayList const*)
    //setString(LogicJSONArray arr, String newVal)
    //setString(LogicJSONObject obj, String objName, String newVal)

    //hasLogicLong(LogicJSONObject obj, String const&)
    //jsonObjectEquals(LogicJSONObject obj, LogicJSONObject obj, String const&)
    //jsonToString(LogicJSONNode const*)
}
