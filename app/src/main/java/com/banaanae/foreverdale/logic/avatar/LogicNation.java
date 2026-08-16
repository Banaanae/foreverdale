package com.banaanae.foreverdale.logic.avatar;

import com.banaanae.foreverdale.logic.reflectable.nation.LogicNationMember;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;
import com.banaanae.foreverdale.titan.time.xTimer;

import java.util.ArrayList;

public class LogicNation {
    public long id;

    public long ffLock;
    public long createdTime;
    public int badgeInfo;
    public int expLevel;
    public int expPoints;
    public int challengeScore;
    public String name;
    public int memberCount;
    public int maxMemberCount;
    public int castleLevel;
    public int monumentLevel;
    public long lastMemberJoinedTick;
    public int preferredLanguageId;
    public String desc;
    public int minLevel;
    public int minRep;
    public int type;
    public int createType;
    public int accessType;
    public int matchType;
    public String chatLocale;
    public int colorIndex;

    public ArrayList<LogicNationMember> members = new ArrayList<>();

    public LogicNation() {

    }

    public void reflect(LogicReflector reflector) {
        reflector.reflectLong(ffLock, "ff_lock", 0);
        reflector.reflectInt(11, "version", 0);
        /*reflector.reflectObject("time");
        // sub_82D054
        reflector.reflectLong(xTimer.getNativeTime(), "tick", 0);
        reflector.reflectExitObject();*/
        reflector.reflectLong(0, "offset_time", 0);
        // sub_868744
        reflector.reflectLong(id, "id", 0);
        reflector.reflectLong(createdTime, "createdTime", 0);
        reflector.reflectInt(badgeInfo, "badgeInfo", 0);
        reflector.reflectInt(expLevel, "expLevel", 0);
        reflector.reflectInt(expPoints, "expPoints", 0);
        reflector.reflectInt(challengeScore, "challengeScore", 0);
        reflector.reflectString(name, "name", "");
        reflector.reflectInt(memberCount, "memberCount", 0);
        reflector.reflectInt(maxMemberCount, "maxMemberCount", 0);
        reflector.reflectInt(castleLevel, "castleLevel", 0);
        reflector.reflectInt(monumentLevel, "monumentLevel", 0);
        reflector.reflectLong(lastMemberJoinedTick, "lastMemberJoinedTick", 0);
        reflector.reflectInt(preferredLanguageId, "preferredLanguageId", 0);
        reflector.reflectString(desc, "desc", "");
        reflector.reflectInt(minLevel, "minLevel", 0);
        reflector.reflectInt(minRep, "minRep", 0);
        reflector.reflectInt(type, "type", 0);
        reflector.reflectInt(createType, "createType", type);
        reflector.reflectInt(accessType, "accessType", 1);
        reflector.reflectInt(matchType, "matchType", 1);
        reflector.reflectString(chatLocale, "chatLocale", "");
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
        reflector.reflectInt(colorIndex, "colorIndex", 0);
        // trel 1001
    }
}
