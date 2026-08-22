CREATE TABLE accounts
(
    account_id    bigserial PRIMARY KEY,
    account_token varchar(40) NOT NULL,
    mute_duration int,
    ban_duration  int,
    ban_reason    text
);

CREATE TABLE avatars
(
    account_id           bigint NOT NULL,

    townhall             int     DEFAULT 0,

    boost_timer          bigint  DEFAULT 0,
    boost_pause          boolean DEFAULT false,
    boost_regen          bigint  DEFAULT 0,
    boost_spent          bigint  DEFAULT 0,
    boost_fills          int     DEFAULT 0,

    last_alliance_level  int     DEFAULT 0,

    help_opened          boolean DEFAULT false,
    map_visited          boolean DEFAULT false,
    time_estimation_seen boolean DEFAULT false,
    photo_mode_seen      boolean DEFAULT false,

    boat_energy          int     DEFAULT 3,
    boat_energy_reg      int     DEFAULT 0,
    chall_energy         int     DEFAULT 0,
    chall_energy_reg     int     DEFAULT 0,
    constr_energy        int     DEFAULT 3,
    constr_energy_reg    int     DEFAULT 0,
    move_energy          int     DEFAULT 0,
    move_energy_reg      int     DEFAULT 0,

    CONSTRAINT pk_avatar PRIMARY KEY (account_id),

    CONSTRAINT fk_avatar_account_id
        FOREIGN KEY (account_id)
            REFERENCES accounts (account_id)
);

CREATE TABLE homes
(
    account_id                      bigint NOT NULL,

    name                            text    DEFAULT '',
    exp_level                       int     DEFAULT 0,
    reputation                      int     DEFAULT 0,
    cumulative_reputation           int     DEFAULT 0,
    cumulative_valley_reputation    int     DEFAULT 0,
    banner                          int     DEFAULT 0,
    name_set_by_user                boolean DEFAULT true,
    exp_points                      int     DEFAULT 0,
    diamonds                        int     DEFAULT 0,
    free_diamonds                   int     DEFAULT 0,
    score                           int     DEFAULT 0,
    on_strike                       bigint  DEFAULT 0,
    last_seen_time                  int    NOT NULL,
    is_time_zone_offset_set         boolean DEFAULT false,
    time_zone_offset                int     DEFAULT 0,
    name_change_locked_time_seconds bigint  DEFAULT 0,

    CONSTRAINT pk_home PRIMARY KEY (account_id),

    CONSTRAINT fk_home_account_id
        FOREIGN KEY (account_id)
            REFERENCES avatars (account_id)
);

CREATE TABLE missions
(
    account_id bigint NOT NULL

    -- TODO
);

CREATE TABLE game_objects
(
    owner_id  bigint,
    id        bigserial PRIMARY KEY,

    global_id int NOT NULL,
    data      int NOT NULL,

    x         int NOT NULL,
    y         int NOT NULL,
    lvl       int DEFAULT 0,

    CONSTRAINT unique_object
        UNIQUE (owner_id, global_id),

    CONSTRAINT fk_owner_id
        FOREIGN KEY (owner_id)
            REFERENCES avatars (account_id)
);

CREATE TABLE buildings
(
    owner_id    bigint,
    id          bigint,

    state       int     DEFAULT 0,
    sites       int[] DEFAULT '{}',
    orientation int     DEFAULT 0,
    roofc       int     DEFAULT 0,
    stored      boolean DEFAULT false,
    skin        int,

    CONSTRAINT pk_building PRIMARY KEY (id),

    CONSTRAINT skin_check
        CHECK (skin IS NULL OR skin / 100000 = 88),

    CONSTRAINT fk_building_object_id
        FOREIGN KEY (id)
            REFERENCES game_objects (id)
);

