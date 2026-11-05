package maxigregrze.cobblesafari.block.hyperspace;

import maxigregrze.cobblesafari.init.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

/**
 * Deliberately empty: no persisted state, no ticking. Its only purpose is to open the
 * {@code BlockEntityRenderer} path, because the cluster has to be drawn or not depending on the viewing
 * player's game mode (action plan 196, § 8.9) - something a chunk mesh can only follow by re-meshing.
 */
public class ShardClusterBlockEntity extends BlockEntity {

    public ShardClusterBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.SHARDCLUSTER, pos, state);
    }
}
