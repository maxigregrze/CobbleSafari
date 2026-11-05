package maxigregrze.cobblesafari.event;

import com.cobblemon.mod.common.api.Priority;
import com.cobblemon.mod.common.api.events.CobblemonEvents;
import com.cobblemon.mod.common.entity.pokemon.PokemonEntity;
import kotlin.Unit;
import maxigregrze.cobblesafari.CobbleSafari;
import maxigregrze.cobblesafari.effect.RedShackledPlayerGuard;
import maxigregrze.cobblesafari.manager.BannedItemsManager;
import maxigregrze.cobblesafari.manager.FluidContainerRules;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundBlockUpdatePacket;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.vehicle.Boat;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.BlockHitResult;

public class DimensionalBanEventHandler {

    private static final TagKey<Item> TUMBLESTONES_TAG = TagKey.create(
            Registries.ITEM, ResourceLocation.fromNamespaceAndPath("cobblemon", "tumblestones"));

    private static final int MOUNT_CHECK_INTERVAL = 20;

    private static final String BLOCK_PLACING_BANNED_KEY = "cobblesafari.ban.block_placing_banned";
    private static final String LIQUID_PLACING_BANNED_KEY = "cobblesafari.ban.liquid_placing_banned";
    private static final String LIQUID_BREAKING_BANNED_KEY = "cobblesafari.ban.liquid_breaking_banned";
    private static final String PARKOUR_BANNED_KEY = "cobblesafari.ban.parkour_banned";

    private DimensionalBanEventHandler() {}

    public static InteractionResultHolder<ItemStack> onUseItem(Player player, Level world, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (stack.isEmpty()) {
            return InteractionResultHolder.pass(stack);
        }

        InteractionResultHolder<ItemStack> shackled = RedShackledPlayerGuard.onUseItem(player, world, hand);
        if (shackled != null) {
            return shackled;
        }

        if (BannedItemsManager.isItemBanned(world.dimension(), stack.getItem())) {
            if (!world.isClientSide() && player instanceof ServerPlayer serverPlayer) {
                serverPlayer.sendSystemMessage(
                        Component.translatable("cobblesafari.ban.item_banned")
                );
            }
            return InteractionResultHolder.fail(stack);
        }

        String restrictedKey = player.isCreative() ? null : restrictedItemDenialKey(world.dimension(), stack);
        if (restrictedKey != null) {
            if (!world.isClientSide() && player instanceof ServerPlayer serverPlayer) {
                serverPlayer.sendSystemMessage(Component.translatable(restrictedKey));
                serverPlayer.inventoryMenu.sendAllDataToRemote();
            }
            return InteractionResultHolder.fail(stack);
        }

        return InteractionResultHolder.pass(stack);
    }

    public static InteractionResult onUseBlock(Player player, Level world, InteractionHand hand, BlockHitResult hitResult) {
        InteractionResult shackled = RedShackledPlayerGuard.onUseBlock(player, world, hand);
        if (shackled != InteractionResult.PASS) {
            return shackled;
        }

        String denialKey = useBlockDenialKey(player, world, player.getItemInHand(hand));
        if (denialKey == null) {
            return InteractionResult.PASS;
        }

        // The ban is on the held item, not on the block. Cancelling the whole click used to lock a
        // player holding berries or a torch out of digsites, notes and devices (plan 202, § 3).
        InteractionResult blockResult = useBlockEmptyHanded(player, world, hand, hitResult);
        if (blockResult.consumesAction()) {
            return blockResult;
        }

        if (!world.isClientSide() && player instanceof ServerPlayer serverPlayer) {
            serverPlayer.sendSystemMessage(Component.translatable(denialKey));
            resyncBlock(serverPlayer, hitResult);
        }
        return InteractionResult.FAIL;
    }

    /** The message key refusing the held item on a block click, or {@code null} when it is allowed. */
    private static String useBlockDenialKey(Player player, Level world, ItemStack stack) {
        if (stack.isEmpty() || player.isCreative()) {
            return null;
        }
        ResourceKey<Level> dimension = world.dimension();
        if (BannedItemsManager.isItemBanned(dimension, stack.getItem())) {
            return "cobblesafari.ban.item_banned";
        }
        String restrictedKey = restrictedItemDenialKey(dimension, stack);
        if (restrictedKey != null) {
            return restrictedKey;
        }
        boolean placingAllowed = BannedItemsManager.isBlockPlacingAllowed(dimension);
        if (!placingAllowed && isCustomBlockPlacingItem(stack)) {
            return BLOCK_PLACING_BANNED_KEY;
        }
        if (!(stack.getItem() instanceof BlockItem blockItem)) {
            return null;
        }
        if (!placingAllowed) {
            return BLOCK_PLACING_BANNED_KEY;
        }
        Block block = blockItem.getBlock();
        if (BannedItemsManager.isBlockBanned(dimension, block)) {
            return "cobblesafari.ban.block_banned";
        }
        return null;
    }

