package maxigregrze.cobblesafari.init;

import maxigregrze.cobblesafari.block.basepc.BasePCBlockEntity;
import maxigregrze.cobblesafari.block.dungeon.DungeonPortalBlockEntity;
import maxigregrze.cobblesafari.block.dungeon.HoopaRingPortalBlockEntity;
import maxigregrze.cobblesafari.block.distortion.GiratinaCoreBlockEntity;
import maxigregrze.cobblesafari.block.distortion.DistortionPortalBlockEntity;
import maxigregrze.cobblesafari.block.distortion.DistortionStoneBricksRuneBlockEntity;
import maxigregrze.cobblesafari.block.misc.BelltowerBellBlockEntity;
import maxigregrze.cobblesafari.block.misc.LostNotesBlockEntity;
import maxigregrze.cobblesafari.block.misc.AuspiciousPokeballBlockEntity;
import maxigregrze.cobblesafari.block.misc.AuspiciousPokeballGoldBlockEntity;
import maxigregrze.cobblesafari.block.misc.LostItemBlockEntity;
import maxigregrze.cobblesafari.block.misc.SafariEggNestBlockEntity;
import maxigregrze.cobblesafari.block.misc.WhirlwindBlockEntity;
import maxigregrze.cobblesafari.block.pokestatue.CreativeStatueBlockEntity;
import maxigregrze.cobblesafari.block.pokestatue.PokeStatueBlockEntity;
import maxigregrze.cobblesafari.block.trap.TrapBlockEntity;
import maxigregrze.cobblesafari.block.misc.PunchingBagBlockEntity;
import maxigregrze.cobblesafari.block.misc.UnionRoomDecorBlockEntity;
import maxigregrze.cobblesafari.block.misc.UnionRoomGlobeUpperBlockEntity;
import maxigregrze.cobblesafari.block.misc.UnionRoomSpotlightBlockEntity;
import maxigregrze.cobblesafari.block.misc.UnionRoomExitTeleporterBlockEntity;
import maxigregrze.cobblesafari.block.misc.VoidBlockEntity;
import maxigregrze.cobblesafari.CobbleSafari;
import maxigregrze.cobblesafari.block.incubator.IncubatorBlockEntity;
import maxigregrze.cobblesafari.block.csboss.CsBossTriggerBlockEntity;
import maxigregrze.cobblesafari.block.csboss.CsBossMimicBlockEntity;
import maxigregrze.cobblesafari.block.balm.BalmDispenserBlockEntity;
import maxigregrze.cobblesafari.block.teleporter.TeleportPadBlockEntity;
import maxigregrze.cobblesafari.block.hyperspace.HyperspaceTrashcanBlockEntity;
import maxigregrze.cobblesafari.block.hyperspace.ShardClusterBlockEntity;
import maxigregrze.cobblesafari.block.misc.LightningSpotBlockEntity;
import maxigregrze.cobblesafari.block.hyperspace.HyperspaceHangingSignBlockEntity;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.HangingSignBlockEntity;
import net.minecraft.world.level.block.entity.SignBlockEntity;

public class ModBlockEntities {

    private ModBlockEntities() {}

