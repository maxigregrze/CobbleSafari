package maxigregrze.cobblesafari.client.renderer;

import net.minecraft.resources.ResourceLocation;

/**
 * A stack of layers drawn like the Ultra Wormhole (action plan 203, section 5.1). {@code frames}
 * are the distinct images; {@code layerFrame[i]} is the frame drawn at depth {@code i}, front (0)
 * to back. {@code key} names the set in {@link UltraWormholeTintCache}, so two sets never share a
 * derived strip - it must be unique and a valid resource path segment.
 */
public record VortexLayerSet(String key, ResourceLocation[] frames, int[] layerFrame) {

    /**
     * The wormhole's own ramp: from the sparse, near-white speck at the front to the dense ring at
     * the back, layers 8 and 9 sharing frame 5.
     */
    private static final int[] WORMHOLE_LAYER_FRAME = {13, 12, 11, 10, 9, 8, 7, 6, 5, 5, 4, 3, 2, 1, 0};
    private static final int WORMHOLE_FRAME_COUNT = 14;

    /**
     * Fourteen frames named {@code textures/block/<prefix><i>.png}, drawn with the wormhole's
     * fifteen-layer table.
     */
    public static VortexLayerSet wormholeLayout(String key, String namespace, String texturePrefix) {
        ResourceLocation[] frames = new ResourceLocation[WORMHOLE_FRAME_COUNT];
        for (int i = 0; i < frames.length; i++) {
            frames[i] = ResourceLocation.fromNamespaceAndPath(namespace, "textures/block/" + texturePrefix + i + ".png");
        }
        return new VortexLayerSet(key, frames, WORMHOLE_LAYER_FRAME.clone());
    }

    public int layerCount() {
        return layerFrame.length;
    }
}
