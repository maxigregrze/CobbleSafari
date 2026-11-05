package maxigregrze.cobblesafari.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import maxigregrze.cobblesafari.CobbleSafari;
import maxigregrze.cobblesafari.platform.Services;

import java.io.Reader;
import java.io.Writer;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/**
 * Server configuration for dimensional restrictions.
 * Manual edits are respected after first load.
 */
public class DimensionalBanConfig {
    /**
     * Paliers 2 to 5 only ever reached debug builds - 0.3.4 still writes 1 - so a field added since
     * does not get a palier of its own: {@code forbidElytra} (action plan 198, § 15) is upgraded on
     * the presence of its key, see {@link #migrateForbidElytra}.
     */
    public static final int CONFIG_VERSION = 5;

    /**
     * Version that relifts the {@code cobblesafari:dungeon_jump} restrictions. The entry predates the
     * Bell Tower dungeon and shipped with permissive values that described an empty dimension, not a
     * server owner's choice; see {@link #migrateDungeonJumpRestrictions}.
     */
    private static final int VERSION_DUNGEON_JUMP_RESTRICTIONS = 2;

    /**
     * Version that creates the entries for the two dimensions of action plan 183 (S20). Keyed on
     * the version stamp and never on the values, exactly like the palier above: a server owner who
     * later loosens either dimension keeps that choice across every subsequent start.
     */
    private static final int VERSION_ULTRA_DIMENSIONS = 3;

    /**
     * Version that creates the entries for the four sub-dimensions of action plan 187 (§ 4.9).
     * Same reasoning as the palier above, and the same guarantee: only missing entries are written,
     * so a server owner who loosened one keeps that choice across every subsequent start.
     */
    private static final int VERSION_ULTRA_SUB_DIMENSIONS = 4;

    /** Version that creates the {@code dungeon_paris} entry (action plan 196, § 5.5). Same guarantee. */
    private static final int VERSION_PARIS = 5;

    private static final String KEY_CONFIG_VERSION = "CONFIG_VERSION";
    private static final String KEY_DIMENSIONS = "dimensions";
    private static final String DUNGEON_JUMP_DIMENSION_ID = "cobblesafari:dungeon_jump";
    private static final String[] ULTRA_DIMENSION_IDS = {
            "cobblesafari:dungeon_megalopolis", "cobblesafari:dungeon_ultraspace" };
    private static final String[] ULTRA_SUB_DIMENSION_IDS = {
            "cobblesafari:dungeon_ultra_jungle", "cobblesafari:dungeon_ultra_desert",
            "cobblesafari:dungeon_ultra_plant", "cobblesafari:dungeon_ultra_crater" };
    private static final String[] PARIS_DIMENSION_IDS = { "cobblesafari:dungeon_paris" };

    private static final Path CONFIG_DIR = Services.PLATFORM.getConfigDir().resolve("cobblesafari");
    private static final Path CONFIG_PATH = CONFIG_DIR.resolve("dimensional_restrictions_config.json");
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    public static DimensionalBanData data = new DimensionalBanData();
    public static DimensionalBanData clientData = null;

    private DimensionalBanConfig() {}

    /**
     * Returns the effective ban data for the current side.
     * On the client, returns the server-synced data if available, otherwise falls back to defaults.
     * On the server, always returns the loaded config data.
     */
    public static DimensionalBanData getEffectiveData() {
        return clientData != null ? clientData : data;
    }

    /**
     * Called on the client when receiving a sync payload from the server.
     */
    public static void applyClientSync(Map<String, DimensionalBanData.DimensionRestrictions> dimensions) {
        DimensionalBanData synced = new DimensionalBanData();
        synced.dimensions = dimensions;
        clientData = synced;
        CobbleSafari.LOGGER.info("CobbleSafari >> Dimensional ban config synced from server ({} dimensions)", dimensions.size());
    }

