package com.banaanae.foreverdale.titan.reflector;

import com.banaanae.foreverdale.titan.Debugger;
import com.banaanae.foreverdale.titan.LogicCompressedString;
import com.banaanae.foreverdale.titan.LogicLong;
import com.banaanae.foreverdale.titan.datastream.bytestream.ByteStream;
import com.banaanae.foreverdale.titan.json.LogicJSONNode;
import com.banaanae.foreverdale.titan.json.LogicJSONParser;
import com.banaanae.foreverdale.titan.random.LogicRandom;
import com.banaanae.foreverdale.titan.reflectable.LogicReflectable;
import com.banaanae.foreverdale.titan.reflectable.LogicReflectableReferenceBase;

import java.util.ArrayList;

public class LogicRawOutReflector extends LogicReflector {
    ByteStream stream;

    public LogicRawOutReflector(ByteStream stream) {
        this.stream = stream;
    }

    @Override
    public void destruct() {
        stream = null;
    }

    @Override
    public boolean reflectObject(String objectName) {
        return true;
    }

    @Override
    public boolean reflectObjectOptional(String objectName, boolean hasObj) {
        stream.writePackedBoolean(hasObj);
        if (hasObj)
            return reflectObject(objectName);
        return false;
    }

    @Override
    public void reflectExitObject() {

    }

    @Override
    public int reflectInt(int value, String keyName, int defaultVal) {
        if (value == defaultVal) {
            stream.writePackedBoolean(false);
        } else {
            stream.writePackedBoolean(true);
            stream.writeVInt(value);
        }

        return value;
    }

    @Override
    public boolean reflectBool(boolean value, String objectName, boolean defaultVal) {
        stream.writePackedBoolean(value);
        return value;
    }

    @Override
    public long reflectLong(long value, String objectName, long defaultVal) {
        if (value == defaultVal) {
            stream.writePackedBoolean(false);
        } else {
            stream.writePackedBoolean(true);
            stream.writeVLong(value);
        }

        return value;
    }

    @Override
    public float reflectFloat(float value, String objectName, float defaultVal) {
        if (value == defaultVal) {
            stream.writePackedBoolean(false);
        } else {
            stream.writePackedBoolean(true);
            stream.writeInt(Float.floatToRawIntBits(value));
        }

        return value;
    }

    @Override
    public String reflectString(String value, String objectName, String defaultVal) {
        if (value.equals(defaultVal)) {
            stream.writePackedBoolean(false);
        } else {
            stream.writePackedBoolean(true);
            stream.writeStringReference(value);
        }

        return value;
    }

    @Override
    public String reflectStringPtr(String value, String objectName) {
        stream.writeString(value);
        return value;
    }

    @Override
    public byte[] reflectCompressedString(LogicCompressedString value, String objectName) {
        return value.encode(stream);
    }

    @Override
    public void reflectStringBuilder(StringBuilder value, String objectName) {
        stream.writeString(value.toString());
    }

    @Override
    public LogicJSONNode reflectJSONPtr(LogicJSONNode value, String objectName) {
        stream.writePackedBoolean(value != null);
        if (value != null) {
            String str = LogicJSONParser.createJSONString(value, 1024);
            LogicCompressedString compressed = new LogicCompressedString(str);
            compressed.encode(stream);
        }

        return value;
    }

    @Override
    public void reflectRandom(LogicRandom value, String objectName) {
        stream.writeInt(value.getIteratedSeed());
    }

    @Override
    public ArrayList<Integer> reflectIntArray(ArrayList<Integer> arr, String objectName) {
        stream.writeVInt(arr.size());
        for (int val : arr) {
            stream.writeVInt(val);
        }

        return arr;
    }

    @Override
    public ArrayList<Long> reflectLongArray(ArrayList<Long> arr, String objectName) {
        stream.writeVInt(arr.size());
        for (long val : arr) {
            stream.writeLongLong(val);
        }

        return arr;
    }