CREATE TABLE obstacles
(
    owner_id bigint,
    id       bigint,

    clear_t  bigint  DEFAULT -2,
    timer_g  bigint  DEFAULT -2,
    grow_t   int     DEFAULT 0,
    harv_p   boolean DEFAULT false,
    fade     int     DEFAULT 0,
    harv_l   int[] DEFAULT '{}',
    qid      int     DEFAULT -1,

    CONSTRAINT pk_obstacle PRIMARY KEY (id),

    CONSTRAINT fk_obstacle_object_id
        FOREIGN KEY (id)
            REFERENCES game_objects (id)
);

CREATE TABLE workers
(
    owner_id    bigint,
    id          bigint,

    name_idx    int         DEFAULT 0,
    custom_name varchar(32) DEFAULT '',
    xp          int         DEFAULT 0,
    lvl_claim   boolean     DEFAULT false,
    prof        int,
    prof_a      int,
    _join        bigint     DEFAULT 0,
    hunger      int         DEFAULT 0,
    hunger_max  int         DEFAULT 10000,
    eat         int         DEFAULT 0,
    sleep_t     int         DEFAULT 0,
    at_sleep    boolean     DEFAULT false,
    -- move,
    -- visit_object,
    reason      int         DEFAULT 0,
    targ_x      int         DEFAULT -1,
    targ_y      int         DEFAULT -1,
    -- movementSystem
    -- tools2
    awayv       bigint      DEFAULT 0,
    aways       int         DEFAULT 0,
    awayt       int         DEFAULT 0,
    visit       bigint      DEFAULT 0,
    visitw      int         DEFAULT 0,
    visitf      boolean     DEFAULT false,
    cdata       int,
    spclevel    int[] DEFAULT '{}',
    spcxp       int[] DEFAULT '{}',
    cspc        int,
    cres        int,
    cresn       int         DEFAULT 0,
    skin        int,
    skin2       int,
    skinv       int         DEFAULT 0,
    qid         int         DEFAULT -1,
    hire        int         DEFAULT 0,
    hires       int         DEFAULT 0,
    hangout     int,

    CONSTRAINT pk_worker PRIMARY KEY (id),

    CONSTRAINT prof_check
        CHECK (prof IS NULL OR prof / 100000 = 32),
    CONSTRAINT prof_a_check
        CHECK (prof_a IS NULL OR prof_a / 100000 = 32),
    CONSTRAINT cspc_check
        CHECK (cspc IS NULL OR cspc / 100000 = 57),
    CONSTRAINT cres_check
        CHECK (cres IS NULL OR cres / 100000 = 3),
    CONSTRAINT skin_check
        CHECK (skin IS NULL OR skin / 100000 = 66),
    CONSTRAINT skin2_check
        CHECK (skin2 IS NULL OR skin2 / 100000 = 81),
    CONSTRAINT hangout_check
        CHECK (hangout IS NULL OR hangout / 100000 = 1001),

    CONSTRAINT fk_worker_object_id
        FOREIGN KEY (id)
            REFERENCES game_objects (id)
);

CREATE TABLE resources
(
    owner_id bigint,
    id       bigint,

    carrier  int, -- Probably NOT NULL
    count    int     DEFAULT 0,
    done     boolean DEFAULT false,
    dt       int     DEFAULT 0,

    CONSTRAINT pk_resource PRIMARY KEY (id),

    CONSTRAINT carrier_check
        CHECK (carrier IS NULL OR carrier / 100000 = 1003),

    CONSTRAINT fk_resource_object_id
        FOREIGN KEY (id)
            REFERENCES game_objects (id)
);