    /**
     * Called on the client when disconnecting from a server.
     */
    public static void clearClientData() {
        clientData = null;
    }

    private static void migrateOldConfigPath() {
        Path oldPath = CONFIG_DIR.getParent().resolve("cobblesafari_dimensionalban.json");
        Path oldPath2 = CONFIG_DIR.resolve("dimensionalban.json");

        if (Files.exists(oldPath) && !Files.exists(CONFIG_PATH)) {
            try {
                Files.createDirectories(CONFIG_DIR);
                Files.move(oldPath, CONFIG_PATH);
                CobbleSafari.LOGGER.info("Migrated config from {} to {}", oldPath, CONFIG_PATH);
            } catch (Exception e) {
                CobbleSafari.LOGGER.error("Failed to migrate config file", e);
            }
        } else if (Files.exists(oldPath2) && !Files.exists(CONFIG_PATH)) {
            try {
                Files.move(oldPath2, CONFIG_PATH);
                CobbleSafari.LOGGER.info("Migrated config from {} to {}", oldPath2, CONFIG_PATH);
            } catch (Exception e) {
                CobbleSafari.LOGGER.error("Failed to migrate config file", e);
            }
        }
    }

    /** Same guard as {@code MiscConfig}: no save after a failed read, so a typo is never overwritten. */
    private static boolean loadFailed = false;

    public static void load() {
        loadFailed = false;
        migrateOldConfigPath();

        if (!Files.exists(CONFIG_PATH)) {
            data = new DimensionalBanData();
            CobbleSafari.LOGGER.info(
                    "CobbleSafari >> dimensional_restrictions_config.json not found at {}, creating default file",
                    CONFIG_PATH);
            save();
            CobbleSafari.LOGGER.info(
                    "CobbleSafari >> dimensional_restrictions_config.json default values written to {}",
                    CONFIG_PATH);
            return;
        }

        try (Reader in = Files.newBufferedReader(CONFIG_PATH)) {
            JsonObject root = JsonParser.parseReader(in).getAsJsonObject();
            DimensionalBanData parsed = GSON.fromJson(root, DimensionalBanData.class);
            data = parsed != null ? parsed : new DimensionalBanData();
            ensureDataDefaults(data);
            int loadedVersion = readStoredVersion(root);
            boolean mountingMigrated = migrateForbidMounting(root, data);
            boolean elytraMigrated = migrateForbidElytra(root, data);
            boolean parkourMigrated = migrateForbidParkourItems(root, data);
            boolean jumpMigrated = migrateDungeonJumpRestrictions(loadedVersion, data);
            boolean ultraMigrated = seedMissingDimensions(
                    loadedVersion, VERSION_ULTRA_DIMENSIONS, ULTRA_DIMENSION_IDS, data);
            boolean ultraSubMigrated = seedMissingDimensions(
                    loadedVersion, VERSION_ULTRA_SUB_DIMENSIONS, ULTRA_SUB_DIMENSION_IDS, data);
            boolean parisMigrated = seedMissingDimensions(
                    loadedVersion, VERSION_PARIS, PARIS_DIMENSION_IDS, data);
            ultraMigrated = ultraMigrated || ultraSubMigrated || parisMigrated;
            CobbleSafari.LOGGER.info("CobbleSafari >> dimensional_restrictions_config.json loaded successfully from {}", CONFIG_PATH);
            if (mountingMigrated || elytraMigrated || parkourMigrated || jumpMigrated || ultraMigrated) {
                save();
                if (parkourMigrated) {
                    CobbleSafari.LOGGER.info(
                            "CobbleSafari >> dimensional_restrictions_config.json migrated: forbidParkourItems defaults written");
                }
                if (elytraMigrated) {
                    CobbleSafari.LOGGER.info(
                            "CobbleSafari >> dimensional_restrictions_config.json migrated: forbidElytra defaults written");
                }
                if (ultraMigrated) {
                    CobbleSafari.LOGGER.info(
                            "CobbleSafari >> dimensional_restrictions_config.json migrated from v{} to v{}: entries created for the new dungeon dimensions",
                            loadedVersion, CONFIG_VERSION);
                }
                if (mountingMigrated) {
                    CobbleSafari.LOGGER.info(
                            "CobbleSafari >> dimensional_restrictions_config.json migrated: forbidMounting defaults written (true for cobblesafari:dungeon_distortion)");
                }
                if (jumpMigrated) {
                    CobbleSafari.LOGGER.info(
                            "CobbleSafari >> dimensional_restrictions_config.json migrated from v{} to v{}: {} restrictions reset to defaults",
                            loadedVersion, CONFIG_VERSION, DUNGEON_JUMP_DIMENSION_ID);
                }
            }
        } catch (Exception e) {
            CobbleSafari.LOGGER.error(
                    "CobbleSafari >> Failed to read or parse dimensional_restrictions_config.json at {} (invalid JSON or unexpected structure). Using in-memory defaults; a copy was saved as dimensional_restrictions_config.json.broken and the file will not be rewritten until it is fixed.",
                    CONFIG_PATH,
                    e);
            data = new DimensionalBanData();
            loadFailed = true;
            try {
                Files.copy(CONFIG_PATH, CONFIG_PATH.resolveSibling("dimensional_restrictions_config.json.broken"),
                        java.nio.file.StandardCopyOption.REPLACE_EXISTING);
            } catch (Exception copyError) {
                CobbleSafari.LOGGER.error("CobbleSafari >> Could not back up the invalid dimensional_restrictions_config.json", copyError);
            }
        }
    }

