package com.banaanae.foreverdale.logic.data;

import com.banaanae.foreverdale.logic.data.TablesData.*;
import com.banaanae.foreverdale.titan.Debugger;
import com.banaanae.foreverdale.titan.GlobalID;
import com.banaanae.foreverdale.titan.csv.CSVRow;
import com.banaanae.foreverdale.titan.csv.CSVTable;

import java.util.ArrayList;
import java.util.List;

public class LogicDataTable {
    int tableIndex = 0;
    String tableName = "";
    boolean loaded = false;
    boolean loaded2 = false;

    CSVTable table;
    List<LogicData> items;

    public LogicDataTable(CSVTable table, int index) {
        this.tableIndex = index;
        this.table = table;
        this.items = new ArrayList<>();

        loadTable();
    }

    public final void loadTable() {
        for (int i = 0; i < this.table.getRowCountOfCSVRow(); i++) {
            this.addItem(this.table.getRowAt(i));
        }
    }

    public void setTable(CSVTable table) {
        this.table = table;

        for (int i = 0; i < this.items.size(); i++) {
            this.items.get(i).setCSVRow(table.getRowAt(i));
        }
    }

    public void addItem(CSVRow row) {
        this.items.add(this.createItem(row));
    }

    public LogicData createItem(CSVRow row) {
        LogicData data = null;

        switch (this.tableIndex) {
            case LogicData.LogicDataType.BUILDINGS:
                data = new LogicBuildingData(row, this);
                break;
            case LogicData.LogicDataType.BOATS:
                data = new LogicBoatData(row, this);
                break;
            case LogicData.LogicDataType.RESOURCES:
                data = new LogicResourceData(row, this);
                break;
            case LogicData.LogicDataType.BUILDING_CLASSES:
                data = new LogicBuildingClassData(row, this);
                break;
            case LogicData.LogicDataType.OBSTACLES:
                data = new LogicObstacleData(row, this);
                break;
            //case LogicData.LogicDataType.CARTS:
            //    data = new LogicCartData(row, this);
            //    break;
            case LogicData.LogicDataType.EXPERIENCE_LEVELS:
                data = new LogicExperienceLevelData(row, this);
                break;
            //case LogicData.LogicDataType.GLOBALS:
            //    data = new LogicGlobalData(row, this);
            //    break;
            case LogicData.LogicDataType.TOWNHALL_LEVELS:
                data = new LogicTownhallLevelData(row, this);
                break;
            case LogicData.LogicDataType.RESOURCE_PACKS:
                data = new LogicResourcePackData(row, this);
                break;
            case LogicData.LogicDataType.MISSIONS:
                data = new LogicMissionData(row, this);
                break;
            case LogicData.LogicDataType.ACHIEVEMENTS:
                data = new LogicAchievementData(row, this);
                break;
            case LogicData.LogicDataType.CREDITS:
                data = new LogicCreditsData(row, this);
                break;
            case LogicData.LogicDataType.HINTS:
                data = new LogicHintData(row, this);
                break;
            //case LogicData.LogicDataType.BANNER_LAYERS:
            //    data = new LogicBannerLayerData(row, this);
            //    break;
            case LogicData.LogicDataType.VARIABLES:
                data = new LogicVariablesData(row, this);
                break;
            case LogicData.LogicDataType.OFFERS:
                data = new LogicOfferData(row, this);
                break;
            case LogicData.LogicDataType.CALENDAR_EVENT_FUNCTIONS:
                data = new LogicCalendarEventFunctionData(row, this);
                break;
            case LogicData.LogicDataType.EVENT_ENTRIES:
                data = new LogicEventEntryData(row, this);
                break;
            case LogicData.LogicDataType.DEEPLINKS:
                data = new LogicDeeplinkData(row, this);
                break;
            case LogicData.LogicDataType.WORKERS:
                data = new LogicWorkerData(row, this);
                break;
            case LogicData.LogicDataType.PROFESSIONS:
                data = new LogicProfessionData(row, this);
                break;
            case LogicData.LogicDataType.NAMES:
                data = new LogicNameData(row, this);
                break;
            case LogicData.LogicDataType.CYCLES:
                data = new LogicCycleData(row, this);
                break;
            case LogicData.LogicDataType.COLLISION_SHAPES:
                data = new LogicCollisionShapeData(row, this);
                break;
            case LogicData.LogicDataType.TECHS:
                data = new LogicTechData(row, this);
                break;
            //case LogicData.LogicDataType.ANIMATIONS:
            //    data = new LogicAnimationData(row, this);
            //    break;
            case LogicData.LogicDataType.NATION_TECHTREE_ROWS:
                data = new LogicNationTechtreeRowData(row, this);
                break;
            case LogicData.LogicDataType.QUESTS:
                data = new LogicQuestData(row, this);
                break;
            case LogicData.LogicDataType.TOOLS:
                data = new LogicToolData(row, this);
                break;
            case LogicData.LogicDataType.CARRIERS:
                data = new LogicCarrierData(row, this);
                break;
            case LogicData.LogicDataType.TOOL_PROBABILITIES:
                data = new LogicToolProbabilityData(row, this);
                break;
            case LogicData.LogicDataType.CHALLENGES:
                data = new LogicChallengeData(row, this);
                break;
            case LogicData.LogicDataType.PERKS:
                data = new LogicPerkData(row, this);
                break;
            case LogicData.LogicDataType.REWARD_PROBABILITIES:
                data = new LogicRewardProbabilityData(row, this);
                break;
            case LogicData.LogicDataType.LANDMARKS:
                data = new LogicLandmarkData(row, this);
                break;
            case LogicData.LogicDataType.TECHTREE_ROWS:
                data = new LogicTechtreeRowData(row, this);
                break;
            case LogicData.LogicDataType.VILLAGE_LOCATIONS:
                data = new LogicVillageLocationData(row, this);
                break;
            case LogicData.LogicDataType.NATION_BUILDINGS:
                data = new LogicNationBuildingData(row, this);
                break;
            case LogicData.LogicDataType.ANIMALS:
                data = new LogicAnimalData(row, this);
                break;
            case LogicData.LogicDataType.NATION_BUILDING_LOCATIONS:
                data = new LogicNationBuildingLocationData(row, this);
                break;
            //case LogicData.LogicDataType.ROADS:
            //    data = new LogicRoadData(row, this);
            //    break;
            case LogicData.LogicDataType.LANDMARKS_PROPAGATION:
                data = new LogicLandmarksPropagationData(row, this);
                break;
            case LogicData.LogicDataType.LANDMARKS_GROUPS:
                data = new LogicLandmarksGroupData(row, this);
                break;
            case LogicData.LogicDataType.SPECIALTIES:
                data = new LogicSpecialtyData(row, this);
                break;
            case LogicData.LogicDataType.CHESTS:
                data = new LogicChestData(row, this);
                break;
            case LogicData.LogicDataType.NATION_TECHS:
                data = new LogicNationTechData(row, this);
                break;
            case LogicData.LogicDataType.TASKS:
                data = new LogicTaskData(row, this);
                break;
            case LogicData.LogicDataType.RESOURCE_RECIPES:
                data = new LogicResourceRecipeData(row, this);
                break;
            //case LogicData.LogicDataType.VILLAGE_STARTING_LAYOUT:
            //    data = new LogicVillageStartingLayoutData(row, this);
            //    break;
            case LogicData.LogicDataType.BUILDING_TASKS:
                data = new LogicBuildingTaskData(row, this);
                break;
            case LogicData.LogicDataType.REPUTATION_MILESTONES:
                data = new LogicReputationMilestoneData(row, this);
                break;
            case LogicData.LogicDataType.CHARACTER_GFX:
                data = new LogicCharacterGfxData(row, this);
                break;
            case LogicData.LogicDataType.CHARACTER_GFX_MOD:
                data = new LogicCharacterGfxModData(row, this);
                break;
            case LogicData.LogicDataType.VILLAGE_TASK_BATCHES:
                data = new LogicVillageTaskBatchData(row, this);
                break;
            case LogicData.LogicDataType.NATION_EXPERIENCE_LEVELS:
                data = new LogicNationExperienceLevelData(row, this);
                break;
            case LogicData.LogicDataType.NPCS:
                data = new LogicNpcData(row, this);
                break;
            case LogicData.LogicDataType.POTION_PROBABILITIES:
                data = new LogicPotionProbabilityData(row, this);
                break;
            case LogicData.LogicDataType.INGREDIENT_PROBABILITIES:
                data = new LogicIngredientProbabilityData(row, this);
                break;
            case LogicData.LogicDataType.NOTIFICATIONS:
                data = new LogicNotificationData(row, this);
                break;
            case LogicData.LogicDataType.RESOURCE_CATEGORIES:
                data = new LogicResourceCategoryData(row, this);
                break;
            case LogicData.LogicDataType.DEVICE_PROFILES:
                data = new LogicDeviceProfileData(row, this);
                break;
            case LogicData.LogicDataType.TILEMAPS:
                data = new LogicTilemapData(row, this);
                break;
            case LogicData.LogicDataType.ADVICES:
                data = new LogicAdviceData(row, this);
                break;
            case LogicData.LogicDataType.MATCHMAKING_ACTIVITY_SCORES:
                data = new LogicMatchmakingActivityScoreData(row, this);
                break;
            case LogicData.LogicDataType.VALLEY_TAGS:
                data = new LogicValleyTagData(row, this);
                break;
            case LogicData.LogicDataType.TASK_RESOURCE_GROUPS:
                data = new LogicTaskResourceGroupData(row, this);
                break;
            case LogicData.LogicDataType.CHARACTER_SKINS:
                data = new LogicCharacterSkinData(row, this);
                break;
            case LogicData.LogicDataType.TRADE_PARTNERS:
                data = new LogicTradePartnerData(row, this);
                break;
            case LogicData.LogicDataType.OFFER_GROUPS:
                data = new LogicOfferGroupData(row, this);
                break;
            case LogicData.LogicDataType.OFFER_CYCLES:
                data = new LogicOfferCycleData(row, this);
                break;
            case LogicData.LogicDataType.NATION_CHALLENGE_LOCATIONS:
                data = new LogicNationChallengeLocationData(row, this);
                break;
            case LogicData.LogicDataType.FTUE_ANALYTIC_EVENTS:
                data = new LogicFtueAnalyticEventData(row, this);
                break;
            case LogicData.LogicDataType.NEWS:
                data = new LogicNewsData(row, this);
                break;
            case LogicData.LogicDataType.BUILDING_SKINS:
                data = new LogicBuildingSkinData(row, this);
                break;
            case LogicData.LogicDataType.SOCIAL_NETWORKS:
                data = new LogicSocialNetworkData(row, this);
                break;
            case LogicData.LogicDataType.VALLEY_ACTION_REASONS:
                data = new LogicValleyActionReasonData(row, this);
                break;
            case LogicData.LogicDataType.CHAT_LOCALES:
                data = new LogicChatLocaleData(row, this);
                break;
            case LogicData.LogicDataType.OFFER_PAGES:
                data = new LogicOfferPageData(row, this);
                break;
            case LogicData.LogicDataType.CALENDAR:
                data = new LogicCalendarData(row, this);
                break;
            case LogicData.LogicDataType.MUSIC:
                data = new LogicMusicData(row, this);
                break;
            case LogicData.LogicDataType.COUNTRIES:
                data = new LogicCountryData(row, this);
                break;
            case LogicData.LogicDataType.HELPSHIFT:
                data = new LogicHelpshiftData(row, this);
                break;
            case LogicData.LogicDataType.BILLING_PACKAGES:
                data = new LogicBillingPackageData(row, this);
                break;
            case LogicData.LogicDataType.BOOMBOX:
                data = new LogicBoomboxData(row, this);
                break;
            case LogicData.LogicDataType.FAQ:
                data = new LogicFaqData(row, this);
                break;

            default:
                Debugger.error("Invalid data table index: " + this.tableIndex);
        }

        return data;
    }