    @Override
    public ArrayList<LogicLong> reflectLogicLongArray(ArrayList<LogicLong> arr, String objectName) {
        stream.writeVInt(arr.size());
        for (LogicLong val : arr) {
            stream.writeLongLong(val.toLong());
        }

        return arr;
    }

    @Override
    public byte[] reflectSimpleByteArray(byte[] values, int length, String objectName) {
        for (byte val : values) {
            stream.writeByte(val);
        }

        return values;
    }

    @Override
    public int[] reflectSimpleIntArray(int[] values, int length, String objectName) {
        for (int val : values) {
            stream.writeVInt(val);
        }

        return values;
    }

    @Override
    public long[] reflectSimpleLongArray(long[] values, int length, String objectName) {
        for (long val : values) {
            stream.writeVLong(val);
        }

        return values;
    }

    @Override
    public LogicReflectable reflectReflectablePointerBase(LogicReflectable data, String objectName, int reqType) {
        if (data != null) {
            int id = data.getReflectableId();
            if (id == 0)
                Debugger.error("LogicRawOutReflector::reflectReflectablePointerBase() - reflectable id is zero, is missing from a reflectable id map?");
            stream.writeVInt(id);
        } else {
            stream.writeVInt(0);
        }

        return data;
    }

    @Override
    public int reflectArray(int length, String objectName) {
        stream.writeVInt(length);
        return length;
    }

    @Override
    public void reflectExitArray() {

    }

    @Override
    public boolean reflectNextObject() {
        return true;
    }

    @Override
    public boolean reflectNextObjectOptional(boolean hasObj) {
        stream.writePackedBoolean(hasObj);
        if (hasObj)
            return reflectNextObject();
        return false;
    }

    @Override
    public int reflectNextInt(int value) {
        stream.writeVInt(value);
        return value;
    }

    @Override
    public boolean reflectNextBool(boolean value) {
        stream.writePackedBoolean(value);
        return value;
    }

    @Override
    public long reflectNextLong(long value) {
        stream.writeLongLong(value);
        return value;
    }

    @Override
    public float reflectNextFloat(float value) {
        stream.writeInt(Float.floatToRawIntBits(value));
        return value;
    }

    @Override
    public String reflectNextString(String value) {
        stream.writeStringReference(value);
        return value;
    }

    @Override
    public LogicReflectable reflectNextReflectablePointer(LogicReflectable reflectable, int reqType) {
        if (reflectable != null) {
            stream.writeVInt(reflectable.getReflectableId());
        } else {
            stream.writeVInt(0);
        }

        return reflectable;
    }

    @Override
    public void reflectNextReflectableReferenceBase(LogicReflectableReferenceBase value, int reqType) {
        boolean valid = value.isValid();
        if (valid) {
            int id = value.getId();
            checkReflectableIdRequiredType(id, reqType);
            stream.writeVInt(id);
        } else {
            stream.writeVInt(0);
        }
    }

    @Override
    public LogicReflectable reflectNextReflectable(LogicReflectable reflectable, int reqType) {
        if (reflectable != null) {
            stream.writePackedBoolean(true);

            int type = reflectable.getReflectableType();
            if (reqType == -1) {
                stream.writeVInt(type);
            } else if (type != reqType) {
                Debugger.error("reflectNextReflectable - value type doesn't match required type");
            }
            reflectable.reflect(this);
        } else {
            stream.writePackedBoolean(false);
        }

        return reflectable;
    }

    @Override
    public void reflectReflectableReferenceBase(LogicReflectableReferenceBase value, String objectName, int reqType) {
        boolean valid = value.isValid();
        if (valid) {
            int id = value.getId();
            checkReflectableIdRequiredType(id, reqType);
            stream.writeVInt(id);
        } else {
            stream.writeVInt(0);
        }
    }

    @Override
    public void fixReferences() {

    }

    @Override
    public void reflectReflectableReferenceArrayInternal(ArrayList<Integer> data, ArrayList<LogicReflectable> reflectables, String objectName, int reqType) {
        checkReflectableIdArrayRequiredType(data, reqType);
        reflectIntArray(data, objectName);
    }
}
