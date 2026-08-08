package com.banaanae.foreverdale.logic.reflectable.nation;

import com.banaanae.foreverdale.titan.reflectable.LogicReflectable;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

import java.util.ArrayList;

public class LogicNationVoteOption extends LogicReflectable {
    public LogicReflectable data;
    public long l = 0;
    public int s = 0;
    public ArrayList<Long> voters = new ArrayList<>();

    @Override
    public int getReflectableType() {
        return 1201;
    }

    @Override
    public void reflect(LogicReflector reflector) {
        reflector.reflectReflectablePointerBase(data, "data", -1);
        reflector.reflectLong(l, "l", 0);
        reflector.reflectInt(s, "s", 0);
        reflector.reflectLongArray(voters, "voters");
    }
}
