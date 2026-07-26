package com.banaanae.foreverdale.logic.avatar;

import com.banaanae.foreverdale.logic.containers.LogicScene;
import com.banaanae.foreverdale.logic.data.LogicData;
import com.banaanae.foreverdale.logic.reflectable.DeliverableManager;
import com.banaanae.foreverdale.logic.reflectable.LogicGameObjectManager;
import com.banaanae.foreverdale.titan.datastream.bytestream.ByteStream;
import com.banaanae.foreverdale.titan.json.LogicJSONObject;
import com.banaanae.foreverdale.titan.json.LogicJSONParser;
import com.banaanae.foreverdale.titan.random.LogicRandom;
import com.banaanae.foreverdale.titan.reflectable.LogicReflectableReferenceBase;
import com.banaanae.foreverdale.titan.reflector.LogicJSONOutReflector;
import com.banaanae.foreverdale.titan.reflector.LogicRawOutReflector;
import com.banaanae.foreverdale.titan.time.xTimer;

import java.util.ArrayList;
import java.util.List;

public class LogicClientAvatar {
    LogicScene scene;

    public LogicClientAvatar() {
        this.scene = new LogicScene();
    }

    public void encode(ByteStream stream) {
        stream.writeLongLong(1);
        stream.writeStringReference(""); // Likely  name
        stream.writeInt(0); // reg state
        stream.writeVInt(0);
        stream.writeVInt(0);
        stream.writeVInt(0);
        stream.writeVInt(0);


        LogicRawOutReflector dm =  new LogicRawOutReflector(stream);
        new DeliverableManager().reflect(dm);

        if (true) { // maybe something to do with is new?
            stream.writeBoolean(true);
            stream.writeLongLong(1);
        } else {
            stream.writeBoolean(false);
        }

        stream.writeBoolean(false);
        stream.writeString("");
        stream.writeInt(0);
        stream.writeInt(0);
        stream.writeInt(0);
        stream.writeInt(0);
        stream.writeInt(0);

        final boolean isCompressed = false;
        stream.writeBoolean(isCompressed);
        if (isCompressed) {
            // TODO
            //final String compressed = zlib.deflateSync(JSON.stringify((this.reflect()).jsonData));
            //stream.writeBytes(compressed);
        } else {
            final LogicJSONOutReflector r = new LogicJSONOutReflector(new LogicJSONObject());
            r.reflectBool(true, "is_new", false);
            stream.writeString(LogicJSONParser.createJSONString(reflect().currentObject, 64));
        }

        stream.writeLongLong(1);
        stream.writeLongLong(1);
        stream.writeBoolean(false);
        stream.writeInt(0);
        stream.writeInt(0);
        stream.writeBoolean(false);
        stream.writeInt(0);
        stream.writeLongLong(1);
        stream.writeVInt(0);
        stream.writeLongLong(1);
        stream.writeVInt(0);
    }

