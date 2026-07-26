package com.banaanae.foreverdale.titan.json;

import com.banaanae.foreverdale.titan.LogicLong;

public class LogicJSONNumber extends LogicJSONNode {
    long value;
    float floatVal;
    boolean isFloat;
    
    public LogicJSONNumber(int value) {
        super();
        this.value = value;
    }
    
    public LogicJSONNumber(long value) {
        super();
        this.value = value;
    }
    
    public LogicJSONNumber(float value) {
        super();
        this.floatVal = value;
        this.isFloat = true;
    }

    public LogicJSONNumber(LogicLong value) {
        super();
        this.value = value.toLong();
    }
    
    @Override
    public void writeToString(StringBuilder sb) {
        if (!isFloat) {
            sb.append(value);
            return;
        }
        
        sb.append(String.format(java.util.Locale.US, "%.09f", (float) value));
    }
    
    @Override
    public int destruct() {
        return 0;
    }
    
    @Override
    public int getType() {
        return 3;
    }

    public int getIntValue() {
        if (isFloat)
            return (int) floatVal;
        return Math.toIntExact(value);
    }

    public long getLongValue() {
        if (isFloat)
            return (long) floatVal;
        return value;
    }

    public float getFloatValue() {
        if (isFloat)
            return floatVal;
        return value;
    }
}