    public static BlockEntityType<SafariEggNestBlockEntity> SAFARI_EGG_NEST;
    public static BlockEntityType<HoopaRingPortalBlockEntity> HOOPA_RING_PORTAL;
    public static BlockEntityType<DungeonPortalBlockEntity> DUNGEON_PORTAL;
    public static BlockEntityType<maxigregrze.cobblesafari.block.dungeon.PortalSpawnerBlockEntity> PORTAL_SPAWNER;
    public static BlockEntityType<maxigregrze.cobblesafari.block.dungeon.UltraWormholeBlockEntity> ULTRA_WORMHOLE;
    public static BlockEntityType<maxigregrze.cobblesafari.block.dungeon.UltraEntrancePortalBlockEntity> ULTRA_ENTRANCE_PORTAL;
    public static BlockEntityType<VoidBlockEntity> VOID_BLOCK;
    public static BlockEntityType<LightningSpotBlockEntity> LIGHTNINGSPOT;
    public static BlockEntityType<ShardClusterBlockEntity> SHARDCLUSTER;
    public static BlockEntityType<GiratinaCoreBlockEntity> GIRATINA_CORE;
    public static BlockEntityType<maxigregrze.cobblesafari.block.ultraspace.UltraWarpDiveBlockEntity> ULTRAWARPDIVE;
    public static BlockEntityType<DistortionPortalBlockEntity> DISTORTION_PORTAL;
    public static BlockEntityType<DistortionStoneBricksRuneBlockEntity> DISTORTION_STONEBRICKS_RUNE;
    public static BlockEntityType<LostNotesBlockEntity> LOST_NOTES;
    public static BlockEntityType<LostItemBlockEntity> LOST_ITEM;
    public static BlockEntityType<AuspiciousPokeballBlockEntity> AUSPICIOUS_POKEBALL;
    public static BlockEntityType<AuspiciousPokeballGoldBlockEntity> AUSPICIOUS_POKEBALL_GOLD;
    public static BlockEntityType<BasePCBlockEntity> SECRETBASE_PC;
    public static BlockEntityType<IncubatorBlockEntity> INCUBATOR;
    public static BlockEntityType<UnionRoomDecorBlockEntity> UNION_ROOM_DECOR;
    public static BlockEntityType<UnionRoomGlobeUpperBlockEntity> UNION_ROOM_GLOBE_UPPER;
    /** Created for both halves of the statue: the lower one holds the data, the upper one anchors the renderer. */
    public static BlockEntityType<PokeStatueBlockEntity> POKEMON_STATUE;
    public static BlockEntityType<CreativeStatueBlockEntity> CREATIVE_STATUE;
    public static BlockEntityType<UnionRoomExitTeleporterBlockEntity> UNION_ROOM_EXIT_TELEPORTER;
    public static BlockEntityType<WhirlwindBlockEntity> WHIRLWIND;
    public static BlockEntityType<maxigregrze.cobblesafari.block.csboss.CsBossUpdraftTileBlockEntity> CSBOSS_UPDRAFT;
    public static BlockEntityType<maxigregrze.cobblesafari.block.csboss.CsBossTileBlockEntity> CSBOSS_TILE;
    public static BlockEntityType<UnionRoomSpotlightBlockEntity> UNION_ROOM_SPOTLIGHT;
    public static BlockEntityType<PunchingBagBlockEntity> PUNCHINGBAG;
    public static BlockEntityType<BelltowerBellBlockEntity> BELLTOWER_BELL;
    public static BlockEntityType<CsBossTriggerBlockEntity> CSBOSS_TRIGGER;
    public static BlockEntityType<CsBossMimicBlockEntity> CSBOSS_MIMIC;
    public static BlockEntityType<BalmDispenserBlockEntity> BALM_DISPENSER;
    public static BlockEntityType<TrapBlockEntity> TRAP;
    public static BlockEntityType<TeleportPadBlockEntity> TELEPORT_PAD;
    public static BlockEntityType<HyperspaceTrashcanBlockEntity> HYPERSPACE_TRASHCAN;
    public static BlockEntityType<SignBlockEntity> HYPERSPACE_SIGN;
    public static BlockEntityType<HangingSignBlockEntity> HYPERSPACE_HANGING_SIGN;

