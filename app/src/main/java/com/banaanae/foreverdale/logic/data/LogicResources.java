package com.banaanae.foreverdale.logic.data;

import com.banaanae.foreverdale.titan.Debugger;
import com.banaanae.foreverdale.titan.csv.CSVNode;
import java.util.ArrayList;
import java.util.List;

public class LogicResources {
    static LogicGameDataTables dataTables = new LogicGameDataTables();
    public static List<LogicDataTableResource> createDataTableResourcesArray() {
        final List<LogicDataTableResource> DataTables = new ArrayList<>();

        DataTables.add(new LogicDataTableResource("csv_logic/buildings.csv", LogicData.LogicDataType.BUILDINGS, 0));
        DataTables.add(new LogicDataTableResource("csv_logic/boats.csv", LogicData.LogicDataType.BOATS, 0));
        DataTables.add(new LogicDataTableResource("csv_logic/resources.csv", LogicData.LogicDataType.RESOURCES, 0));
        DataTables.add(new LogicDataTableResource("csv_logic/building_classes.csv", LogicData.LogicDataType.BUILDING_CLASSES, 0));
        DataTables.add(new LogicDataTableResource("csv_logic/obstacles.csv", LogicData.LogicDataType.OBSTACLES, 0));
        DataTables.add(new LogicDataTableResource("csv_logic/carts.csv", LogicData.LogicDataType.CARTS, 0));
        DataTables.add(new LogicDataTableResource("csv_logic/experience_levels.csv", LogicData.LogicDataType.EXPERIENCE_LEVELS, 0));
        // DataTables.add(new LogicDataTableResource("csv_logic/globals.csv", LogicData.LogicDataType.GLOBALS, 0));
        DataTables.add(new LogicDataTableResource("csv_logic/townhall_levels.csv", LogicData.LogicDataType.TOWNHALL_LEVELS, 0));
        DataTables.add(new LogicDataTableResource("csv_client/resource_packs.csv", LogicData.LogicDataType.RESOURCE_PACKS, 0));
        DataTables.add(new LogicDataTableResource("csv_logic/missions.csv", LogicData.LogicDataType.MISSIONS, 0));
        DataTables.add(new LogicDataTableResource("csv_logic/achievements.csv", LogicData.LogicDataType.ACHIEVEMENTS, 0));
        DataTables.add(new LogicDataTableResource("csv_client/credits.csv", LogicData.LogicDataType.CREDITS, 0));
        DataTables.add(new LogicDataTableResource("csv_client/hints.csv", LogicData.LogicDataType.HINTS, 0));
        // DataTables.add(new LogicDataTableResource("csv_logic/banner_layers.csv", LogicData.LogicDataType.BANNER_LAYERS, 0));
        DataTables.add(new LogicDataTableResource("csv_logic/variables.csv", LogicData.LogicDataType.VARIABLES, 0));
        DataTables.add(new LogicDataTableResource("csv_logic/offers.csv", LogicData.LogicDataType.OFFERS, 0));
        DataTables.add(new LogicDataTableResource("csv_logic/calendar_event_functions.csv", LogicData.LogicDataType.CALENDAR_EVENT_FUNCTIONS, 0));
        DataTables.add(new LogicDataTableResource("csv_client/event_entries.csv", LogicData.LogicDataType.EVENT_ENTRIES, 0));
        DataTables.add(new LogicDataTableResource("csv_client/deeplinks.csv", LogicData.LogicDataType.DEEPLINKS, 0));
        DataTables.add(new LogicDataTableResource("csv_logic/workers.csv", LogicData.LogicDataType.WORKERS, 0));
        DataTables.add(new LogicDataTableResource("csv_logic/professions.csv", LogicData.LogicDataType.PROFESSIONS, 0));
        // DataTables.add(new LogicDataTableResource("csv_client/names.csv", LogicData.LogicDataType.NAMES, 0));
        DataTables.add(new LogicDataTableResource("csv_logic/cycles.csv", LogicData.LogicDataType.CYCLES, 0));
        DataTables.add(new LogicDataTableResource("csv_client/collision_shapes.csv", LogicData.LogicDataType.COLLISION_SHAPES, 0));
        DataTables.add(new LogicDataTableResource("csv_logic/techs.csv", LogicData.LogicDataType.TECHS, 0));
        // DataTables.add(new LogicDataTableResource("csv_client/animations.csv", LogicData.LogicDataType.ANIMATIONS, 0));
        DataTables.add(new LogicDataTableResource("csv_logic/nation_techtree_rows.csv", LogicData.LogicDataType.NATION_TECHTREE_ROWS, 0));
        DataTables.add(new LogicDataTableResource("csv_logic/quests.csv", LogicData.LogicDataType.QUESTS, 0));
        DataTables.add(new LogicDataTableResource("csv_logic/tools.csv", LogicData.LogicDataType.TOOLS, 0));
        DataTables.add(new LogicDataTableResource("csv_client/carriers.csv", LogicData.LogicDataType.CARRIERS, 0));
        DataTables.add(new LogicDataTableResource("csv_logic/tool_probabilities.csv", LogicData.LogicDataType.TOOL_PROBABILITIES, 0));
        DataTables.add(new LogicDataTableResource("csv_logic/challenges.csv", LogicData.LogicDataType.CHALLENGES, 0));
        DataTables.add(new LogicDataTableResource("csv_logic/perks.csv", LogicData.LogicDataType.PERKS, 0));
        DataTables.add(new LogicDataTableResource("csv_logic/reward_probabilities.csv", LogicData.LogicDataType.REWARD_PROBABILITIES, 0));
        DataTables.add(new LogicDataTableResource("csv_logic/landmarks.csv", LogicData.LogicDataType.LANDMARKS, 0));
        DataTables.add(new LogicDataTableResource("csv_logic/techtree_rows.csv", LogicData.LogicDataType.TECHTREE_ROWS, 0));
        DataTables.add(new LogicDataTableResource("csv_logic/village_locations.csv", LogicData.LogicDataType.VILLAGE_LOCATIONS, 0));
        DataTables.add(new LogicDataTableResource("csv_logic/nation_buildings.csv", LogicData.LogicDataType.NATION_BUILDINGS, 0));
        DataTables.add(new LogicDataTableResource("csv_logic/animals.csv", LogicData.LogicDataType.ANIMALS, 0));
        DataTables.add(new LogicDataTableResource("csv_logic/nation_building_locations.csv", LogicData.LogicDataType.NATION_BUILDING_LOCATIONS, 0));
        // DataTables.add(new LogicDataTableResource("csv_logic/roads.csv", LogicData.LogicDataType.ROADS, 0));
        DataTables.add(new LogicDataTableResource("csv_client/landmarks_propagation.csv", LogicData.LogicDataType.LANDMARKS_PROPAGATION, 0));
        DataTables.add(new LogicDataTableResource("csv_client/landmarks_groups.csv", LogicData.LogicDataType.LANDMARKS_GROUPS, 0));
        DataTables.add(new LogicDataTableResource("csv_logic/specialties.csv", LogicData.LogicDataType.SPECIALTIES, 0));
        DataTables.add(new LogicDataTableResource("csv_logic/chests.csv", LogicData.LogicDataType.CHESTS, 0));
        DataTables.add(new LogicDataTableResource("csv_logic/nation_techs.csv", LogicData.LogicDataType.NATION_TECHS, 0));
        DataTables.add(new LogicDataTableResource("csv_logic/tasks.csv", LogicData.LogicDataType.TASKS, 0));
        DataTables.add(new LogicDataTableResource("csv_logic/resource_recipes.csv", LogicData.LogicDataType.RESOURCE_RECIPES, 0));
        // DataTables.add(new LogicDataTableResource("csv_logic/village_starting_layout.csv", LogicData.LogicDataType.VILLAGE_STARTING_LAYOUT, 0));
        DataTables.add(new LogicDataTableResource("csv_logic/building_tasks.csv", LogicData.LogicDataType.BUILDING_TASKS, 0));
        DataTables.add(new LogicDataTableResource("csv_logic/reputation_milestones.csv", LogicData.LogicDataType.REPUTATION_MILESTONES, 0));
        // DataTables.add(new LogicDataTableResource("csv_client/character_gfx.csv", LogicData.LogicDataType.CHARACTER_GFX, 0));
        // DataTables.add(new LogicDataTableResource("csv_client/character_gfx_mod.csv", LogicData.LogicDataType.CHARACTER_GFX_MOD, 0));
        DataTables.add(new LogicDataTableResource("csv_logic/village_task_batches.csv", LogicData.LogicDataType.VILLAGE_TASK_BATCHES, 0));
        DataTables.add(new LogicDataTableResource("csv_logic/nation_experience_levels.csv", LogicData.LogicDataType.NATION_EXPERIENCE_LEVELS, 0));
        DataTables.add(new LogicDataTableResource("csv_logic/npcs.csv", LogicData.LogicDataType.NPCS, 0));
        DataTables.add(new LogicDataTableResource("csv_logic/potion_probabilities.csv", LogicData.LogicDataType.POTION_PROBABILITIES, 0));
        DataTables.add(new LogicDataTableResource("csv_logic/ingredient_probabilities.csv", LogicData.LogicDataType.INGREDIENT_PROBABILITIES, 0));
        DataTables.add(new LogicDataTableResource("csv_logic/notifications.csv", LogicData.LogicDataType.NOTIFICATIONS, 0));
        DataTables.add(new LogicDataTableResource("csv_logic/resource_categories.csv", LogicData.LogicDataType.RESOURCE_CATEGORIES, 0));
        DataTables.add(new LogicDataTableResource("csv_client/device_profiles.csv", LogicData.LogicDataType.DEVICE_PROFILES, 0));
        DataTables.add(new LogicDataTableResource("csv_logic/tilemaps.csv", LogicData.LogicDataType.TILEMAPS, 0));
        DataTables.add(new LogicDataTableResource("csv_logic/advices.csv", LogicData.LogicDataType.ADVICES, 0));
        DataTables.add(new LogicDataTableResource("csv_logic/matchmaking_activity_scores.csv", LogicData.LogicDataType.MATCHMAKING_ACTIVITY_SCORES, 0));
        DataTables.add(new LogicDataTableResource("csv_logic/valley_tags.csv", LogicData.LogicDataType.VALLEY_TAGS, 0));
        DataTables.add(new LogicDataTableResource("csv_logic/task_resource_groups.csv", LogicData.LogicDataType.TASK_RESOURCE_GROUPS, 0));
        DataTables.add(new LogicDataTableResource("csv_client/character_skins.csv", LogicData.LogicDataType.CHARACTER_SKINS, 0));
        DataTables.add(new LogicDataTableResource("csv_logic/trade_partners.csv", LogicData.LogicDataType.TRADE_PARTNERS, 0));
        DataTables.add(new LogicDataTableResource("csv_logic/offer_groups.csv", LogicData.LogicDataType.OFFER_GROUPS, 0));
        DataTables.add(new LogicDataTableResource("csv_logic/offer_cycles.csv", LogicData.LogicDataType.OFFER_CYCLES, 0));
        DataTables.add(new LogicDataTableResource("csv_logic/nation_challenge_locations.csv", LogicData.LogicDataType.NATION_CHALLENGE_LOCATIONS, 0));
        DataTables.add(new LogicDataTableResource("csv_logic/ftue_analytic_events.csv", LogicData.LogicDataType.FTUE_ANALYTIC_EVENTS, 0));
        DataTables.add(new LogicDataTableResource("csv_client/news.csv", LogicData.LogicDataType.NEWS, 0));
        DataTables.add(new LogicDataTableResource("csv_client/building_skins.csv", LogicData.LogicDataType.BUILDING_SKINS, 0));
        DataTables.add(new LogicDataTableResource("csv_client/social_networks.csv", LogicData.LogicDataType.SOCIAL_NETWORKS, 0));
        DataTables.add(new LogicDataTableResource("csv_client/valley_action_reasons.csv", LogicData.LogicDataType.VALLEY_ACTION_REASONS, 0));
        DataTables.add(new LogicDataTableResource("csv_client/chat_locales.csv", LogicData.LogicDataType.CHAT_LOCALES, 0));
        DataTables.add(new LogicDataTableResource("csv_logic/offer_pages.csv", LogicData.LogicDataType.OFFER_PAGES, 0));
        DataTables.add(new LogicDataTableResource("csv_logic/calendar.csv", LogicData.LogicDataType.CALENDAR, 0));
        DataTables.add(new LogicDataTableResource("csv_client/music.csv", LogicData.LogicDataType.MUSIC, 0));
        DataTables.add(new LogicDataTableResource("csv_logic/countries.csv", LogicData.LogicDataType.COUNTRIES, 0));
        DataTables.add(new LogicDataTableResource("csv_client/helpshift.csv", LogicData.LogicDataType.HELPSHIFT, 0));
        DataTables.add(new LogicDataTableResource("csv_client/billing_packages.csv", LogicData.LogicDataType.BILLING_PACKAGES, 0));
        DataTables.add(new LogicDataTableResource("csv_client/boombox.csv", LogicData.LogicDataType.BOOMBOX, 0));
        // DataTables.add(new LogicDataTableResource("csv_client/faq.csv", LogicData.LogicDataType.FAQ, 0));;
        
        return DataTables;
    }
    
    public static void load(List<LogicDataTableResource> resources, int id, CSVNode node) {
        final LogicDataTableResource resource = resources.get(id);
        switch (resource.getTableType()) {
            case 0 -> dataTables.initDataTable(node, resource.getTableIndex());
            case 3 -> { /* StringTable */ }
            default -> Debugger.error("LogicResources::Invalid resource type");
        }
        if (resources.size() - 1 == id)
            dataTables.createReferences();
    }
}