    /**
     * File predating the forbidMounting field: if at least one dimension entry does not declare
     * the key, forces true for the distortion (when its key is absent) and reports that a rewrite
     * of the file is needed to materialize the defaults. Entries that declare the key keep their
     * value untouched, so manual edits stay respected.
     */
    private static boolean migrateForbidMounting(JsonObject root, DimensionalBanData loaded) {
        JsonObject dims = root.has(KEY_DIMENSIONS) && root.get(KEY_DIMENSIONS).isJsonObject()
                ? root.getAsJsonObject(KEY_DIMENSIONS) : null;
        if (dims == null) {
            return false;
        }
        boolean migrationNeeded = false;
        for (String dimensionId : loaded.dimensions.keySet()) {
            if (dims.has(dimensionId) && dims.get(dimensionId).isJsonObject()
                    && !dims.getAsJsonObject(dimensionId).has("forbidMounting")) {
                migrationNeeded = true;
                if ("cobblesafari:dungeon_distortion".equals(dimensionId)) {
                    loaded.dimensions.get(dimensionId).forbidMounting = true;
                }
            }
        }
        return migrationNeeded;
    }

    /**
     * File predating the forbidElytra field (action plan 198, § 15): every entry that does not
     * declare the key takes the built-in default of its dimension, {@code false} for a dimension
     * the mod does not ship. Keyed on the presence of the key and never on the version, so it
     * upgrades a published v1 file and a debug v5 file alike; an entry that declares the key keeps
     * its value untouched, so manual edits stay respected.
     */
    private static boolean migrateForbidElytra(JsonObject root, DimensionalBanData loaded) {
        JsonObject dims = root.has(KEY_DIMENSIONS) && root.get(KEY_DIMENSIONS).isJsonObject()
                ? root.getAsJsonObject(KEY_DIMENSIONS) : null;
        if (dims == null) {
            return false;
        }
        DimensionalBanData defaults = new DimensionalBanData();
        boolean migrationNeeded = false;
        for (Map.Entry<String, DimensionalBanData.DimensionRestrictions> entry : loaded.dimensions.entrySet()) {
            String dimensionId = entry.getKey();
            if (dims.has(dimensionId) && dims.get(dimensionId).isJsonObject()
                    && !dims.getAsJsonObject(dimensionId).has("forbidElytra")) {
                migrationNeeded = true;
                DimensionalBanData.DimensionRestrictions preset = defaults.dimensions.get(dimensionId);
                entry.getValue().forbidElytra = preset != null && preset.forbidElytra;
            }
        }
        return migrationNeeded;
    }