    public static void register() {
        CobbleSafari.LOGGER.info("Registering block entities for " + CobbleSafari.MOD_ID);

        SAFARI_EGG_NEST = Registry.register(
                BuiltInRegistries.BLOCK_ENTITY_TYPE,
                ResourceLocation.fromNamespaceAndPath(CobbleSafari.MOD_ID, "safari_egg_nest"),
                BlockEntityType.Builder.of(SafariEggNestBlockEntity::new, ModBlocks.SAFARI_EGG_NEST).build(null)
        );

        HOOPA_RING_PORTAL = Registry.register(
                BuiltInRegistries.BLOCK_ENTITY_TYPE,
                ResourceLocation.fromNamespaceAndPath(CobbleSafari.MOD_ID, "hoopa_ring_portal"),
                BlockEntityType.Builder.of(HoopaRingPortalBlockEntity::new, ModBlocks.HOOPA_RING_PORTAL).build(null)
        );

        ULTRA_WORMHOLE = Registry.register(
                BuiltInRegistries.BLOCK_ENTITY_TYPE,
                ResourceLocation.fromNamespaceAndPath(CobbleSafari.MOD_ID, "ultra_wormhole"),
                BlockEntityType.Builder.of(
                        maxigregrze.cobblesafari.block.dungeon.UltraWormholeBlockEntity::new,
                        ModBlocks.ULTRA_WORMHOLE).build(null)
        );

        ULTRA_ENTRANCE_PORTAL = Registry.register(
                BuiltInRegistries.BLOCK_ENTITY_TYPE,
                ResourceLocation.fromNamespaceAndPath(CobbleSafari.MOD_ID, "ultra_entrance_portal"),
                BlockEntityType.Builder.of(
                        maxigregrze.cobblesafari.block.dungeon.UltraEntrancePortalBlockEntity::new,
                        ModBlocks.ULTRA_ENTRANCE_PORTAL).build(null)
        );

        DUNGEON_PORTAL = Registry.register(
                BuiltInRegistries.BLOCK_ENTITY_TYPE,
                ResourceLocation.fromNamespaceAndPath(CobbleSafari.MOD_ID, "dungeon_portal"),
                BlockEntityType.Builder.of(DungeonPortalBlockEntity::new, ModBlocks.DUNGEON_PORTAL, ModBlocks.CREATIVE_DUNGEON_PORTAL).build(null)
        );

        PORTAL_SPAWNER = Registry.register(
                BuiltInRegistries.BLOCK_ENTITY_TYPE,
                ResourceLocation.fromNamespaceAndPath(CobbleSafari.MOD_ID, "portal_spawner"),
                BlockEntityType.Builder.of(
                        maxigregrze.cobblesafari.block.dungeon.PortalSpawnerBlockEntity::new,
                        ModBlocks.PORTAL_SPAWNER).build(null)
        );

        VOID_BLOCK = Registry.register(
                BuiltInRegistries.BLOCK_ENTITY_TYPE,
                ResourceLocation.fromNamespaceAndPath(CobbleSafari.MOD_ID, "void_block"),
                BlockEntityType.Builder.of(VoidBlockEntity::new, ModBlocks.VOID_BLOCK).build(null)
        );

        GIRATINA_CORE = Registry.register(
                BuiltInRegistries.BLOCK_ENTITY_TYPE,
                ResourceLocation.fromNamespaceAndPath(CobbleSafari.MOD_ID, "giratina_core"),
                BlockEntityType.Builder.of(GiratinaCoreBlockEntity::new, ModBlocks.GIRATINA_CORE).build(null)
        );

        // Plan 189: one data-less type for both animated Ultra Warp Dive props.
        ULTRAWARPDIVE = Registry.register(
                BuiltInRegistries.BLOCK_ENTITY_TYPE,
                ResourceLocation.fromNamespaceAndPath(CobbleSafari.MOD_ID, "ultrawarpdive"),
                BlockEntityType.Builder.of(
                        maxigregrze.cobblesafari.block.ultraspace.UltraWarpDiveBlockEntity::new,
                        ModBlocks.ULTRAWARPDIVE_NEGATIVE, ModBlocks.ULTRAWARPDIVE_ROCKS).build(null)
        );

        DISTORTION_PORTAL = Registry.register(
                BuiltInRegistries.BLOCK_ENTITY_TYPE,
                ResourceLocation.fromNamespaceAndPath(CobbleSafari.MOD_ID, "distortion_portal"),
                BlockEntityType.Builder.of(DistortionPortalBlockEntity::new, ModBlocks.DISTORTION_PORTAL).build(null)
        );

        DISTORTION_STONEBRICKS_RUNE = Registry.register(
                BuiltInRegistries.BLOCK_ENTITY_TYPE,
                ResourceLocation.fromNamespaceAndPath(CobbleSafari.MOD_ID, "distortion_stone_bricks_rune"),
                BlockEntityType.Builder.of(DistortionStoneBricksRuneBlockEntity::new, ModBlocks.DISTORTION_STONE_BRICKS_RUNE).build(null)
        );

        LOST_NOTES = Registry.register(
                BuiltInRegistries.BLOCK_ENTITY_TYPE,
                ResourceLocation.fromNamespaceAndPath(CobbleSafari.MOD_ID, "lost_notes"),
                BlockEntityType.Builder.of(LostNotesBlockEntity::new, ModBlocks.LOST_NOTES).build(null)
        );

        LOST_ITEM = Registry.register(
                BuiltInRegistries.BLOCK_ENTITY_TYPE,
                ResourceLocation.fromNamespaceAndPath(CobbleSafari.MOD_ID, "lost_item"),
                BlockEntityType.Builder.of(LostItemBlockEntity::new, ModBlocks.LOST_ITEM).build(null)
        );

        AUSPICIOUS_POKEBALL = Registry.register(
                BuiltInRegistries.BLOCK_ENTITY_TYPE,
                ResourceLocation.fromNamespaceAndPath(CobbleSafari.MOD_ID, "auspicious_pokeball"),
                BlockEntityType.Builder.of(AuspiciousPokeballBlockEntity::new, ModBlocks.AUSPICIOUS_POKEBALL, ModBlocks.AUSPICIOUS_POKEBALL_SMALL).build(null)
        );

        AUSPICIOUS_POKEBALL_GOLD = Registry.register(
                BuiltInRegistries.BLOCK_ENTITY_TYPE,
                ResourceLocation.fromNamespaceAndPath(CobbleSafari.MOD_ID, "auspiciouspokeball_gold"),
                BlockEntityType.Builder.of(AuspiciousPokeballGoldBlockEntity::new, ModBlocks.AUSPICIOUS_POKEBALL_GOLD).build(null)
        );

        SECRETBASE_PC = Registry.register(
                BuiltInRegistries.BLOCK_ENTITY_TYPE,
                ResourceLocation.fromNamespaceAndPath(CobbleSafari.MOD_ID, "secretbase_pc"),
                BlockEntityType.Builder.of(BasePCBlockEntity::new, ModBlocks.SECRETBASE_PC).build(null)
        );

        INCUBATOR = Registry.register(
                BuiltInRegistries.BLOCK_ENTITY_TYPE,
                ResourceLocation.fromNamespaceAndPath(CobbleSafari.MOD_ID, "incubator"),
                BlockEntityType.Builder.of(IncubatorBlockEntity::new, ModBlocks.INCUBATOR).build(null)
        );

        UNION_ROOM_DECOR = Registry.register(
                BuiltInRegistries.BLOCK_ENTITY_TYPE,
                ResourceLocation.fromNamespaceAndPath(CobbleSafari.MOD_ID, "union_room_decor"),
                BlockEntityType.Builder.of(UnionRoomDecorBlockEntity::new,
                        ModBlocks.UNION_ROOM_CROWD,
                        ModBlocks.UNION_ROOM_POKEBALL,
                        ModBlocks.UNION_ROOM_SPOT,
                        ModBlocks.UNION_ROOM_SCREEN,
                        ModBlocks.UNION_ROOM_SCREEN_LEFT,
                        ModBlocks.UNION_ROOM_SCREEN_RIGHT).build(null)
        );

        UNION_ROOM_GLOBE_UPPER = Registry.register(
                BuiltInRegistries.BLOCK_ENTITY_TYPE,
                ResourceLocation.fromNamespaceAndPath(CobbleSafari.MOD_ID, "union_room_globe_upper"),
                BlockEntityType.Builder.of(UnionRoomGlobeUpperBlockEntity::new,
                        ModBlocks.UNION_ROOM_GLOBE,
                        ModBlocks.UNION_ROOM_EXIT_TELEPORTER).build(null)
        );

        POKEMON_STATUE = Registry.register(
                BuiltInRegistries.BLOCK_ENTITY_TYPE,
                ResourceLocation.fromNamespaceAndPath(CobbleSafari.MOD_ID, "pokemon_statue"),
                BlockEntityType.Builder.of(PokeStatueBlockEntity::new, ModBlocks.POKEMON_STATUE).build(null)
        );

        CREATIVE_STATUE = Registry.register(
                BuiltInRegistries.BLOCK_ENTITY_TYPE,
                ResourceLocation.fromNamespaceAndPath(CobbleSafari.MOD_ID, "creative_statue"),
                BlockEntityType.Builder.of(CreativeStatueBlockEntity::new, ModBlocks.CREATIVE_STATUE).build(null)
        );

        UNION_ROOM_EXIT_TELEPORTER = Registry.register(
                BuiltInRegistries.BLOCK_ENTITY_TYPE,
                ResourceLocation.fromNamespaceAndPath(CobbleSafari.MOD_ID, "union_room_exit_teleporter"),
                BlockEntityType.Builder.of(UnionRoomExitTeleporterBlockEntity::new, ModBlocks.UNION_ROOM_EXIT_TELEPORTER).build(null)
        );

        WHIRLWIND = Registry.register(
                BuiltInRegistries.BLOCK_ENTITY_TYPE,
                ResourceLocation.fromNamespaceAndPath(CobbleSafari.MOD_ID, "whirlwind"),
                BlockEntityType.Builder.of(WhirlwindBlockEntity::new, ModBlocks.WHIRLWIND).build(null)
        );

        CSBOSS_UPDRAFT = Registry.register(
                BuiltInRegistries.BLOCK_ENTITY_TYPE,
                ResourceLocation.fromNamespaceAndPath(CobbleSafari.MOD_ID, "csboss_updraft"),
                BlockEntityType.Builder.of(maxigregrze.cobblesafari.block.csboss.CsBossUpdraftTileBlockEntity::new,
                        ModBlocks.CSBOSS_UPDRAFT).build(null)
        );

        CSBOSS_TILE = Registry.register(
                BuiltInRegistries.BLOCK_ENTITY_TYPE,
                ResourceLocation.fromNamespaceAndPath(CobbleSafari.MOD_ID, "csboss_tile"),
                BlockEntityType.Builder.of(maxigregrze.cobblesafari.block.csboss.CsBossTileBlockEntity::new,
                        ModBlocks.CSBOSS_SCORCHED, ModBlocks.CSBOSS_PUDDLE, ModBlocks.CSBOSS_ELECTRICITY).build(null)
        );

        UNION_ROOM_SPOTLIGHT = Registry.register(
                BuiltInRegistries.BLOCK_ENTITY_TYPE,
                ResourceLocation.fromNamespaceAndPath(CobbleSafari.MOD_ID, "union_room_spotlight"),
                BlockEntityType.Builder.of(UnionRoomSpotlightBlockEntity::new,
                        ModBlocks.UNION_ROOM_SPOTLIGHT_GREEN,
                        ModBlocks.UNION_ROOM_SPOTLIGHT_YELLOW,
                        ModBlocks.UNION_ROOM_SPOTLIGHT_BLUE,
                        ModBlocks.UNION_ROOM_SPOTLIGHT_RED).build(null)
        );

        PUNCHINGBAG = Registry.register(
                BuiltInRegistries.BLOCK_ENTITY_TYPE,
                ResourceLocation.fromNamespaceAndPath(CobbleSafari.MOD_ID, "punchingbag"),
                BlockEntityType.Builder.of(PunchingBagBlockEntity::new, ModBlocks.PUNCHINGBAG).build(null)
        );

        BELLTOWER_BELL = Registry.register(
                BuiltInRegistries.BLOCK_ENTITY_TYPE,
                ResourceLocation.fromNamespaceAndPath(CobbleSafari.MOD_ID, "belltower_bell"),
                BlockEntityType.Builder.of(BelltowerBellBlockEntity::new, ModBlocks.BELLTOWER_BELL).build(null)
        );

        CSBOSS_TRIGGER = Registry.register(
                BuiltInRegistries.BLOCK_ENTITY_TYPE,
                ResourceLocation.fromNamespaceAndPath(CobbleSafari.MOD_ID, "csboss_trigger"),
                BlockEntityType.Builder.of(CsBossTriggerBlockEntity::new, ModBlocks.CSBOSS_TRIGGER).build(null)
        );

        CSBOSS_MIMIC = Registry.register(
                BuiltInRegistries.BLOCK_ENTITY_TYPE,
                ResourceLocation.fromNamespaceAndPath(CobbleSafari.MOD_ID, "csboss_mimic"),
                BlockEntityType.Builder.of(CsBossMimicBlockEntity::new, ModBlocks.CSBOSS_MIMIC_BLOCK).build(null)
        );

        BALM_DISPENSER = Registry.register(
                BuiltInRegistries.BLOCK_ENTITY_TYPE,
                ResourceLocation.fromNamespaceAndPath(CobbleSafari.MOD_ID, "balm_dispenser"),
                BlockEntityType.Builder.of(BalmDispenserBlockEntity::new,
                        ModBlocks.BALM_DISPENSER, ModBlocks.BALM_DISPENSER_DISTORTION).build(null)
        );

        TRAP = Registry.register(
                BuiltInRegistries.BLOCK_ENTITY_TYPE,
                ResourceLocation.fromNamespaceAndPath(CobbleSafari.MOD_ID, "trap"),
                BlockEntityType.Builder.of(TrapBlockEntity::new,
                        ModBlocks.TRAP_DARKNESS, ModBlocks.TRAP_DARKNESS_HARD,
                        ModBlocks.TRAP_EXPLOSION, ModBlocks.TRAP_EXPLOSION_HARD,
                        ModBlocks.TRAP_FART, ModBlocks.TRAP_FART_HARD,
                        ModBlocks.TRAP_FIRE, ModBlocks.TRAP_FIRE_HARD,
                        ModBlocks.TRAP_GRAVITY, ModBlocks.TRAP_GRAVITY_HARD,
                        ModBlocks.TRAP_MOVE, ModBlocks.TRAP_MOVE_HARD,
                        ModBlocks.TRAP_ROCK, ModBlocks.TRAP_ROCK_HARD,
                        ModBlocks.TRAP_SLOW, ModBlocks.TRAP_SLOW_HARD,
                        ModBlocks.TRAP_TELEPORT, ModBlocks.TRAP_TELEPORT_HARD,
                        ModBlocks.TRAP_WIND, ModBlocks.TRAP_WIND_HARD).build(null)
        );

        TELEPORT_PAD = Registry.register(
                BuiltInRegistries.BLOCK_ENTITY_TYPE,
                ResourceLocation.fromNamespaceAndPath(CobbleSafari.MOD_ID, "teleport_pad"),
                BlockEntityType.Builder.of(TeleportPadBlockEntity::new, ModBlocks.TELEPORT_PAD, ModBlocks.SURVIVAL_TELEPORT_PAD).build(null)
        );

        HYPERSPACE_TRASHCAN = Registry.register(
                BuiltInRegistries.BLOCK_ENTITY_TYPE,
                ResourceLocation.fromNamespaceAndPath(CobbleSafari.MOD_ID, "hyperspace_trashcan"),
                BlockEntityType.Builder.of(HyperspaceTrashcanBlockEntity::new, ModBlocks.HYPERSPACE_TRASHCAN).build(null)
        );

        HYPERSPACE_SIGN = Registry.register(
                BuiltInRegistries.BLOCK_ENTITY_TYPE,
                ResourceLocation.fromNamespaceAndPath(CobbleSafari.MOD_ID, "hyperspace_sign"),
                BlockEntityType.Builder.<SignBlockEntity>of(
                        (pos, state) -> new SignBlockEntity(HYPERSPACE_SIGN, pos, state),
                        ModBlocks.HYPERSPACE_SIGN, ModBlocks.HYPERSPACE_WALL_SIGN).build(null)
        );

        HYPERSPACE_HANGING_SIGN = Registry.register(
                BuiltInRegistries.BLOCK_ENTITY_TYPE,
                ResourceLocation.fromNamespaceAndPath(CobbleSafari.MOD_ID, "hyperspace_hanging_sign"),
                BlockEntityType.Builder.<HangingSignBlockEntity>of(
                        HyperspaceHangingSignBlockEntity::new,
                        ModBlocks.HYPERSPACE_HANGING_SIGN, ModBlocks.HYPERSPACE_WALL_HANGING_SIGN).build(null)
        );

        // Holds no data and never ticks: it exists only so the marker icon can be drawn or not
        // depending on what the viewing player carries, which a blockstate cannot express.
        LIGHTNINGSPOT = Registry.register(
                BuiltInRegistries.BLOCK_ENTITY_TYPE,
                ResourceLocation.fromNamespaceAndPath(CobbleSafari.MOD_ID, "lightningspot"),
                BlockEntityType.Builder.of(LightningSpotBlockEntity::new, ModBlocks.LIGHTNINGSPOT).build(null)
        );

        // Holds no data and never ticks: it exists only so the cluster can be drawn or not depending
        // on the viewer's game mode without re-meshing chunks (plan 196, § 8.9).
        SHARDCLUSTER = Registry.register(
                BuiltInRegistries.BLOCK_ENTITY_TYPE,
                ResourceLocation.fromNamespaceAndPath(CobbleSafari.MOD_ID, "obstacle_shardcluster"),
                BlockEntityType.Builder.of(ShardClusterBlockEntity::new, ModBlocks.OBSTACLE_SHARDCLUSTER).build(null)
        );
    }
}