    public void createReferences() {
        if (!this.loaded) {
            for (int i = 0; i < this.items.size(); i++) {
                if (this.items.get(i) == null) {
                    Debugger.error(String.format("LogicDataTable::createReferences() - Item at table (%s) is null! Row: %d"
                            , this.tableIndex, i));
                    continue;
                }
                this.items.get(i).createReferences();
            }

            this.loaded = true;
        }
    }

    public void createReferences2() {
        if (!this.loaded2) {
            for (int i = 0; i < this.items.size(); i++) {
                if (this.items.get(i) == null)
                    continue;
                this.items.get(i).createReferences2();
            }

            this.loaded2 = true;
        }
    }

    public LogicData getItemAt(int index) {
        return this.items.get(index);
    }

    public LogicData getDataByName(String name) {
        if (name != null && !name.isEmpty()) {
            for (final LogicData data : this.items) {
                if (data.getName().equals(name))
                    return data;
            }

            Debugger.warning("CSV row has an invalid name:", name);
        }

        return null;
    }

    public Object getItemById(int globalId) {
        final int instanceId = GlobalID.getInstanceId(globalId);

        if (instanceId < 0 || instanceId >= this.items.size()) {
            Debugger.warning(String.format("LogicDataTable::getItemById() - Instance id out of bounds! %d / %d"
                    , instanceId + 1, items.size()));
            return null;
        }

        return this.items.get(instanceId);
    }

    public CSVTable getCSVTable() {
        return this.table;
    }

    public int getItemCount() {
        return this.items.size();
    }

    public int getTableIndex() {
        return this.tableIndex;
    }

    public String getTableName() {
        return this.tableName;
    }

    public void setName(String name) {
        this.tableName = name;
    }
}
