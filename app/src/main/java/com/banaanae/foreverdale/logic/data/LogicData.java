package com.banaanae.foreverdale.logic.data;

import com.banaanae.foreverdale.titan.Debugger;
import com.banaanae.foreverdale.titan.GlobalID;
import com.banaanae.foreverdale.titan.csv.CSVRow;
import com.banaanae.foreverdale.titan.reflectable.LogicReflectable;
import com.banaanae.foreverdale.titan.reflector.LogicReflector;

public class LogicData extends LogicReflectable {
    int globalId = 0;
    
    public CSVRow row = null;
    LogicDataTable table = null;
    
    public final class LogicDataType {
        public static final int BUILDINGS = 1;
        public static final int BOATS = 2;
        public static final int RESOURCES = 3;
        public static final int BUILDING_CLASSES = 4;
        public static final int OBSTACLES = 5;
        public static final int CARTS = 6;
        public static final int EXPERIENCE_LEVELS = 8;
        public static final int GLOBALS = 10;
        public static final int TOWNHALL_LEVELS = 11;
        public static final int RESOURCE_PACKS = 12;
        public static final int MISSIONS = 13;
        public static final int ACHIEVEMENTS = 15;
        public static final int CREDITS = 16;
        public static final int HINTS = 18;
        public static final int BANNER_LAYERS = 22;
        public static final int VARIABLES = 25;
        public static final int OFFERS = 26;
        public static final int CALENDAR_EVENT_FUNCTIONS = 27;
        public static final int EVENT_ENTRIES = 29;
        public static final int DEEPLINKS = 30;
        public static final int WORKERS = 31;
        public static final int PROFESSIONS = 32;
        public static final int NAMES = 33;
        public static final int CYCLES = 34;
        public static final int COLLISION_SHAPES = 35;
        public static final int TECHS = 36;
        public static final int ANIMATIONS = 39;
        public static final int NATION_TECHTREE_ROWS = 40;
        public static final int QUESTS = 41;
        public static final int TOOLS = 42;
        public static final int CARRIERS = 43;
        public static final int TOOL_PROBABILITIES = 44;
        public static final int CHALLENGES = 45;
        public static final int PERKS = 46;
        public static final int REWARD_PROBABILITIES = 47;
        public static final int LANDMARKS = 48;
        public static final int TECHTREE_ROWS = 49;
        public static final int VILLAGE_LOCATIONS = 50;
        public static final int NATION_BUILDINGS = 51;
        public static final int ANIMALS = 52;
        public static final int NATION_BUILDING_LOCATIONS = 53;
        public static final int ROADS = 54;
        public static final int LANDMARKS_PROPAGATION = 55;
        public static final int LANDMARKS_GROUPS = 56;
        public static final int SPECIALTIES = 57;
        public static final int CHESTS = 58;
        public static final int NATION_TECHS = 59;
        public static final int TASKS = 60;
        public static final int RESOURCE_RECIPES = 61;
        public static final int VILLAGE_STARTING_LAYOUT = 62;
        public static final int BUILDING_TASKS = 63;
        public static final int REPUTATION_MILESTONES = 64;
        public static final int CHARACTER_GFX = 65;
        public static final int CHARACTER_GFX_MOD = 66;
        public static final int VILLAGE_TASK_BATCHES = 67;
        public static final int NATION_EXPERIENCE_LEVELS = 68;
        public static final int NPCS = 69;
        public static final int POTION_PROBABILITIES = 70;
        public static final int INGREDIENT_PROBABILITIES = 71;
        public static final int NOTIFICATIONS = 72;
        public static final int RESOURCE_CATEGORIES = 74;
        public static final int DEVICE_PROFILES = 75;
        public static final int TILEMAPS = 76;
        public static final int ADVICES = 77;
        public static final int MATCHMAKING_ACTIVITY_SCORES = 78;
        public static final int VALLEY_TAGS = 79;
        public static final int TASK_RESOURCE_GROUPS = 80;
        public static final int CHARACTER_SKINS = 81;
        public static final int TRADE_PARTNERS = 82;
        public static final int OFFER_GROUPS = 83;
        public static final int OFFER_CYCLES = 84;
        public static final int NATION_CHALLENGE_LOCATIONS = 85;
        public static final int FTUE_ANALYTIC_EVENTS = 86;
        public static final int NEWS = 87;
        public static final int BUILDING_SKINS = 88;
        public static final int SOCIAL_NETWORKS = 89;
        public static final int VALLEY_ACTION_REASONS = 90;
        public static final int CHAT_LOCALES = 91;
        public static final int OFFER_PAGES = 92;
        public static final int CALENDAR = 93;
        public static final int MUSIC = 4005;
        public static final int COUNTRIES = 4006;
        public static final int HELPSHIFT = 4007;
        public static final int BILLING_PACKAGES = 4008;
        public static final int BOOMBOX = 4009;
        public static final int FAQ = 4010;
        
        private LogicDataType() {}
    }
    
    public LogicData(CSVRow row, LogicDataTable table) {
        this.row = row;
        this.table = table;
        
        this.globalId = GlobalID.createGlobalId(table.getTableIndex(), table.getItemCount());
    }
    
    public void createReferences() {}
    public void createReferences2() {}
    
    public void setCSVRow(CSVRow row) {
        this.row = row;
    }
    
    public int getArraySize(String columnName) {
        return this.row.getArraySize(columnName);
    }
    
    public int getDataType() {
        return this.table.getTableIndex();
    }
    
    public int getGlobalId() {
        return globalId;
    }
    
    public int getInstanceId() {
        return GlobalID.getInstanceId(globalId);
    }
    
    public int getColumnIndex(String name) {
        final int columnIndex = row.getColumnIndexByName(name);
        
        if (columnIndex == -1)
            Debugger.warning(String.format("Unable to find column %s from %s", name, getDebuggerName()));
        
        return columnIndex;
    }
    
    public String getDebuggerName() {
        return String.format("%s (%s)", row.getName(), table.getTableName());
    }
    
    public boolean getBooleanValue(String columnName, int index) {
        return this.row.getBooleanValue(columnName, index);
    }

    public boolean getClampedBooleanValue(String columnName, int index) {
        return this.row.getClampedBooleanValueAt(columnName, index);
    }

    public int getIntegerValue(String columnName, int index) {
        return this.row.getIntegerValue(columnName, index);
    }

    public int getClampedIntegerValue(String columnName, int index) {
        return this.row.getClampedIntegerValueAt(columnName, index);
    }

    public String getValue(String columnName, int index) {
        return this.row.getValue(columnName, index);
    }

    public String getClampedValue(String columnName, int index) {
        return this.row.getClampedValueAt(columnName, index);
    }

    public String getName() {
        return this.row.getName();
    }

    // Reflector
    // Non-reflector games don't have this

    public int getReflectableType() {
        return getDataType();
    }

    @Override
    public void reflect(LogicReflector reflector) {
    }

    public int getReflectableId() {
        return globalId;
    }
}
