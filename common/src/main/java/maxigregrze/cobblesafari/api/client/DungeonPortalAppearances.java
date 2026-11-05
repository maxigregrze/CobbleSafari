package maxigregrze.cobblesafari.api.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import maxigregrze.cobblesafari.CobbleSafari;
import maxigregrze.cobblesafari.client.renderer.DungeonPortalLikeRenderer;
import maxigregrze.cobblesafari.client.renderer.UltraWormholeVortex;
import maxigregrze.cobblesafari.init.ModBlocks;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;

import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Client-side registry of dungeon portal appearances, by dungeon id (action plan 203, section 4.2).
 * <p>
 * An appearance applies to every entrance portal leading to the dungeon and to every exit portal
 * inside it. A dungeon without one keeps the Hoopa ring.
 * <p>
 * <b>Client only.</b> Call {@link #register} from client initialisation, after or alongside
 * {@code DungeonRegistrationAPI.registerDungeon} in common code.
 */
public final class DungeonPortalAppearances {

    private static final Map<String, DungeonPortalAppearance> APPEARANCES = new ConcurrentHashMap<>();
    /** Dungeons whose appearance already threw once: logged a single time, not every frame. */
    private static final Set<String> FAILED = ConcurrentHashMap.newKeySet();

    private static final DungeonPortalAppearance HOOPA_RING = modelSwap(
            new ModelSwap(null, ModBlocks.DUNGEON_PORTAL_EFFECT.defaultBlockState(), true,
                    DungeonPortalLikeRenderer.SPIN_Z_DEGREES_PER_TICK));

    private DungeonPortalAppearances() {}

    /**
     * Registers the look of every entrance and exit portal of {@code dungeonId}. A later call for
     * the same id replaces the earlier one.
     *
     * @param dungeonId the id the dungeon was registered with (e.g. "dungeon_megalopolis")
     * @param appearance the renderer, a preset or your own
     */
    public static void register(String dungeonId, DungeonPortalAppearance appearance) {
        if (dungeonId == null || appearance == null) {
            return;
        }
        APPEARANCES.put(dungeonId, appearance);
        FAILED.remove(dungeonId);
    }

    /** The appearance registered for {@code dungeonId}, or the Hoopa ring for none or null. */
    public static DungeonPortalAppearance get(String dungeonId) {
        if (dungeonId == null) {
            return HOOPA_RING;
        }
        return APPEARANCES.getOrDefault(dungeonId, HOOPA_RING);
    }

    /** CobbleSafari's own look: Hoopa ring, End-portal disc, spinning effect. */
    public static DungeonPortalAppearance hoopaRing() {
        return HOOPA_RING;
    }

    /**
     * Draws {@code dungeonId}'s appearance, falling back to the Hoopa ring for this frame when it
     * throws. Called by the dungeon portal renderer; addons have no need for it.
     */
    public static void renderSafely(String dungeonId, DungeonPortalRenderContext context) {
        DungeonPortalAppearance appearance = get(dungeonId);
        PoseStack poseStack = context.poseStack();
        poseStack.pushPose();
        try {
            appearance.render(context);
        } catch (RuntimeException e) {
            // String.valueOf: the concurrent set refuses null, and the ring itself may be what threw.
            if (FAILED.add(String.valueOf(dungeonId))) {
                CobbleSafari.LOGGER.error("Portal appearance of dungeon {} failed; drawing the Hoopa ring instead",
                        dungeonId, e);
            }
            if (appearance != HOOPA_RING) {
                poseStack.popPose();
                poseStack.pushPose();
                HOOPA_RING.render(context);
            }
        } finally {
            poseStack.popPose();
        }
    }

    /**
     * The Hoopa ring's mesh, End-portal disc and spin, with the models swapped
     * (action plan 203, section 4.3).
     */
    public static DungeonPortalAppearance modelSwap(ModelSwap settings) {
        return context -> {
            PoseStack poseStack = context.poseStack();
            renderFrame(settings.frame(), context);
            if (settings.endDisc()) {
                DungeonPortalLikeRenderer.renderEndDisc(poseStack, context.bufferSource(), context.facing(),
                        context.packedOverlay());
            }
            if (settings.effect() != null) {
                float spinZ = (float) ((context.animationTime() * settings.spinDegreesPerTick()) % 360.0);
                DungeonPortalLikeRenderer.renderSpinningOverlay(context.blockRenderDispatcher(), settings.effect(),
                        context.facing(), spinZ, poseStack, context.bufferSource(),
                        context.packedLight(), context.packedOverlay());
            }
        };
    }

    private static void renderFrame(BlockState frame, DungeonPortalRenderContext context) {
        PoseStack poseStack = context.poseStack();
        if (frame == null) {
            // The portal's own blockstate model, already turned by its blockstate variant.
            DungeonPortalLikeRenderer.renderBakedModel(context.blockRenderDispatcher(), context.state(),
                    poseStack, context.bufferSource(), context.packedLight(), context.packedOverlay());
            return;
        }
        if (frame.hasProperty(HorizontalDirectionalBlock.FACING)) {
            DungeonPortalLikeRenderer.renderBakedModel(context.blockRenderDispatcher(),
                    frame.setValue(HorizontalDirectionalBlock.FACING, context.facing()),
                    poseStack, context.bufferSource(), context.packedLight(), context.packedOverlay());
            return;
        }
        poseStack.pushPose();
        poseStack.translate(0.5, 0.0, 0.5);
        poseStack.mulPose(Axis.YP.rotationDegrees(DungeonPortalLikeRenderer.blockModelYRotation(context.facing())));
        poseStack.translate(-0.5, 0.0, -0.5);
        DungeonPortalLikeRenderer.renderBakedModel(context.blockRenderDispatcher(), frame,
                poseStack, context.bufferSource(), context.packedLight(), context.packedOverlay());
        poseStack.popPose();
    }

    /**
     * A stack of layers drawn like the Ultra Wormhole, fixed on the portal's facing
     * (action plan 203, section 4.4).
     */
    public static DungeonPortalAppearance vortex(VortexPortal settings) {
        // The authored stack spans 3 blocks (-1..2) on x and y, its layers one model pixel apart.
        float scale = settings.diameter() / 3.0f;
        float depth = (settings.layers().layerCount() - 1) * UltraWormholeVortex.BLOCK_LAYER_SPACING;
        return context -> {
            PoseStack poseStack = context.poseStack();
            float spinZ = (float) ((context.animationTime() * settings.spinDegreesPerTick()) % 360.0);
            // Turns the stack's front (-Z, layer 0) toward the facing: north 0, east -90, south 180,
            // west 90 - the opposite sense of a blockstate's y rotation.
            float yaw = -DungeonPortalLikeRenderer.blockModelYRotation(context.facing())
                    + (settings.frontTowardFacing() ? 0.0f : 180.0f);

            poseStack.translate(0.5, settings.centerY(), 0.5);
            poseStack.mulPose(Axis.YP.rotationDegrees(yaw));
            poseStack.mulPose(Axis.ZP.rotationDegrees(spinZ));
            poseStack.scale(scale, scale, scale);
            // Centre the stack on the portal's plane rather than hanging it in front of it.
            poseStack.translate(-0.5, -0.5, -depth / 2.0f);

            UltraWormholeVortex.render(poseStack.last(), context.bufferSource(), settings.layers(),
                    settings.tintRgb(), 1.0f, UltraWormholeVortex.BLOCK_LAYER_SPACING,
                    LightTexture.FULL_BRIGHT, true);
        };
    }

    /** The effect block CobbleSafari's own ring spins, for addons building a {@link ModelSwap}. */
    public static BlockState hoopaEffect() {
        return ModBlocks.DUNGEON_PORTAL_EFFECT.defaultBlockState();
    }
}
