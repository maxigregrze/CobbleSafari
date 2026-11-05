package maxigregrze.cobblesafari.api.client;

import com.mojang.blaze3d.vertex.PoseStack;
import maxigregrze.cobblesafari.block.dungeon.DungeonPortalBlock;
import maxigregrze.cobblesafari.block.dungeon.DungeonPortalBlockEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.block.BlockRenderDispatcher;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.state.BlockState;

/**
 * Everything a {@link DungeonPortalAppearance} may need, for the entrance and the exit alike
 * (action plan 203, section 4.1). Client only.
 *
 * @param blockEntity the portal being drawn
 * @param state its block state
 * @param facing the portal's horizontal facing
 * @param portalType entrance (overworld side) or exit (inside the dungeon)
 * @param partialTick the frame's partial tick
 * @param animationTime game time plus partial tick, the clock for spins and pulses
 * @param poseStack the pose, origin at the block's corner
 * @param bufferSource the frame's buffers
 * @param packedLight the light at the portal
 * @param packedOverlay the overlay coordinates
 * @param blockRenderDispatcher for drawing baked block models
 */
@SuppressWarnings("java:S107")
public record DungeonPortalRenderContext(
        DungeonPortalBlockEntity blockEntity,
        BlockState state,
        Direction facing,
        DungeonPortalBlock.PortalType portalType,
        float partialTick,
        double animationTime,
        PoseStack poseStack,
        MultiBufferSource bufferSource,
        int packedLight,
        int packedOverlay,
        BlockRenderDispatcher blockRenderDispatcher) {
}
