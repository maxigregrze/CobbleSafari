package maxigregrze.cobblesafari.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import maxigregrze.cobblesafari.block.hyperspace.ObstacleBlock;
import maxigregrze.cobblesafari.block.hyperspace.ShardClusterBlockEntity;
import maxigregrze.cobblesafari.dungeon.hyperspace.obstacle.ShardClusterSettings;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.block.BlockRenderDispatcher;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

/**
 * Draws the Mega Shard cluster's block model, unless {@code enableShardsClusters} is off and the local
 * player is not in creative (action plan 196, § 8.9). The block itself is never part of the chunk mesh,
 * so a game mode switch only changes what this draws on the next frame - no re-mesh of the world.
 *
 * <p>Tessellated like a chunk section would: same per-position model variant (the blockstate's random
 * rotation), same level lighting and ambient occlusion.</p>
 */
public class ShardClusterBlockEntityRenderer implements BlockEntityRenderer<ShardClusterBlockEntity> {

    private final BlockRenderDispatcher blockRenderDispatcher;
    private final RandomSource random = RandomSource.create();

    public ShardClusterBlockEntityRenderer(BlockEntityRendererProvider.Context context) {
        this.blockRenderDispatcher = context.getBlockRenderDispatcher();
    }

    @Override
    public void render(ShardClusterBlockEntity blockEntity, float partialTick, PoseStack poseStack,
                       MultiBufferSource bufferSource, int packedLight, int packedOverlay) {
        Player player = Minecraft.getInstance().player;
        Level level = blockEntity.getLevel();
        if (level == null || player == null || (!ShardClusterSettings.clientEnabled() && !player.isCreative())) {
            return;
        }
        BlockState state = blockEntity.getBlockState();
        // A cleared cluster keeps its block entity, and RenderShape.INVISIBLE only hides the chunk mesh.
        if (state.getValue(ObstacleBlock.CLEARED)) {
            return;
        }
        BlockPos pos = blockEntity.getBlockPos();
        blockRenderDispatcher.getModelRenderer().tesselateBlock(level, blockRenderDispatcher.getBlockModel(state),
                state, pos, poseStack, bufferSource.getBuffer(ItemBlockRenderTypes.getMovingBlockRenderType(state)),
                false, random, state.getSeed(pos), packedOverlay);
    }
}
