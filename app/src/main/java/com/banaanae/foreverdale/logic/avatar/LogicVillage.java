package com.banaanae.foreverdale.logic.avatar;

import com.banaanae.foreverdale.logic.containers.LogicScene;
import com.banaanae.foreverdale.logic.reflectable.nation.LogicNationMember;
import com.banaanae.foreverdale.logic.unknown.ntf;
import com.banaanae.foreverdale.titan.random.LogicRandom;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;
import com.banaanae.foreverdale.titan.time.xTimer;

import java.util.ArrayList;
import java.util.List;

public class LogicVillage {
    private final LogicScene scene;
    public final LogicNation nation;

    public LogicVillage(LogicScene scene, LogicNation nation) {
        this.scene = scene;
        this.nation = nation;
    }

    public void reflect(LogicReflector reflector) {
        // reflector.reflectBool(true, "is_new", false);
        // reflector.reflectInt(11, "version", 0);
        reflector.reflectInt(0, "debug_a", 0);
        reflector.reflectLong(xTimer.getNativeTime(), "check_tok", 0);

        if (false) { // is not new
            reflector.reflectObject("home");
            reflector.reflectLong(1, "id", 0);
            reflector.reflectString("", "name", LogicReflector.DEFAULT_STRING);
            reflector.reflectInt(1, "m_expLevel", 0);
            reflector.reflectInt(12, "m_reputation", 0);
            reflector.reflectInt(12, "m_cumulativeReputation", 0);
            reflector.reflectInt(0, "m_cumulativeValleyReputation", 0);
            reflector.reflectLong(0, "allianceId", 0);
            reflector.reflectInt(0, "Banner", 0); // only if alliance?
            reflector.reflectString("", "m_facebookId", LogicReflector.DEFAULT_STRING);
            reflector.reflectBool(false, "m_nameSetByUser", false);
            reflector.reflectInt(8, "m_expPoints", 0);
            reflector.reflectInt(5, "m_diamonds", 0);
            reflector.reflectInt(0, "m_freeDiamonds", 0);
            reflector.reflectInt(0, "m_score", 0);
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

        // LogicDataSlot
        reflector.reflectArray(0, "achievements");
        reflector.reflectArray(0, "progress");
        reflector.reflectArray(0, "variables");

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
        boolean joinedValley = reflector.reflectBool(nation != null, "joined_nation", false);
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
        reflector.reflectString("", "mn", LogicReflector.DEFAULT_STRING);
        reflector.reflectInt(0, "s", 0);
        reflector.reflectBool(false, "r", false);
        ArrayList<Integer> et = new ArrayList<>();
        //et.add(400000);
        reflector.reflectIntArray(et, "et");
        if (reflector.reflectArray(0, "ed") > 0) {

        } else {
            reflector.reflectIntArray(new ArrayList<>(), "ev");
        }
        reflector.reflectExitObject();

        //sub_927EB4
        /*reflector.reflectObject("ttphelp");
        // idk what this does/is for
        reflector.reflectExitObject()*/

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

        if (joinedValley) {
            // sub_3A6DFC
            reflector.reflectObject("nation");
            assert nation != null;
            nation.reflect(reflector);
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

        new ntf().reflect(reflector);

        // TODO: stringArray
        // Array (a1 + 696) + 12

        reflector.reflectIntArray(new ArrayList<>(List.of(0)), "ftue_events");
        reflector.reflectInt(0, "valley_tasks", 0);

        reflector.reflectReflectableArray(new ArrayList<>(), "animals", 1023);
        reflector.reflectReflectableArray(new ArrayList<>(), "ures", 1001);
        reflector.reflectReflectableArray(new ArrayList<>(), "purchd_prod_bldns", 1001);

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
    }
}