CREATE TABLE challenges
(
    owner_id             bigint,
    id                   bigint,

    attached_to_building text, -- null?
    loc                  int,
    stage                int     DEFAULT 0,
    site                 int,
    state                int     DEFAULT 0,
    prize                boolean DEFAULT false,
    won                  boolean DEFAULT false,
    potent               int     DEFAULT 0,
    points               int     DEFAULT 0,
    secur                int     DEFAULT 0,
    claims               int     DEFAULT 0,
    reviewed             bigint[] DEFAULT '{}',

    CONSTRAINT pk_challenge PRIMARY KEY (id),

    CONSTRAINT loc_check
        CHECK (loc IS NULL OR loc / 100000 = 1003),

    CONSTRAINT fk_challenge_object_id
        FOREIGN KEY (id)
            REFERENCES game_objects (id)
);

CREATE TABLE boats
(
    owner_id             bigint,
    id                   bigint,

    attached_to_building text, -- TODO: null?
    leave_ticks          bigint DEFAULT 0,
    arrive_ticks         bigint DEFAULT 0,
    summo                bigint DEFAULT 0,

    CONSTRAINT pk_boat PRIMARY KEY (id),

    CONSTRAINT fk_boat_object_id
        FOREIGN KEY (id)
            REFERENCES game_objects (id)
);

CREATE TABLE carts
(
    owner_id             bigint,
    id                   bigint,

    attached_to_building int,
    create_tick          bigint DEFAULT 0,
    complete_tick        bigint DEFAULT 0,

    CONSTRAINT pk_cart PRIMARY KEY (id),

    CONSTRAINT fk_cart_object_id
        FOREIGN KEY (id)
            REFERENCES game_objects (id)
);

-- sites & jobs

CREATE TABLE resource_production_comp
(
    id                     bigint,

    prod_ms                bigint DEFAULT 0,
    auto_n                 int    DEFAULT 0,
    num_batches_produced   int    DEFAULT 0,
    max_batches_producable int    DEFAULT 0,

    CONSTRAINT pk_res_prod_comp PRIMARY KEY (id),

    CONSTRAINT fk_res_prod_comp_object_id
        FOREIGN KEY (id)
            REFERENCES game_objects (id)
);

CREATE TABLE resource_storage_comp
(
    id bigint,

    CONSTRAINT pk_res_store_comp PRIMARY KEY (id),

    CONSTRAINT fk_res_store_comp_object_id
        FOREIGN KEY (id)
            REFERENCES game_objects (id)
);

CREATE TABLE resource_storage_resources
(
    id       bigint NOT NULL,
    res      int    NOT NULL,
    quantity int    NOT NULL,

    CONSTRAINT pk_res_storage_resources
        PRIMARY KEY (id, res),

    CONSTRAINT fk_res_storage_resources_storage
        FOREIGN KEY (id)
            REFERENCES resource_storage_comp (id),

    CONSTRAINT chk_res_storage_resources_quantity
        CHECK (quantity >= 0)
);

-- CREATE TABLE resource_storage_queue
-- (
--     id bigint NOT NULL,
--     slot int NOT NULL,
--     worker int NOT NULL,
--
--     CONSTRAINT pk_res_storage_resources
--         PRIMARY KEY (id, res),
--
--     CONSTRAINT fk_res_storage_resources_storage
--         FOREIGN KEY (id)
--             REFERENCES resource_storage_comp (id),
--
--     CONSTRAINT fk_res_storage_resources_resource
--         FOREIGN KEY (res)
--             REFERENCES logic_resources (id),
--
--     CONSTRAINT chk_res_storage_resources_quantity
--         CHECK (quantity >= 0)
-- );

CREATE TABLE spawner_comp
(
    id bigint,


    CONSTRAINT pk_spawner_comp PRIMARY KEY (id),

    CONSTRAINT fk_spawner_comp_object_id
        FOREIGN KEY (id)
            REFERENCES game_objects (id)
);

CREATE TABLE residence_comp
(
    id          bigint,

    workers int[] DEFAULT '{}',
    new_workers int[] DEFAULT '{}',


    CONSTRAINT pk_residence_comp PRIMARY KEY (id),

    CONSTRAINT fk_residence_comp_object_id
        FOREIGN KEY (id)
            REFERENCES game_objects (id)
);

