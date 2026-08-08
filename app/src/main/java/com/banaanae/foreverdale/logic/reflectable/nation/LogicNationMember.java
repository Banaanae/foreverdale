package com.banaanae.foreverdale.logic.reflectable.nation;

import com.banaanae.foreverdale.logic.unknown.memberStats;
import com.banaanae.foreverdale.logic.unknown.ntf;
import com.banaanae.foreverdale.titan.reflectable.LogicReflectable;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

public class LogicNationMember extends LogicReflectable {
    public long id = 0;
    public long join = 0;
    public int map_loc = 0;
    public boolean elder = false;
    public boolean founder = false;
    public int rep = 0;
    public long boost = 0;
    public int hi_tech = 0;
    public long online = 0;
    public long inactive = 0;
    public boolean _new = false;

    @Override
    public int getReflectableType() {
        return 1005;
    }

    @Override
    public void reflect(LogicReflector reflector) {
        reflector.reflectLong(id, "id", 0);
        reflector.reflectLong(join, "join", 0);
        reflector.reflectInt(map_loc, "map_loc", 0);
        reflector.reflectBool(elder, "elder", false);
        reflector.reflectBool(founder, "founder", false);
        reflector.reflectInt(rep, "rep", 0);
        reflector.reflectLong(boost, "boost", 0);
        reflector.reflectInt(hi_tech, "hi_tech", 0);
        reflector.reflectLong(online, "online", 0);
        reflector.reflectLong(inactive, "inactive", 0);
        new ntf().reflect(reflector);
        new memberStats().reflect(reflector);
        reflector.reflectBool(_new, "new", false);
    }
}
