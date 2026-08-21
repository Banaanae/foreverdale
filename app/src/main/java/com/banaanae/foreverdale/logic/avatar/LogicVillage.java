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

    public int townhall;
    public long boost_timer;
    public boolean boost_pause;
    public long boost_regen;
    public long boost_spent;
    public int boost_fills;
    public int last_alliance_level;
    public boolean help_opened;
    public boolean map_visited;
    public boolean time_estimation_seen;
    public boolean photo_mode_seen;
    public int boat_energy;
    public int boat_energy_reg;
    public int chall_energy;
    public int chall_energy_reg;
    public int constr_energy;
    public int constr_energy_reg;
    public int move_energy;
    public int move_energy_reg;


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
            // LogicClientHome::reflect
        }

        // sub_446B94
        // (a1 + 352) + 16LL
        reflector.reflectIntArray(new ArrayList<>(), "missionhash");

        // LogicDataSlot
        reflector.reflectArray(0, "achievements");
        reflector.reflectArray(0, "progress");
        reflector.reflectArray(0, "variables");

        reflector.reflectArray(0, "techs");
        reflector.reflectInt(townhall, "townhall", 0);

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

        reflector.reflectLong(boost_timer, "boost_timer", 0);
        reflector.reflectBool(boost_pause, "boost_pause", false);
        reflector.reflectLong(boost_regen, "boost_regen", 0);
        reflector.reflectLong(boost_spent, "boost_spent", 0);
        reflector.reflectInt(boost_fills, "boost_fills", 0);
        reflector.reflectInt(last_alliance_level, "last_alliance_level", 1);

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

        reflector.reflectBool(help_opened, "help_opened", false);
        reflector.reflectBool(map_visited, "map_visited", false);
        reflector.reflectBool(time_estimation_seen, "time_estimation_seen", false);
        reflector.reflectBool(photo_mode_seen, "photo_mode_seen", false);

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
        /*reflector.reflectObject("missionManager");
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
        reflector.reflectExitObject();*/

        //sub_927EB4
        /*reflector.reflectObject("ttphelp");
        // idk what this does/is for
        reflector.reflectExitObject()*/

        reflector.reflectInt(boat_energy, "boat_energy", 3);
        reflector.reflectInt(boat_energy_reg, "boat_energy_reg", 0);
        reflector.reflectInt(chall_energy, "chall_energy", 3);
        reflector.reflectInt(chall_energy_reg, "chall_energy_reg", 0);
        reflector.reflectInt(constr_energy, "constr_energy", 3);
        reflector.reflectInt(constr_energy_reg, "constr_energy_reg", 0);
        reflector.reflectInt(move_energy, "move_energy", 0);
        reflector.reflectInt(move_energy_reg, "move_energy_reg", 0);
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