    public LogicJSONOutReflector reflect() {
        final LogicJSONOutReflector reflector = new LogicJSONOutReflector(new LogicJSONObject(1024));
        // reflector.reflectBool(true, "is_new", false);
        // reflector.reflectInt(11, "version", 0);
        reflector.reflectInt(0, "debug_a", 0);
        reflector.reflectLong(xTimer.getNativeTime(), "check_tok", 0);

        if (false) { // is not new
            reflector.reflectObject("home");
            reflector.reflectLong(1, "id", 0);
            reflector.reflectString("Banaanae", "name", ""); //todo last arg
            reflector.reflectInt(1, "m_expLevel", 0);
            reflector.reflectInt(1, "m_reputation", 0);
            reflector.reflectInt(1, "m_cumulativeReputation", 0);
            reflector.reflectInt(1, "m_cumulativeValleyReputation", 0);
            reflector.reflectLong(0, "allianceId", 0);
            reflector.reflectInt(0, "Banner", 0); // only if alliance?
            reflector.reflectString("", "m_facebookId", null);
            reflector.reflectBool(true, "m_nameSetByUser", false);
            reflector.reflectInt(1, "m_expPoints", 0);
            reflector.reflectInt(1, "m_diamonds", 0);
            reflector.reflectInt(1, "m_freeDiamonds", 0);
            reflector.reflectInt(1, "m_score", 0);
            reflector.reflectInt(0, "m_cumulativePurchasedDiamonds", 0);
            reflector.reflectLong(0, "m_onStrike", 0);
            reflector.reflectInt(1000, "m_lastSeenTime", 0);
            reflector.reflectInt(0, "m_surveyState", 0);
            reflector.reflectBool(false, "m_isTimeZoneOffsetSet", false);
            reflector.reflectInt(0, "m_isTimeZoneOffset", 0);
            reflector.reflectLong(0, "nameChangeLockedTimeSeconds", 0);
            reflector.reflectInt(0, "m_totalSpendUsdCents", 0);
            reflector.reflectLong(0, "m_lastPurchaseTime", 0);
            reflector.reflectInt(0, "m_totalPurchaseCount", 0);
            reflector.reflectExitObject();
        }

        // sub_446B94
        // (a1 + 352) + 16LL
        reflector.reflectIntArray(new ArrayList<>(), "missionhash");
        reflector.reflectArray(0, "achievements");
        // ^ if 0 goto LABEL_28
        reflector.reflectArray(0, "progress");
        /*reflector.reflectNextReflectable(reflectable, 1001);
        reflector.reflectExitObject();
        reflector.reflectExitArray();*/

        reflector.reflectArray(0, "variables"); // also 1001
        reflector.reflectArray(0, "techs");
        reflector.reflectInt(0, "townhall", 0);

        // sub_359F8C
        // (a1 + 16) + 64LL
        reflector.reflectString("", "rlnk", "");
        reflector.reflectInt(-1, "ivs", -1);
        reflector.reflectInt(-1, "rfs", -1);
        reflector.reflectLong(0, "rfaid", 0);
        reflector.reflectString("", "rname", "");
        reflector.reflectInt(0, "jivsct", 0);
        reflector.reflectLongArray(new ArrayList<>(), "jivlst");
        reflector.reflectLongArray(new ArrayList<>(), "tclst");
        reflector.reflectArray(0, "tcivnmlst");
        reflector.reflectLongArray(new ArrayList<>(), "rfprzcmdlst");

        scene.reflect(reflector);

        // sub_33E848
        reflector.reflectArray(0, "instances");
        /*reflector.reflectNextObject();
        reflector.reflectExitObject();
        reflector.reflectExitArray();*/

        // sub_6042D0
        //reflector.reflectObject("offerManager");
        //reflector.reflectExitObject();

        // sub_AC87D8
        reflector.reflectObject("techTree");
        reflector.reflectArray(0, "progress");
        reflector.reflectArray(0, "completed");
        reflector.reflectArray(0, "notif");
        reflector.reflectInt(0, "kpoints", 0);
        reflector.reflectExitObject();

        // if (a4 & 1) != 0
        // sub_8E9EDC
        reflector.reflectArray(0, "events");

        // wnotes 1004
        // worker notes?
        reflector.reflectArray(0, "wnotes");/*
        reflector.reflectNextObject();
        reflector.reflectLong(1, "home", 0);
        reflector.reflectBool(false, "res", false);
        reflector.reflectInt(0, "cdata", 0);
        reflector.reflectExitObject();
        reflector.reflectExitArray();*/

        reflector.reflectLong(0, "boost_timer", 0);
        reflector.reflectBool(false, "boost_pause", false);
        reflector.reflectLong(0, "boosts_regen", 0);
        reflector.reflectLong(0, "boosts_spent", 0);
        reflector.reflectInt(0, "boost_fills", 0);
        reflector.reflectInt(0, "last_alliance_level", 1);

        // mail manager

        reflector.reflectInt(0, "leave_reason", 0);
        reflector.reflectIntArray(new ArrayList<>(), "challenge_seen");
        reflector.reflectIntArray(new ArrayList<>(), "challenge_page_seen");
        reflector.reflectArray(0, "respawnCycles");
        reflector.reflectRandom(new LogicRandom(1 + (int) Math.floor(Math.random() * 10)), "respawnRandom");
        reflector.reflectRandom(new LogicRandom(1 + (int) Math.floor(Math.random() * 10)), "mapRandom");
        reflector.reflectRandom(new LogicRandom(1 + (int) Math.floor(Math.random() * 10)), "workerRandom");
        reflector.reflectRandom(new LogicRandom(1 + (int) Math.floor(Math.random() * 10)), "lvlRandom");
        reflector.reflectBool(false, "on_strike", false);
        reflector.reflectBool(false, "joined_nation", false);
        reflector.reflectInt(0, "own_act_c", 0);

        reflector.reflectBool(false, "help_opened", false);
        reflector.reflectBool(false, "map_visited", false);
        reflector.reflectBool(false, "time_estimation_seen", false);
        reflector.reflectBool(false, "photo_mode_seen", false);

        // sub_4BCCB0
        /*reflector.reflectObject("questMan");
        reflector.reflectArray(0, "qarr");
        reflector.reflectRandom(new LogicRandom(1 + Math.floor(Math.random() * 10)), "random");
        reflector.reflectInt(1, "qid", 1);
        reflector.reflectExitObject();
        reflector.reflectObject("cycle");
        reflector.reflectInt(34, "data", 34);
        reflector.reflectInt(0, "id", 0);
        reflector.reflectInt(0, "cd", 0);
        reflector.reflectInt(0, "is", 0);
        reflector.reflectInt(0, "cs", 0);
        reflector.reflectInt(0, "ii", 0);
        reflector.reflectInt(0, "ci", 0);
        reflector.reflectInt(0, "t ", 0);
        reflector.reflectBool(false, "l", false);
        //reflector.reflectReflectablePointerBase(100000, "p", -1);
        reflector.reflectInt(0, "ntt", 0);
        reflector.reflectExitObject()*/

        // sub_9734D8
        reflector.reflectObject("toolInv");
        reflector.reflectArray(0, "tools");
        reflector.reflectRandom(new LogicRandom(4), "random"); // todo
        reflector.reflectInt(30, "cap", 30);
        reflector.reflectExitObject();

        //sub_3C36A0
        reflector.reflectObject("reputation_manager");
        reflector.reflectArray(0, "claimed");
        reflector.reflectArray(0, "income");
        reflector.reflectInt(0, "income_cnt", 0);
        reflector.reflectInt(0, "lsr", 0);
        reflector.reflectInt(0, "mlmr", 0);
        reflector.reflectExitObject();

        //sub_4460F8
        reflector.reflectObject("missionManager");
        reflector.reflectString("", "mn", "");
        reflector.reflectInt(0, "s", 0);
        reflector.reflectBool(false, "r", false);
        reflector.reflectIntArray(new ArrayList<>(), "et");
        reflector.reflectArray(0, "ed");
        reflector.reflectIntArray(new ArrayList<>(), "ev");
        reflector.reflectExitObject();

        //sub_927EB4
        /*reflector.reflectObject("ttphelp");
        // idk what this does/is for
        reflector.reflectExitObject()*/

        // LogicJsonOutReflector::fixReferences

        reflector.reflectInt(3, "boat_energy", 3);
        reflector.reflectInt(0, "boat_energy_reg", 0);
        reflector.reflectInt(3, "chall_energy", 3);
        reflector.reflectInt(0, "chall_energy_reg", 0);
        reflector.reflectInt(3, "constr_energy", 3);
        reflector.reflectInt(0, "constr_energy_reg", 0);
        reflector.reflectInt(0, "move_energy", 0);
        reflector.reflectInt(0, "move_energy_reg", 0);
        reflector.reflectArray(0, "known");
        // ^ if 0 goto LABEL_51

        final boolean playerHasJoinedValley = false; // temp for now
        if (playerHasJoinedValley) {
            // sub_3A6DFC
            reflector.reflectObject("nation");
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
            reflector.reflectInt(0, "expLevel", 0);
            reflector.reflectInt(0, "expPoints", 0);
            reflector.reflectInt(0, "challengeScore", 0);
            reflector.reflectString("nation name", "name", "");
            reflector.reflectInt(1, "memberCount", 0);
            reflector.reflectInt(10, "maxMemberCount", 0);
            reflector.reflectInt(0, "castleLevel", 0);
            reflector.reflectInt(0, "monumentLevel", 0);
            reflector.reflectInt(0, "lastMemberJoinedTick", 0);
            reflector.reflectInt(1, "preferredLanguageId", 0);
            reflector.reflectString("description lol", "desc", "");
            reflector.reflectInt(1, "minLevel", 0);
            reflector.reflectInt(1, "minRep", 0);
            reflector.reflectInt(1, "type", 0);
            reflector.reflectInt(1, "createType", 0);
            reflector.reflectInt(1, "accessType", 0);
            reflector.reflectInt(1, "matchType", 1);
            reflector.reflectString("English", "chatLocale", "");
            reflector.reflectArray(0, "tags");
            // ^ if 0 return

            reflector.reflectInt(1, "rand_index", 0);
            reflector.reflectInt(1, "rand_gen", 0);
            // members 1005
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
            reflector.reflectExitObject();
        }
        reflector.reflectArray(1, "ntfs");
        reflector.reflectNextObject();
        reflector.reflectInt(0, "gid", 0);
        reflector.reflectBool(false, "e", false);
        reflector.reflectInt(0, "ev", 0);
        reflector.reflectLong(0, "tck", 0);
        reflector.reflectLong(0, "nid", 0);
        reflector.reflectExitObject();
        reflector.reflectExitArray();
        // ^ if 0 goto LABEL_106

        // sub_69FF44

        reflector.reflectInt(1, "ntf_chat_pref", 1);
        reflector.reflectBool(true, "ntf_valley", true);
        reflector.reflectBool(true, "ntf_village", true);

        // TODO: sub_3D11B0
        // Array (a1 + 696) + 12

        reflector.reflectIntArray(new ArrayList<>(List.of(0)), "ftue_events");
        reflector.reflectInt(0, "valley_tasks", 0);

        // TODO: sub_BB2548
        reflector.reflectArray(0, "animals");/*
        reflector.reflectNextObject();
        reflector.reflectInt(34, "data", 34);
        reflector.reflectInt(0, "home_id", 0);
        reflector.reflectInt(0, "animal_id", 0);
        reflector.reflectInt("", "name", "");
        reflector.reflectExitObject();
        reflector.reflectExitArray()*/
        // TODO: sub_B17594
        reflector.reflectArray(0, "ures");
        // int d -1
        // long c 0
        // TODO: sub_B17594
        reflector.reflectArray(0, "purchd_prod_bldns");

        reflector.reflectObject("eventManager");
        // sub_5700FC
        reflector.reflectArray(0, "upcoming");
        reflector.reflectArray(0, "active");
        reflector.reflectArray(0, "activeTransientEvents");
        reflector.reflectInt(0, "pendingChronosOfferId", 0);
        reflector.reflectObject("purchaseCounts");
        reflector.reflectIntArray(new ArrayList<>(), "ids");
        reflector.reflectIntArray(new ArrayList<>(), "values");
        reflector.reflectExitObject();
        reflector.reflectObject("seenActiveEventIds");
        reflector.reflectIntArray(new ArrayList<>(), "ids");
        reflector.reflectIntArray(new ArrayList<>(), "values");
        reflector.reflectExitObject();
        reflector.reflectExitObject();
        /* reflector.reflectObject("history");
        // past_members
        reflector.reflectExitObject()*/
        reflector.reflectInt(0, "known_pc", 0);
        reflector.reflectLong(1, "ch_hash", 0); // TODO

        return reflector;
    }
    /*
    public void reflectBuilding(LogicJSONOutReflector reflector, Building data, Object stored) {
        if (data.data.getInstanceId() == 3 || data.data.getInstanceId() == 28) {
            reflector.reflectIntArray(data.spawn_progress, "spawn_progress");
        } else if (data.data.getInstanceId() == 14
                || data.data.getInstanceId() == 7
                || data.data.getInstanceId() == 10) {

        } else if (data.data.getInstanceId() == 2) {
            reflector.reflectIntArray(new ArrayList<>(List.of(0)), "workers");
            reflector.reflectIntArray(new ArrayList<>(), "new_workers");
        } else if (data.data.getInstanceId() == 15) {
            // optional object in
            //reflector.reflectObject("TaskP");
            //reflector.reflectExitObject()/
        } else if (data.data.getInstanceId() == 0 ||
                data.data.getInstanceId() == 1) {
            if (reflector.reflectArray(data.t.size(), "t") != 0) { // item id
                for (int i : data.t) {
                    // LogicReflectable o = new LogicResource(i);
                    // reflector.reflectNextReflectablePointer(o, 3);
                    reflector.reflectNextInt(300000 + i);
                }
                reflector.reflectExitArray();
            }
            reflector.reflectIntArray(data.c, "c"); // count
            reflector.reflectReflectableReferenceArrayInternal(data.queue, new ArrayList<>(), "queue", 1003);
        }
        if (stored != null) {
            reflector.reflectBool(false, "auto", false);
            reflector.reflectBool(true, "man", false); // TODO CHECL ME
            reflector.reflectArray(0, "t");
            reflector.reflectIntArray(new ArrayList<>(), "c");
            reflector.reflectIntArray(new ArrayList<>(), "n");
        }
        reflector.reflectReflectableReferenceArrayInternal(data.m_workers, new ArrayList<>(), "m_workers", -1);

        reflector.reflectExitObject();
    }
    */
}