    /**
     * File predating the forbidParkourItems field (action plan 205, § 3.4): same rule as
     * {@link #migrateForbidElytra} - an entry that does not declare the key takes the built-in default
     * of its dimension ({@code false} for a dimension the mod does not ship), an entry that declares it
     * keeps its value.
     */
    private static boolean migrateForbidParkourItems(JsonObject root, DimensionalBanData loaded) {
        JsonObject dims = root.has(KEY_DIMENSIONS) && root.get(KEY_DIMENSIONS).isJsonObject()
                ? root.getAsJsonObject(KEY_DIMENSIONS) : null;
        if (dims == null) {
            return false;
        }
        DimensionalBanData defaults = new DimensionalBanData();
        boolean migrationNeeded = false;
        for (Map.Entry<String, DimensionalBanData.DimensionRestrictions> entry : loaded.dimensions.entrySet()) {
            String dimensionId = entry.getKey();
            if (dims.has(dimensionId) && dims.get(dimensionId).isJsonObject()
                    && !dims.getAsJsonObject(dimensionId).has("forbidParkourItems")) {
                migrationNeeded = true;
                DimensionalBanData.DimensionRestrictions preset = defaults.dimensions.get(dimensionId);
                entry.getValue().forbidParkourItems = preset != null && preset.forbidParkourItems;
            }
        }
        return migrationNeeded;
    }

    /**
     * One-shot creation of a batch of dimension entries, guarded by a version stamp.
     *
     * <p>Introduced for {@code dungeon_megalopolis} and {@code dungeon_ultraspace} (action plan 183,
     * § 11.9, finding S20) and generalised by action plan 187, which adds a second batch for the
     * four sub-dimensions that own their world. Each batch keeps its own threshold, so an owner who
     * is already past the first does not get its entries re-seeded when the second runs.</p>
     *
     * <p>Only <b>missing</b> entries are written. An owner who already added one by hand - or who
     * ran a build where it existed - keeps it untouched, so this can never overwrite a decision.
     * The version stamp is what stops it running twice, which is what lets a later loosening of
     * any of these dimensions survive.</p>
     */
    private static boolean seedMissingDimensions(int loadedVersion, int threshold,
                                                 String[] dimensionIds, DimensionalBanData loaded) {
        if (loadedVersion >= threshold) {
            return false;
        }
        DimensionalBanData defaults = new DimensionalBanData();
        boolean changed = false;
        for (String dimensionId : dimensionIds) {
            if (loaded.dimensions.containsKey(dimensionId)) {
                continue;
            }
            DimensionalBanData.DimensionRestrictions preset = defaults.dimensions.get(dimensionId);
            if (preset != null) {
                loaded.dimensions.put(dimensionId, preset);
                changed = true;
            }
        }
        return changed;
    }

