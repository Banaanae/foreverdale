package com.banaanae.foreverdale.titan.reflector;

import com.banaanae.foreverdale.titan.Debugger;
import com.banaanae.foreverdale.titan.LogicCompressedString;
import com.banaanae.foreverdale.titan.LogicLong;
import com.banaanae.foreverdale.titan.json.*;
import com.banaanae.foreverdale.titan.random.LogicRandom;
import com.banaanae.foreverdale.titan.reflectable.LogicReflectable;
import com.banaanae.foreverdale.titan.reflectable.LogicReflectableReferenceBase;

import java.util.ArrayList;

public class LogicJSONInReflector extends LogicReflector {
    private LogicJSONNode[] stackNodes;   // 80
    private int stackCapacity;            // 88
    private int stackSize;                // 92
    private int[] values;                 // 96
    private int valuesCapacity;           // 104
    private int valuesSize;               // 108
    public LogicJSONObject currentObject; // 112
    public LogicJSONArray currentArray;   // 120
    private int unk;                      // 128

    public LogicJSONInReflector(LogicJSONNode data) {
        final int type = data.getType();

        this.stackNodes = null;
        this.values = null;
        this.currentObject = null;

        switch (type) {
            case 2:
                this.currentObject = (LogicJSONObject) data;
                break;
            case 1:
                this.currentArray = (LogicJSONArray) data;
                break;
            default:
                Debugger.error("LogicJSONOutReflector - Unsupported root object type");
                break;
        }
    }

    @Override
    public void destruct() {

    }

    @Override
    public boolean reflectObject(String objectName) {
        return false;
    }

    @Override
    public boolean reflectObjectOptional(String objectName, boolean hasObj) {
        return false;
    }

    @Override
    public void reflectExitObject() {

    }

    @Override
    public int reflectInt(int value, String objectName, int defaultVal) {
        if (currentObject == null)
            Debugger.error("LogicJSONInReflector: no current object exists");

        LogicJSONNumber numObj = currentObject.getJSONNumber(objectName);
        if (numObj != null)
            return numObj.getIntValue();
        return defaultVal;
    }

    @Override
    public boolean reflectBool(boolean value, String objectName, boolean defaultVal) {
        if (currentObject == null)
            Debugger.error("LogicJSONInReflector: no current object exists");

        LogicJSONBoolean boolObj = currentObject.getJSONBoolean(objectName);
        if (boolObj != null)
            return boolObj.isTrue();
        return defaultVal;
    }

    @Override
    public long reflectLong(long value, String objectName, long defaultVal) {
        if (currentObject == null)
            Debugger.error("LogicJSONInReflector: no current object exists");

        LogicJSONNumber numObj = currentObject.getJSONNumber(objectName);
        if (numObj != null)
            return numObj.getLongValue();
        return defaultVal;
    }

    @Override
    public float reflectFloat(float value, String objectName, float defaultVal) {
        if (currentObject == null)
            Debugger.error("LogicJSONInReflector: no current object exists");

        LogicJSONNumber numObj = currentObject.getJSONNumber(objectName);
        if (numObj != null)
            return numObj.getFloatValue();
        return defaultVal;
    }

    @Override
    public String reflectString(String value, String objectName, String defaultVal) {
        return getString(value, objectName, defaultVal);
    }

    @Override
    public String reflectStringPtr(String value, String objectName) {
        if (currentObject == null)
            Debugger.error("LogicJSONInReflector: no current object exists");

        LogicJSONString strObj = currentObject.getJSONString(objectName);
        if (strObj != null)
            return strObj.getStringValue();
        return null;
    }

    @Override
    public byte[] reflectCompressedString(LogicCompressedString value, String objectName) {
        value.clear();
        String str = getString(null, objectName, LogicReflector.DEFAULT_STRING);
        if (str.length() > 0) {
            // TODO
        }

        return new byte[0];
    }

    @Override
    public void reflectStringBuilder(StringBuilder value, String objectName) {

    }

    @Override
    public LogicJSONNode reflectJSONPtr(LogicJSONNode value, String objectName) {
        return null;
    }