    /**
     * Lets the targeted block answer the click as it would for an empty hand, so a refused item never
     * locks the player out of the block itself. Vanilla's own rules hold: main hand only, and no block
     * interaction while sneaking with something in hand. The held item is never handed to the block,
     * so it cannot be spent or placed through it.
     */
    private static InteractionResult useBlockEmptyHanded(Player player, Level world, InteractionHand hand,
                                                         BlockHitResult hitResult) {
        if (hand != InteractionHand.MAIN_HAND || player.isSecondaryUseActive() || player.isSpectator()) {
            return InteractionResult.PASS;
        }
        InteractionResult result = world.getBlockState(hitResult.getBlockPos()).useWithoutItem(world, player, hitResult);
        if (result.consumesAction() && player instanceof ServerPlayer serverPlayer) {
            CriteriaTriggers.DEFAULT_BLOCK_USE.trigger(serverPlayer, hitResult.getBlockPos());
        }
        return result;
    }

    /**
     * The message key refusing a fluid container or a parkour item in this dimension, or {@code null}
     * (action plan 205, § 3). A filled bucket places liquid, so it follows {@code allowBlockPlacing};
     * an empty one picks liquid up, so it follows {@code allowBlockBreaking}.
     */
    private static String restrictedItemDenialKey(ResourceKey<Level> dimension, ItemStack stack) {
        switch (FluidContainerRules.stateOf(stack)) {
            case FILLED -> {
                if (!BannedItemsManager.isBlockPlacingAllowed(dimension)) {
                    return LIQUID_PLACING_BANNED_KEY;
                }
            }
            case EMPTY -> {
                if (!BannedItemsManager.isBlockBreakingAllowed(dimension)) {
                    return LIQUID_BREAKING_BANNED_KEY;
                }
            }
            default -> {
                // not a fluid container
            }
        }
        if (!BannedItemsManager.isParkourItemAllowed(dimension) && isParkourItem(stack)) {
            return PARKOUR_BANNED_KEY;
        }
        return null;
    }

    /** Ender pearl, chorus fruit, wind charge and every boat (the {@code minecraft:boats} tag). */
    private static boolean isParkourItem(ItemStack stack) {
        return stack.is(Items.ENDER_PEARL) || stack.is(Items.CHORUS_FRUIT) || stack.is(Items.WIND_CHARGE)
                || stack.is(ItemTags.BOATS);
    }

    private static boolean isCustomBlockPlacingItem(ItemStack stack) {
        if (stack.is(TUMBLESTONES_TAG)) {
            return true;
        }
        ResourceLocation id = BuiltInRegistries.ITEM.getKey(stack.getItem());
        String path = id.getPath();
        return "cobblemon".equals(id.getNamespace())
                && ("tumblestone".equals(path) || "black_tumblestone".equals(path) || "sky_tumblestone".equals(path));
    }

    private static void resyncBlock(ServerPlayer player, BlockHitResult hitResult) {
        BlockPos target = hitResult.getBlockPos();
        BlockPos placed = target.relative(hitResult.getDirection());
        player.connection.send(new ClientboundBlockUpdatePacket(player.level(), target));
        player.connection.send(new ClientboundBlockUpdatePacket(player.level(), placed));
    }

    public static InteractionResult onAttackBlock(Player player, Level world, InteractionHand hand, BlockPos pos, Direction direction) {
        InteractionResult shackled = RedShackledPlayerGuard.onAttackBlock(player, world, hand, pos, direction);
        if (shackled != InteractionResult.PASS) {
            return shackled;
        }

        if (player.isCreative()) {
            return InteractionResult.PASS;
        }

        if (!BannedItemsManager.isBlockBreakingAllowed(world.dimension())) {
            if (!world.isClientSide() && player instanceof ServerPlayer serverPlayer) {
                serverPlayer.sendSystemMessage(
                        Component.translatable("cobblesafari.ban.block_breaking_banned")
                );
                serverPlayer.connection.send(
                        new ClientboundBlockUpdatePacket(serverPlayer.level(), pos)
                );
            }
            return InteractionResult.FAIL;
        }

        return InteractionResult.PASS;
    }

    public static boolean onBlockBreakTry(ResourceKey<Level> dimension, Player player, BlockPos pos) {
        if (!RedShackledPlayerGuard.onBlockBreakTry(dimension, player, pos)) {
            return false;
        }

        if (player.isCreative()) {
            return true;
        }
        if (!BannedItemsManager.isBlockBreakingAllowed(dimension)) {
            if (player instanceof ServerPlayer serverPlayer) {
                serverPlayer.connection.send(
                        new ClientboundBlockUpdatePacket(serverPlayer.level(), pos)
                );
            }
            CobbleSafari.LOGGER.warn(
                    "Block break blocked in dimension {} at {} for player {} (item: {})",
                    dimension.location(), pos, player.getName().getString(),
                    player.getMainHandItem().getItem().getDescriptionId()
            );
            return false;
        }
        return true;
    }

