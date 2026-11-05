package maxigregrze.cobblesafari.block.base;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;

/**
 * A plain full cube whose model set is {@link CheckersPatterned#ALT}. See {@link CheckersPatterned}.
 */
public class CheckersPatternedBlock extends Block {

    private final CheckersPatterned.Mode mode;

    public CheckersPatternedBlock(Properties properties, CheckersPatterned.Mode mode) {
        super(properties);
        this.mode = mode;
        this.registerDefaultState(this.defaultBlockState().setValue(CheckersPatterned.ALT, Boolean.FALSE));
    }

    @Override
    protected MapCodec<? extends Block> codec() {
        return simpleCodec(props -> new CheckersPatternedBlock(props, this.mode));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(CheckersPatterned.ALT);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return CheckersPatterned.apply(this.defaultBlockState(), context.getClickedPos(), mode);
    }

    @Override
    protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean movedByPiston) {
        super.onPlace(state, level, pos, oldState, movedByPiston);
        CheckersPatterned.scheduleRefresh(oldState, level, pos, this);
    }

    @Override
    protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        CheckersPatterned.tick(state, level, pos, mode);
    }
}
