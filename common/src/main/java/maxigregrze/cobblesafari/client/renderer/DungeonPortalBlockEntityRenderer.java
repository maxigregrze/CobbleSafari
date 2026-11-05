package maxigregrze.cobblesafari.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import maxigregrze.cobblesafari.api.client.DungeonPortalAppearances;
import maxigregrze.cobblesafari.api.client.DungeonPortalRenderContext;
import maxigregrze.cobblesafari.block.dungeon.DungeonPortalBlock;
import maxigregrze.cobblesafari.block.dungeon.DungeonPortalBlockEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.block.BlockRenderDispatcher;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.world.level.block.state.BlockState;

/**
 * Draws a dungeon portal - frame included since action plan 203 - through the appearance its
 * dungeon registered, or the Hoopa ring when it registered none.
 */
public class DungeonPortalBlockEntityRenderer implements BlockEntityRenderer<DungeonPortalBlockEntity> {

    private final BlockRenderDispatcher blockRenderDispatcher;

    public DungeonPortalBlockEntityRenderer(BlockEntityRendererProvider.Context context) {
        this.blockRenderDispatcher = context.getBlockRenderDispatcher();
    }

    @Override
    public void render(DungeonPortalBlockEntity blockEntity, float partialTick, PoseStack poseStack,
                       MultiBufferSource bufferSource, int packedLight, int packedOverlay) {
        BlockState state = blockEntity.getBlockState();
        DungeonPortalRenderContext context = new DungeonPortalRenderContext(
                blockEntity,
                state,
                state.getValue(DungeonPortalBlock.FACING),
                state.getValue(DungeonPortalBlock.PORTAL_TYPE),
                partialTick,
                DungeonPortalLikeRenderer.animationTime(blockEntity, partialTick),
                poseStack,
                bufferSource,
                packedLight,
                packedOverlay,
                blockRenderDispatcher
        );
        DungeonPortalAppearances.renderSafely(blockEntity.getAppearanceDungeonId(), context);
    }

    @Override
    public boolean shouldRenderOffScreen(DungeonPortalBlockEntity blockEntity) {
        return true;
    }

    @Override
    public int getViewDistance() {
        return 256;
    }
}