    @Override
    public void reflectRandom(LogicRandom value, String objectName) {

    }

    @Override
    public ArrayList<Integer> reflectIntArray(ArrayList<Integer> arr, String objectName) {
        return null;
    }

    @Override
    public ArrayList<Long> reflectLongArray(ArrayList<Long> arr, String objectName) {
        return null;
    }

    @Override
    public ArrayList<LogicLong> reflectLogicLongArray(ArrayList<LogicLong> arr, String objectName) {
        return null;
    }

    @Override
    public byte[] reflectSimpleByteArray(byte[] values, int length, String objectName) {
        return new byte[0];
    }

    @Override
    public int[] reflectSimpleIntArray(int[] values, int length, String objectName) {
        return new int[0];
    }

    @Override
    public long[] reflectSimpleLongArray(long[] values, int length, String objectName) {
        return new long[0];
    }

    @Override
    public LogicReflectable reflectReflectablePointerBase(LogicReflectable data, String objectName, int reqType) {
        return null;
    }

    @Override
    public int reflectArray(int length, String objectName) {
        return 0;
    }

    @Override
    public void reflectExitArray() {

    }

    @Override
    public boolean reflectNextObject() {
        return false;
    }

    @Override
    public boolean reflectNextObjectOptional(boolean hasObj) {
        return false;
    }

    @Override
    public int reflectNextInt(int value) {
        return 0;
    }

    @Override
    public boolean reflectNextBool(boolean value) {
        return false;
    }

    @Override
    public long reflectNextLong(long value) {
        return 0;
    }

    @Override
    public float reflectNextFloat(float value) {
        return 0;
    }

    @Override
    public String reflectNextString(String value) {
        return "";
    }

    @Override
    public LogicReflectable reflectNextReflectablePointer(LogicReflectable reflectable, int reqType) {
        return null;
    }

    @Override
    public void reflectNextReflectableReferenceBase(LogicReflectableReferenceBase value, int reqType) {

    }

    @Override
    public LogicReflectable reflectNextReflectable(LogicReflectable reflectable, int reqType) {
        return null;
    }

    @Override
    public void reflectReflectableReferenceBase(LogicReflectableReferenceBase value, String objectName, int reqType) {

    }

    @Override
    public void fixReferences() {

    }

    @Override
    public void reflectReflectableReferenceArrayInternal(ArrayList<Integer> data, ArrayList<LogicReflectable> reflectables, String objectName, int reqType) {

    }

    public String getString(String value, String objectName, String defaultVal) {
        if (currentObject == null)
            Debugger.error("LogicJSONInReflector: no current object exists");

        LogicJSONString strObj = currentObject.getJSONString(objectName);
        if (strObj != null)
            return strObj.getStringValue();
        return defaultVal;
    }

    public void pushStack() {
        LogicJSONNode toPush = (currentObject != null) ? currentObject : currentArray;

        if (stackNodes == null || stackSize == stackCapacity) {
            int oldCap = stackCapacity;
            int newCap = (oldCap != 0) ? oldCap * 2 : 5;
            if (oldCap < newCap) {
                LogicJSONNode[] newArr = new LogicJSONNode[newCap];
                if (stackNodes != null && stackSize > 0) {
                    System.arraycopy(stackNodes, 0, newArr, 0, stackSize);
                }
                this.stackNodes = newArr;
                this.stackCapacity = newCap;
            }
        }

        stackNodes[this.stackSize++] = toPush;

        if (values == null || valuesSize == valuesCapacity) {
            int oldCap = valuesCapacity;
            int newCap = (oldCap != 0) ? oldCap * 2 : 5;
            if (oldCap < newCap) {
                int[] newVals = new int[newCap];
                if (values != null && valuesSize > 0) {
                    System.arraycopy(values, 0, newVals, 0, valuesSize);
                }
                this.values = newVals;
                this.valuesCapacity = newCap;
            }
        }

        values[this.valuesSize++] = unk;
        unk = 0;

        currentObject = null;
        currentArray = null;
    }
}
