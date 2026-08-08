package com.banaanae.foreverdale.logic.reflectable.nation;

import com.banaanae.foreverdale.titan.reflectable.LogicReflectable;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

import java.util.ArrayList;

public class LogicNationVote extends LogicReflectable {
    public long id = 0;
    public int type = 0;
    public long start_by = 0;
    public long start = 0;
    public long end = 0;
    public long expire = 0;
    public String text = LogicReflector.DEFAULT_STRING;
    public ArrayList<LogicNationVoteOption> opts = new ArrayList<>();

    @Override
    public int getReflectableType() {
        return 1200;
    }

    @Override
    public void reflect(LogicReflector reflector) {
        reflector.reflectLong(id, "id", 0);
        reflector.reflectInt(type, "type", 0);
        reflector.reflectLong(start_by, "start_by", 0);
        reflector.reflectLong(start, "start", 0);
        reflector.reflectLong(end, "end", 0);
        reflector.reflectLong(expire, "expire", 0);
        reflector.reflectString(text, "text", LogicReflector.DEFAULT_STRING);
        reflector.reflectReflectableArray(opts, "opts", 1201);
    }
}
