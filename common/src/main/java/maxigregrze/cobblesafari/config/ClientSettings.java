package maxigregrze.cobblesafari.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import maxigregrze.cobblesafari.CobbleSafari;
import maxigregrze.cobblesafari.platform.Services;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

/**
 * Client-local settings ({@code client_settings.json}): every visual or single-player preference that
 * the server has no say in. Read and written on the player's own machine so the choices follow them
 * across worlds and servers (action plan 205, section 2).
 *
 * <p>It replaces {@code hud_config.json}: on the first load without the new file, the old one is read
 * (the HUD field names are unchanged), written out as {@code client_settings.json} and renamed to
 * {@code hud_config.json.bak}.</p>
 *
 * <p>{@code objectivesForceOpen} is the default force-open state applied on client start and after
 * {@code /cobblesafari refresh}; the in-game keybind toggles a separate session flag (see
 * {@link maxigregrze.cobblesafari.client.objectives.ObjectivesHudController}).</p>
 */
public class ClientSettings {

    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path CONFIG_DIR = Services.PLATFORM.getConfigDir().resolve("cobblesafari");
    private static final Path CONFIG_PATH = CONFIG_DIR.resolve("client_settings.json");
    private static final Path LEGACY_PATH = CONFIG_DIR.resolve("hud_config.json");
    private static final Path LEGACY_BACKUP_PATH = CONFIG_DIR.resolve("hud_config.json.bak");

    private static ClientSettings INSTANCE;

    private boolean displayTimerBackground = true;
    private boolean objectivesForceOpen = false;
    private int objectivesAutoHide = 15;
    private int objectivesInactivityShows = 15;
    /** Open↔closed slide duration, expressed in **ticks**. */
    private int objectivesAnimationTime = 10;
    private boolean objectivesUsePercentage = false;
    private float objectivesPlacementPercentage = 0.5f;

    /** Totem-style flash of the Rotom device on a Roto-Glide boost (the double jump / glide). */
    private boolean rotomGlideTotemAnimation = true;
    /** Totem-style flash of the Rotom device on a Roto-Fall landing. */
    private boolean rotomFallTotemAnimation = true;
    /** false = no full-screen flash and no white tint during the Ultra Warp Ride. */
    private boolean warpRideFlashes = true;

    public ClientSettings() {
        // Required no-arg constructor for GSON deserialization.
    }

    public static void load() {
        if (Files.exists(CONFIG_PATH)) {
            INSTANCE = read(CONFIG_PATH);
        } else if (Files.exists(LEGACY_PATH)) {
            INSTANCE = read(LEGACY_PATH);
            archiveLegacyFile();
        } else {
            INSTANCE = new ClientSettings();
        }
        INSTANCE.clamp();
        save();
    }

    private static ClientSettings read(Path path) {
        try (Reader reader = Files.newBufferedReader(path)) {
            ClientSettings parsed = GSON.fromJson(reader, ClientSettings.class);
            return parsed != null ? parsed : new ClientSettings();
        } catch (IOException | RuntimeException e) {
            CobbleSafari.LOGGER.error("CobbleSafari >> Failed to read {}; using defaults", path.getFileName(), e);
            return new ClientSettings();
        }
    }

    private static void archiveLegacyFile() {
        try {
            Files.move(LEGACY_PATH, LEGACY_BACKUP_PATH, StandardCopyOption.REPLACE_EXISTING);
            CobbleSafari.LOGGER.info("CobbleSafari >> hud_config.json migrated to client_settings.json");
        } catch (IOException e) {
            CobbleSafari.LOGGER.error("CobbleSafari >> Failed to archive hud_config.json", e);
        }
    }

    private void clamp() {
        objectivesAutoHide = Math.max(0, objectivesAutoHide);
        objectivesInactivityShows = Math.max(0, objectivesInactivityShows);
        objectivesAnimationTime = Math.max(1, objectivesAnimationTime);
        objectivesPlacementPercentage = Math.max(0.0f, Math.min(1.0f, objectivesPlacementPercentage));
    }

    public static void save() {
        if (INSTANCE == null) {
            INSTANCE = new ClientSettings();
        }
        try {
            Files.createDirectories(CONFIG_DIR);
            try (Writer writer = Files.newBufferedWriter(CONFIG_PATH)) {
                GSON.toJson(INSTANCE, writer);
            }
        } catch (IOException e) {
            CobbleSafari.LOGGER.error("CobbleSafari >> Failed to write client_settings.json", e);
        }
    }

    private static ClientSettings get() {
        if (INSTANCE == null) {
            INSTANCE = new ClientSettings();
        }
        return INSTANCE;
    }

    public static boolean isDisplayTimerBackground() {
        return get().displayTimerBackground;
    }

    /** Default force-open state from {@code client_settings.json} (not the live session toggle). */
    public static boolean isObjectivesForceOpen() {
        return get().objectivesForceOpen;
    }

    public static int getObjectivesAutoHideTicks() {
        return get().objectivesAutoHide * 20;
    }

    public static int getObjectivesInactivityShowsTicks() {
        return get().objectivesInactivityShows * 20;
    }

    public static int getObjectivesAnimationTicks() {
        return Math.max(1, get().objectivesAnimationTime);
    }

    public static boolean isObjectivesUsePercentage() {
        return get().objectivesUsePercentage;
    }

    public static float getObjectivesPlacementPercentage() {
        return get().objectivesPlacementPercentage;
    }

    public static boolean isRotomGlideTotemAnimation() {
        return get().rotomGlideTotemAnimation;
    }

    public static boolean isRotomFallTotemAnimation() {
        return get().rotomFallTotemAnimation;
    }

    public static boolean isWarpRideFlashes() {
        return get().warpRideFlashes;
    }
}