    /** @return the version stamped in the file, or 0 when absent or unreadable. */
    private static int readStoredVersion(JsonObject root) {
        if (!root.has(KEY_CONFIG_VERSION) || !root.get(KEY_CONFIG_VERSION).isJsonPrimitive()) {
            return 0;
        }
        try {
            return root.get(KEY_CONFIG_VERSION).getAsInt();
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    /**
     * One-shot relift of the {@code cobblesafari:dungeon_jump} restrictions (action plan 175, § 7.3).
     * The entry has existed since long before the dungeon did, and shipped with
     * {@code allowBlockBreaking = true} and no {@code forbidMounting} - values that described an empty
     * dimension. Left alone they would let a Bell Tower run be walked straight past, so they are
     * overwritten once with the current defaults.
     *
     * <p>Keyed on the file version and never on the values themselves: once the file is stamped, a
     * server owner who loosens the dungeon again keeps that choice across every later start.
     *
     * <p>Only the six flags are rewritten ({@code forbidElytra} joined them with action plan 198,
     * § 15). {@code bannedItems} and {@code bannedBlocks} are left
     * untouched, since anything in them was necessarily put there by hand.
     *
     * <p>{@code allowRotomSafety} (action plan 176) rides along on this same step rather than getting a
     * version of its own: the palier below was never published - 0.3.4 still writes
     * {@code CONFIG_VERSION = 1} - so every file in the wild passes through here anyway.
     */
    private static boolean migrateDungeonJumpRestrictions(int loadedVersion, DimensionalBanData loaded) {
        if (loadedVersion >= VERSION_DUNGEON_JUMP_RESTRICTIONS) {
            return false;
        }
        DimensionalBanData.DimensionRestrictions defaults =
                new DimensionalBanData().dimensions.get(DUNGEON_JUMP_DIMENSION_ID);
        if (defaults == null) {
            return false;
        }
        DimensionalBanData.DimensionRestrictions current = loaded.dimensions.get(DUNGEON_JUMP_DIMENSION_ID);
        if (current == null) {
            loaded.dimensions.put(DUNGEON_JUMP_DIMENSION_ID, defaults);
            return true;
        }
        current.allowBattle = defaults.allowBattle;
        current.allowBlockBreaking = defaults.allowBlockBreaking;
        current.allowBlockPlacing = defaults.allowBlockPlacing;
        current.forbidMounting = defaults.forbidMounting;
        current.allowRotomSafety = defaults.allowRotomSafety;
        current.forbidElytra = defaults.forbidElytra;
        return true;
    }

    private static void ensureDataDefaults(DimensionalBanData loaded) {
        if (loaded.dimensions == null) {
            loaded.dimensions = new HashMap<>();
        }
        for (DimensionalBanData.DimensionRestrictions restrictions : loaded.dimensions.values()) {
            if (restrictions.bannedItems == null) {
                restrictions.bannedItems = new ArrayList<>();
            }
            if (restrictions.bannedBlocks == null) {
                restrictions.bannedBlocks = new ArrayList<>();
            }
        }
    }

    public static void save() {
        if (loadFailed) {
            CobbleSafari.LOGGER.warn("CobbleSafari >> dimensional_restrictions_config.json is invalid on disk: change not saved (fix the file, then /cobblesafari reset)");
            return;
        }
        try {
            Files.createDirectories(CONFIG_DIR);
        } catch (Exception e) {
            CobbleSafari.LOGGER.error("Failed to create config directory", e);
        }
        try (Writer out = Files.newBufferedWriter(CONFIG_PATH)) {
            JsonObject json = new JsonObject();
            json.addProperty(KEY_CONFIG_VERSION, CONFIG_VERSION);
            for (Field field : DimensionalBanData.class.getDeclaredFields()) {
                if (Modifier.isStatic(field.getModifiers())) continue;
                writeFieldTo(json, field);
            }
            GSON.toJson(json, out);
        } catch (Exception e) {
            CobbleSafari.LOGGER.error("CobbleSafari >> Failed to save dimensional_restrictions_config.json", e);
        }
    }

    private static void writeFieldTo(JsonObject json, Field field) {
        try {
            json.add(field.getName(), GSON.toJsonTree(field.get(data)));
        } catch (IllegalAccessException e) {
            CobbleSafari.LOGGER.error("CobbleSafari >> Failed to access config field: {}", field.getName(), e);
        }
    }

    public static void ensureDimensionEntry(String dimensionId,
                                              DimensionalBanData.DimensionRestrictions restrictions) {
        if (!data.dimensions.containsKey(dimensionId)) {
            data.dimensions.put(dimensionId, restrictions);
            save();
        }
    }
}
