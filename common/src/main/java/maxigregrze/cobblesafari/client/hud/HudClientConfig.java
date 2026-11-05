package maxigregrze.cobblesafari.client.hud;

import maxigregrze.cobblesafari.client.objectives.ObjectivesHudController;
import maxigregrze.cobblesafari.config.ClientSettings;

/** Client-side entry point for reloading {@code client_settings.json}. */
public final class HudClientConfig {

    private HudClientConfig() {}

    public static void reload() {
        ClientSettings.load();
        ObjectivesHudController.applyHudConfigDefaults();
    }
}
