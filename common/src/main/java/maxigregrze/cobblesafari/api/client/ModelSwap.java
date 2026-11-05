package maxigregrze.cobblesafari.api.client;

import maxigregrze.cobblesafari.client.renderer.DungeonPortalLikeRenderer;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

/**
 * Settings of the {@link DungeonPortalAppearances#modelSwap} preset: the Hoopa ring's mesh,
 * End-portal disc and spinning effect, with the models swapped (action plan 203, section 4.3).
 * <p>
 * Models are given as block states: register a block without an item that carries the model, as
 * CobbleSafari does for its own {@code dungeon_portal_effect}. Both are authored facing north.
 *
 * @param frame the static frame; {@code null} draws the portal's own blockstate model. A state
 *              with a horizontal {@code facing} property gets the portal's facing; any other
 *              state is turned like the effect
 * @param effect the overlay spun about (0.5, 1.0); {@code null} draws none
 * @param endDisc whether to draw the End-portal disc
 * @param spinDegreesPerTick the effect's spin speed
 */
public record ModelSwap(@Nullable BlockState frame, @Nullable BlockState effect, boolean endDisc,
                        float spinDegreesPerTick) {

    /** A new frame and effect, keeping the disc and today's spin speed. */
    public static ModelSwap of(@Nullable BlockState frame, @Nullable BlockState effect) {
        return new ModelSwap(frame, effect, true, DungeonPortalLikeRenderer.SPIN_Z_DEGREES_PER_TICK);
    }
}
