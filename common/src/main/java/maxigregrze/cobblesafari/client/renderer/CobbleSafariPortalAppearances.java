package maxigregrze.cobblesafari.client.renderer;

import maxigregrze.cobblesafari.CobbleSafari;
import maxigregrze.cobblesafari.api.client.DungeonPortalAppearances;
import maxigregrze.cobblesafari.api.client.VortexPortal;
import maxigregrze.cobblesafari.block.dungeon.UltraWormholeBlockEntity;

/**
 * The portal appearances of CobbleSafari's own dungeons (action plan 203, section 6). Called once
 * from client initialisation on both loaders, next to the block entity renderers.
 */
public final class CobbleSafariPortalAppearances {

    private CobbleSafariPortalAppearances() {}

    public static void register() {
        // Ultra Megalopolis: the wormhole's vortex, with images coloured as authored - no derived tint.
        DungeonPortalAppearances.register("dungeon_megalopolis", DungeonPortalAppearances.vortex(new VortexPortal(
                VortexLayerSet.wormholeLayout("ultramegalopolis_portal", CobbleSafari.MOD_ID, "ultramegalopolis_portal_"),
                VortexPortal.NO_TINT,
                VortexPortal.HOOPA_DIAMETER,
                VortexPortal.HOOPA_CENTER_Y,
                UltraWormholeBlockEntity.SPIN_Z_DEGREES_PER_TICK,
                true)));
    }
}