    public static boolean onLivingHurt(LivingEntity target, DamageSource source) {
        if (target instanceof Player) {
            return true;
        }
        if (!(source.getEntity() instanceof Player attacker)) {
            return true;
        }
        if (attacker.isCreative()) {
            return true;
        }
        Level world = target.level();
        return BannedItemsManager.isBlockBreakingAllowed(world.dimension());
    }

    /** Dismounts any player riding a Pokémon inside a dimension where forbidMounting is active. */
    public static void tickMountEnforcement(MinecraftServer server) {
        if ((server.getTickCount() % MOUNT_CHECK_INTERVAL) != 0) {
            return;
        }
        for (ServerPlayer player : server.getPlayerList().getPlayers()) {
            if (player.getVehicle() instanceof PokemonEntity
                    && !BannedItemsManager.isMountingAllowed(player.level().dimension())) {
                player.stopRiding();
                player.sendSystemMessage(Component.translatable("cobblesafari.ban.mounting_banned"));
            } else if (player.getVehicle() instanceof Boat
                    && !BannedItemsManager.isParkourItemAllowed(player.level().dimension())) {
                player.stopRiding();
                player.sendSystemMessage(Component.translatable(PARKOUR_BANNED_KEY));
            }
        }
    }

    /**
     * Ends any glide inside a dimension where forbidElytra is active (action plan 198, § 15). The
     * start is already refused by {@code PlayerElytraRestrictionMixin}; this catches a player who
     * arrives mid-glide and any mod that opens wings another way. Every tick, unlike the mount
     * check: a glide gains distance fast, and {@code isFallFlying} is a flag read.
     * {@code stopFallFlying} toggles the shared flag, which forces it back to the client.
     */
    public static void tickElytraEnforcement(MinecraftServer server) {
        for (ServerPlayer player : server.getPlayerList().getPlayers()) {
            if (player.isFallFlying() && !BannedItemsManager.isElytraAllowed(player.level().dimension())) {
                player.stopFallFlying();
                player.displayClientMessage(Component.translatable("cobblesafari.ban.elytra_banned"), true);
            }
        }
    }

    public static void registerCobblemonEvents() {
        registerBattleStartBan();
        registerSendOutBan();
        registerMountBan();
        registerFishingBan();

        RedShackledPlayerGuard.registerCobblemonEvents();

        CobbleSafari.LOGGER.info("CobbleSafari >> Dimensional ban event handlers registered!");
    }

    private static void registerBattleStartBan() {
        CobblemonEvents.BATTLE_STARTED_PRE.subscribe(Priority.HIGHEST, event -> {
            for (var actor : event.getBattle().getActors()) {
                for (var pokemon : actor.getPokemonList()) {
                    var entity = pokemon.getEntity();
                    if (entity != null) {
                        Level level = entity.level();
                        if (!BannedItemsManager.isBattleAllowed(level.dimension())) {
                            event.cancel();
                            return Unit.INSTANCE;
                        }
                    }
                }
            }
            return Unit.INSTANCE;
        });
    }

    private static void registerSendOutBan() {
        CobblemonEvents.POKEMON_SENT_PRE.subscribe(Priority.HIGHEST, event -> {
            var level = event.getLevel();
            if (level != null && !BannedItemsManager.isBattleAllowed(level.dimension())) {
                event.cancel();
                return Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        });
    }

    private static void registerMountBan() {
        CobblemonEvents.RIDE_EVENT_PRE.subscribe(Priority.HIGHEST, event -> {
            ServerPlayer player = event.getPlayer();
            if (!BannedItemsManager.isMountingAllowed(player.level().dimension())) {
                player.sendSystemMessage(Component.translatable("cobblesafari.ban.mounting_banned"));
                event.cancel();
            }
            return Unit.INSTANCE;
        });
    }

    private static void registerFishingBan() {
        CobblemonEvents.POKEROD_CAST_PRE.subscribe(Priority.HIGHEST, event -> {
            var bobber = event.getBobber();
            if (bobber != null) {
                var owner = bobber.getPlayerOwner();
                if (owner instanceof ServerPlayer serverPlayer
                        && !BannedItemsManager.isBattleAllowed(serverPlayer.level().dimension())) {
                    serverPlayer.sendSystemMessage(
                            Component.translatable("cobblesafari.ban.fishing_banned")
                    );
                    event.cancel();
                    return Unit.INSTANCE;
                }
            }
            return Unit.INSTANCE;
        });
    }
}
