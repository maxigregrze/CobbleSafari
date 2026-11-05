package maxigregrze.cobblesafari.manager;

import maxigregrze.cobblesafari.platform.Services;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

/**
 * Tells buckets and other fluid containers apart for the dimensional bans (action plan 205, § 3.2).
 *
 * <p>Two layers, so the vanilla buckets and those of other mods are all seen: the loader's own fluid
 * API ({@code Services.PLATFORM.fluidContainerState}), then the {@link BucketItem} class, which
 * covers vanilla buckets - including a modded fluid inside one - and every modded bucket extending
 * it. An item that declares itself through neither is not filtered; a server owner can still add it
 * to {@code bannedItems}.</p>
 */
public final class FluidContainerRules {

    public enum State { NONE, EMPTY, FILLED }

    private FluidContainerRules() {}

    public static State stateOf(ItemStack stack) {
        if (stack.isEmpty()) {
            return State.NONE;
        }
        int platform = Services.PLATFORM.fluidContainerState(stack);
        if (platform == 1) {
            return State.EMPTY;
        }
        if (platform == 2) {
            return State.FILLED;
        }
        if (stack.getItem() instanceof BucketItem) {
            return stack.is(Items.BUCKET) ? State.EMPTY : State.FILLED;
        }
        return State.NONE;
    }
}
