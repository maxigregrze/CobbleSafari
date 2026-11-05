package maxigregrze.cobblesafari.api.client;

import maxigregrze.cobblesafari.client.renderer.VortexLayerSet;

/**
 * Settings of the {@link DungeonPortalAppearances#vortex} preset: a stack of layers drawn like the
 * Ultra Wormhole, fixed on the portal's facing (action plan 203, section 4.4). The vortex is the
 * whole appearance: no ring, no End disc.
 *
 * @param layers the images and their layer table, e.g. {@link VortexLayerSet#wormholeLayout}
 * @param tintRgb a tint applied to the images, or {@code -1} to use them as authored
 * @param diameter the vortex's width in blocks; 1.9 matches the Hoopa circle
 * @param centerY the centre's height above the block's base; 1.0 matches the Hoopa circle
 * @param spinDegreesPerTick the spin about the facing axis
 * @param frontTowardFacing true when layer 0, the front of the stack, looks toward the facing
 */
public record VortexPortal(VortexLayerSet layers, int tintRgb, float diameter, float centerY,
                           float spinDegreesPerTick, boolean frontTowardFacing) {

    /** Use the layer images as authored, without any derived tint. */
    public static final int NO_TINT = -1;
    public static final float HOOPA_DIAMETER = 1.9f;
    public static final float HOOPA_CENTER_Y = 1.0f;
}
