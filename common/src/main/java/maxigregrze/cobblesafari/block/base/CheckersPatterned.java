package maxigregrze.cobblesafari.block.base;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BooleanProperty;

/**
 * Shared {@code alt} model set derived from a block's coordinates. Same parti pris as
 * {@link Waterlogged} and {@link DaylightLit}: the property and the bodies of the placement /
 * self-heal overrides live here, and each block writes only the delegation.
 *
 * <p>The blockstate JSON cannot read X/Y/Z, so the chosen model has to ride on a boolean kept in
 * the state. A mix-in superclass would have to be duplicated per hierarchy ({@link Block},
 * {@link ConnectedModelBlock}, {@code Grid3x3MultiblockBlock}, …); a static utility is the only
 * shape that works under all of them. The property is also not a {@link ConnectedModelBlock.Settings}
 * field: {@code createBlockStateDefinition} runs from inside the {@link Block} constructor, before
 * any subclass field is assigned.</p>
 *
 * <p>The block still has to add {@link #ALT} in {@code createBlockStateDefinition} and set it in
 * {@code registerDefaultState}: those two touch the block's own type and state definition and
 * cannot be delegated. A {@link ConnectedModelBlock} should fold {@link #apply} into
 * {@code computeState} rather than layering a second {@code onPlace}/{@code tick} on top of the
 * one the parent already runs.</p>
 */
public final class CheckersPatterned {

    public static final BooleanProperty ALT = BooleanProperty.create("alt");

    public enum Mode {
        Y_ODD,
        XYZ_EVEN
    }

    private CheckersPatterned() {}

    /** True when this cell should draw the {@code _alt} model set. */
    public static boolean isAlt(BlockPos pos, Mode mode) {
        return switch (mode) {
            case Y_ODD -> (pos.getY() & 1) != 0;
            case XYZ_EVEN -> ((pos.getX() + pos.getY() + pos.getZ()) & 1) == 0;
        };
    }

    public static boolean atPlacement(BlockPlaceContext context, Mode mode) {
        return isAlt(context.getClickedPos(), mode);
    }

    public static BlockState apply(BlockState state, BlockPos pos, Mode mode) {
        return state.setValue(ALT, isAlt(pos, mode));
    }

    public static void scheduleRefresh(BlockState oldState, Level level, BlockPos pos, Block self) {
        if (!oldState.is(self)) {
            level.scheduleTick(pos, self, 1);
        }
    }

    public static void tick(BlockState state, ServerLevel level, BlockPos pos, Mode mode) {
        boolean alt = isAlt(pos, mode);
        if (Boolean.TRUE.equals(state.getValue(ALT)) != alt) {
            level.setBlock(pos, state.setValue(ALT, alt), Block.UPDATE_ALL);
        }
    }
}