-- 4-6

CREATE TABLE tool_creation_comp
(
    id bigint,


    CONSTRAINT pk_tool_comp PRIMARY KEY (id),

    CONSTRAINT fk_tool_comp_object_id
        FOREIGN KEY (id)
            REFERENCES game_objects (id)
);

-- 8-9

CREATE TABLE task_provider_comp
(
    id bigint,


    CONSTRAINT pk_taskp_comp PRIMARY KEY (id),

    CONSTRAINT fk_taskp_comp_object_id
        FOREIGN KEY (id)
            REFERENCES game_objects (id)
);

CREATE TABLE task_fulfilling_comp
(
    id bigint,


    CONSTRAINT pk_taskf_comp PRIMARY KEY (id),

    CONSTRAINT fk_taskf_comp_object_id
        FOREIGN KEY (id)
            REFERENCES game_objects (id)
);

-- 12-14

CREATE TABLE worker_task_provider_comp
(
    id bigint,


    CONSTRAINT pk_worker_taskp_comp PRIMARY KEY (id),

    CONSTRAINT fk_worker_taskp_comp_object_id
        FOREIGN KEY (id)
            REFERENCES game_objects (id)
);

-- 16-17

CREATE TABLE unknown_worker_comp
(
    id bigint,


    CONSTRAINT pk_unk_worker_comp PRIMARY KEY (id),

    CONSTRAINT fk_unk_worker_comp_object_id
        FOREIGN KEY (id)
            REFERENCES game_objects (id)
);

CREATE TABLE nations
(
    id                      bigserial PRIMARY KEY,

    ff_lock                 bigint DEFAULT 0,
    offset_time             bigint DEFAULT 0,
    created_time            bigint DEFAULT 0,
    badge_info              int    DEFAULT 0,
    exp_level               int    DEFAULT 0,
    exp_points              int    DEFAULT 0,
    challenge_score         int    DEFAULT 0,
    name                    text   DEFAULT '',
    member_count            int    DEFAULT 0,
    max_member_count        int    DEFAULT 0,
    castle_level            int    DEFAULT 0,
    monument_level          int    DEFAULT 0,
    last_member_joined_tick bigint DEFAULT 0,
    preferred_language_id   int    DEFAULT 0,
    _desc                   text   DEFAULT '',
    min_level               int    DEFAULT 0,
    min_rep                 int    DEFAULT 0,
    type                    int    DEFAULT 0,
    create_type             int    DEFAULT 0,
    access_type             int    DEFAULT 0,
    match_type              int    DEFAULT 0,
    chat_locale             text   DEFAULT '',
    -- TODO: tags
    rand_index              int    DEFAULT 0, -- TODO: Might be on the fly, idk if it must be synced
    rand_gen                int    DEFAULT 0,
    -- TODO: perks
    -- TODO: requests
    -- TODO: log
    -- TODO: trel
    color_index             int    DEFAULT 0
);

CREATE TABLE nation_members
(
    nation_id  int,
    account_id int NOT NULL,

    _join bigint       DEFAULT 0,
    map_loc    int     DEFAULT 0,
    elder      boolean DEFAULT false,
    founder    boolean DEFAULT false,
    rep        int     DEFAULT 0,
    boost      bigint  DEFAULT 0,
    hi_tech    int     DEFAULT 0,
    online     bigint  DEFAULT 0,
    inactive   bigint  DEFAULT 0,
    new        boolean DEFAULT false,


    CONSTRAINT pk_nation PRIMARY KEY (nation_id, account_id),

    CONSTRAINT fk_nation_id
        FOREIGN KEY (nation_id)
            REFERENCES nations (id)
);

CREATE TABLE nation_votes
(
    vote_id   bigserial PRIMARY KEY,
    nation_id int NOT NULL,


    CONSTRAINT fk_nation_id
        FOREIGN KEY (nation_id)
            REFERENCES nations (id)
);