package com.banaanae.foreverdale.logic.avatar;

import com.banaanae.foreverdale.logic.reflectable.nation.LogicNationMember;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

import java.util.ArrayList;

public class LogicNation {
    public ArrayList<LogicNationMember> members = new ArrayList<>();

    public LogicNation() {

    }

    public void reflect(LogicReflector reflector) {
        reflector.reflectLong(0, "ff_lock", 0);
        reflector.reflectInt(11, "version", 0);
        reflector.reflectObject("time");
        // sub_82D054
        reflector.reflectLong((long) Math.floor(System.currentTimeMillis() / 1000), "tick", 0);
        reflector.reflectExitObject();
        reflector.reflectLong(0, "offset_time", 0);
        // sub_868744
        reflector.reflectLong(1, "id", 0);
        reflector.reflectLong(0, "createdTime", 0);
        reflector.reflectInt(0, "badgeInfo", 0);
        reflector.reflectInt(1, "expLevel", 0);
        reflector.reflectInt(8, "expPoints", 0);
        reflector.reflectInt(0, "challengeScore", 0);
        reflector.reflectString("nation name", "name", "");
        reflector.reflectInt(1, "memberCount", 0);
        reflector.reflectInt(1, "maxMemberCount", 0);
        reflector.reflectInt(0, "castleLevel", 0);
        reflector.reflectInt(0, "monumentLevel", 0);
        reflector.reflectInt(0, "lastMemberJoinedTick", 0);
        reflector.reflectInt(1, "preferredLanguageId", 0);
        reflector.reflectString("description lol", "desc", "");
        reflector.reflectInt(1, "minLevel", 0);
        reflector.reflectInt(0, "minRep", 0);
        reflector.reflectInt(0, "type", 0);
        reflector.reflectInt(0, "createType", 0);
        reflector.reflectInt(0, "accessType", 0);
        reflector.reflectInt(1, "matchType", 1);
        reflector.reflectString("English", "chatLocale", "");
        reflector.reflectArray(0, "tags");
        // ^ if 0 return

        reflector.reflectInt(1, "rand_index", 0);
        reflector.reflectInt(1, "rand_gen", 0);
        reflector.reflectReflectableArray(members, "members", 1005);
        reflector.reflectInt(0, "vote_c", 0);
        // votes 1200
        reflector.reflectArray(0, "perks");
        // ^ if 0 goto LABEL_34
        //reflector.reflectInt(0, "perks_end", 0);
        //reflector.reflectArray(0, "perks_end") // LogicLongArray
        // object techTree
        reflector.reflectInt(0, "request_id", 0);
        // request 1007
        //reflector.reflectObject("objects");
        // TODO
        //reflector.reflectExitObject();
        // Dynamic reflectNextReflectable (a1 + 31) + 24
        // log 1010
        reflector.reflectInt(0, "nlog", 0);
        reflector.reflectInt(0, "colorIndex", 0);
        // trel 1001
    }
}
