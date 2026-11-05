package maxigregrze.cobblesafari.manager;

import maxigregrze.cobblesafari.config.DimensionalBanConfig;
import maxigregrze.cobblesafari.config.DimensionalBanData;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;

public class BannedItemsManager {

    private BannedItemsManager() {}

    public static boolean isItemBanned(ResourceKey<Level> dimension, Item item) {
        String dimensionId = dimension.location().toString();
        DimensionalBanData.DimensionRestrictions restrictions = DimensionalBanConfig.getEffectiveData().dimensions.get(dimensionId);

        if (restrictions == null) {
            return false;
        }

        ResourceLocation itemId = BuiltInRegistries.ITEM.getKey(item);
        return restrictions.bannedItems.contains(itemId.toString());
    }

    public static boolean isBlockBanned(ResourceKey<Level> dimension, Block block) {
        String dimensionId = dimension.location().toString();
        DimensionalBanData.DimensionRestrictions restrictions = DimensionalBanConfig.getEffectiveData().dimensions.get(dimensionId);

        if (restrictions == null) {
            return false;
        }

        ResourceLocation blockId = BuiltInRegistries.BLOCK.getKey(block);
        return restrictions.bannedBlocks.contains(blockId.toString());
    }

    public static boolean isBlockBreakingAllowed(ResourceKey<Level> dimension) {
        String dimensionId = dimension.location().toString();
        DimensionalBanData.DimensionRestrictions restrictions = DimensionalBanConfig.getEffectiveData().dimensions.get(dimensionId);

        if (restrictions == null) {
            return true;
        }

        return restrictions.allowBlockBreaking;
    }

    public static boolean isBlockPlacingAllowed(ResourceKey<Level> dimension) {
        String dimensionId = dimension.location().toString();
        DimensionalBanData.DimensionRestrictions restrictions = DimensionalBanConfig.getEffectiveData().dimensions.get(dimensionId);

        if (restrictions == null) {
            return true;
        }

        return restrictions.allowBlockPlacing;
    }

    public static boolean isBattleAllowed(ResourceKey<Level> dimension) {
        String dimensionId = dimension.location().toString();
        DimensionalBanData.DimensionRestrictions restrictions = DimensionalBanConfig.getEffectiveData().dimensions.get(dimensionId);

        if (restrictions == null) {
            return true;
        }

        return restrictions.allowBattle;
    }

    public static boolean isMountingAllowed(ResourceKey<Level> dimension) {
        String dimensionId = dimension.location().toString();
        DimensionalBanData.DimensionRestrictions restrictions = DimensionalBanConfig.getEffectiveData().dimensions.get(dimensionId);

        if (restrictions == null) {
            return true;
        }

        return !restrictions.forbidMounting;
    }

    /**
     * Whether the Rotom Phone safety features (Roto-Fall, Roto-Glide) take effect in this dimension.
     * The phone itself is never restricted by this flag - only the outcome of its two safety toggles.
     */
    public static boolean isRotomSafetyAllowed(ResourceKey<Level> dimension) {
        String dimensionId = dimension.location().toString();
        DimensionalBanData.DimensionRestrictions restrictions = DimensionalBanConfig.getEffectiveData().dimensions.get(dimensionId);

        if (restrictions == null) {
            return true;
        }

        return restrictions.allowRotomSafety;
    }

    /**
     * Whether elytra flight - and so firework propulsion - is possible in this dimension
     * (action plan 198, § 15). Read on both sides: the client copy keeps the glide from starting.
     */
    public static boolean isElytraAllowed(ResourceKey<Level> dimension) {
        String dimensionId = dimension.location().toString();
        DimensionalBanData.DimensionRestrictions restrictions = DimensionalBanConfig.getEffectiveData().dimensions.get(dimensionId);

        if (restrictions == null) {
            return true;
        }

        return !restrictions.forbidElytra;
    }

    /**
     * Whether ender pearls, chorus fruit, wind charges and boats may be used in this dimension
     * (action plan 205, § 3.3). Server-side rule; an unknown dimension allows them.
     */
    public static boolean isParkourItemAllowed(ResourceKey<Level> dimension) {
        String dimensionId = dimension.location().toString();
        DimensionalBanData.DimensionRestrictions restrictions = DimensionalBanConfig.getEffectiveData().dimensions.get(dimensionId);

        if (restrictions == null) {
            return true;
        }

        return !restrictions.forbidParkourItems;
    }

    public static boolean hasDimensionRestrictions(ResourceKey<Level> dimension) {
        String dimensionId = dimension.location().toString();
        return DimensionalBanConfig.getEffectiveData().dimensions.containsKey(dimensionId);
    }
}
