package maxigregrze.cobblesafari.init;

import maxigregrze.cobblesafari.CobbleSafari;
import maxigregrze.cobblesafari.block.basepc.BasePCBlock;
import maxigregrze.cobblesafari.block.basepc.BasePCBlockItem;
import maxigregrze.cobblesafari.block.BlockPart;
import maxigregrze.cobblesafari.block.dungeon.DungeonPortalBlock;
import maxigregrze.cobblesafari.block.dungeon.CreativeDungeonPortalBlock;
import maxigregrze.cobblesafari.block.dungeon.HoopaRingPortalBlock;
import maxigregrze.cobblesafari.block.misc.AirKelpBlock;
import maxigregrze.cobblesafari.block.distortion.AppearingDistortionFlowerBlock;
import maxigregrze.cobblesafari.block.misc.AquaticDecorationBlock;
import maxigregrze.cobblesafari.block.misc.BelltowerTrellisBlock;
import maxigregrze.cobblesafari.block.distortion.DistortionCarpetFlowerBlock;
import maxigregrze.cobblesafari.block.distortion.DistortionFlowerBlock;
import maxigregrze.cobblesafari.block.distortion.DistortionDoorBlock;
import maxigregrze.cobblesafari.block.distortion.DistortionPortalBlock;
import maxigregrze.cobblesafari.block.distortion.DistortionWeedBlock;
import maxigregrze.cobblesafari.block.misc.HauntedMonitorBlock;
import maxigregrze.cobblesafari.block.misc.IcicleBlock;
import maxigregrze.cobblesafari.block.distortion.DistortionBoulderBlock;
import maxigregrze.cobblesafari.block.base.GroundedModelBlock;
import maxigregrze.cobblesafari.block.base.HorizontalModelBlock;
import maxigregrze.cobblesafari.block.distortion.DistortionRockBlock;
import maxigregrze.cobblesafari.block.distortion.DistortionStoneBricksRuneBlock;
import maxigregrze.cobblesafari.block.distortion.DistortionStonebricksRubbleBlock;
import maxigregrze.cobblesafari.block.distortion.GiratinaCoreBlock;
import maxigregrze.cobblesafari.block.distortion.GiratinaCoreSideBlock;
import maxigregrze.cobblesafari.block.misc.LostNotesBlock;
import maxigregrze.cobblesafari.block.misc.AuspiciousPokeballBlock;
import maxigregrze.cobblesafari.block.misc.AuspiciousPokeballSmallBlock;
import maxigregrze.cobblesafari.block.misc.AuspiciousPokeballGoldBlock;
import maxigregrze.cobblesafari.block.misc.LostItemBlock;
import maxigregrze.cobblesafari.block.misc.LostItemSkin;
import maxigregrze.cobblesafari.block.misc.LostItemVisualBlock;
import maxigregrze.cobblesafari.item.LostItemBlockItem;
import maxigregrze.cobblesafari.block.misc.MagneticClusterBlock;
import maxigregrze.cobblesafari.block.misc.MagneticCrystalBlock;
import maxigregrze.cobblesafari.block.misc.LiquidBarrierBlock;
import maxigregrze.cobblesafari.block.misc.DraconicCraterBlock;
import maxigregrze.cobblesafari.block.misc.HotGeyserBlock;
import maxigregrze.cobblesafari.block.misc.MudPileBlock;
import maxigregrze.cobblesafari.block.misc.VolcanicCraterBlock;
import maxigregrze.cobblesafari.block.misc.SludgePileBlock;
import maxigregrze.cobblesafari.block.misc.PunchingBagBlock;
import maxigregrze.cobblesafari.block.misc.TombstoneBlock;
import maxigregrze.cobblesafari.block.misc.SafariEggNestBlock;
import maxigregrze.cobblesafari.block.misc.VoidBlock;
import maxigregrze.cobblesafari.block.distortion.VanishingDistortionFlowerBlock;
import maxigregrze.cobblesafari.block.misc.WhirlwindBlock;
import maxigregrze.cobblesafari.block.misc.UnionRoomDecorBlock;
import maxigregrze.cobblesafari.block.misc.OnlineFeaturePcBlock;
import maxigregrze.cobblesafari.block.misc.UnionRoomGlobeBlock;
import maxigregrze.cobblesafari.block.misc.UnionRoomExitTeleporterBlock;
import maxigregrze.cobblesafari.block.misc.BelltowerBeamBlock;
import maxigregrze.cobblesafari.block.misc.BelltowerBellBlock;
import maxigregrze.cobblesafari.block.misc.BelltowerRampBlock;
import maxigregrze.cobblesafari.block.misc.BelltowerRodBlock;
import maxigregrze.cobblesafari.block.misc.BelltowerRoofTilesBlock;
import maxigregrze.cobblesafari.block.misc.PokemonStatueBlock;
import maxigregrze.cobblesafari.block.pokestatue.CreativeStatueBlock;
import maxigregrze.cobblesafari.block.pokestatue.PokeStatueBlock;
import maxigregrze.cobblesafari.block.misc.UnionRoomPillarBlock;
import maxigregrze.cobblesafari.block.misc.UnionRoomSpotlightBlock;
import maxigregrze.cobblesafari.block.misc.UnionRoomSpotlightDisplayLightBlock;
import maxigregrze.cobblesafari.block.teleporter.SafariTeleporterBlock;
import maxigregrze.cobblesafari.block.teleporter.SurvivalTeleportPadBlock;
import maxigregrze.cobblesafari.block.teleporter.TeleportPadBlock;
import maxigregrze.cobblesafari.block.underground.UndergroundBoulderBlock;
import maxigregrze.cobblesafari.block.underground.UndergroundDigsiteBlock;
import maxigregrze.cobblesafari.block.underground.UndergroundPCBlock;
import maxigregrze.cobblesafari.block.underground.UndergroundSecretBlock;
import maxigregrze.cobblesafari.block.incubator.IncubatorBlock;
import maxigregrze.cobblesafari.block.incubator.IncubatorBlockItem;
import maxigregrze.cobblesafari.block.csboss.CsBossElectricityBlock;
import maxigregrze.cobblesafari.block.csboss.CsBossMimicBlock;
import maxigregrze.cobblesafari.block.csboss.CsBossTriggerBlock;
import maxigregrze.cobblesafari.block.csboss.EphemeralPileBlock;
import maxigregrze.cobblesafari.block.csboss.MeteoriteBlock;
import maxigregrze.cobblesafari.block.balm.BalmDispenserBlock;
import maxigregrze.cobblesafari.block.balm.BalmDispenserDistortionBlock;
import maxigregrze.cobblesafari.block.rotomphone.EmptyPhoneBlock;
import maxigregrze.cobblesafari.block.trap.DarknessTrapBlock;
import maxigregrze.cobblesafari.block.trap.ExplosionTrapBlock;
import maxigregrze.cobblesafari.block.trap.FartTrapBlock;
import maxigregrze.cobblesafari.block.trap.FireTrapBlock;
import maxigregrze.cobblesafari.block.trap.GravityTrapBlock;
import maxigregrze.cobblesafari.block.trap.MoveTrapBlock;
import maxigregrze.cobblesafari.block.trap.RockTrapBlock;
import maxigregrze.cobblesafari.block.trap.SlowTrapBlock;
import maxigregrze.cobblesafari.block.trap.TeleportTrapBlock;
import maxigregrze.cobblesafari.block.trap.WindTrapBlock;
import maxigregrze.cobblesafari.block.underground.UndergroundTimberBlock;
import maxigregrze.cobblesafari.block.hyperspace.HyperspaceBarrierBlock;
import maxigregrze.cobblesafari.block.hyperspace.ObstacleBlock;
import maxigregrze.cobblesafari.block.hyperspace.ShardClusterBlock;
import maxigregrze.cobblesafari.dungeon.hyperspace.obstacle.ObstacleKind;
import maxigregrze.cobblesafari.block.base.ModelBushBlock;
import maxigregrze.cobblesafari.block.hyperspace.HyperspaceDirectionalBlock;
import maxigregrze.cobblesafari.block.hyperspace.HyperspaceFlagLargeBlock;
import maxigregrze.cobblesafari.block.hyperspace.HyperspaceFlagSmallBlock;
import maxigregrze.cobblesafari.block.hyperspace.HyperspaceDoubleBlock;
import maxigregrze.cobblesafari.block.hyperspace.HyperspaceLadderBlock;
import maxigregrze.cobblesafari.block.hyperspace.HyperspaceLogBlock;
import maxigregrze.cobblesafari.block.hyperspace.HyperspaceQuadBlock;
import maxigregrze.cobblesafari.block.hyperspace.HyperspaceQuadPart;
import maxigregrze.cobblesafari.block.hyperspace.HyperspaceRampBlock;
import maxigregrze.cobblesafari.block.hyperspace.HyperspaceSaplingBlock;
import maxigregrze.cobblesafari.block.misc.BelltowerBridgeBlock;
import maxigregrze.cobblesafari.block.misc.BelltowerBridgeBlockItem;
import maxigregrze.cobblesafari.block.nature.MapleLeafPileBlock;
import maxigregrze.cobblesafari.block.nature.MapleLeavesBlock;
import maxigregrze.cobblesafari.block.hyperspace.HyperspaceStandingSignBlock;
import maxigregrze.cobblesafari.block.hyperspace.HyperspaceWallSignBlock;
import maxigregrze.cobblesafari.block.hyperspace.HyperspaceCeilingHangingSignBlock;
import maxigregrze.cobblesafari.block.hyperspace.HyperspaceWallHangingSignBlock;
import maxigregrze.cobblesafari.block.hyperspace.HyperspaceScaffoldStairsBlock;
import maxigregrze.cobblesafari.block.base.ShapedBlock;
import maxigregrze.cobblesafari.block.base.RoadSlabBlock;
import maxigregrze.cobblesafari.block.base.ConnectedModelBlock;
import maxigregrze.cobblesafari.block.base.ConnectedShape;
import maxigregrze.cobblesafari.block.base.LayeredSideConnectedModelBlock;
import maxigregrze.cobblesafari.block.base.SideConnectedModelBlock;
import maxigregrze.cobblesafari.block.base.BlockShapeUtils;
import maxigregrze.cobblesafari.block.base.FaceAttachedModelBlock;
import maxigregrze.cobblesafari.block.ultraspace.UltraCropBlock;
import maxigregrze.cobblesafari.block.ultraspace.UltraGrownPlantBlock;
import maxigregrze.cobblesafari.block.base.FullShapeStairBlock;
import maxigregrze.cobblesafari.block.misc.LightningSpotBlock;
import maxigregrze.cobblesafari.block.ultraspace.MegapolisLightSpotBlock;
import maxigregrze.cobblesafari.block.ultraspace.UltraspaceBonsaiStemBlock;
import maxigregrze.cobblesafari.block.ultraspace.UltraspaceBulbBlock;
import maxigregrze.cobblesafari.block.ultraspace.UltraspaceLeavesBlock;
import maxigregrze.cobblesafari.block.ultraspace.UltraspaceCrystallizedSandBlock;
import maxigregrze.cobblesafari.block.ultraspace.UltraspaceSandBlock;
import maxigregrze.cobblesafari.block.ultraspace.UltraspaceSandPathBlock;
import maxigregrze.cobblesafari.block.ultraspace.UltraWarpDiveBlock;
import maxigregrze.cobblesafari.block.base.VerticalConnectedModelBlock;
import maxigregrze.cobblesafari.block.base.CheckersPatterned;
import maxigregrze.cobblesafari.block.base.CheckersPatternedBlock;
import maxigregrze.cobblesafari.block.base.DaylightLit;
import maxigregrze.cobblesafari.block.base.LitCubeBlock;
import maxigregrze.cobblesafari.block.base.LitSlabBlock;
import maxigregrze.cobblesafari.block.base.LitStairBlock;
import maxigregrze.cobblesafari.block.base.CoveringBlock;
import maxigregrze.cobblesafari.block.base.DiagonalSideConnectedModelBlock;
import maxigregrze.cobblesafari.block.base.GroundedDiagonalSideConnectedModelBlock;
import maxigregrze.cobblesafari.block.base.LitRidgeBlock;
import maxigregrze.cobblesafari.block.base.LoweredPathBlock;
import maxigregrze.cobblesafari.block.base.RidgeBlock;
import maxigregrze.cobblesafari.block.hyperspace.HyperspaceBenchBlock;
import maxigregrze.cobblesafari.block.hyperspace.HyperspaceChimneyBlock;
import maxigregrze.cobblesafari.block.hyperspace.HyperspaceFountainBlock;
import maxigregrze.cobblesafari.block.hyperspace.HyperspacePlanterBlock;
import maxigregrze.cobblesafari.block.hyperspace.HyperspacePosterBlock;
import maxigregrze.cobblesafari.block.hyperspace.HyperspaceFenceBlock;
import maxigregrze.cobblesafari.block.hyperspace.HyperspaceHandrailBlock;
import maxigregrze.cobblesafari.block.ultraspace.MegapolisBarricadeBlock;
import maxigregrze.cobblesafari.block.base.LitVerticalConnectedModelBlock;
import maxigregrze.cobblesafari.block.hyperspace.HyperspaceTriBlock;
import maxigregrze.cobblesafari.block.hyperspace.HyperspaceTriPart;
import maxigregrze.cobblesafari.block.hyperspace.HyperspaceTrashcanBlock;
import net.minecraft.core.Registry;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import maxigregrze.cobblesafari.block.misc.HyperspaceWoodDoorBlock;
import maxigregrze.cobblesafari.block.misc.HyperspaceWoodTrapdoorBlock;
import maxigregrze.cobblesafari.block.misc.KalosManholeBlock;
import maxigregrze.cobblesafari.block.misc.HyperspaceWoodButtonBlock;
import maxigregrze.cobblesafari.block.misc.HyperspaceWoodPressurePlateBlock;
import net.minecraft.world.level.block.FenceBlock;
import net.minecraft.world.level.block.FenceGateBlock;
import net.minecraft.world.level.block.FlowerBlock;
import net.minecraft.world.level.block.GlazedTerracottaBlock;
import net.minecraft.world.level.block.ComposterBlock;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.SaplingBlock;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.util.ColorRGBA;
import net.minecraft.world.level.block.AmethystBlock;
import net.minecraft.world.level.block.AmethystClusterBlock;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.WallBlock;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.Optional;

import java.util.LinkedHashMap;
import java.util.Map;

public class ModBlocks {

    private ModBlocks() {}

    /** Ephemeral meteorite blocks placed by rock/dragon boss attacks. No creative item. */
    public static final Block METEORITE = registerBlockWithoutItem("meteorite",
            new MeteoriteBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.STONE)
                    .sound(SoundType.STONE)
                    .strength(1.5F), 200));

    public static final Block DRACO_METEORITE = registerBlockWithoutItem("draco_meteorite",
            new MeteoriteBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_PURPLE)
                    .sound(SoundType.STONE)
                    .strength(1.5F), 400));

    /** Display block (model only) for the dirt pile of {@code base_ground_1}. */
    public static final Block ATTACK_DIGDIRT_DISPLAY = registerBlockWithoutItem("attack_digdirt_display",
            new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.DIRT)
                    .noCollission()
                    .noOcclusion()
                    .strength(0.0F)));

    /** Display block (model only) for the scaled dirt-textured mound of {@code base_ground_2}. */
    public static final Block ATTACK_DIGDIRT_DIRT_DISPLAY = registerBlockWithoutItem("attack_digdirt_dirt_display",
            new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.DIRT)
                    .noCollission()
                    .noOcclusion()
                    .strength(0.0F)));

    /** In-flight sludge cube ({@code base_poison_2}). Model only, no item. */
    public static final Block ATTACK_SLUDGE_CUBE_DISPLAY = registerBlockWithoutItem("attack_sludge_cube_display",
            new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_PURPLE)
                    .noCollission()
                    .noOcclusion()
                    .strength(0.0F)));

    /** In-flight mud cube ({@code base_ground_3}). Model only, no item. */
    /** Boule de feu de base_fire_2 (PileKind.FIRE, plan 199 § 10.5). */
    public static final Block ATTACK_FIRE_CUBE_DISPLAY = registerBlockWithoutItem("attack_fire_cube_display",
            new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_ORANGE)
                    .noCollission()
                    .noOcclusion()
                    .strength(0.0F)));

    public static final Block ATTACK_MUD_CUBE_DISPLAY = registerBlockWithoutItem("attack_mud_cube_display",
            new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.DIRT)
                    .noCollission()
                    .noOcclusion()
                    .strength(0.0F)));

    /** Ephemeral sludge pile placed by {@code base_poison_2} (10 s). */
    public static final Block EPHEMERAL_SLUDGE_PILE = registerBlockWithoutItem("ephemeral_sludge_pile",
            new EphemeralPileBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_PURPLE)
                    .sound(SoundType.SLIME_BLOCK)
                    .strength(0.5F)
                    .noOcclusion()
                    .noCollission(), 200, true));

    /** Ephemeral mud pile placed by {@code base_ground_3} (20 s). */
    public static final Block EPHEMERAL_MUD_PILE = registerBlockWithoutItem("ephemeral_mud_pile",
            new EphemeralPileBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.DIRT)
                    .sound(SoundType.WET_GRASS)
                    .strength(0.5F)
                    .noOcclusion()
                    .noCollission(), 400, false));

    /** Trap electric field placed by {@code base_electric_2}. No creative item. */
    /** Tuile « sol brûlant » des attaques Feu de Ho-Oh (plan 199 § 10.1). */
    public static final Block CSBOSS_SCORCHED = registerBlockWithoutItem("csboss_scorched",
            new maxigregrze.cobblesafari.block.csboss.CsBossScorchedTileBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_ORANGE)
                    .noCollission()
                    .noOcclusion()
                    .noLootTable()
                    .strength(0.0F)
                    .lightLevel(s -> s.getValue(maxigregrze.cobblesafari.block.csboss.CsBossTileBlock.ACTIVE) ? 8 : 2)));

    /** Tuile « courant ascendant » de base_flying_3 (plan 199 § 10.1). */
    public static final Block CSBOSS_UPDRAFT = registerBlockWithoutItem("csboss_updraft",
            new maxigregrze.cobblesafari.block.csboss.CsBossUpdraftTileBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_BLACK)
                    .noCollission()
                    .noOcclusion()
                    .noLootTable()
                    .strength(0.0F)));

    /** Tuile « flaque / geyser d'eau » de Suicune (jump_2, retours plan 199). */
    public static final Block CSBOSS_PUDDLE = registerBlockWithoutItem("csboss_puddle",
            new maxigregrze.cobblesafari.block.csboss.CsBossPuddleTileBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WATER)
                    .noCollission()
                    .noOcclusion()
                    .noLootTable()
                    .strength(0.0F)));

    public static final Block CSBOSS_ELECTRICITY = registerBlockWithoutItem("csboss_electricity",
            new CsBossElectricityBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_YELLOW)
                    .noCollission()
                    .noOcclusion()
                    .strength(0.0F)
                    .lightLevel(s -> 6)));

    public static final Block SAFARI_TELEPORTER = registerBlock("safari_teleporter",
            new SafariTeleporterBlock(BlockBehaviour.Properties.of()
                    .strength(50.0f, 1200.0f)
                    .lightLevel(state -> 5)
                    .noOcclusion()
                    .requiresCorrectToolForDrops()
            ));

    public static final Block TELEPORT_PAD = registerBlock("teleport_pad",
            new TeleportPadBlock(BlockBehaviour.Properties.of()
                    .strength(2.0f)
                    .lightLevel(state -> 9)
                    .noOcclusion()
                    .pushReaction(PushReaction.DESTROY)
            ));

    public static final Block SURVIVAL_TELEPORT_PAD = registerBlock("survival_teleporter_pad",
            new SurvivalTeleportPadBlock(BlockBehaviour.Properties.of()
                    .strength(3.0f, 3.0f)
                    .lightLevel(state -> 9)
                    .noOcclusion()
                    .pushReaction(PushReaction.DESTROY)
                    .requiresCorrectToolForDrops()
            ));

    public static final Block SAFARI_EGG_NEST = registerBlock("safari_egg_nest",
            new SafariEggNestBlock(BlockBehaviour.Properties.of()
                    .strength(0.5f)
                    .sound(SoundType.GRASS)
                    .noOcclusion()
                    .noLootTable()
            ));

    public static final Block HOOPA_RING_PORTAL = registerBlock("hoopa_ring_portal",
            new HoopaRingPortalBlock(BlockBehaviour.Properties.of()
                    .strength(-1.0f, 3600000.0f)
                    .lightLevel(state -> 10)
                    .noOcclusion()
                    .noCollission()
            ));

    public static final Block DUNGEON_PORTAL = registerBlock("dungeon_portal",
            new DungeonPortalBlock(BlockBehaviour.Properties.of()
                    .strength(-1.0f, 3600000.0f)
                    .lightLevel(state -> 10)
                    .noOcclusion()
                    .noCollission()
            ));

    public static final Block CREATIVE_DUNGEON_PORTAL = registerBlock("creative_dungeon_portal",
            new CreativeDungeonPortalBlock(BlockBehaviour.Properties.of()
                    .strength(-1.0f, 3600000.0f)
                    .lightLevel(state -> 10)
                    .noOcclusion()
                    .noCollission()
            ));

    /**
     * Portal Spawner / "Portal's Shadow" (action plan 188, S1): creative-only, unbreakable in survival,
     * dropless. Its item ({@link #PORTAL_SPAWNER_ITEM}) is registered in {@link #register()} because it
     * carries its own name and tooltip.
     */
    public static final Block PORTAL_SPAWNER = registerBlockWithoutItem("portal_spawner",
            new maxigregrze.cobblesafari.block.dungeon.PortalSpawnerBlock(BlockBehaviour.Properties.of()
                    .strength(-1.0f, 3600000.0f)
                    .pushReaction(PushReaction.BLOCK)
                    .noLootTable()
                    .noOcclusion()
                    .noCollission()
            ));
    public static Item PORTAL_SPAWNER_ITEM;

    // --- Ultra Wormhole (action plan 183, B2) ------------------------------------------------
    // The device, hand-placed in a parent dungeon's wormhole room. Unbreakable and dropless: the
    // joint survival of its two halves guards against commands and explosions, not against a pick.
    public static final Block ULTRA_ENTRANCE_PORTAL = registerBlock("ultra_entrance_portal",
            new maxigregrze.cobblesafari.block.dungeon.UltraEntrancePortalBlock(BlockBehaviour.Properties.of()
                    .strength(-1.0f, 3600000.0f)
                    .lightLevel(state -> 10)
                    .noOcclusion()
                    // Collidable, unlike the two portals below it: the frame's post is solid, and
                    // its shape is the three solid elements of the model (not the flat plane).
                    .noLootTable()
            ));

    // The return portal, generated inside a sub-instance. RenderShape.INVISIBLE: everything is
    // drawn by UltraWormholeBlockEntityRenderer from derived, per-destination tinted textures.
    public static final Block ULTRA_WORMHOLE = registerBlock("ultra_wormhole",
            new maxigregrze.cobblesafari.block.dungeon.UltraWormholeBlock(BlockBehaviour.Properties.of()
                    .strength(-1.0f, 3600000.0f)
                    .lightLevel(state -> 10)
                    .noOcclusion()
                    .noCollission()
                    .noLootTable()
            ));

    // An author's marker: placed by hand in the .nbt, collected and erased by the pipeline.
    public static final Block ULTRA_SPAWN_ANCHOR = registerBlock("ultra_spawn_anchor",
            new maxigregrze.cobblesafari.block.dungeon.UltraSpawnAnchorBlock(BlockBehaviour.Properties.of()
                    .strength(1.5f, 6.0f)
                    .noLootTable()
            ));

    public static final Block DUNGEON_PORTAL_EFFECT = registerBlockWithoutItem("dungeon_portal_effect",
            new Block(BlockBehaviour.Properties.of()
                    .strength(-1.0f, 3600000.0f)
                    .lightLevel(state -> 10)
                    .noOcclusion()
                    .noCollission()
                    .dynamicShape()
            ));

    public static final Block MAGNETIC_CRYSTAL = registerBlock("magnetic_crystal",
            new MagneticCrystalBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.DEEPSLATE)
                    .strength(3.0f, 6.0f)
                    .sound(SoundType.DEEPSLATE)
                    .lightLevel(state -> 10)
                    .noOcclusion()
                    .requiresCorrectToolForDrops()
            ));

    public static final Block MAGNETIC_CLUSTER = registerBlock("magnetic_cluster",
            new MagneticClusterBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.DEEPSLATE)
                    .strength(3.0f, 6.0f)
                    .sound(SoundType.DEEPSLATE)
                    .lightLevel(state -> 10)
                    .noOcclusion()
                    .requiresCorrectToolForDrops()
            ));

    public static final Block VOID_BLOCK = registerBlock("void_block",
            new VoidBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_BLACK)
                    .strength(-1.0f, 3600000.0f)
                    .noLootTable()
                    .noOcclusion()
            ));

    public static final Block LIQUID_BARRIER = registerBlock("liquid_barrier",
            new LiquidBarrierBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.NONE)
                    .strength(-1.0f, 3600000.0f)
                    .noLootTable()
                    .noOcclusion()
            ));

    public static final Block GIRATINA_CORE = registerBlock("giratina_core",
            new GiratinaCoreBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_PURPLE)
                    .strength(50.0f, 3600000.0f)
                    .sound(SoundType.STONE)
                    .noOcclusion()
                    .lightLevel(state -> 8)
                    .requiresCorrectToolForDrops()
            ));

    public static final Block GIRATINA_CORE_N = registerBlock("giratina_core_n",
            new GiratinaCoreSideBlock(0, -1, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_PURPLE)
                    .strength(50.0f, 3600000.0f)
                    .sound(SoundType.STONE)
                    .noOcclusion()
                    .lightLevel(state -> 8)
                    .requiresCorrectToolForDrops()
            ));

    public static final Block GIRATINA_CORE_NE = registerBlock("giratina_core_ne",
            new GiratinaCoreSideBlock(1, -1, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_PURPLE)
                    .strength(50.0f, 3600000.0f)
                    .sound(SoundType.STONE)
                    .noOcclusion()
                    .requiresCorrectToolForDrops()
            ));

    public static final Block GIRATINA_CORE_E = registerBlock("giratina_core_e",
            new GiratinaCoreSideBlock(1, 0, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_PURPLE)
                    .strength(50.0f, 3600000.0f)
                    .sound(SoundType.STONE)
                    .noOcclusion()
                    .lightLevel(state -> 8)
                    .requiresCorrectToolForDrops()
            ));

    public static final Block GIRATINA_CORE_SE = registerBlock("giratina_core_se",
            new GiratinaCoreSideBlock(1, 1, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_PURPLE)
                    .strength(50.0f, 3600000.0f)
                    .sound(SoundType.STONE)
                    .noOcclusion()
                    .requiresCorrectToolForDrops()
            ));

    public static final Block GIRATINA_CORE_S = registerBlock("giratina_core_s",
            new GiratinaCoreSideBlock(0, 1, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_PURPLE)
                    .strength(50.0f, 3600000.0f)
                    .sound(SoundType.STONE)
                    .noOcclusion()
                    .lightLevel(state -> 8)
                    .requiresCorrectToolForDrops()
            ));

    public static final Block GIRATINA_CORE_SW = registerBlock("giratina_core_sw",
            new GiratinaCoreSideBlock(-1, 1, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_PURPLE)
                    .strength(50.0f, 3600000.0f)
                    .sound(SoundType.STONE)
                    .noOcclusion()
                    .lightLevel(state -> 8)
                    .requiresCorrectToolForDrops()
            ));

    public static final Block GIRATINA_CORE_W = registerBlock("giratina_core_w",
            new GiratinaCoreSideBlock(-1, 0, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_PURPLE)
                    .strength(50.0f, 3600000.0f)
                    .sound(SoundType.STONE)
                    .noOcclusion()
                    .lightLevel(state -> 8)
                    .requiresCorrectToolForDrops()
            ));

    public static final Block GIRATINA_CORE_NW = registerBlock("giratina_core_nw",
            new GiratinaCoreSideBlock(-1, -1, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_PURPLE)
                    .strength(50.0f, 3600000.0f)
                    .sound(SoundType.STONE)
                    .noOcclusion()
                    .lightLevel(state -> 8)
                    .requiresCorrectToolForDrops()
            ));

    public static final Block GIRATINA_CORE_MOVING = registerBlockWithoutItem("giratina_core_moving",
            new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_PURPLE)
                    .strength(3.0f, 9.0f)
                    .sound(SoundType.STONE)
                    .noOcclusion()
                    .requiresCorrectToolForDrops()
            ));

    /** "Moving" model rendered alone for the CSBoss summon projectile. */
    public static final Block BOSSANCHOR_MOVING = registerBlockWithoutItem("bossanchor_moving",
            new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_PURPLE)
                    .strength(3.0f, 9.0f)
                    .sound(SoundType.STONE)
                    .noOcclusion()
                    .requiresCorrectToolForDrops()
            ));


    public static final Block UNDERGROUND_SMOOTH_STONE = registerBlock("underground_smooth_stone",
            new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.TERRACOTTA_PINK)
                    .strength(1.5f, 6.0f)
                    .sound(SoundType.STONE)
            ));

    public static final Block UNDERGROUND_STONE = registerBlock("underground_stone",
            new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.TERRACOTTA_BROWN)
                    .strength(1.5f, 6.0f)
                    .sound(SoundType.STONE)
            ));

    public static final Block UNDERGROUND_STONE_TRANSITION = registerBlock("underground_stone_transition",
            new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.GOLD)
                    .strength(3.0f, 6.0f)
                    .sound(SoundType.DEEPSLATE)
            ));

    public static final Block UNDERGROUND_HARDSTONE = registerBlock("underground_hardstone",
            new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.GOLD)
                    .strength(3.0f, 6.0f)
                    .sound(SoundType.DEEPSLATE)
            ));

    public static final Block UNDERGROUND_HARDSTONE_STAIRS = registerBlock("underground_hardstone_stairs",
            new StairBlock(UNDERGROUND_HARDSTONE.defaultBlockState(), BlockBehaviour.Properties.of()
                    .strength(3.0f, 6.0f)
                    .sound(SoundType.DEEPSLATE)
            ));

    public static final Block UNDERGROUND_POLISHED_HARDSTONE = registerBlock("underground_polished_hardstone",
            new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.GOLD)
                    .strength(3.0f, 6.0f)
                    .sound(SoundType.DEEPSLATE)
            ));

    public static final Block UNDERGROUND_STONEBRICKS = registerBlock("underground_stonebricks",
            new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.TERRACOTTA_BROWN)
                    .strength(1.5f, 6.0f)
                    .sound(SoundType.STONE)
            ));

    public static final Block UNDERGROUND_CRACKED_STONEBRICKS = registerBlock("underground_cracked_stonebricks",
            new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.TERRACOTTA_BROWN)
                    .strength(1.5f, 6.0f)
                    .sound(SoundType.STONE)
            ));

    public static final Block UNDERGROUND_TIMBER_VERTICAL_SMALL = registerBlock("underground_timber_vertical_small",
            new UndergroundTimberBlock(BlockBehaviour.Properties.of()
                    .strength(2.0f, 3.0f)
                    .sound(SoundType.WOOD)
                    .noOcclusion()
                    .noCollission(),
                    true, UndergroundTimberBlock::verticalSmall));

    public static final Block UNDERGROUND_TIMBER_VERTICAL_LARGE = registerBlock("underground_timber_vertical_large",
            new UndergroundTimberBlock(BlockBehaviour.Properties.of()
                    .strength(2.0f, 3.0f)
                    .sound(SoundType.WOOD)
                    .noOcclusion()
                    .noCollission(),
                    true, UndergroundTimberBlock::verticalLarge));

    public static final Block UNDERGROUND_TIMBER_VERTICAL_LARGE_LIGHT = registerBlock("underground_timber_vertical_large_light",
            new UndergroundTimberBlock(BlockBehaviour.Properties.of()
                    .strength(2.0f, 3.0f)
                    .sound(SoundType.WOOD)
                    .lightLevel(state -> 15)
                    .noOcclusion()
                    .noCollission(),
                    true, UndergroundTimberBlock::verticalLarge));

    public static final Block UNDERGROUND_TIMBER_HORIZONTAL = registerBlock("underground_timber_horizontal",
            new UndergroundTimberBlock(BlockBehaviour.Properties.of()
                    .strength(2.0f, 3.0f)
                    .sound(SoundType.WOOD)
                    .noOcclusion()
                    .noCollission(),
                    true, UndergroundTimberBlock::horizontal));

    public static final Block UNDERGROUND_TIMBER_CORNER_HORIZONTAL = registerBlock("underground_timber_corner_horizontal",
            new UndergroundTimberBlock(BlockBehaviour.Properties.of()
                    .strength(2.0f, 3.0f)
                    .sound(SoundType.WOOD)
                    .noOcclusion()
                    .noCollission(),
                    false, UndergroundTimberBlock::cornerHorizontal));

    public static final Block UNDERGROUND_TIMBER_CORNER_VERTICAL = registerBlock("underground_timber_corner_vertical",
            new UndergroundTimberBlock(BlockBehaviour.Properties.of()
                    .strength(2.0f, 3.0f)
                    .sound(SoundType.WOOD)
                    .noOcclusion()
                    .noCollission(),
                    false, UndergroundTimberBlock::cornerVertical));

    public static final Block UNDERGROUND_TIMBER_CORNER_VERTICAL_SMALL = registerBlock("underground_timber_corner_vertical_small",
            new UndergroundTimberBlock(BlockBehaviour.Properties.of()
                    .strength(2.0f, 3.0f)
                    .sound(SoundType.WOOD)
                    .noOcclusion()
                    .noCollission(),
                    false, UndergroundTimberBlock::cornerVerticalSmall));

    public static final Block UNDERGROUND_DIGSITE = registerBlock("underground_digsite",
            new UndergroundDigsiteBlock(BlockBehaviour.Properties.of()
                    .strength(3.0f, 6.0f)
                    .sound(SoundType.DEEPSLATE)
                    .lightLevel(state -> 3)
            ));

    public static final Block UNDERGROUND_SECRET = registerBlock("underground_secret",
            new UndergroundSecretBlock(BlockBehaviour.Properties.of()
                    .strength(0.5f)
                    .noOcclusion()
                    .noCollission()
            ));

    private static final VoxelShape CORAL_FAN_SHAPE = Block.box(2, 0, 2, 14, 4, 14);
    private static final VoxelShape CORAL_PLANT_SHAPE = Block.box(2, 0, 2, 14, 16, 14);

    public static final Block AIR_KELP = registerBlock("air_kelp",
            new AirKelpBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WATER)
                    .instabreak()
                    .sound(SoundType.WET_GRASS)
                    .noOcclusion()
                    .noCollission()
                    .randomTicks()));

    public static final Block AIR_TUBE_CORAL_FAN = registerBlock("air_tube_coral_fan",
            new AquaticDecorationBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_BLUE)
                    .instabreak()
                    .sound(SoundType.CORAL_BLOCK)
                    .noOcclusion()
                    .noCollission(),
                    CORAL_FAN_SHAPE));

    public static final Block AIR_BRAIN_CORAL_FAN = registerBlock("air_brain_coral_fan",
            new AquaticDecorationBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_PINK)
                    .instabreak()
                    .sound(SoundType.CORAL_BLOCK)
                    .noOcclusion()
                    .noCollission(),
                    CORAL_FAN_SHAPE));

    public static final Block AIR_BUBBLE_CORAL_FAN = registerBlock("air_bubble_coral_fan",
            new AquaticDecorationBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_PURPLE)
                    .instabreak()
                    .sound(SoundType.CORAL_BLOCK)
                    .noOcclusion()
                    .noCollission(),
                    CORAL_FAN_SHAPE));

    public static final Block AIR_FIRE_CORAL_FAN = registerBlock("air_fire_coral_fan",
            new AquaticDecorationBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_RED)
                    .instabreak()
                    .sound(SoundType.CORAL_BLOCK)
                    .noOcclusion()
                    .noCollission(),
                    CORAL_FAN_SHAPE));

    public static final Block AIR_HORN_CORAL_FAN = registerBlock("air_horn_coral_fan",
            new AquaticDecorationBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_YELLOW)
                    .instabreak()
                    .sound(SoundType.CORAL_BLOCK)
                    .noOcclusion()
                    .noCollission(),
                    CORAL_FAN_SHAPE));

    public static final Block AIR_TUBE_CORAL = registerBlock("air_tube_coral",
            new AquaticDecorationBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_BLUE)
                    .instabreak()
                    .sound(SoundType.CORAL_BLOCK)
                    .noOcclusion()
                    .noCollission(),
                    CORAL_PLANT_SHAPE));

    public static final Block AIR_BRAIN_CORAL = registerBlock("air_brain_coral",
            new AquaticDecorationBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_PINK)
                    .instabreak()
                    .sound(SoundType.CORAL_BLOCK)
                    .noOcclusion()
                    .noCollission(),
                    CORAL_PLANT_SHAPE));

    public static final Block AIR_BUBBLE_CORAL = registerBlock("air_bubble_coral",
            new AquaticDecorationBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_PURPLE)
                    .instabreak()
                    .sound(SoundType.CORAL_BLOCK)
                    .noOcclusion()
                    .noCollission(),
                    CORAL_PLANT_SHAPE));

    public static final Block AIR_FIRE_CORAL = registerBlock("air_fire_coral",
            new AquaticDecorationBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_RED)
                    .instabreak()
                    .sound(SoundType.CORAL_BLOCK)
                    .noOcclusion()
                    .noCollission(),
                    CORAL_PLANT_SHAPE));

    public static final Block AIR_HORN_CORAL = registerBlock("air_horn_coral",
            new AquaticDecorationBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_YELLOW)
                    .instabreak()
                    .sound(SoundType.CORAL_BLOCK)
                    .noOcclusion()
                    .noCollission(),
                    CORAL_PLANT_SHAPE));

    public static final Block UNDERGROUND_BOULDER = registerBlock("underground_boulder",
            new UndergroundBoulderBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.DEEPSLATE)
                    .strength(3.0f, 6.0f)
                    .sound(SoundType.DEEPSLATE)
                    .noOcclusion()
                    .requiresCorrectToolForDrops()
            ));

    public static final Block UNDERGROUND_PC = registerBlock("underground_pc",
            new UndergroundPCBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.METAL)
                    .strength(0.5f)
                    .sound(SoundType.METAL)
                    .noOcclusion()
            ));

    public static final Block ICICLE = registerBlock("icicle",
            new IcicleBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.ICE)
                    .noOcclusion()
                    .sound(SoundType.GLASS)
                    .strength(1.5F, 1.5F)
                    .dynamicShape()
                    .offsetType(BlockBehaviour.OffsetType.XZ)
                    .pushReaction(PushReaction.DESTROY)
                    .isRedstoneConductor((state, level, pos) -> false)
            ));

    public static final Block RUSTED_IRON_BLOCK = registerBlock("rusted_iron_block",
            new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK)));

    public static final Block COMPACTED_TRASH_BLOCK = registerBlock("compacted_trash_block",
            new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.RAW_IRON)
                    .strength(5.0f, 6.0f)
                    .sound(SoundType.METAL)
                    .noOcclusion()));

    public static final Block RUST_CLUMP = registerBlock("rust_clump",
            new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.RAW_IRON_BLOCK)));

    public static final Block WHIRLWIND = registerBlock("whirlwind",
            new WhirlwindBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_LIGHT_BLUE)
                    .instabreak()
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollission()
                    .pushReaction(PushReaction.DESTROY)));

    public static final Block WHIRLWIND_DISPLAY = registerBlockWithoutItem("whirlwind_display",
            new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_LIGHT_BLUE)
                    .instabreak()
                    .noOcclusion()
                    .noLootTable()
                    .noCollission()));

    public static final Block SECRETBASE_PC = registerBlockWithoutItem("secretbase_pc",
            new BasePCBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.METAL)
                    .strength(0.5f)
                    .sound(SoundType.METAL)
                    .noOcclusion()
                    .lightLevel(state -> state.getValue(BasePCBlock.PART) == BlockPart.TOP ? 15 : 0)
            ));

    public static final Block DISTORTION_ROCK = registerBlock("distortion_rock",
            new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.SAND)
                    .strength(3.0f, 9.0f)
                    .sound(SoundType.STONE)
                    .requiresCorrectToolForDrops()
            ));

    public static final Block DISTORTION_STONE = registerBlock("distortion_stone",
            new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.STONE)
                    .strength(3.0f, 6.0f)
                    .sound(SoundType.DEEPSLATE)
                    .requiresCorrectToolForDrops()
            ));

    public static final Block DISTORTION_STONE_BRICKS = registerBlock("distortion_stone_bricks",
            new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.STONE)
                    .strength(3.0f, 6.0f)
                    .sound(SoundType.DEEPSLATE)
                    .requiresCorrectToolForDrops()
            ));

    public static final Block DISTORTION_STONE_BRICKS_RUNE = registerBlock("distortion_stone_bricks_rune",
            new DistortionStoneBricksRuneBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.STONE)
                    .strength(3.0f, 6.0f)
                    .sound(SoundType.DEEPSLATE)
                    .requiresCorrectToolForDrops()
            ));

    public static final Block DISTORTION_STONEBRICKS_RUBBLE = registerBlock("distortion_stonebricks_rubble",
            new DistortionStonebricksRubbleBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.STONE)
                    .instabreak()
                    .sound(SoundType.STONE)
                    .noOcclusion()
                    .noCollission()
            ));

    public static final Block DISTORTION_STONE_BRICKS_STAIRS = registerBlock("distortion_stone_bricks_stairs",
            new StairBlock(DISTORTION_STONE_BRICKS.defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(DISTORTION_STONE_BRICKS)));

    public static final Block DISTORTION_STONE_BRICKS_SLAB = registerBlock("distortion_stone_bricks_slab",
            new SlabBlock(BlockBehaviour.Properties.ofFullCopy(DISTORTION_STONE_BRICKS)));

    public static final Block DISTORTION_STONE_BRICKS_CRACKED = registerBlock("distortion_stone_bricks_cracked",
            new Block(BlockBehaviour.Properties.ofFullCopy(DISTORTION_STONE_BRICKS)));

    public static final Block DISTORTION_STONEBRICKS_DOOR = registerBlock("distortion_stonebricks_door",
            new DistortionDoorBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.STONE)
                    .strength(3.0f, 6.0f)
                    .sound(SoundType.DEEPSLATE)
                    .requiresCorrectToolForDrops()
                    .noOcclusion()
            ));

    /** Temporary full-block fill for the door's empty cells in combat. No item, no drop. */
    public static final Block DISTORTION_STONEBRICKS_FILL = registerBlockWithoutItem("distortion_stonebricks_fill",
            new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.STONE)
                    .strength(3.0f, 6.0f)
                    .sound(SoundType.DEEPSLATE)
                    .requiresCorrectToolForDrops()
                    .noLootTable()
            ));

    public static final Block LOST_NOTES = registerBlock("lost_notes",
            new LostNotesBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT)
                    .strength(-1.0f, 3600000.0f)
                    .pushReaction(PushReaction.BLOCK)
                    .noLootTable()
                    .sound(SoundType.GRASS)
                    .noOcclusion()
                    .noCollission()
            ));

    public static final Block LOST_ITEM = registerBlockWithoutItem("lost_item",
            new LostItemBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.STONE)
                    .strength(-1.0f, 3600000.0f)
                    .pushReaction(PushReaction.BLOCK)
                    .noLootTable()
                    .sound(SoundType.STONE)
                    .noOcclusion()
                    .noCollission()
                    // The shine glows (plan 196, section 7.9); the block light is shared, so it stays after a claim.
                    .lightLevel(state -> state.getValue(LostItemBlock.SKIN) == LostItemSkin.SHINE ? 10 : 0)
            ));

    /**
     * One creative block item per Lost Item skin (action plan 176). Assigned in {@link #register()}
     * because they are not plain BlockItems and must be registered in a controlled order.
     */
    public static Item LOST_ITEM_CLASSIC_ITEM;
    public static Item LOST_ITEM_BURIED_ITEM;
    public static Item LOST_ITEM_RUBBLES_ITEM;
    public static Item LOST_ITEM_FLOATING_ITEM;
    public static Item LOST_ITEM_SHINE_ITEM;

    public static final Block LOST_ITEM_VISUAL = registerBlockWithoutItem("lost_item_visual",
            new LostItemVisualBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.STONE)
                    .strength(-1.0f, 3600000.0f)
                    .pushReaction(PushReaction.BLOCK)
                    .noLootTable()
                    .sound(SoundType.STONE)
                    .noOcclusion()
                    .noCollission()
            ));

    public static final Block CSBOSS_TRIGGER = registerBlock("csboss_trigger",
            new CsBossTriggerBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_BLACK)
                    .strength(2.0f, 6.0f)
                    .sound(SoundType.METAL)
                    .requiresCorrectToolForDrops()
                    .noOcclusion()
                    .lightLevel(state -> state.getValue(CsBossTriggerBlock.ACTIVE) ? 10 : 3)
            ));

    /** CSBoss-reactive mimic block: invisible/solid toggle, copies a target texture. */
    /**
     * {@code dynamicShape} is required, not decorative: the mimic's shape comes from its block
     * entity, and the per-state cache that answers isFaceSturdy / isCollisionShapeFullBlock is built
     * from an empty block getter and could never see one. Same reason vanilla marks the shulker box.
     */
    public static final Block CSBOSS_MIMIC_BLOCK = registerBlock("csboss_mimic_block",
            new CsBossMimicBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.STONE)
                    .strength(2.0f, 6.0f)
                    .sound(SoundType.DEEPSLATE)
                    .requiresCorrectToolForDrops()
                    .noOcclusion()
                    .dynamicShape()
            ));

    /**
     * Boss arena platform. Glass-equivalent (durability, sound, no drops even with Silk Touch),
     * but rendered translucent: {@code boss_platform.png} has a non-binary alpha channel.
     */
    public static final Block CSBOSS_PLATFORM = registerBlock("csboss_platform",
            new Block(BlockBehaviour.Properties.of()
                    .instrument(NoteBlockInstrument.HAT)
                    .strength(0.3f)
                    .sound(SoundType.GLASS)
                    .noOcclusion()
                    .isValidSpawn((state, level, pos, type) -> false)
                    .isRedstoneConductor((state, level, pos) -> false)
                    .isSuffocating((state, level, pos) -> false)
                    .isViewBlocking((state, level, pos) -> false)
            ));

    public static final Block BALM_DISPENSER = registerBlock("balm_dispenser",
            new BalmDispenserBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_YELLOW)
                    .strength(2.0f, 6.0f)
                    .sound(SoundType.METAL)
                    .requiresCorrectToolForDrops()
                    .noOcclusion()
            ));

    public static final Block BALM_DISPENSER_DISTORTION = registerBlock("balm_dispenser_distortion",
            new BalmDispenserDistortionBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_PURPLE)
                    .strength(2.0f, 6.0f)
                    .sound(SoundType.METAL)
                    .requiresCorrectToolForDrops()
                    .noOcclusion()
            ));

    public static final Block AUSPICIOUS_POKEBALL = registerBlock("auspicious_pokeball",
            new AuspiciousPokeballBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.STONE)
                    .strength(-1.0f, 3600000.0f)
                    .pushReaction(PushReaction.BLOCK)
                    .noLootTable()
                    .sound(SoundType.STONE)
                    .noOcclusion()
                    .noCollission()
                    .lightLevel(state -> 15)
            ));

    public static final Block AUSPICIOUS_POKEBALL_DISPLAY = registerBlockWithoutItem("auspicious_pokeball_display",
            new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.STONE)
                    .strength(-1.0f, 3600000.0f)
                    .pushReaction(PushReaction.BLOCK)
                    .noLootTable()
                    .sound(SoundType.STONE)
                    .noOcclusion()
                    .noCollission()
            ));

    public static final Block AUSPICIOUS_POKEBALL_SMALL = registerBlock("auspiciouspokeball_small",
            new AuspiciousPokeballSmallBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.STONE)
                    .strength(-1.0f, 3600000.0f)
                    .pushReaction(PushReaction.BLOCK)
                    .noLootTable()
                    .sound(SoundType.STONE)
                    .noOcclusion()
                    .noCollission()
                    .lightLevel(state -> 15)
            ));

    public static final Block AUSPICIOUS_POKEBALL_SMALL_DISPLAY = registerBlockWithoutItem("auspiciouspokeball_small_display",
            new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.STONE)
                    .strength(-1.0f, 3600000.0f)
                    .pushReaction(PushReaction.BLOCK)
                    .noLootTable()
                    .sound(SoundType.STONE)
                    .noOcclusion()
                    .noCollission()
            ));

    public static final Block AUSPICIOUS_POKEBALL_GOLD = registerBlock("auspiciouspokeball_gold",
            new AuspiciousPokeballGoldBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.STONE)
                    .strength(-1.0f, 3600000.0f)
                    .pushReaction(PushReaction.BLOCK)
                    .noLootTable()
                    .sound(SoundType.STONE)
                    .noOcclusion()
                    .noCollission()
                    .lightLevel(state -> 15)
            ));

    public static final Block AUSPICIOUS_POKEBALL_GOLD_DISPLAY = registerBlockWithoutItem("auspiciouspokeball_gold_display",
            new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.STONE)
                    .strength(-1.0f, 3600000.0f)
                    .pushReaction(PushReaction.BLOCK)
                    .noLootTable()
                    .sound(SoundType.STONE)
                    .noOcclusion()
                    .noCollission()
            ));

    public static final Block DISTORTION_PORTAL = registerBlock("distortion_portal",
            new DistortionPortalBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_PURPLE)
                    .strength(3.0f, 9.0f)
                    .sound(SoundType.GLASS)
                    .noOcclusion()
                    .noCollission()
                    .lightLevel(state -> 15)
            ));

    public static final Block DISTORTION_PORTAL_MOVING = registerBlockWithoutItem("distortion_portal_moving",
            new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_PURPLE)
                    .strength(3.0f, 9.0f)
                    .sound(SoundType.GLASS)
                    .noOcclusion()
                    .noCollission()
                    .dynamicShape()
                    .lightLevel(state -> 15)
            ));

    public static final Block DISTORTION_PORTAL_MOVING_BACK = registerBlockWithoutItem("distortion_portal_moving_back",
            new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_PURPLE)
                    .strength(3.0f, 9.0f)
                    .sound(SoundType.GLASS)
                    .noOcclusion()
                    .noCollission()
                    .dynamicShape()
                    .lightLevel(state -> 15)
            ));

    public static final Block SUSPICIOUS_DISTORTION_ROCK = registerBlock("suspicious_distortion_rock",
            new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.SAND)
                    .strength(3.0f, 9.0f)
                    .sound(SoundType.STONE)
                    .requiresCorrectToolForDrops()
            ));

    public static final Block DISTORTION_ROCK_VERTICAL = registerBlock("distortion_rock_vertical",
            new HorizontalModelBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.SAND)
                    .strength(3.0f, 9.0f)
                    .sound(SoundType.STONE)
                    .requiresCorrectToolForDrops(),
                    HorizontalModelBlock.Settings.builder()
                            .descriptionId("block.cobblesafari.distortion_rock").build()));

    public static final Block DISTORTION_ROCK_UPSIDEDOWN = registerBlock("distortion_rock_upsidedown",
            new DistortionRockBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.SAND)
                    .strength(3.0f, 9.0f)
                    .sound(SoundType.STONE)
                    .requiresCorrectToolForDrops()
            ));

    public static final Block DISTORTION_ROCK_DEEP = registerBlock("distortion_rock_deep",
            new DistortionRockBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.SAND)
                    .strength(3.0f, 9.0f)
                    .sound(SoundType.STONE)
                    .requiresCorrectToolForDrops()
            ));

    public static final Block DISTORTION_ROCK_DEEP_VERTICAL = registerBlock("distortion_rock_deep_vertical",
            new HorizontalModelBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.SAND)
                    .strength(3.0f, 9.0f)
                    .sound(SoundType.STONE)
                    .requiresCorrectToolForDrops(),
                    HorizontalModelBlock.Settings.builder()
                            .descriptionId("block.cobblesafari.distortion_rock").build()));

    public static final Block DISTORTION_ROCK_DEEP_UPSIDEDOWN = registerBlock("distortion_rock_deep_upsidedown",
            new DistortionRockBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.SAND)
                    .strength(3.0f, 9.0f)
                    .sound(SoundType.STONE)
                    .requiresCorrectToolForDrops()
            ));

    public static final Block DISTORTION_ROCK_FLAT = registerBlock("distortion_rock_flat",
            new DistortionRockBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.SAND)
                    .strength(3.0f, 9.0f)
                    .sound(SoundType.STONE)
                    .requiresCorrectToolForDrops()
                    .noOcclusion()
            ));

    public static final Block DISTORTION_ROCK_FLAT_VERTICAL = registerBlock("distortion_rock_flat_vertical",
            new HorizontalModelBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.SAND)
                    .strength(3.0f, 9.0f)
                    .sound(SoundType.STONE)
                    .requiresCorrectToolForDrops()
                    .noOcclusion(),
                    HorizontalModelBlock.Settings.builder()
                            .descriptionId("block.cobblesafari.distortion_rock").build()));

    public static final Block DISTORTION_ROCK_FLAT_UPSIDEDOWN = registerBlock("distortion_rock_flat_upsidedown",
            new DistortionRockBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.SAND)
                    .strength(3.0f, 9.0f)
                    .sound(SoundType.STONE)
                    .requiresCorrectToolForDrops()
                    .noOcclusion()
            ));

    public static final Block DISTORTION_BOULDER = registerBlock("distortion_boulder",
            new DistortionBoulderBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.SAND)
                    .strength(3.0f, 9.0f)
                    .sound(SoundType.STONE)
                    .requiresCorrectToolForDrops()
            ));

    public static final Block DISTORTION_FLOWER = registerBlock("distortion_flower",
            new DistortionFlowerBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT)
                    .instabreak()
                    .sound(SoundType.GRASS)
                    .noLootTable()
            ));

    public static final Block DISTORTION_FLOWER_CARPET = registerBlock("distortion_flower_carpet",
            new DistortionCarpetFlowerBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT)
                    .instabreak()
                    .sound(SoundType.GRASS)
                    .noOcclusion()
            ));

    public static final Block DISTORTION_WEED = registerBlock("distortion_weed",
            new DistortionWeedBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT)
                    .instabreak()
                    .sound(SoundType.WET_GRASS)
                    .noOcclusion()
                    .noCollission()
            ));

    public static final Block DISTORTION_WEED_SPAWN = registerBlock("distortion_weed_spawn",
            new DistortionWeedBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT)
                    .instabreak()
                    .sound(SoundType.WET_GRASS)
                    .noOcclusion()
                    .noCollission(),
                    false
            ));

    public static final Block VANISHING_DISTORTION_FLOWER = registerBlock("vanishing_distortion_flower",
            new VanishingDistortionFlowerBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT)
                    .instabreak()
                    .sound(SoundType.GRASS)
                    .noLootTable()
            ));

    public static final Block APPEARING_DISTORTION_FLOWER = registerBlock("appearing_distortion_flower",
            new AppearingDistortionFlowerBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT)
                    .instabreak()
                    .sound(SoundType.GRASS)
                    .noLootTable()
            ));

    public static final Block DISTORTION_ROCK_FLOATING = registerBlock("distortion_rock_floating",
            new HorizontalModelBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.SAND)
                    .strength(3.0f, 9.0f)
                    .sound(SoundType.STONE)
                    .requiresCorrectToolForDrops(),
                    HorizontalModelBlock.Settings.builder()
                            .descriptionId("block.cobblesafari.distortion_rock").build()));

    public static final Block BELLTOWER_TRELLIS = registerBlock("belltower_trellis",
            new BelltowerTrellisBlock(BlockBehaviour.Properties.of()
                    .strength(2.0f, 3.0f)
                    .sound(SoundType.WOOD)
                    .noOcclusion()
            ));

    /**
     * {@code dynamicShape} is required, not decorative: the ramp's launch face carries an
     * entity-dependent barrier taller than the block itself, and the per-state cache that answers
     * hasLargeCollisionShape is built from an empty context, where the ramp reports its plain
     * 1-pixel slab. Without the flag, BlockCollisions skips the ramp whenever it sits on the border
     * of an entity's swept box - which is exactly a jump over the front face, the case the barrier
     * exists for. Plan 177.
     */
    public static final Block BELLTOWER_RAMP = registerBlock("belltower_ramp",
            new BelltowerRampBlock(BlockBehaviour.Properties.of()
                    .strength(2.0f, 3.0f)
                    .sound(SoundType.WOOD)
                    .noOcclusion()
                    .dynamicShape()
            ));

    // ---------------------------------------------------------------- Belltower construction set
    // Plan 170. Five decorative blocks; only the beam carries a class of its own, the others sit on
    // the shared socles in block/base/. The shapes are declared first: static initialisation runs
    // in declaration order, so a constant used by a registration must precede it.

    /** Union of the topper's two elements: the 5x5 pad and the 3x3 cap. */
    private static final VoxelShape BELLTOWER_TOPPER_SHAPE = Shapes.or(
            Block.box(5.5, 0, 5.5, 10.5, 3, 10.5),
            Block.box(6.5, 3, 6.5, 9.5, 4, 9.5));

    /** The rod's central shaft, common to all three of its models. */
    private static final VoxelShape BELLTOWER_ROD_SHAPE = Block.box(6, 0, 6, 10, 16, 10);

    /** Log durability: breaks by hand, faster with an axe. 3x3 horizontal multiblock. */
    public static final Block BELLTOWER_BEAM = registerBlock("belltower_beam",
            new BelltowerBeamBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .strength(2.0f)
                    .sound(SoundType.WOOD)
                    .noOcclusion()
            ));

    /** Lantern durability, tool and sounds. Hangs under a supporting block. */
    public static final Block BELLTOWER_BELL = registerBlock("belltower_bell",
            new BelltowerBellBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.METAL)
                    .strength(3.5f)
                    .sound(SoundType.LANTERN)
                    .requiresCorrectToolForDrops()
                    .pushReaction(PushReaction.DESTROY)
                    .noOcclusion(),
                    HorizontalModelBlock.Settings.builder()
                            .shape(BelltowerBellBlock.SHAPE)
                            .support(HorizontalModelBlock.Support.CEILING)
                            .emptyOcclusion()
                            .build()));

    /** Moving half of the bell: never placed, exists only to carry a BakedModel for the renderer. */
    public static final Block BELLTOWER_BELL_MOVING = registerBlockWithoutItem("belltower_bell_moving",
            new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.METAL)
                    .strength(1.0f)
                    .noOcclusion()
                    .noLootTable()
                    .noCollission()));

    /** Lantern durability, tool and sounds. Sits on top of a block, pressure-plate style. */
    public static final Block BELLTOWER_TOPPER = registerBlock("belltower_topper",
            new GroundedModelBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.METAL)
                    .strength(3.5f)
                    .sound(SoundType.LANTERN)
                    .requiresCorrectToolForDrops()
                    .pushReaction(PushReaction.DESTROY)
                    .noOcclusion(),
                    BELLTOWER_TOPPER_SHAPE, GroundedModelBlock.Support.GROUND));

    /**
     * Gold-block durability and tool tier. The selection box is the central 4x4 shaft only: the
     * ornamental arms of the main model reach 16 pixels outside the cube and including them would
     * make the neighbouring cells impossible to target.
     */
    public static final Block BELLTOWER_ROD = registerBlock("belltower_rod",
            new BelltowerRodBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.GOLD)
                    .strength(3.0f, 6.0f)
                    .sound(SoundType.METAL)
                    .requiresCorrectToolForDrops()
                    .noOcclusion(),
                    ConnectedModelBlock.Settings.builder()
                            .shape(BELLTOWER_ROD_SHAPE)
                            .build(), 2));

    /** Log durability, sounds and tool. Stair semantics, bottom half only. */
    public static final Block BELLTOWER_ROOFTILES = registerBlock("belltower_rooftiles",
            new BelltowerRoofTilesBlock(Blocks.OAK_PLANKS.defaultBlockState(),
                    BlockBehaviour.Properties.of()
                            .mapColor(MapColor.WOOD)
                            .strength(2.0f)
                            .sound(SoundType.WOOD)
                            .noOcclusion()
            ));

    /**
     * Wooden variant of the Hyperspace ladder: same model and climbing/extension behaviour, with
     * spruce-planks durability, sound and tool (axe, no tool tier required).
     */
    public static final Block BELLTOWER_LADDER = registerBlock("belltower_ladder",
            new HyperspaceLadderBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .strength(2.0f, 3.0f)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()
                    .noOcclusion()
            ));

    /**
     * Suspension bridge. Birch-log material (strength 2.0, wood sound, axe, no tool tier). Its item
     * is registered by hand in {@link #register()} because it needs a {@link BelltowerBridgeBlockItem}
     * for the scaffolding-style placement, which {@code registerBlock} cannot provide.
     */
    public static final Block BELLTOWER_BRIDGE = registerBlockWithoutItem("belltower_bridge",
            new BelltowerBridgeBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .strength(2.0f)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()
                    .noOcclusion()
                    .pushReaction(PushReaction.DESTROY)
            ));

    public static final Block EMPTYPHONE = registerBlockWithoutItem("emptyphone",
            new EmptyPhoneBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.METAL)
                    .strength(0.3f)
                    .sound(SoundType.METAL)
                    .noOcclusion()
            ));

    public static final Block UNION_ROOM_WALL = registerBlock("union_room_wall",
            new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.QUARTZ)
                    .strength(0.4f, 6.0f)
                    .sound(SoundType.STONE)));

    public static final Block UNION_ROOM_FLOOR = registerBlock("union_room_floor",
            new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.QUARTZ)
                    .strength(0.4f, 6.0f)
                    .sound(SoundType.STONE)));

    public static final Block UNION_ROOM_LIGHT = registerBlock("union_room_light",
            new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.QUARTZ)
                    .strength(0.4f, 6.0f)
                    .sound(SoundType.STONE)
                    .lightLevel(state -> 15)));

    public static final Block UNION_ROOM_LIGHT_LINE = registerBlock("union_room_light_line",
            new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.QUARTZ)
                    .strength(0.4f, 6.0f)
                    .sound(SoundType.STONE)
                    .lightLevel(state -> 15)));

    public static final Block UNION_ROOM_PILLAR = registerBlock("union_room_pillar",
            new UnionRoomPillarBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.QUARTZ)
                    .strength(0.4f, 6.0f)
                    .sound(SoundType.STONE)
                    .noOcclusion()));

    public static final Block UNION_ROOM_SCREEN = registerBlock("union_room_screen",
            new UnionRoomDecorBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_BLUE)
                    .strength(0.3f)
                    .sound(SoundType.GLASS)
                    .noOcclusion()
                    .noCollission()
                    .lightLevel(s -> 15)));
    public static final Block UNION_ROOM_SCREEN_DISPLAY = registerBlockWithoutItem("union_room_screen_display",
            new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_BLUE)
                    .strength(0.3f)
                    .noOcclusion()
                    .noLootTable()
                    .noCollission()));

    public static final Block UNION_ROOM_SCREEN_LEFT = registerBlock("union_room_screen_left",
            new UnionRoomDecorBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_BLUE)
                    .strength(0.3f)
                    .sound(SoundType.GLASS)
                    .noOcclusion()
                    .noCollission()
                    .lightLevel(s -> 15)));
    public static final Block UNION_ROOM_SCREEN_LEFT_DISPLAY = registerBlockWithoutItem("union_room_screen_left_display",
            new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_BLUE)
                    .strength(0.3f)
                    .noOcclusion()
                    .noLootTable()
                    .noCollission()));

    public static final Block UNION_ROOM_SCREEN_RIGHT = registerBlock("union_room_screen_right",
            new UnionRoomDecorBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_BLUE)
                    .strength(0.3f)
                    .sound(SoundType.GLASS)
                    .noOcclusion()
                    .noCollission()
                    .lightLevel(s -> 15)));
    public static final Block UNION_ROOM_SCREEN_RIGHT_DISPLAY = registerBlockWithoutItem("union_room_screen_right_display",
            new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_BLUE)
                    .strength(0.3f)
                    .noOcclusion()
                    .noLootTable()
                    .noCollission()));

    public static final Block UNION_ROOM_CROWD = registerBlock("union_room_crowd",
            new UnionRoomDecorBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_GRAY)
                    .strength(0.3f)
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollission()
                    .lightLevel(s -> 15)));
    public static final Block UNION_ROOM_CROWD_DISPLAY = registerBlockWithoutItem("union_room_crowd_display",
            new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_GRAY)
                    .strength(0.3f)
                    .noOcclusion()
                    .noLootTable()
                    .noCollission()));
    public static final Block UNION_ROOM_POKEBALL = registerBlock("union_room_pokeball",
            new UnionRoomDecorBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_RED)
                    .strength(0.3f)
                    .sound(SoundType.METAL)
                    .noOcclusion()
                    .noCollission()
                    .lightLevel(s -> 15)));
    public static final Block UNION_ROOM_POKEBALL_DISPLAY = registerBlockWithoutItem("union_room_pokeball_display",
            new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_RED)
                    .strength(0.3f)
                    .noOcclusion()
                    .noLootTable()
                    .noCollission()));
    public static final Block UNION_ROOM_SPOT = registerBlock("union_room_spot",
            new UnionRoomDecorBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_LIGHT_BLUE)
                    .strength(0.3f)
                    .sound(SoundType.GLASS)
                    .noOcclusion()
                    .noCollission()
                    .lightLevel(s -> 15)));
    public static final Block UNION_ROOM_SPOT_DISPLAY = registerBlockWithoutItem("union_room_spot_display",
            new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_LIGHT_BLUE)
                    .strength(0.3f)
                    .noOcclusion()
                    .noLootTable()
                    .noCollission()));
    public static final Block UNION_ROOM_GLOBE = registerBlock("union_room_globe",
            new UnionRoomGlobeBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_BLUE)
                    .strength(0.5f)
                    .sound(SoundType.GLASS)
                    .noOcclusion()));
    public static final Block UNION_ROOM_EXIT_TELEPORTER = registerBlock("union_room_exit_teleporter",
            new UnionRoomExitTeleporterBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_BLUE)
                    .strength(0.5f)
                    .sound(SoundType.GLASS)
                    .noOcclusion()));
    public static final Block ONLINE_FEATURE_PC = registerBlock("online_feature_pc",
            new OnlineFeaturePcBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_BLUE)
                    .strength(0.5f)
                    .sound(SoundType.METAL)
                    .noOcclusion()));
    public static final Block ONLINE_FEATURE_PC_UNION = registerBlock("online_feature_pc_union",
            new OnlineFeaturePcBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_BLUE)
                    .strength(0.5f)
                    .sound(SoundType.METAL)
                    .noOcclusion(), OnlineFeaturePcBlock.Kind.UNION));
    public static final Block ONLINE_FEATURE_PC_GTS = registerBlock("online_feature_pc_gts",
            new OnlineFeaturePcBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_BLUE)
                    .strength(0.5f)
                    .sound(SoundType.METAL)
                    .noOcclusion(), OnlineFeaturePcBlock.Kind.GTS));
    public static final Block ONLINE_FEATURE_PC_WONDER = registerBlock("online_feature_pc_wonder",
            new OnlineFeaturePcBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_BLUE)
                    .strength(0.5f)
                    .sound(SoundType.METAL)
                    .noOcclusion(), OnlineFeaturePcBlock.Kind.WONDER));
    public static final Block UNION_ROOM_GLOBE_DISPLAY_MOVING = registerBlockWithoutItem("union_room_globe_display_moving",
            new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_BLUE)
                    .strength(0.3f)
                    .noOcclusion()
                    .noLootTable()
                    .noCollission()));

    public static final Block BULBASAUR_STATUE = registerBlock("bulbasaur_statue",
            new PokemonStatueBlock.Bulbasaur(BlockBehaviour.Properties.ofFullCopy(Blocks.WHITE_WOOL)));
    public static final Block CHARMANDER_STATUE = registerBlock("charmander_statue",
            new PokemonStatueBlock.Charmander(BlockBehaviour.Properties.ofFullCopy(Blocks.WHITE_WOOL)));
    public static final Block PIKACHU_STATUE = registerBlock("pikachu_statue",
            new PokemonStatueBlock.Pikachu(BlockBehaviour.Properties.ofFullCopy(Blocks.WHITE_WOOL)));
    public static final Block SQUIRTLE_STATUE = registerBlock("squirtle_statue",
            new PokemonStatueBlock.Squirtle(BlockBehaviour.Properties.ofFullCopy(Blocks.WHITE_WOOL)));

    public static final Block POKEMON_STATUE = registerBlock("pokemon_statue",
            new PokeStatueBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.STONE)
                    .strength(5.0f, 1200.0f)
                    .sound(SoundType.STONE)
                    .requiresCorrectToolForDrops()
                    .pushReaction(PushReaction.BLOCK)
                    .noOcclusion()
                    .lightLevel(state -> state.getValue(PokeStatueBlock.HOLOGRAM) ? 10 : 0)
            ));
    /** Creative-only display statue: single block, placeable anywhere, unbreakable outside creative. */
    public static final Block CREATIVE_STATUE = registerBlock("creative_statue",
            new CreativeStatueBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.STONE)
                    .strength(-1.0f, 3600000.0f)
                    .sound(SoundType.STONE)
                    .pushReaction(PushReaction.BLOCK)
                    .noOcclusion()
                    .noLootTable()
            ));

    /** Model carrier for the hologram pedestal; never placed in world. */
    public static final Block POKESTATUE_HOLOGRAM_DISPLAY = registerBlockWithoutItem("pokestatue_hologram_display",
            new Block(BlockBehaviour.Properties.of()
                    .strength(0.3f)
                    .noOcclusion()
                    .noLootTable()
                    .noCollission()));
    public static final Block KARATE_MANNEQUIN = registerBlock("karate_mannequin",
            new HorizontalModelBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .strength(2.0f)
                    .sound(SoundType.WOOD)
                    .noOcclusion(),
                    HorizontalModelBlock.Settings.builder()
                            .shape(Block.box(4, 0, 4, 12, 16, 16))
                            .rotateShape()
                            .support(HorizontalModelBlock.Support.GROUND)
                            .emptyOcclusion().build()));

    public static final Block MUD_PILE = registerBlock("mud_pile",
            new MudPileBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_BROWN)
                    .strength(0.6f)
                    .sound(SoundType.MUD)
                    .noOcclusion()
                    .pushReaction(PushReaction.DESTROY)));

    public static final Block SLUDGE_PILE = registerBlock("sludge_pile",
            new SludgePileBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_PURPLE)
                    .strength(0.6f)
                    .sound(SoundType.MUD)
                    .noOcclusion()
                    .pushReaction(PushReaction.DESTROY)));

    public static final Block VOLCANIC_CRATER = registerBlock("volcanic_crater",
            new VolcanicCraterBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.NETHER)
                    .strength(1.5f, 6.0f)
                    .sound(SoundType.NETHERRACK)
                    .requiresCorrectToolForDrops()
                    .noOcclusion()));

    public static final Block HOT_GEYSER = registerBlock("hot_geyser",
            new HotGeyserBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_CYAN)
                    .strength(1.5f, 6.0f)
                    .sound(SoundType.STONE)
                    .requiresCorrectToolForDrops()
                    .noOcclusion()));

    public static final Block DRACONIC_CRATER = registerBlock("draconic_crater",
            new DraconicCraterBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_BLACK)
                    .strength(1.5f, 6.0f)
                    .sound(SoundType.BASALT)
                    .requiresCorrectToolForDrops()
                    .noOcclusion()));

    public static final Block TRAP_DARKNESS = registerBlock("trap_darkness",
            new DarknessTrapBlock(trapProps(), false));
    public static final Block TRAP_DARKNESS_HARD = registerBlock("trap_darkness_hard",
            new DarknessTrapBlock(trapProps(), true));
    public static final Block TRAP_EXPLOSION = registerBlock("trap_explosion",
            new ExplosionTrapBlock(trapProps(), false));
    public static final Block TRAP_EXPLOSION_HARD = registerBlock("trap_explosion_hard",
            new ExplosionTrapBlock(trapProps(), true));
    public static final Block TRAP_FART = registerBlock("trap_fart",
            new FartTrapBlock(trapProps(), false));
    public static final Block TRAP_FART_HARD = registerBlock("trap_fart_hard",
            new FartTrapBlock(trapProps(), true));
    public static final Block TRAP_FIRE = registerBlock("trap_fire",
            new FireTrapBlock(trapProps(), false));
    public static final Block TRAP_FIRE_HARD = registerBlock("trap_fire_hard",
            new FireTrapBlock(trapProps(), true));
    public static final Block TRAP_GRAVITY = registerBlock("trap_gravity",
            new GravityTrapBlock(trapProps(), false));
    public static final Block TRAP_GRAVITY_HARD = registerBlock("trap_gravity_hard",
            new GravityTrapBlock(trapProps(), true));
    public static final Block TRAP_MOVE = registerBlock("trap_move",
            new MoveTrapBlock(trapProps(), false));
    public static final Block TRAP_MOVE_HARD = registerBlock("trap_move_hard",
            new MoveTrapBlock(trapProps(), true));
    public static final Block TRAP_ROCK = registerBlock("trap_rock",
            new RockTrapBlock(trapProps(), false));
    public static final Block TRAP_ROCK_HARD = registerBlock("trap_rock_hard",
            new RockTrapBlock(trapProps(), true));
    public static final Block TRAP_SLOW = registerBlock("trap_slow",
            new SlowTrapBlock(trapProps(), false));
    public static final Block TRAP_SLOW_HARD = registerBlock("trap_slow_hard",
            new SlowTrapBlock(trapProps(), true));
    public static final Block TRAP_TELEPORT = registerBlock("trap_teleport",
            new TeleportTrapBlock(trapProps(), false));
    public static final Block TRAP_TELEPORT_HARD = registerBlock("trap_teleport_hard",
            new TeleportTrapBlock(trapProps(), true));
    public static final Block TRAP_WIND = registerBlock("trap_wind",
            new WindTrapBlock(trapProps(), false));
    public static final Block TRAP_WIND_HARD = registerBlock("trap_wind_hard",
            new WindTrapBlock(trapProps(), true));

    public static final Block PUNCHINGBAG = registerBlock("punchingbag",
            new PunchingBagBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.METAL)
                    .strength(1.0f)
                    .sound(SoundType.METAL)
                    .noOcclusion()));

    public static final Block PUNCHINGBAG_BAG_DISPLAY = registerBlockWithoutItem("punchingbag_bag_display",
            new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.METAL)
                    .strength(1.0f)
                    .noOcclusion()
                    .noLootTable()
                    .noCollission()));

    public static final Block TOMBSTONE = registerBlock("tombstone",
            new TombstoneBlock.Standard(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.STONE)
                    .strength(1.5f, 6.0f)
                    .sound(SoundType.STONE)
                    .requiresCorrectToolForDrops()
                    .noOcclusion()));

    public static final Block TOMBSTONE_SMALL = registerBlock("tombstone_small",
            new TombstoneBlock.Small(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.STONE)
                    .strength(1.5f, 6.0f)
                    .sound(SoundType.STONE)
                    .requiresCorrectToolForDrops()
                    .noOcclusion()));

    public static final Block DISTORTION_ROCK_BLOCK = registerBlock("distortion_rock_block",
            new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE)));

    public static final Block DISTORTION_ROCK_BLOCK_STONEBRICKS = registerBlock("distortion_rock_block_stonebricks",
            new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE)));

    public static final Block DISTORTION_ROCK_BLOCK_STONEBRICKS_STAIRS = registerBlock("distortion_rock_block_stonebricks_stairs",
            new StairBlock(DISTORTION_ROCK_BLOCK_STONEBRICKS.defaultBlockState(),
                    BlockBehaviour.Properties.ofFullCopy(DISTORTION_ROCK_BLOCK_STONEBRICKS)));

    public static final Block DISTORTION_ROCK_BLOCK_STONEBRICKS_SLAB = registerBlock("distortion_rock_block_stonebricks_slab",
            new SlabBlock(BlockBehaviour.Properties.ofFullCopy(DISTORTION_ROCK_BLOCK_STONEBRICKS)));

    public static final Block DISTORTION_ROCK_BLOCK_CHISELED = registerBlock("distortion_rock_block_chiseled",
            new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE)));

    public static final Block DISTORTION_ROCK_BLOCK_CRACKED = registerBlock("distortion_rock_block_cracked",
            new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE)));

    public static final Block TINKAGEAR_BLOCK = registerBlock("tinkagear_block",
            new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.NETHERITE_BLOCK).noOcclusion()));

    public static final Block UNION_ROOM_BRICKS_GREEN = registerBlock("union_room_bricks_green",
            unionRoomBricksBlock());
    public static final Block UNION_ROOM_BRICKS_YELLOW = registerBlock("union_room_bricks_yellow",
            unionRoomBricksBlock());
    public static final Block UNION_ROOM_BRICKS_BLUE = registerBlock("union_room_bricks_blue",
            unionRoomBricksBlock());
    public static final Block UNION_ROOM_BRICKS_RED = registerBlock("union_room_bricks_red",
            unionRoomBricksBlock());

    public static final Block UNION_ROOM_SPOTLIGHT_GREEN = registerBlock("union_room_spotlight_green",
            unionRoomSpotlightBlock());
    public static final Block UNION_ROOM_SPOTLIGHT_YELLOW = registerBlock("union_room_spotlight_yellow",
            unionRoomSpotlightBlock());
    public static final Block UNION_ROOM_SPOTLIGHT_BLUE = registerBlock("union_room_spotlight_blue",
            unionRoomSpotlightBlock());
    public static final Block UNION_ROOM_SPOTLIGHT_RED = registerBlock("union_room_spotlight_red",
            unionRoomSpotlightBlock());

    public static final Block UNION_ROOM_SPOTLIGHT_DISPLAY_LIGHT_GREEN = registerBlockWithoutItem(
            "union_room_spotlight_display_light_green", unionRoomSpotlightDisplayLightBlock());
    public static final Block UNION_ROOM_SPOTLIGHT_DISPLAY_LIGHT_YELLOW = registerBlockWithoutItem(
            "union_room_spotlight_display_light_yellow", unionRoomSpotlightDisplayLightBlock());
    public static final Block UNION_ROOM_SPOTLIGHT_DISPLAY_LIGHT_BLUE = registerBlockWithoutItem(
            "union_room_spotlight_display_light_blue", unionRoomSpotlightDisplayLightBlock());
    public static final Block UNION_ROOM_SPOTLIGHT_DISPLAY_LIGHT_RED = registerBlockWithoutItem(
            "union_room_spotlight_display_light_red", unionRoomSpotlightDisplayLightBlock());

    public static final Block INCUBATOR = registerBlockWithoutItem("incubator",
            new IncubatorBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.METAL)
                    .strength(2.0f, 6.0f)
                    .sound(SoundType.METAL)
                    .noOcclusion()
            ));

    public static final Map<String, Block> SPHERE_BLOCKS = new LinkedHashMap<>();
    public static final Map<String, Block> SPHERE_SLABS = new LinkedHashMap<>();
    public static final Map<String, Block> SPHERE_STAIRS = new LinkedHashMap<>();

    private static final String[] SPHERE_TYPES_ARRAY = {
        "blue_s", "blue_l", "red_s", "red_l", "green_s", "green_l",
        "pale_s", "pale_l", "prism_s", "prism_l"
    };

    private static final String SPHERE_PREFIX = "sphere_";

    static {
        for (String type : SPHERE_TYPES_ARRAY) {
            MapColor color = getSphereMapColor(type);
            Block base = registerBlock(SPHERE_PREFIX + type + "_block",
                    new Block(BlockBehaviour.Properties.of()
                            .mapColor(color)
                            .strength(1.5f, 6.0f)
                            .sound(SoundType.STONE)
                    ));
            SPHERE_BLOCKS.put(type, base);
        }
        for (String type : SPHERE_TYPES_ARRAY) {
            Block base = SPHERE_BLOCKS.get(type);
            SPHERE_SLABS.put(type, registerBlock(SPHERE_PREFIX + type + "_slab",
                    new SlabBlock(BlockBehaviour.Properties.ofFullCopy(base))));
        }
        for (String type : SPHERE_TYPES_ARRAY) {
            Block base = SPHERE_BLOCKS.get(type);
            SPHERE_STAIRS.put(type, registerBlock(SPHERE_PREFIX + type + "_stairs",
                    new StairBlock(base.defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(base))));
        }
    }

    private static MapColor getSphereMapColor(String type) {
        return switch (type) {
            case "blue_s", "blue_l"   -> MapColor.COLOR_BLUE;
            case "red_s", "red_l"     -> MapColor.COLOR_RED;
            case "green_s", "green_l" -> MapColor.COLOR_GREEN;
            case "pale_s", "pale_l"   -> MapColor.QUARTZ;
            case "prism_s", "prism_l" -> MapColor.DIAMOND;
            default -> MapColor.STONE;
        };
    }

    private static final VoxelShape HS_ROAD_SHAPE = Block.box(0, 0, 0, 16, 15, 16);
    private static final VoxelShape HS_CONE_SHAPE = Block.box(3, 0, 2, 15, 12, 14);
    private static final VoxelShape HS_IRONRAILS_SHAPE = Block.box(0, 0, 0, 16, 8, 1);
    private static final VoxelShape HS_SHUTTERS_SHAPE = Block.box(0, 0, 0, 16, 16, 2);
    private static final VoxelShape HS_PLATFORM_FLOATING_SHAPE = Block.box(0, 13, 0, 16, 16, 16);
    private static final VoxelShape HS_SLAB_SHAPE = Block.box(0, 12, 0, 16, 16, 16);
    private static final VoxelShape HS_FULL_SHAPE = Block.box(0, 0, 0, 16, 16, 16);
    private static final VoxelShape HS_LAMP_SHAPE = Block.box(6, 0, 6, 10, 16, 10);
    private static final VoxelShape HS_BUSH_SHAPE = Block.box(2, 0, 2, 14, 14, 14);
    // The cone's seven tiers, from the 14px foot to the 6px tip two blocks up.
    private static final VoxelShape HS_BUSH_CONE_SHAPE = Shapes.or(
            Block.box(1, 0, 1, 15, 1, 15), Block.box(0, 1, 0, 16, 6, 16), Block.box(1, 6, 1, 15, 11, 15),
            Block.box(2, 11, 2, 14, 17, 14), Block.box(3, 17, 3, 13, 23, 13), Block.box(4, 23, 4, 12, 28, 12),
            Block.box(5, 28, 5, 11, 32, 11));
    /** Posters: paper, so the page-turn sound for everything. */
    private static final SoundType HS_POSTER_SOUND = new SoundType(1.0F, 1.0F,
            SoundEvents.BOOK_PAGE_TURN, SoundEvents.BOOK_PAGE_TURN, SoundEvents.BOOK_PAGE_TURN,
            SoundEvents.BOOK_PAGE_TURN, SoundEvents.BOOK_PAGE_TURN);

    // Hyperspace flags (small + large). Both are wall-mounted and authored for facing=south, i.e.
    // with the wall plate on the z=0 side exactly like their models. The "arm" is the plate plus
    // the 2x2 pole that carries the neon; it is the only solid part, so it is what the collision
    // box is limited to. The neon itself is a flat element the model draws at x=8 - given 1px of
    // thickness here so it can be selected - and it never collides. On the large flag the arms
    // only exist on the TOP cell (at its top) and the BOTTOM cell (at its bottom), which leaves
    // the CENTER cell entirely walk-through.
    private static final VoxelShape HS_FLAG_ARM_TOP = union(
            Block.box(6, 12, 0, 10, 16, 2),
            Block.box(7, 13, 2, 9, 15, 12));
    private static final VoxelShape HS_FLAG_ARM_BOTTOM = union(
            Block.box(6, 0, 0, 10, 4, 2),
            Block.box(7, 1, 2, 9, 3, 12));
    /** Neon hanging under a top arm (model: y 0 → 13). Also the small flag's whole panel. */
    private static final VoxelShape HS_FLAG_NEON_UNDER_ARM = Block.box(7.5, 0, 2.8, 8.5, 13, 11.8);
    /** Neon crossing a whole cell (center of the large flag). */
    private static final VoxelShape HS_FLAG_NEON_FULL = Block.box(7.5, 0, 2.8, 8.5, 16, 11.8);
    /** Neon standing on a bottom arm (model: y 3 → 16). */
    private static final VoxelShape HS_FLAG_NEON_OVER_ARM = Block.box(7.5, 3, 2.8, 8.5, 16, 11.8);

    private static final VoxelShape HS_FLAG_SMALL_SHAPE = union(HS_FLAG_ARM_TOP, HS_FLAG_NEON_UNDER_ARM);

    private static final HyperspaceTriBlock.TriShapes HS_FLAG_LARGE_OUTLINE = new HyperspaceTriBlock.TriShapes(
            union(HS_FLAG_ARM_BOTTOM, HS_FLAG_NEON_OVER_ARM),
            HS_FLAG_NEON_FULL,
            union(HS_FLAG_ARM_TOP, HS_FLAG_NEON_UNDER_ARM));
    private static final HyperspaceTriBlock.TriShapes HS_FLAG_LARGE_COLLISION = new HyperspaceTriBlock.TriShapes(
            HS_FLAG_ARM_BOTTOM, Shapes.empty(), HS_FLAG_ARM_TOP);

    // Tube scaffolding: collision per silhouette (plan 163 - 3.5). Authored in the canonical
    // orientation - END with its opening to the north, CORNER opening north + east - and rotated
    // per state by the engine. Silhouettes left undeclared (straight/tee/cross) collide with
    // nothing, which is what makes their empty models walk-through while staying breakable.
    private static final VoxelShape HS_TUBE_COLLISION = Shapes.join(
            Shapes.block(), Block.box(1, 0, 1, 15, 16, 15), BooleanOp.ONLY_FIRST);
    private static final VoxelShape HS_TUBE_END_COLLISION = Block.box(0.5, 0, 13, 15.5, 16, 15.5);
    private static final VoxelShape HS_TUBE_CORNER_COLLISION = Block.box(0.5, 0, 13.5, 2.5, 16, 15.5);

    // Layer 1 of the tube (the "bis" model set) puts matter where layer 0 was empty, so it needs
    // its own collisions - plan 163 section 9.3. These are the union of each model's element boxes,
    // clamped to y <= 16; the AABB would have made end/corner near-solid cubes.
    private static VoxelShape union(VoxelShape... parts) {
        VoxelShape out = Shapes.empty();
        for (VoxelShape part : parts) {
            out = Shapes.or(out, part);
        }
        return out.optimize();
    }

    private static final VoxelShape HS_TUBE_CORNER_L1_COLLISION = union(
            Block.box(0.5, 0, 13.5, 2.5, 16, 15.5),
            Block.box(0.51, 13.01, 0.01, 2.49, 14.99, 13.99),
            Block.box(2.01, 13.01, 13.51, 15.99, 14.99, 15.49));
    private static final VoxelShape HS_TUBE_END_L1_COLLISION = union(
            Block.box(0.5, 0, 13.5, 2.5, 16, 15.5),
            Block.box(0.5, 1, 13, 2.5, 16, 15),
            Block.box(0.51, 13.01, 0.01, 2.49, 14.99, 13.99),
            Block.box(2.5, 1, 13.25, 13.5, 3, 15.25),
            Block.box(2.5, 13, 13.25, 13.5, 15, 15.25),
            Block.box(13.5, 0, 13.5, 15.5, 16, 15.5),
            Block.box(13.51, 13.01, 0.01, 15.49, 14.99, 13.99));
    private static final VoxelShape HS_TUBE_STRAIGHT_L1_COLLISION = union(
            Block.box(0.51, 13.01, 0.01, 2.49, 14.99, 15.99),
            Block.box(13.51, 13.01, 0.01, 15.49, 14.99, 15.99));
    private static final VoxelShape HS_TUBE_TEE_L1_COLLISION =
            Block.box(0.01, 13.01, 13.51, 15.99, 14.99, 15.49);

    // Connection tags. One per block rather than one per family: the graph is non-transitive -
    // the legged platform links to both the scaffolding and the floating platform, which do not
    // link to each other - and connectsTo always reads the tag of the block being asked.
    private static TagKey<Block> blockTag(String name) {
        return TagKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath(CobbleSafari.MOD_ID, name));
    }

    private static final TagKey<Block> HYPERSPACE_SCAFFOLDING_CONNECTS = blockTag("hyperspace_scaffolding_connects");
    private static final TagKey<Block> HYPERSPACE_SCAFFOLDING_PLATFORM_CONNECTS = blockTag("hyperspace_scaffolding_platform_connects");
    private static final TagKey<Block> HYPERSPACE_PLATFORM_CONNECTS = blockTag("hyperspace_platform_connects");
    private static final TagKey<Block> HYPERSPACE_PLANTER_CONNECTS = blockTag("hyperspace_planter_connects");
    private static final TagKey<Block> HYPERSPACE_PLATFORM_GROUND = blockTag("hyperspace_platform_ground");
    private static final TagKey<Block> HYPERSPACE_SCAFFOLDING_TUBE_CONNECTS = blockTag("hyperspace_scaffolding_tube_connects");
    private static final TagKey<Block> HYPERSPACE_PILLAR_CONNECTS = blockTag("hyperspace_pillar_connects");
    private static final TagKey<Block> KALOS_PILLAR_CONNECTS = blockTag("kalos_pillar_connects");
    private static final TagKey<Block> HYPERSPACE_WINDOW_CONNECTS = blockTag("hyperspace_window_connects");
    private static final TagKey<Block> HYPERSPACE_BRICK_WINDOW_CONNECTS = blockTag("hyperspace_brick_window_connects");
    private static final TagKey<Block> HYPERSPACE_BRICK2_WINDOW_CONNECTS = blockTag("hyperspace_brick2_window_connects");
    private static final TagKey<Block> HYPERSPACE_PLAIN_WINDOW_CONNECTS = blockTag("hyperspace_plain_window_connects");
    private static final TagKey<Block> KALOS_WINDOW_CONNECTS = blockTag("kalos_window_connects");
    private static final TagKey<Block> KALOS_BRICK_WINDOW_CONNECTS = blockTag("kalos_brick_window_connects");
    private static final TagKey<Block> KALOS_BRICK2_WINDOW_CONNECTS = blockTag("kalos_brick2_window_connects");
    private static final TagKey<Block> KALOS_PLAIN_WINDOW_CONNECTS = blockTag("kalos_plain_window_connects");
    private static final TagKey<Block> MEGAPOLIS_BEAM_CONNECTS = blockTag("megapolis_beam_connects");

    // Hyperspace tree (grown from a sapling, never generated naturally). Both saplings share it.
    public static final ResourceKey<ConfiguredFeature<?, ?>> HYPERSPACE_TREE =
            ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath("cobblesafari", "hyperspace_tree"));
    private static final TreeGrower HYPERSPACE_GROWER = new TreeGrower(
            "cobblesafari:hyperspace", Optional.empty(), Optional.of(HYPERSPACE_TREE), Optional.empty());

    // Connected columns (plan 163 - 4 bis): one block per column style, the segment deriving
    // from the neighbours above and below. Both styles connect to each other, so a run can
    // change style mid-height and still cap correctly.
    public static final Block HYPERSPACE_PILLAR_1 = registerBlock("hyperspace_pillar_1",
            new VerticalConnectedModelBlock(hsStone(), ConnectedModelBlock.Settings.builder()
                    .connectTag(HYPERSPACE_PILLAR_CONNECTS)
                    .build()));
    public static final Block HYPERSPACE_PILLAR_2 = registerBlock("hyperspace_pillar_2",
            new VerticalConnectedModelBlock(hsStone(), ConnectedModelBlock.Settings.builder()
                    .connectTag(HYPERSPACE_PILLAR_CONNECTS)
                    .build()));
    public static final Block HYPERSPACE_FLOOR = registerBlock("hyperspace_floor", new Block(hsStone()));
    public static final Block HYPERSPACE_FLOOR_PLAIN = registerBlock("hyperspace_floor_plain", new Block(hsStone()));
    public static final Block HYPERSPACE_ROAD = registerBlock("hyperspace_road",
            new ShapedBlock(hsStone().noOcclusion(), HS_ROAD_SHAPE));
    public static final Block HYPERSPACE_ROAD_PLAIN = registerBlock("hyperspace_road_plain",
            new ShapedBlock(hsStone().noOcclusion(), HS_ROAD_SHAPE));
    public static final Block HYPERSPACE_MANHOLE = registerBlock("hyperspace_manhole", new Block(hsIronBlock()));
    public static final Block HYPERSPACE_WALL = registerBlock("hyperspace_wall", new Block(hsStone()));
    public static final Block HYPERSPACE_WALL_PLAIN = registerBlock("hyperspace_wall_plain", new Block(hsStone()));
    public static final Block HYPERSPACE_WALL_BOTTOM = registerBlock("hyperspace_wall_bottom", new Block(hsStone()));
    public static final Block HYPERSPACE_WALL_BOTTOM_GRATE = registerBlock("hyperspace_wall_bottom_grate", new Block(hsStone()));
    public static final Block HYPERSPACE_WALL_BRICKS = registerBlock("hyperspace_wall_bricks", new Block(hsStone()));
    public static final Block HYPERSPACE_CHAMFER = registerBlock("hyperspace_champfer", new Block(hsStone()));
    // Connected windows (plan 163 - 5 bis): replace the four HyperspaceDoubleBlock large
    // windows plus the small one and the ceiling one. Each family connects to itself only.
    public static final Block HYPERSPACE_WINDOW = registerBlock("hyperspace_window",
            new VerticalConnectedModelBlock(hsGlass(), ConnectedModelBlock.Settings.builder()
                    .connectTag(HYPERSPACE_WINDOW_CONNECTS)
                    .skipRenderingAxis(Direction.Axis.Y)
                    .build()));
    public static final Block HYPERSPACE_BRICK_WINDOW = registerBlock("hyperspace_brick_window",
            new VerticalConnectedModelBlock(hsGlass(), ConnectedModelBlock.Settings.builder()
                    .connectTag(HYPERSPACE_BRICK_WINDOW_CONNECTS)
                    .skipRenderingAxis(Direction.Axis.Y)
                    .build()));
    public static final Block HYPERSPACE_BRICK2_WINDOW = registerBlock("hyperspace_brick2_window",
            new VerticalConnectedModelBlock(hsGlass(), ConnectedModelBlock.Settings.builder()
                    .connectTag(HYPERSPACE_BRICK2_WINDOW_CONNECTS)
                    .skipRenderingAxis(Direction.Axis.Y)
                    .build()));
    public static final Block HYPERSPACE_PLAIN_WINDOW = registerBlock("hyperspace_plain_window",
            new VerticalConnectedModelBlock(hsGlass(), ConnectedModelBlock.Settings.builder()
                    .connectTag(HYPERSPACE_PLAIN_WINDOW_CONNECTS)
                    .skipRenderingAxis(Direction.Axis.Y)
                    .build()));
    public static final Block HYPERSPACE_WINDOW_TOPPER = registerBlock("hyperspace_window_topper", new Block(hsGlass()));
    public static final Block HYPERSPACE_CANOPY_STAIRS = registerBlock("hyperspace_canopy_stairs",
            new StairBlock(HYPERSPACE_WALL.defaultBlockState(), hsGlass()));
    public static final Block HYPERSPACE_CANOPY_SLAB = registerBlock("hyperspace_canopy_slab", new SlabBlock(hsGlass()));
    public static final Block HYPERSPACE_BRICK_STAIRS = registerBlock("hyperspace_brick_stairs",
            new StairBlock(HYPERSPACE_WALL_BRICKS.defaultBlockState(), hsStone()));

    // Floor stairs/slabs: full-height vanilla shapes (the floor is a full cube).
    public static final Block HYPERSPACE_FLOOR_STAIRS = registerBlock("hyperspace_floor_stairs",
            new StairBlock(HYPERSPACE_FLOOR.defaultBlockState(), hsStone()));
    public static final Block HYPERSPACE_FLOOR_SLAB = registerBlock("hyperspace_floor_slab", new SlabBlock(hsStone()));
    public static final Block HYPERSPACE_FLOOR_PLAIN_STAIRS = registerBlock("hyperspace_floor_plain_stairs",
            new StairBlock(HYPERSPACE_FLOOR_PLAIN.defaultBlockState(), hsStone()));
    public static final Block HYPERSPACE_FLOOR_PLAIN_SLAB = registerBlock("hyperspace_floor_plain_slab", new SlabBlock(hsStone()));

    // Road stairs/slabs: models authored 1px lower on Y so the visible surface lines up with the
    // HYPERSPACE_ROAD block (top at y=15). Stairs keep vanilla collision; RoadSlabBlock follows the
    // lowered surface. noOcclusion to avoid neighbours culling against the lowered geometry.
    public static final Block HYPERSPACE_ROAD_STAIRS = registerBlock("hyperspace_road_stairs",
            new StairBlock(HYPERSPACE_ROAD.defaultBlockState(), hsStone().noOcclusion()));
    public static final Block HYPERSPACE_ROAD_SLAB = registerBlock("hyperspace_road_slab", new RoadSlabBlock(hsStone().noOcclusion()));
    public static final Block HYPERSPACE_ROAD_PLAIN_STAIRS = registerBlock("hyperspace_road_plain_stairs",
            new StairBlock(HYPERSPACE_ROAD_PLAIN.defaultBlockState(), hsStone().noOcclusion()));
    public static final Block HYPERSPACE_ROAD_PLAIN_SLAB = registerBlock("hyperspace_road_plain_slab", new RoadSlabBlock(hsStone().noOcclusion()));

    public static final Block HYPERSPACE_BARRIER = registerBlock("hyperspace_barrier",
            new HyperspaceBarrierBlock(hsIronHand()));
    public static final Block HYPERSPACE_CONE = registerBlock("hyperspace_cone",
            new ShapedBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).instabreak().sound(SoundType.STONE).noOcclusion(), HS_CONE_SHAPE));
    public static final Block HYPERSPACE_FLAG_SMALL = registerBlock("hyperspace_flag_small",
            new HyperspaceFlagSmallBlock(hsPaneLight(), HS_FLAG_SMALL_SHAPE, HS_FLAG_ARM_TOP));
    public static final Block HYPERSPACE_IRONRAILS = registerBlock("hyperspace_ironrails",
            new HyperspaceDirectionalBlock(hsIronHand(), HS_IRONRAILS_SHAPE, true, true));
    // Plan 194 - 15: both platforms also read their diagonals, for the 8-neighbour top overlay.
    public static final Block HYPERSPACE_SCAFFOLDING_PLATFORM = registerBlock("hyperspace_scaffolding_platform",
            new DiagonalSideConnectedModelBlock(hsIronPick(), ConnectedModelBlock.Settings.builder()
                    .connectTag(HYPERSPACE_SCAFFOLDING_PLATFORM_CONNECTS)
                    .shape(HS_FULL_SHAPE)
                    .noAoShadow()
                    .build()));
    public static final Block HYPERSPACE_SCAFFOLDING = registerBlock("hyperspace_scaffolding",
            new LayeredSideConnectedModelBlock(hsIronPick(), ConnectedModelBlock.Settings.builder()
                    .connectTag(HYPERSPACE_SCAFFOLDING_CONNECTS)
                    .shape(HS_FULL_SHAPE)
                    .noAoShadow()
                    .build(), 3));
    public static final Block HYPERSPACE_PLATFORM = registerBlock("hyperspace_platform",
            new GroundedDiagonalSideConnectedModelBlock(hsIronPick(), ConnectedModelBlock.Settings.builder()
                    .connectTag(HYPERSPACE_PLATFORM_CONNECTS)
                    .groundTag(HYPERSPACE_PLATFORM_GROUND)
                    .shape(HS_PLATFORM_FLOATING_SHAPE)
                    .build()));
    public static final Block HYPERSPACE_SHUTTERS = registerBlock("hyperspace_shutters",
            new HyperspaceDirectionalBlock(hsTrapdoor(), HS_SHUTTERS_SHAPE, true, true));
    public static final Block HYPERSPACE_SLAB = registerBlock("hyperspace_slab",
            new ShapedBlock(hsIronPick(), HS_SLAB_SHAPE));

    public static final Block HYPERSPACE_DOOR = registerBlock("hyperspace_door",
            new HyperspaceDoubleBlock(hsWood()));
    public static final Block HYPERSPACE_FLAG_LARGE = registerBlock("hyperspace_flag_large",
            new HyperspaceFlagLargeBlock(hsPaneLight(), HS_FLAG_LARGE_OUTLINE, HS_FLAG_LARGE_COLLISION));
    public static final Block HYPERSPACE_LAMPPOST = registerBlock("hyperspace_lamppost",
            new HyperspaceQuadBlock(hsIronBlock().noOcclusion()
                    .lightLevel(s -> s.getValue(HyperspaceQuadBlock.PART) == HyperspaceQuadPart.CENTERTOP ? 15 : 0),
                    false, true, HS_LAMP_SHAPE));
    // Full hitbox, open sides: only its top and bottom count as solid, so walls and bars do not join it.
    public static final Block HYPERSPACE_FLOWERPOT = registerBlock("hyperspace_flowerpot",
            new ShapedBlock(hsPlanks().noOcclusion(), HS_FULL_SHAPE, HS_FULL_SHAPE, BlockShapeUtils.CAPPED_SUPPORT));
    public static final Block HYPERSPACE_LADDER = registerBlock("hyperspace_ladder",
            new HyperspaceLadderBlock(hsIronHand()));
    public static final Block HYPERSPACE_RAMP = registerBlock("hyperspace_ramp",
            new HyperspaceRampBlock(hsIronHand()));
    public static final Block HYPERSPACE_SCAFFOLDING_STAIRS = registerBlock("hyperspace_scaffolding_stairs",
            new HyperspaceScaffoldStairsBlock(hsIronHand()));
    public static final Block HYPERSPACE_TRASHCAN = registerBlock("hyperspace_trashcan",
            new HyperspaceTrashcanBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.METAL).strength(1.0f).sound(SoundType.METAL)
                    .noOcclusion().requiresCorrectToolForDrops()));
    public static final Block HYPERSPACE_TRASHCAN_LID_DISPLAY = registerBlockWithoutItem("hyperspace_trashcan_lid_display",
            new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.METAL).strength(1.0f).noOcclusion().noLootTable().noCollission()));
    // Orientable chair (custom model + hitbox that follows it, sits on the ground).
    public static final Block HYPERSPACE_CHAIR = registerBlock("hyperspace_chair",
            new HorizontalModelBlock(hsPlanks().noOcclusion(),
                    HorizontalModelBlock.Settings.builder()
                            .shape(Shapes.or(
                                    Block.box(1, 0, 1, 15, 8, 15),
                                    Block.box(0, 6, 0, 16, 25, 4)))
                            .authoredFacing(Direction.NORTH)
                            .rotateShape()
                            .support(HorizontalModelBlock.Support.GROUND)
                            .emptyOcclusion()
                            .seat(9)
                            .build()));
    // Table: custom model, but counts as a full block for collision while letting light pass through.
    // Only its top and bottom are solid: things stand on it, walls and bars do not join its legs.
    public static final Block HYPERSPACE_TABLE = registerBlock("hyperspace_table",
            new HorizontalModelBlock(hsPlanks().noOcclusion(),
                    HorizontalModelBlock.Settings.builder()
                            .collision(HorizontalModelBlock.Collision.FULL)
                            .supportShape(BlockShapeUtils.CAPPED_SUPPORT)
                            .emptyOcclusion()
                            .build()));

    // --- Kalosian furniture (plan 194) ---------------------------------------------------------
    // Railing that corners like a stair; iron-bars material.
    public static final Block HYPERSPACE_HANDRAIL = registerBlock("hyperspace_handrail",
            new HyperspaceHandrailBlock(hsIronPick()));
    // Wall-connecting fence: stone-wall material and collision, model-shaped selection.
    public static final Block HYPERSPACE_FENCE = registerBlock("hyperspace_fence",
            new HyperspaceFenceBlock(hsStone().noOcclusion()));
    // Bench: joins its side neighbours; a seat like the chair, same material.
    public static final Block HYPERSPACE_BENCH = registerBlock("hyperspace_bench",
            new HyperspaceBenchBlock(hsPlanks().noOcclusion(),
                    HorizontalModelBlock.Settings.builder()
                            .shape(Shapes.or(
                                    Block.box(0, 0, 1.75, 16, 8.5, 14.75),
                                    Block.box(0, 6.5, 0, 16, 19.5, 3.5)))
                            // Drawn the other way round from the chair: at FACING=south the model
                            // stands as authored, its back to the north.
                            .authoredFacing(Direction.SOUTH)
                            .rotateShape()
                            .support(HorizontalModelBlock.Support.GROUND)
                            .emptyOcclusion()
                            .seat(9)
                            .build()));
    // Potted plant: the hitbox is the pot alone, the foliage above it has none.
    public static final Block HYPERSPACE_POTTEDPLANT = registerBlock("hyperspace_pottedplant",
            new ShapedBlock(hsPot(), Block.box(4, 0, 4, 12, 15, 12)));
    // Soil box whose rim opens towards the planters on its 8 sides; dirt for whatever grows in it.
    public static final Block HYPERSPACE_PLANTER = registerBlock("hyperspace_planter",
            new HyperspacePlanterBlock(hsStone().noOcclusion(), planterSettings()));
    // Decorative water basin, wider than its cell; water drawn translucent, murmurs.
    public static final Block HYPERSPACE_FOUNTAIN = registerBlock("hyperspace_fountain",
            new HyperspaceFountainBlock(hsStone().noOcclusion()));
    // Z-A obstacles (plan 196, section 8): unbreakable by hand, cleared by a Pokemon move.
    public static final Block OBSTACLE_BOULDER = registerBlock("obstacle_boulder",
            new ObstacleBlock(obstacleProperties(MapColor.STONE, SoundType.STONE), ObstacleKind.BOULDER));
    public static final Block OBSTACLE_BRAMBLES = registerBlock("obstacle_brambles",
            new ObstacleBlock(obstacleProperties(MapColor.PLANT, SoundType.SWEET_BERRY_BUSH), ObstacleKind.BRAMBLES));
    public static final Block OBSTACLE_SLUDGE = registerBlock("obstacle_sludge",
            new ObstacleBlock(obstacleProperties(MapColor.COLOR_PURPLE, SoundType.MUD), ObstacleKind.SLUDGE));
    // Mega Shard node: floor, wall or ceiling; any attacking move clears it (plan 196, § 8.8).
    public static final Block OBSTACLE_SHARDCLUSTER = registerBlock("obstacle_shardcluster",
            new ShardClusterBlock(obstacleProperties(MapColor.COLOR_LIGHT_BLUE, SoundType.AMETHYST_CLUSTER)));
    // Storage block for 9 Mega Shards; also the bulk currency of the Quasartico Executive trader.
    public static final Block MEGA_SHARD_BLOCK = registerBlock("mega_shard_block",
            new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_LIGHT_BLUE)
                    .strength(1.5f, 6.0f)
                    .sound(SoundType.AMETHYST)
                    .requiresCorrectToolForDrops()
            ));
    // Paper on a wall: one of four layouts, breaks at once, page-turn sounds.
    public static final Block HYPERSPACE_POSTERS = registerBlock("hyperspace_posters",
            new HyperspacePosterBlock(BlockBehaviour.Properties.of().mapColor(MapColor.WOOL)
                    .instabreak().noCollission().noOcclusion().sound(HS_POSTER_SOUND)
                    .pushReaction(PushReaction.DESTROY),
                    HorizontalModelBlock.Settings.builder()
                            .authoredFacing(Direction.SOUTH)
                            .support(HorizontalModelBlock.Support.WALL)
                            .collision(HorizontalModelBlock.Collision.NONE)
                            .emptyOcclusion()
                            .build()));

    // --- Nature blocks (plan 140) ---
    // Dandelion-like flower: two-layer cross model, the colored layer tinted by the biome foliage
    // color (tintindex 0, color handler client-side). The suspicious-stew effect is inert (the block
    // is not tagged #small_flowers). Crafts into one purple dye.
    public static final Block HYPERSPACE_FLOWERS = registerBlock("hyperspace_flowers",
            new FlowerBlock(MobEffects.NIGHT_VISION, 5.0F, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT).noCollission().instabreak().sound(SoundType.GRASS)
                    .offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)));
    // Six-way oriented log; placement restricted to a solid block or a same-orientation log.
    public static final Block HYPERSPACE_LOG = registerBlock("hyperspace_log",
            new HyperspaceLogBlock(hsLog().noOcclusion()));
    // Foliage-tinted bushes (tintindex 0 on the bush faces); plant-like (need dirt/grass below,
    // break if unsupported, like flowers/saplings); shears-only drop via loot table.
    public static final Block HYPERSPACE_BUSH = registerBlock("hyperspace_bush",
            new ModelBushBlock(hsLeafy(), HS_BUSH_SHAPE));
    public static final Block HYPERSPACE_BUSH_FLOWERED = registerBlock("hyperspace_bush_flowered",
            new ModelBushBlock(hsLeafy(), HS_BUSH_SHAPE));
    // Clipped bushes (plan 194): same plant rules and tint as the bush, a full cube and a two-cell cone.
    public static final Block HYPERSPACE_BUSH_CUBE = registerBlock("hyperspace_bush_cube",
            new ModelBushBlock(hsLeafy(), Shapes.block()));
    public static final Block HYPERSPACE_BUSH_CONE = registerBlock("hyperspace_bush_cone",
            new ModelBushBlock(hsLeafy(), HS_BUSH_CONE_SHAPE));
    // Hollow "tube" scaffolding variant (iron, pickaxe): full-cube selection, hollow collision.
    public static final Block HYPERSPACE_SCAFFOLDING_TUBE = registerBlock("hyperspace_scaffolding_tube",
            new LayeredSideConnectedModelBlock(hsIronPick(), ConnectedModelBlock.Settings.builder()
                    .connectTag(HYPERSPACE_SCAFFOLDING_TUBE_CONNECTS)
                    // Selection stays a full cube so the block is targetable even when its model
                    // is empty; only the collision follows the silhouette.
                    .silhouetteCollision(ConnectedShape.NONE, HS_TUBE_COLLISION)
                    .silhouetteCollision(ConnectedShape.END, HS_TUBE_END_COLLISION)
                    .silhouetteCollision(ConnectedShape.CORNER, HS_TUBE_CORNER_COLLISION)
                    // Layer 1 keeps the hollow shaft on NONE but makes its rails solid, so a fall
                    // stops every second floor instead of running the whole height.
                    .silhouetteCollision(1, ConnectedShape.NONE, HS_TUBE_COLLISION)
                    .silhouetteCollision(1, ConnectedShape.END, HS_TUBE_END_L1_COLLISION)
                    .silhouetteCollision(1, ConnectedShape.CORNER, HS_TUBE_CORNER_L1_COLLISION)
                    .silhouetteCollision(1, ConnectedShape.STRAIGHT, HS_TUBE_STRAIGHT_L1_COLLISION)
                    .silhouetteCollision(1, ConnectedShape.TEE, HS_TUBE_TEE_L1_COLLISION)
                    .build(), 2));

    // ---------------------------------------------------------------- Kalos family
    // Mirror of the hyperspace structural blocks (plan 163 - 4): same classes, same
    // Properties, same variants, same display names. Only the id and the textures differ.
    // Convertible to their hyperspace counterpart via the ghast-tear recipes.
    public static final Block KALOS_PILLAR_1 = registerBlock("kalos_pillar_1",
            new VerticalConnectedModelBlock(hsStone(), ConnectedModelBlock.Settings.builder()
                    .connectTag(KALOS_PILLAR_CONNECTS)
                    .build()));
    public static final Block KALOS_PILLAR_2 = registerBlock("kalos_pillar_2",
            new VerticalConnectedModelBlock(hsStone(), ConnectedModelBlock.Settings.builder()
                    .connectTag(KALOS_PILLAR_CONNECTS)
                    .build()));
    public static final Block KALOS_FLOOR = registerBlock("kalos_floor", new Block(hsStone()));
    public static final Block KALOS_FLOOR_PLAIN = registerBlock("kalos_floor_plain", new Block(hsStone()));
    public static final Block KALOS_WALL = registerBlock("kalos_wall", new Block(hsStone()));
    public static final Block KALOS_WALL_PLAIN = registerBlock("kalos_wall_plain", new Block(hsStone()));
    public static final Block KALOS_WALL_BOTTOM = registerBlock("kalos_wall_bottom", new Block(hsStone()));
    public static final Block KALOS_WALL_BOTTOM_GRATE = registerBlock("kalos_wall_bottom_grate", new Block(hsStone()));
    public static final Block KALOS_WALL_BRICKS = registerBlock("kalos_wall_bricks", new Block(hsStone()));
    public static final Block KALOS_CHAMFER = registerBlock("kalos_champfer", new Block(hsStone()));
    public static final Block KALOS_WINDOW_TOPPER = registerBlock("kalos_window_topper",
            new LitCubeBlock(hsGlass().randomTicks().lightLevel(DaylightLit::lightLevel)));
    public static final Block KALOS_ROAD = registerBlock("kalos_road",
            new ShapedBlock(hsStone().noOcclusion(), HS_ROAD_SHAPE));
    public static final Block KALOS_ROAD_PLAIN = registerBlock("kalos_road_plain",
            new ShapedBlock(hsStone().noOcclusion(), HS_ROAD_SHAPE));
    // Manhole: HYPERSPACE_MANHOLE's texture on a trapdoor. Iron-block material (hsIronBlock:
    // METAL sounds, pickaxe, iron tier) with wooden-trapdoor behaviour - BlockSetType.STONE is
    // the metal-sounding set that still has canOpenByHand, so hand *and* redstone open it.
    public static final Block KALOS_MANHOLE = registerBlock("kalos_manhole",
            new KalosManholeBlock(BlockSetType.STONE, hsIronBlock().noOcclusion()));
    public static final Block KALOS_CANOPY_STAIRS = registerBlock("kalos_canopy_stairs",
            new LitStairBlock(KALOS_WALL.defaultBlockState(),
                    hsGlass().randomTicks().lightLevel(DaylightLit::lightLevel)));
    public static final Block KALOS_BRICK_STAIRS = registerBlock("kalos_brick_stairs",
            new StairBlock(KALOS_WALL_BRICKS.defaultBlockState(), hsStone()));
    public static final Block KALOS_FLOOR_STAIRS = registerBlock("kalos_floor_stairs",
            new StairBlock(KALOS_FLOOR.defaultBlockState(), hsStone()));
    public static final Block KALOS_FLOOR_PLAIN_STAIRS = registerBlock("kalos_floor_plain_stairs",
            new StairBlock(KALOS_FLOOR_PLAIN.defaultBlockState(), hsStone()));
    public static final Block KALOS_ROAD_STAIRS = registerBlock("kalos_road_stairs",
            new StairBlock(KALOS_ROAD.defaultBlockState(), hsStone().noOcclusion()));
    public static final Block KALOS_ROAD_PLAIN_STAIRS = registerBlock("kalos_road_plain_stairs",
            new StairBlock(KALOS_ROAD_PLAIN.defaultBlockState(), hsStone().noOcclusion()));
    public static final Block KALOS_CANOPY_SLAB = registerBlock("kalos_canopy_slab",
            new LitSlabBlock(hsGlass().randomTicks().lightLevel(DaylightLit::lightLevel)));
    public static final Block KALOS_FLOOR_SLAB = registerBlock("kalos_floor_slab", new SlabBlock(hsStone()));
    public static final Block KALOS_FLOOR_PLAIN_SLAB = registerBlock("kalos_floor_plain_slab", new SlabBlock(hsStone()));
    public static final Block KALOS_ROAD_SLAB = registerBlock("kalos_road_slab", new RoadSlabBlock(hsStone().noOcclusion()));
    public static final Block KALOS_ROAD_PLAIN_SLAB = registerBlock("kalos_road_plain_slab", new RoadSlabBlock(hsStone().noOcclusion()));

    // Connected windows (plan 163 - 5): first consumers of VerticalConnectedModelBlock.
    // Each family connects to itself only - mixing brick and plain in one column would
    // not line up. skipRenderingAxis(Y) drops the seam between two stacked panes.
    public static final Block KALOS_WINDOW = registerBlock("kalos_window",
            new LitVerticalConnectedModelBlock(hsGlass().randomTicks().lightLevel(DaylightLit::lightLevel),
                    ConnectedModelBlock.Settings.builder()
                            .connectTag(KALOS_WINDOW_CONNECTS)
                            .skipRenderingAxis(Direction.Axis.Y)
                            .build()));
    public static final Block KALOS_BRICK_WINDOW = registerBlock("kalos_brick_window",
            new LitVerticalConnectedModelBlock(hsGlass().randomTicks().lightLevel(DaylightLit::lightLevel),
                    ConnectedModelBlock.Settings.builder()
                            .connectTag(KALOS_BRICK_WINDOW_CONNECTS)
                            .skipRenderingAxis(Direction.Axis.Y)
                            .build()));
    public static final Block KALOS_BRICK2_WINDOW = registerBlock("kalos_brick2_window",
            new LitVerticalConnectedModelBlock(hsGlass().randomTicks().lightLevel(DaylightLit::lightLevel),
                    ConnectedModelBlock.Settings.builder()
                            .connectTag(KALOS_BRICK2_WINDOW_CONNECTS)
                            .skipRenderingAxis(Direction.Axis.Y)
                            .build()));
    public static final Block KALOS_PLAIN_WINDOW = registerBlock("kalos_plain_window",
            new LitVerticalConnectedModelBlock(hsGlass().randomTicks().lightLevel(DaylightLit::lightLevel),
                    ConnectedModelBlock.Settings.builder()
                            .connectTag(KALOS_PLAIN_WINDOW_CONNECTS)
                            .skipRenderingAxis(Direction.Axis.Y)
                            .build()));

    // Transparent glazing (plan 163 - 12.1): same models, _trans textures, vanilla-glass
    // flags so the block behind renders. No night behaviour - that is the opaque set's job.
    private static final TagKey<Block> KALOS_WINDOW_TRANS_CONNECTS = blockTag("kalos_window_trans_connects");
    private static final TagKey<Block> KALOS_BRICK_WINDOW_TRANS_CONNECTS = blockTag("kalos_brick_window_trans_connects");
    private static final TagKey<Block> KALOS_BRICK2_WINDOW_TRANS_CONNECTS = blockTag("kalos_brick2_window_trans_connects");
    private static final TagKey<Block> KALOS_PLAIN_WINDOW_TRANS_CONNECTS = blockTag("kalos_plain_window_trans_connects");
    public static final Block KALOS_WINDOW_TRANS = registerBlock("kalos_window_trans",
            new VerticalConnectedModelBlock(hsGlassTransparent(), ConnectedModelBlock.Settings.builder()
                    .connectTag(KALOS_WINDOW_TRANS_CONNECTS)
                    .skipRenderingAxis(Direction.Axis.Y)
                    .build()));
    public static final Block KALOS_BRICK_WINDOW_TRANS = registerBlock("kalos_brick_window_trans",
            new VerticalConnectedModelBlock(hsGlassTransparent(), ConnectedModelBlock.Settings.builder()
                    .connectTag(KALOS_BRICK_WINDOW_TRANS_CONNECTS)
                    .skipRenderingAxis(Direction.Axis.Y)
                    .build()));
    public static final Block KALOS_BRICK2_WINDOW_TRANS = registerBlock("kalos_brick2_window_trans",
            new VerticalConnectedModelBlock(hsGlassTransparent(), ConnectedModelBlock.Settings.builder()
                    .connectTag(KALOS_BRICK2_WINDOW_TRANS_CONNECTS)
                    .skipRenderingAxis(Direction.Axis.Y)
                    .build()));
    public static final Block KALOS_PLAIN_WINDOW_TRANS = registerBlock("kalos_plain_window_trans",
            new VerticalConnectedModelBlock(hsGlassTransparent(), ConnectedModelBlock.Settings.builder()
                    .connectTag(KALOS_PLAIN_WINDOW_TRANS_CONNECTS)
                    .skipRenderingAxis(Direction.Axis.Y)
                    .build()));
    public static final Block KALOS_CANOPY_STAIRS_TRANS = registerBlock("kalos_canopy_stairs_trans",
            new StairBlock(KALOS_WALL.defaultBlockState(), hsGlassTransparent()));
    public static final Block KALOS_CANOPY_SLAB_TRANS = registerBlock("kalos_canopy_slab_trans",
            new SlabBlock(hsGlassTransparent()));
    public static final Block KALOS_WINDOW_TOPPER_TRANS = registerBlock("kalos_window_topper_trans",
            new Block(hsGlassTransparent()));
    // --- Roof tiles, ridges, coverings, slab roofs (plan 194) ----------------------------------
    public static final Block HYPERSPACE_TILE = registerBlock("hyperspace_tile", new Block(hsStone()));
    public static final Block HYPERSPACE_TILE_STAIRS = registerBlock("hyperspace_tile_stairs",
            new StairBlock(HYPERSPACE_TILE.defaultBlockState(), hsStone()));
    public static final Block HYPERSPACE_TILE_SLAB = registerBlock("hyperspace_tile_slab", new SlabBlock(hsStone()));
    public static final Block KALOS_TILE = registerBlock("kalos_tile", new Block(hsStone()));
    public static final Block KALOS_TILE_STAIRS = registerBlock("kalos_tile_stairs",
            new StairBlock(KALOS_TILE.defaultBlockState(), hsStone()));
    public static final Block KALOS_TILE_SLAB = registerBlock("kalos_tile_slab", new SlabBlock(hsStone()));

    // Ridges: the high step of a stair without its slab. Same material as the block they are cut
    // from; the canopy ones keep the canopy glass (and the Kalos one its night light).
    public static final Block HYPERSPACE_FLOOR_RIDGE = registerBlock("hyperspace_floor_ridge",
            new RidgeBlock(HYPERSPACE_FLOOR.defaultBlockState(), hsStone()));
    public static final Block HYPERSPACE_WALL_RIDGE = registerBlock("hyperspace_wall_ridge",
            new RidgeBlock(HYPERSPACE_WALL.defaultBlockState(), hsStone()));
    public static final Block HYPERSPACE_WALL_PLAIN_RIDGE = registerBlock("hyperspace_wall_plain_ridge",
            new RidgeBlock(HYPERSPACE_WALL_PLAIN.defaultBlockState(), hsStone()));
    public static final Block HYPERSPACE_WALL_BRICKS_RIDGE = registerBlock("hyperspace_wall_bricks_ridge",
            new RidgeBlock(HYPERSPACE_WALL_BRICKS.defaultBlockState(), hsStone()));
    public static final Block HYPERSPACE_WALL_BOTTOM_RIDGE = registerBlock("hyperspace_wall_bottom_ridge",
            new RidgeBlock(HYPERSPACE_WALL_BOTTOM.defaultBlockState(), hsStone()));
    public static final Block HYPERSPACE_CANOPY_RIDGE = registerBlock("hyperspace_canopy_ridge",
            new RidgeBlock(HYPERSPACE_WALL.defaultBlockState(), hsGlass()));
    public static final Block HYPERSPACE_TILE_RIDGE = registerBlock("hyperspace_tile_ridge",
            new RidgeBlock(HYPERSPACE_TILE.defaultBlockState(), hsStone()));
    public static final Block KALOS_FLOOR_RIDGE = registerBlock("kalos_floor_ridge",
            new RidgeBlock(KALOS_FLOOR.defaultBlockState(), hsStone()));
    public static final Block KALOS_WALL_RIDGE = registerBlock("kalos_wall_ridge",
            new RidgeBlock(KALOS_WALL.defaultBlockState(), hsStone()));
    public static final Block KALOS_WALL_PLAIN_RIDGE = registerBlock("kalos_wall_plain_ridge",
            new RidgeBlock(KALOS_WALL_PLAIN.defaultBlockState(), hsStone()));
    public static final Block KALOS_WALL_BRICKS_RIDGE = registerBlock("kalos_wall_bricks_ridge",
            new RidgeBlock(KALOS_WALL_BRICKS.defaultBlockState(), hsStone()));
    public static final Block KALOS_WALL_BOTTOM_RIDGE = registerBlock("kalos_wall_bottom_ridge",
            new RidgeBlock(KALOS_WALL_BOTTOM.defaultBlockState(), hsStone()));
    public static final Block KALOS_CANOPY_RIDGE = registerBlock("kalos_canopy_ridge",
            new LitRidgeBlock(KALOS_WALL.defaultBlockState(),
                    hsGlass().randomTicks().lightLevel(DaylightLit::lightLevel)));
    public static final Block KALOS_TILE_RIDGE = registerBlock("kalos_tile_ridge",
            new RidgeBlock(KALOS_TILE.defaultBlockState(), hsStone()));

    // Coverings: a carpet cut from the block it is named after.
    public static final Block HYPERSPACE_ROAD_COVERING = registerBlock("hyperspace_road_covering", new CoveringBlock(hsCovering()));
    public static final Block HYPERSPACE_WALL_COVERING = registerBlock("hyperspace_wall_covering", new CoveringBlock(hsCovering()));
    public static final Block HYPERSPACE_WALL_BRICKS_COVERING = registerBlock("hyperspace_wall_bricks_covering", new CoveringBlock(hsCovering()));
    public static final Block HYPERSPACE_FLOOR_COVERING = registerBlock("hyperspace_floor_covering", new CoveringBlock(hsCovering()));
    public static final Block HYPERSPACE_FLOOR_PLAIN_COVERING = registerBlock("hyperspace_floor_plain_covering", new CoveringBlock(hsCovering()));
    public static final Block HYPERSPACE_TILE_COVERING = registerBlock("hyperspace_tile_covering", new CoveringBlock(hsCovering()));
    public static final Block KALOS_ROAD_COVERING = registerBlock("kalos_road_covering", new CoveringBlock(hsCovering()));
    public static final Block KALOS_WALL_COVERING = registerBlock("kalos_wall_covering", new CoveringBlock(hsCovering()));
    public static final Block KALOS_WALL_BRICKS_COVERING = registerBlock("kalos_wall_bricks_covering", new CoveringBlock(hsCovering()));
    public static final Block KALOS_FLOOR_COVERING = registerBlock("kalos_floor_covering", new CoveringBlock(hsCovering()));
    public static final Block KALOS_FLOOR_PLAIN_COVERING = registerBlock("kalos_floor_plain_covering", new CoveringBlock(hsCovering()));
    public static final Block KALOS_TILE_COVERING = registerBlock("kalos_tile_covering", new CoveringBlock(hsCovering()));

    // Chimneys: oriented stone block, one of three stack layouts picked at random by the blockstate;
    // a pickaxe chips the stacks off (and back). The hitbox is what every layout shares - body and
    // cap - plus the envelope of the stacks while they are there.
    public static final Block HYPERSPACE_CHIMNEY = registerBlock("hyperspace_chimney",
            new HyperspaceChimneyBlock(hsStone().noOcclusion(), chimneySettings()));
    public static final Block KALOS_CHIMNEY = registerBlock("kalos_chimney",
            new HyperspaceChimneyBlock(hsStone().noOcclusion(), chimneySettings()));
    public static final Block KALOS_PLANTER = registerBlock("kalos_planter",
            new HyperspacePlanterBlock(hsStone().noOcclusion(), planterSettings()));
    public static final Block KALOS_FOUNTAIN = registerBlock("kalos_fountain",
            new HyperspaceFountainBlock(hsStone().noOcclusion()));

    // Connected walls (vanilla WallBlock) cut from the brick and ornate wall blocks.
    public static final Block HYPERSPACE_WALL_BRICKS_WALL = registerBlock("hyperspace_wall_bricks_wall", new WallBlock(hsStone()));
    public static final Block HYPERSPACE_WALL_BOTTOM_WALL = registerBlock("hyperspace_wall_bottom_wall", new WallBlock(hsStone()));
    public static final Block KALOS_WALL_BRICKS_WALL = registerBlock("kalos_wall_bricks_wall", new WallBlock(hsStone()));
    public static final Block KALOS_WALL_BOTTOM_WALL = registerBlock("kalos_wall_bottom_wall", new WallBlock(hsStone()));

    // Slab roof: a plain wall capped with the top face of the Kalosian slab.
    public static final Block HYPERSPACE_SLAB_ROOF = registerBlock("hyperspace_slab_roof", new Block(hsStone()));
    public static final Block KALOS_SLAB_ROOF = registerBlock("kalos_slab_roof", new Block(hsStone()));
    // Crate: full cube, planks material, axe; reuses the flowerpot texture by design (distinct model).
    public static final Block HYPERSPACE_CRATE = registerBlock("hyperspace_crate",
            new Block(hsPlanks().noOcclusion()));
    // Untinted leaves (azalea-like); shears/silk loot; decay relative to #minecraft:logs.
    public static final Block HYPERSPACE_LEAVES = registerBlock("hyperspace_leaves",
            new LeavesBlock(hsLeafy().randomTicks().pushReaction(PushReaction.DESTROY)
                    .isSuffocating((s, l, p) -> false).isViewBlocking((s, l, p) -> false)));
    // Saplings: never grow naturally, only rarely via bonemeal; both grow the Hyperspace tree.
    public static final Block HYPERSPACE_SAPLING = registerBlock("hyperspace_sapling",
            new HyperspaceSaplingBlock(HYPERSPACE_GROWER, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT).noCollission().instabreak().sound(SoundType.GRASS)
                    .pushReaction(PushReaction.DESTROY)));
    public static final Block HYPERSPACE_SAPLING_FLOWERED = registerBlock("hyperspace_sapling_flowered",
            new HyperspaceSaplingBlock(HYPERSPACE_GROWER, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT).noCollission().instabreak().sound(SoundType.GRASS)
                    .pushReaction(PushReaction.DESTROY)));

    // --- Maples (plan 174) -------------------------------------------------------------------
    // Three colours, no wood set of their own: the trunk is vanilla mangrove log. Leaves stay
    // untinted simply by never registering a BlockColor for them.

    private static ResourceKey<ConfiguredFeature<?, ?>> mapleTree(String colour) {
        return ResourceKey.create(Registries.CONFIGURED_FEATURE,
                ResourceLocation.fromNamespaceAndPath(CobbleSafari.MOD_ID, colour + "_maple_tree"));
    }

    private static TreeGrower mapleGrower(String colour) {
        return new TreeGrower("cobblesafari:" + colour + "_maple",
                Optional.empty(), Optional.of(mapleTree(colour)), Optional.empty());
    }

    private static final TreeGrower RED_MAPLE_GROWER = mapleGrower("red");
    private static final TreeGrower ORANGE_MAPLE_GROWER = mapleGrower("orange");
    private static final TreeGrower YELLOW_MAPLE_GROWER = mapleGrower("yellow");

    private static BlockBehaviour.Properties mapleLeaves(MapColor colour) {
        return BlockBehaviour.Properties.of()
                .mapColor(colour)
                .strength(0.2f)
                .randomTicks()
                .sound(SoundType.CHERRY_LEAVES)
                .noOcclusion()
                .isSuffocating((s, l, p) -> false)
                .isViewBlocking((s, l, p) -> false)
                .ignitedByLava()
                .pushReaction(PushReaction.DESTROY);
    }

    private static BlockBehaviour.Properties mapleSapling() {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.PLANT).noCollission().instabreak()
                .sound(SoundType.GRASS).randomTicks()
                .pushReaction(PushReaction.DESTROY);
    }

    /**
     * Leaf pile properties. Fully collisionless: a drift is waded through, never stood on. Fall
     * damage is softened by {@code LivingEntityMapleLeafPileMixin} rather than by {@code fallOn} -
     * see {@link MapleLeafPileBlock#fallSofteningFactor(int)} for why no collision floor can work.
     */
    private static BlockBehaviour.Properties mapleLeafPile(MapColor colour) {
        return BlockBehaviour.Properties.of()
                .mapColor(colour)
                .strength(0.1f)
                .randomTicks()
                .sound(SoundType.CHERRY_LEAVES)
                .noCollission()
                .noOcclusion()
                .pushReaction(PushReaction.DESTROY);
    }

    public static final Block RED_MAPLE_LEAVES_PILE = registerBlock("red_maple_leaves_pile",
            new MapleLeafPileBlock(mapleLeafPile(MapColor.COLOR_RED), () -> ModParticles.RED_MAPLE_LEAVES));
    public static final Block ORANGE_MAPLE_LEAVES_PILE = registerBlock("orange_maple_leaves_pile",
            new MapleLeafPileBlock(mapleLeafPile(MapColor.COLOR_ORANGE), () -> ModParticles.ORANGE_MAPLE_LEAVES));
    public static final Block YELLOW_MAPLE_LEAVES_PILE = registerBlock("yellow_maple_leaves_pile",
            new MapleLeafPileBlock(mapleLeafPile(MapColor.COLOR_YELLOW), () -> ModParticles.YELLOW_MAPLE_LEAVES));

    public static final Block RED_MAPLE_LEAVES = registerBlock("red_maple_leaves",
            new MapleLeavesBlock(mapleLeaves(MapColor.COLOR_RED),
                    () -> ModParticles.RED_MAPLE_LEAVES, () -> RED_MAPLE_LEAVES_PILE));
    public static final Block ORANGE_MAPLE_LEAVES = registerBlock("orange_maple_leaves",
            new MapleLeavesBlock(mapleLeaves(MapColor.COLOR_ORANGE),
                    () -> ModParticles.ORANGE_MAPLE_LEAVES, () -> ORANGE_MAPLE_LEAVES_PILE));
    public static final Block YELLOW_MAPLE_LEAVES = registerBlock("yellow_maple_leaves",
            new MapleLeavesBlock(mapleLeaves(MapColor.COLOR_YELLOW),
                    () -> ModParticles.YELLOW_MAPLE_LEAVES, () -> YELLOW_MAPLE_LEAVES_PILE));

    // Plain vanilla saplings: the maple is a common biome tree, so there is no reason to gate its
    // growth the way HyperspaceSaplingBlock gates the Hyperspace tree.
    public static final Block RED_MAPLE_SAPLING = registerBlock("red_maple_sapling",
            new SaplingBlock(RED_MAPLE_GROWER, mapleSapling()));
    public static final Block ORANGE_MAPLE_SAPLING = registerBlock("orange_maple_sapling",
            new SaplingBlock(ORANGE_MAPLE_GROWER, mapleSapling()));
    public static final Block YELLOW_MAPLE_SAPLING = registerBlock("yellow_maple_sapling",
            new SaplingBlock(YELLOW_MAPLE_GROWER, mapleSapling()));

    // --- Wood blocks (plan 140 § 15) ---
    // Stripped log: same orientable logic as HYPERSPACE_LOG, different texture.
    public static final Block HYPERSPACE_LOG_STRIPPED = registerBlock("hyperspace_log_stripped",
            new HyperspaceLogBlock(hsLog().noOcclusion()));
    // Planks: plain cube, wood properties.  Tagged #minecraft:planks.
    public static final Block HYPERSPACE_PLANKS = registerBlock("hyperspace_planks",
            new Block(hsPlanks()));
    // Vanilla wood derivatives - no new class needed.
    public static final Block HYPERSPACE_WOOD_STAIRS = registerBlock("hyperspace_wood_stairs",
            new StairBlock(HYPERSPACE_PLANKS.defaultBlockState(), hsPlanks()));
    public static final Block HYPERSPACE_WOOD_SLAB = registerBlock("hyperspace_wood_slab",
            new SlabBlock(hsPlanks()));
    public static final Block HYPERSPACE_WOOD_FENCE = registerBlock("hyperspace_wood_fence",
            new FenceBlock(hsPlanks()));
    public static final Block HYPERSPACE_WOOD_FENCE_GATE = registerBlock("hyperspace_wood_fence_gate",
            new FenceGateBlock(WoodType.OAK, hsPlanks()));
    // Door: reuses the multiblock-door textures (top/bottom), interactable by player + redstone.
    public static final Block HYPERSPACE_WOOD_DOOR = registerBlock("hyperspace_wood_door",
            new HyperspaceWoodDoorBlock(BlockSetType.OAK, hsPlanks().noOcclusion().strength(3.0F)));
    // Trapdoor: vanilla wooden trapdoor, hyperspace_trapdoor.png texture.
    public static final Block HYPERSPACE_WOOD_TRAPDOOR = registerBlock("hyperspace_wood_trapdoor",
            new HyperspaceWoodTrapdoorBlock(BlockSetType.OAK, hsPlanks().noOcclusion().strength(3.0F)));
    // Button & pressure plate: vanilla wood redstone behaviour (BlockSetType.OAK), planks texture.
    public static final Block HYPERSPACE_WOOD_BUTTON = registerBlock("hyperspace_wood_button",
            new HyperspaceWoodButtonBlock(BlockSetType.OAK, 30, BlockBehaviour.Properties.of()
                    .noCollission().strength(0.5F).pushReaction(PushReaction.DESTROY).sound(SoundType.WOOD)));
    public static final Block HYPERSPACE_WOOD_PRESSURE_PLATE = registerBlock("hyperspace_wood_pressure_plate",
            new HyperspaceWoodPressurePlateBlock(BlockSetType.OAK, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD).forceSolidOn().noCollission().strength(0.5F)
                    .pushReaction(PushReaction.DESTROY).sound(SoundType.WOOD)));
    // Signs & hanging signs: vanilla behaviour bound to the Hyperspace WoodType. Items are
    // registered manually in register() (a SignItem/HangingSignItem spans the standing+wall pair).
    public static final Block HYPERSPACE_SIGN = registerBlockWithoutItem("hyperspace_sign",
            new HyperspaceStandingSignBlock(ModWoodTypes.HYPERSPACE, hsSign()));
    public static final Block HYPERSPACE_WALL_SIGN = registerBlockWithoutItem("hyperspace_wall_sign",
            new HyperspaceWallSignBlock(ModWoodTypes.HYPERSPACE, hsSign()));
    public static final Block HYPERSPACE_HANGING_SIGN = registerBlockWithoutItem("hyperspace_hanging_sign",
            new HyperspaceCeilingHangingSignBlock(ModWoodTypes.HYPERSPACE, hsSign()));
    public static final Block HYPERSPACE_WALL_HANGING_SIGN = registerBlockWithoutItem("hyperspace_wall_hanging_sign",
            new HyperspaceWallHangingSignBlock(ModWoodTypes.HYPERSPACE, hsSign()));

    // ================================================================================
    // Ultra Space decorative set (plan 185)
    // ================================================================================
    //
    // Twenty blocks; fourteen of them are bare instances of a shared base or of a vanilla class.
    // Every visual variant (the 80/10/10 sand textures, the 50/50 bonsai and bulb models) lives in
    // the blockstate JSON as a weighted model array - no state property, no Java roll.

    private static final TagKey<Block> ULTRASPACE_SAND_PATTERN_CONNECTS = blockTag("ultraspace_sand_pattern_connects");
    private static final TagKey<Block> MEGAPOLIS_ROAD_PATTERN_CONNECTS = blockTag("megapolis_road_pattern_connects");
    private static final TagKey<Block> ULTRASPACE_PLANTABLE = blockTag("ultraspace_plantable");

    /** Average tint of ultrasand_0.png - the puff of dust a falling sand block leaves. */
    private static final ColorRGBA US_SAND_DUST = new ColorRGBA(0xFFC6B9D8);

    private static final VoxelShape US_BUSH_SHAPE = Block.box(2, 0, 2, 14, 13, 14);
    private static final VoxelShape US_STEM_SHAPE = Block.box(4, 0, 4, 12, 16, 12);
    private static final VoxelShape US_BULB_SHAPE = Block.box(1, 0, 1, 15, 16, 15);

    // Stalagmite: the union of the model's boxes - a flared 6x6 foot, a 4x4 base, a collar and the
    // 2x2 spike - so the hitbox is the block itself rather than a box around it.
    private static final VoxelShape US_STALAGMITE_FLOOR = Shapes.or(
            Block.box(5, 0, 6, 11, 2, 10), Block.box(6, 0, 5, 10, 2, 11),
            Block.box(6, 2, 6, 10, 5, 10),
            Block.box(6, 5, 7, 10, 7, 9), Block.box(7, 5, 6, 9, 7, 10),
            Block.box(7, 7, 7, 9, 11, 9));
    private static final VoxelShape US_STALAGMITE_CEILING = Shapes.or(
            Block.box(5, 14, 6, 11, 16, 10), Block.box(6, 14, 5, 10, 16, 11),
            Block.box(6, 11, 6, 10, 14, 10),
            Block.box(6, 9, 7, 10, 11, 9), Block.box(7, 9, 6, 9, 11, 10),
            Block.box(7, 5, 7, 9, 9, 9));

    // Bonsai stem: a flat panel, authored for FACING=north and turned with the block by
    // rotateFloorShape() - without that the box stays put while the model spins.
    private static final VoxelShape US_STEM_PANEL_FLOOR = Block.box(0, 0, 6, 16, 11, 10);
    /**
     * The stem on a wall. The wall model carries a baked 90 degree turn (see the asset generator),
     * so the panel stands as a vertical fin growing out of the wall instead of lying flat: thin in
     * X, full height, reaching 10px into the room. Authored for FACING=north, where the support is
     * to the south, then turned to the other three facings.
     */
    private static final VoxelShape US_STEM_PANEL_WALL_NORTH = Block.box(7, 0, 6, 9, 16, 16);
    private static final Map<Direction, VoxelShape> US_STEM_PANEL_WALL =
            BlockShapeUtils.precompute(US_STEM_PANEL_WALL_NORTH, Direction.NORTH);

    // Bonsai: the models are three blocks wide and two tall, but only the trunk is worth clicking.
    // Ground trunk rises through the middle of the cell; the wall trunk hugs the east face, which
    // is the side the wall models attach by.
    private static final VoxelShape US_BONSAI_TRUNK_FLOOR = Block.box(5, 0, 5, 11, 16, 11);
    private static final VoxelShape US_BONSAI_TRUNK_WALL_AUTHORED = Block.box(12, 0, 5, 16, 16, 11);
    /**
     * {@code precompute} keys its map by the facing whose blockstate {@code y} it applied, using the
     * usual north=0 / east=90 / south=180 / west=270 table. The bonsai wall blockstate does not use
     * that table - it turns the model by 90/180/270/0 for north/east/south/west, to bring the
     * model's east side onto the support - so every entry sits one quarter turn ahead. Reading the
     * map through {@code getClockWise()} is that quarter turn.
     */
    private static final Map<Direction, VoxelShape> US_BONSAI_TRUNK_WALL =
            BlockShapeUtils.precompute(US_BONSAI_TRUNK_WALL_AUTHORED, Direction.NORTH);

    private static VoxelShape bonsaiTrunkWall(Direction facing) {
        return US_BONSAI_TRUNK_WALL.get(facing.getClockWise());
    }

    // Cable zip tie: a plate four pixels thick standing across the cell, the tie wrapped around a
    // cable that runs through it. Authored for FACING=north and turned with the block.
    private static final VoxelShape US_ZIP_PLATE_FLOOR = Block.box(0, 0, 6, 16, 16, 10);
    /** The same plate once the blockstate has tipped it onto a wall (x:90 plus the baked turn). */
    private static final VoxelShape US_ZIP_PLATE_WALL_NORTH = Block.box(6, 0, 0, 10, 16, 16);
    private static final Map<Direction, VoxelShape> US_ZIP_PLATE_WALL =
            BlockShapeUtils.precompute(US_ZIP_PLATE_WALL_NORTH, Direction.NORTH);

    // Cable strap: a 2px plate, laid on whichever face it attaches to.
    private static final VoxelShape US_STRAP_FLOOR = Block.box(0, 0, 0, 16, 2, 16);
    private static final VoxelShape US_STRAP_CEILING = Block.box(0, 14, 0, 16, 16, 16);
    private static final VoxelShape US_STRAP_WALL_N = Block.box(0, 0, 14, 16, 16, 16);
    private static final VoxelShape US_STRAP_WALL_S = Block.box(0, 0, 0, 16, 16, 2);
    private static final VoxelShape US_STRAP_WALL_E = Block.box(0, 0, 0, 2, 16, 16);
    private static final VoxelShape US_STRAP_WALL_W = Block.box(14, 0, 0, 16, 16, 16);

    // --- sand family -------------------------------------------------------------
    public static final Block ULTRASPACE_SAND = registerBlock("ultraspace_sand",
            new UltraspaceSandBlock(US_SAND_DUST, usSand()));
    public static final Block ULTRASPACE_SAND_PATH = registerBlock("ultraspace_sand_path",
            new UltraspaceSandPathBlock(usSand().strength(0.6f).noOcclusion()));
    public static final Block ULTRASPACE_SAND_PATTERN = registerBlock("ultraspace_sand_pattern",
            new SideConnectedModelBlock(usSand().strength(0.6f).noOcclusion(),
                    ConnectedModelBlock.Settings.builder()
                            .connectTag(ULTRASPACE_SAND_PATTERN_CONNECTS)
                            .shape(UltraspaceSandPathBlock.SHAPE)
                            .collision(ConnectedModelBlock.Collision.FULL)
                            .noAoShadow()
                            .build()));
    public static final Block ULTRASPACE_SANDSTONE = registerBlock("ultraspace_sandstone",
            new Block(BlockBehaviour.Properties.of().mapColor(MapColor.SAND)
                    .requiresCorrectToolForDrops().strength(0.8f)));

    // --- crystals ----------------------------------------------------------------
    // Buds like budding amethyst and, like it, drops nothing: noLootTable() rather than an empty
    // loot table, so nothing has to ship a file that says "nothing".
    public static final Block ULTRASPACE_SAND_CRYSTALIZED = registerBlock("ultraspace_sand_crystalized",
            new UltraspaceCrystallizedSandBlock(US_SAND_DUST,
                    usSand().strength(0.6f).randomTicks().noLootTable().lightLevel(state -> 9)));
    public static final Block ULTRASPACE_CRYSTAL = registerBlock("ultraspace_crystal",
            new AmethystClusterBlock(7.0f, 3.0f, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_PURPLE).forceSolidOn().noOcclusion().randomTicks()
                    .sound(SoundType.AMETHYST_CLUSTER).strength(1.5f).lightLevel(state -> 15)
                    .pushReaction(PushReaction.DESTROY)));
    public static final Block ULTRASPACE_CRYSTAL_BLOCK = registerBlock("ultraspace_crystal_block",
            new AmethystBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_PURPLE)
                    .strength(1.5f).sound(SoundType.AMETHYST).requiresCorrectToolForDrops()
                    .lightLevel(state -> 15)));

    // --- deep rock ---------------------------------------------------------------
    public static final Block ULTRASPACE_DEEPSTONE = registerBlock("ultraspace_deepstone",
            new Block(usDeepstone()));
    // Same block, same name, only the id differs: its blockstate rolls one of three textures,
    // 20/60/20, where the original keeps its single one (plan 190, B2).
    public static final Block ULTRASPACE_DEEPESTSTONE = registerBlock("ultraspace_deepeststone",
            new Block(usDeepstone()));
    // Bulb and stems glow at 10: the deep sea's only light besides what the structure places.
    public static final Block ULTRASPACE_BULB = registerBlock("ultraspace_bulb",
            new UltraspaceBulbBlock(usDeepstone().noOcclusion().lightLevel(state -> 10), US_BULB_SHAPE));
    public static final Block ULTRASPACE_STEM = registerBlock("ultraspace_stem",
            new GroundedModelBlock(usDeepstone().noOcclusion().lightLevel(state -> 10), US_STEM_SHAPE,
                    GroundedModelBlock.Support.NONE));
    // Floor or ceiling, never a wall; the ceiling form is the same model turned over (x:180), so
    // its box is the floor box mirrored in Y (plan 190, B6).
    public static final Block ULTRASPACE_STALAGMITE = registerBlock("ultraspace_stalagmite",
            new FaceAttachedModelBlock(usDeepstone().noOcclusion(), FaceAttachedModelBlock.Settings.builder()
                    .shapes(US_STALAGMITE_FLOOR, US_STALAGMITE_CEILING,
                            US_STALAGMITE_FLOOR, US_STALAGMITE_FLOOR, US_STALAGMITE_FLOOR, US_STALAGMITE_FLOOR)
                    .noWall()
                    .requireFullBlockSupport()
                    .build()));

    // --- flesh -------------------------------------------------------------------
    // speedFactor(0.4F) is exactly vanilla soul sand's slowdown, and costs no code. The block stays
    // a full cube: soul sand's 2px sink is a quirk that only complicates building.
    public static final Block ULTRASPACE_FLESH = registerBlock("ultraspace_flesh",
            new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_RED)
                    .strength(0.5f).sound(SoundType.SOUL_SOIL).speedFactor(0.4f)));

    // --- vegetation --------------------------------------------------------------
    // The bush is planted on strange sand, not on dirt, hence the ground tag: vanilla BushBlock
    // would refuse every block of the dimension it is meant to grow in.
    public static final Block ULTRASPACE_BUSH = registerBlock("ultraspace_bush",
            new ModelBushBlock(usPlant().noCollission(), US_BUSH_SHAPE, ULTRASPACE_PLANTABLE));
    public static final Block ULTRASPACE_LEAVES = registerBlock("ultraspace_leaves",
            new UltraspaceLeavesBlock(usPlant().strength(0.1f)));
    public static final Block ULTRASPACE_BONSAI_STEM = registerBlock("ultraspace_bonsai_stem",
            new UltraspaceBonsaiStemBlock(usPlant(), FaceAttachedModelBlock.Settings.builder()
                    .shapes(US_STEM_PANEL_FLOOR, US_STEM_PANEL_FLOOR,
                            US_STEM_PANEL_WALL.get(Direction.NORTH), US_STEM_PANEL_WALL.get(Direction.SOUTH),
                            US_STEM_PANEL_WALL.get(Direction.EAST), US_STEM_PANEL_WALL.get(Direction.WEST))
                    .rotateFloorShape()
                    .noCeiling()
                    .requireFullBlockSupport()
                    .build()));
    // Oversized model (three blocks wide, two tall) but the box stays inside the cell, as for every
    // other outsized decorative model in the mod.
    public static final Block ULTRASPACE_BONSAI = registerBlock("ultraspace_bonsai",
            new FaceAttachedModelBlock(BlockBehaviour.Properties.of().mapColor(MapColor.PLANT)
                    .strength(2.5f).sound(SoundType.WOOD).noOcclusion(),
                    FaceAttachedModelBlock.Settings.builder()
                            .shapes(US_BONSAI_TRUNK_FLOOR, US_BONSAI_TRUNK_FLOOR,
                                    bonsaiTrunkWall(Direction.NORTH), bonsaiTrunkWall(Direction.SOUTH),
                                    bonsaiTrunkWall(Direction.EAST), bonsaiTrunkWall(Direction.WEST))
                            .noCeiling()
                            .requireFullBlockSupport()
                            .build()));

    // --- Ultra Beast fruit plants (action plan 192, section 12) -----------------
    // The crop is never in an inventory (its seeds are its item); the grown plant is a decorative
    // block with its own item. Young crops have no collision; from stage 5 the grown plant's box.
    private static final int BEEFY_PLANT_HEIGHT = 9;
    private static final int BEAUTY_PLANT_HEIGHT = 13;
    private static final TagKey<Block> BEEFY_PLANT_SUPPORTS = blockTag("beefy_plant_supports");
    private static final TagKey<Block> BEAUTY_PLANT_SUPPORTS = blockTag("beauty_plant_supports");
    public static final Block BUZZWOLE_PLANT_GROWN = registerBlock("buzzwole_plant_grown",
            new UltraGrownPlantBlock(usPlant(), UltraGrownPlantBlock.settingsFor(BEEFY_PLANT_HEIGHT),
                    BEEFY_PLANT_SUPPORTS, false));
    public static final Block PHEROMOSA_PLANT_GROWN = registerBlock("pheromosa_plant_grown",
            new UltraGrownPlantBlock(usPlant(), UltraGrownPlantBlock.settingsFor(BEAUTY_PLANT_HEIGHT),
                    BEAUTY_PLANT_SUPPORTS, true));
    public static final Block BUZZWOLE_PLANT = registerBlockWithoutItem("buzzwole_plant",
            new UltraCropBlock(usPlant().randomTicks(), () -> ModItems.BUZZWOLE_SEEDS, () -> ModItems.BUZZWOLE_FRUIT,
                    () -> BUZZWOLE_PLANT_GROWN, Block.box(3, 0, 3, 13, BEEFY_PLANT_HEIGHT, 13), false));
    public static final Block PHEROMOSA_PLANT = registerBlockWithoutItem("pheromosa_plant",
            new UltraCropBlock(usPlant().randomTicks(), () -> ModItems.PHEROMOSA_SEEDS, () -> ModItems.PHEROMOSA_FRUIT,
                    () -> PHEROMOSA_PLANT_GROWN, Block.box(3, 0, 3, 13, BEAUTY_PLANT_HEIGHT, 13), true));

    // --- cabling -----------------------------------------------------------------
    public static final Block ULTRASPACE_CABLE = registerBlock("ultraspace_cable",
            new RotatedPillarBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_GRAY)
                    .strength(0.8f).sound(SoundType.WOOL)));
    // Vines: log semantics again - the axis follows the face you aim at - so that a run of them
    // can be laid in any direction. The plain one caps its ends; the block form wraps the side
    // texture all the way round, which is why both go through cube_column rather than cube_all:
    // the side texture is directional and must run along the axis.
    public static final Block ULTRASPACE_VINES = registerBlock("ultraspace_vines",
            new RotatedPillarBlock(usVine()));
    public static final Block ULTRASPACE_VINES_BLOCK = registerBlock("ultraspace_vines_block",
            new RotatedPillarBlock(usVine()));
    public static final Block ULTRASPACE_CABLE_STRAP = registerBlock("ultraspace_cable_strap",
            new FaceAttachedModelBlock(usCable(), FaceAttachedModelBlock.Settings.builder()
                    .shapes(US_STRAP_FLOOR, US_STRAP_CEILING,
                            US_STRAP_WALL_N, US_STRAP_WALL_S, US_STRAP_WALL_E, US_STRAP_WALL_W)
                    .build()));
    public static final Block ULTRASPACE_CABLE_ZIP = registerBlock("ultraspace_cable_zip",
            new FaceAttachedModelBlock(usCable(), FaceAttachedModelBlock.Settings.builder()
                    .shapes(US_ZIP_PLATE_FLOOR, US_ZIP_PLATE_FLOOR,
                            US_ZIP_PLATE_WALL.get(Direction.NORTH), US_ZIP_PLATE_WALL.get(Direction.SOUTH),
                            US_ZIP_PLATE_WALL.get(Direction.EAST), US_ZIP_PLATE_WALL.get(Direction.WEST))
                    .rotateFloorShape()
                    .noSupport()
                    .build()));
    // Bent cable: stair semantics with three hand-drawn models, but a full cube of hitbox and
    // collision - the model fills its cell, and a stair-shaped box would only make it fiddly to
    // walk on and to click.
    public static final Block ULTRASPACE_CABLE_STAIRS = registerBlock("ultraspace_cable_stairs",
            new FullShapeStairBlock(ULTRASPACE_CABLE.defaultBlockState(),
                    BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_GRAY)
                            .strength(0.8f).sound(SoundType.WOOL).noOcclusion()));

    // --- Megapolis ---------------------------------------------------------------
    // A repeater-like redstone part since plan 190 (B5); the id is kept so existing .nbt load.
    // Not a conductor, like a repeater: as a full cube it would relay the strong power it receives
    // straight on to the next spot, which then lit in the same tick as this one - a chain advanced
    // two at a time and a ring saturated instead of carrying its pulse round.
    public static final Block MEGAPOLIS_LIGHT = registerBlock("megapolis_light",
            new MegapolisLightSpotBlock(usMegapolisMetal()
                    .isRedstoneConductor((state, level, pos) -> false)
                    .lightLevel(state -> state.getValue(MegapolisLightSpotBlock.POWERED) ? 15 : 0)));
    public static final Block MEGAPOLIS_STAIRS = registerBlock("megapolis_stairs",
            new StairBlock(MEGAPOLIS_LIGHT.defaultBlockState(), usMegapolisMetal().noOcclusion()));

    // Plan 194: steel barricade that pricks like a cactus, cladding, roads and a fake door.
    public static final Block MEGAPOLIS_BARRICADE = registerBlock("megapolis_barricade",
            new MegapolisBarricadeBlock(BlockBehaviour.Properties.of().mapColor(MapColor.METAL)
                    .strength(25.0f, 1200.0f).sound(SoundType.METAL)
                    .requiresCorrectToolForDrops().noOcclusion()));
    public static final Block MEGAPOLIS_WALL_LARGE = registerBlock("megapolis_wall_large",
            new CheckersPatternedBlock(usMegapolisMetal(), CheckersPatterned.Mode.XYZ_EVEN));
    public static final Block MEGAPOLIS_WALL = registerBlock("megapolis_wall", new Block(usMegapolisMetal()));
    public static final Block MEGAPOLIS_ORNED_WALL = registerBlock("megapolis_orned_wall", new Block(usMegapolisMetal()));
    public static final Block MEGAPOLIS_BEAM = registerBlock("megapolis_beam",
            new VerticalConnectedModelBlock(usMegapolisMetal(), ConnectedModelBlock.Settings.builder()
                    .connectTag(MEGAPOLIS_BEAM_CONNECTS)
                    .skipRenderingAxis(Direction.Axis.Y)
                    .build()));
    public static final Block MEGAPOLIS_BLOCK = registerBlock("megapolis_block", new Block(usMegapolisMetal()));
    // "Megapolis Light": a plain always-lit block; the megapolis_light id is the redstone Light Spot.
    public static final Block MEGAPOLIS_LAMP = registerBlock("megapolis_lamp",
            new Block(usMegapolisMetal().lightLevel(state -> 15)));
    // The Strange Sand path and pattern without the hoe cascade.
    public static final Block MEGAPOLIS_ROAD = registerBlock("megapolis_road",
            new LoweredPathBlock(usMegapolisMetal().noOcclusion()));
    public static final Block MEGAPOLIS_ROAD_PATTERN = registerBlock("megapolis_road_pattern",
            new SideConnectedModelBlock(usMegapolisMetal().noOcclusion(),
                    ConnectedModelBlock.Settings.builder()
                            .connectTag(MEGAPOLIS_ROAD_PATTERN_CONNECTS)
                            .shape(LoweredPathBlock.SHAPE)
                            .collision(ConnectedModelBlock.Collision.FULL)
                            .noAoShadow()
                            .build()));
    public static final Block MEGAPOLIS_DOOR = registerBlock("megapolis_door",
            new HyperspaceDoubleBlock(usMegapolisMetal()));
    public static final Block MEGAPOLIS_DOOR_ALT = registerBlock("megapolis_door_alt",
            new HyperspaceDoubleBlock(usMegapolisMetal()));

    // --- lightning marker --------------------------------------------------------
    // Lives in block/misc, not block/ultraspace: nothing about it is Ultra Space specific.
    // Barrier recipe - indestructible in survival, no loot - plus replaceable() so a builder can
    // place straight through it the way they would through air.
    public static final Block LIGHTNINGSPOT = registerBlock("lightningspot",
            new LightningSpotBlock(BlockBehaviour.Properties.of()
                    .replaceable()
                    .noCollission()
                    .noOcclusion()
                    .strength(-1.0f, 3600000.0f)
                    .noLootTable()
                    // An invisible block has no texture to shatter, and this is also the second
                    // half of the guard that keeps ParticleEngine.crack away from its empty shape.
                    .noTerrainParticles()
                    .pushReaction(PushReaction.DESTROY)));

    // --- haunted data monitor (plan 198, part I) ------------------------------------------
    // A Cobblemon data monitor struck by lightning. No item: it only comes from a strike, and it
    // drops a data monitor. The properties are Cobblemon's damaged monitor's, lit like its
    // glitching screen.
    public static final Block HAUNTED_MONITOR = registerBlockWithoutItem("haunted_monitor",
            new HauntedMonitorBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.METAL)
                    .sound(SoundType.METAL)
                    .pushReaction(PushReaction.BLOCK)
                    .requiresCorrectToolForDrops()
                    .strength(5.0f, 6.0f)
                    .lightLevel(state -> 10)));

    // --- Ultra Warp Dive props (plan 189) ----------------------------------------------
    // The minigame's objects as decorative blocks, kept for future CSBoss attacks: creative-only
    // (no loot), solid, glowing, floating. Shapes are in model pixels and overflow the cell on
    // purpose - each stays within the one-block margin vanilla collides against.
    public static final Block ULTRAWARPDIVE_POSITIVE = registerBlock("ultrawarpdive_positive",
            new HorizontalModelBlock(ultraWarpDiveProps(SoundType.AMETHYST),
                    HorizontalModelBlock.Settings.builder()
                            .shape(Block.box(-8, -8, 7, 24, 24, 9))
                            .authoredFacing(Direction.NORTH)
                            .rotateShape()
                            .emptyOcclusion()
                            .build()));

    public static final Block ULTRAWARPDIVE_NEGATIVE = registerBlock("ultrawarpdive_negative",
            new UltraWarpDiveBlock(ultraWarpDiveProps(SoundType.AMETHYST),
                    HorizontalModelBlock.Settings.builder()
                            .shape(Block.box(-2, -2, -2, 18, 18, 18))
                            .emptyOcclusion()
                            .build(),
                    RenderShape.MODEL));

    public static final Block ULTRAWARPDIVE_ROCKS = registerBlock("ultrawarpdive_rocks",
            new UltraWarpDiveBlock(ultraWarpDiveProps(SoundType.STONE),
                    HorizontalModelBlock.Settings.builder()
                            .shape(Block.box(1, -1, 1, 14, 17, 12))
                            .authoredFacing(Direction.NORTH)
                            .rotateShape()
                            .emptyOcclusion()
                            .build(),
                    RenderShape.ENTITYBLOCK_ANIMATED));

    private static BlockBehaviour.Properties ultraWarpDiveProps(SoundType sound) {
        return BlockBehaviour.Properties.of()
                .strength(1.5f, 6.0f)
                .sound(sound)
                .lightLevel(state -> 15)
                .noOcclusion()
                .noLootTable();
    }

    // Sign items (one item spans the standing+wall pair); assigned in register().
    public static Item HYPERSPACE_SIGN_ITEM;
    public static Item HYPERSPACE_HANGING_SIGN_ITEM;

    /** Ultra Space sand: vanilla sand, tint and sound included. */
    private static BlockBehaviour.Properties usSand() {
        return BlockBehaviour.Properties.of().mapColor(MapColor.SAND).strength(0.5f).sound(SoundType.SAND);
    }

    /** Ultra Space deep rock: vanilla blackstone. */
    private static BlockBehaviour.Properties usDeepstone() {
        return BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLACK).strength(1.5f, 6.0f)
                .sound(SoundType.STONE).requiresCorrectToolForDrops();
    }

    /** Ultra Space vegetation: breaks by hand, grass sound, never occludes. */
    private static BlockBehaviour.Properties usPlant() {
        return BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).instabreak()
                .sound(SoundType.GRASS).noOcclusion().pushReaction(PushReaction.DESTROY);
    }

    /** Cable strap and zip tie: wool sound, no tool, breaks by hand. */
    private static BlockBehaviour.Properties usCable() {
        return BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_GRAY).instabreak()
                .sound(SoundType.WOOL).noOcclusion().pushReaction(PushReaction.DESTROY);
    }

    /** Ultra Space vines: vanilla moss block's hardness and sound. */
    private static BlockBehaviour.Properties usVine() {
        return BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_GRAY)
                .strength(0.1f).sound(SoundType.MOSS);
    }

    /** Megapolis metalwork: vanilla iron block. */
    private static BlockBehaviour.Properties usMegapolisMetal() {
        return BlockBehaviour.Properties.of().mapColor(MapColor.METAL).requiresCorrectToolForDrops()
                .strength(5.0f, 6.0f).sound(SoundType.METAL);
    }

    private static BlockBehaviour.Properties obstacleProperties(MapColor color, SoundType sound) {
        return BlockBehaviour.Properties.of().mapColor(color).strength(-1.0f, 3600000.0f)
                .sound(sound).noOcclusion().noLootTable().pushReaction(PushReaction.BLOCK);
    }

    private static BlockBehaviour.Properties hsStone() {
        return BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5f, 6.0f)
                .sound(SoundType.STONE).requiresCorrectToolForDrops();
    }

    private static ConnectedModelBlock.Settings planterSettings() {
        return ConnectedModelBlock.Settings.builder()
                .connectTag(HYPERSPACE_PLANTER_CONNECTS)
                .build();
    }

    private static HorizontalModelBlock.Settings chimneySettings() {
        return HorizontalModelBlock.Settings.builder()
                .shape(Shapes.or(
                        Block.box(0, 0, 5, 16, 16, 11),
                        Block.box(0, 16, 4, 16, 19, 12),
                        Block.box(0.5, 19, 5, 15.5, 30, 11)))
                .authoredFacing(Direction.NORTH)
                .rotateShape()
                .emptyOcclusion()
                .build();
    }

    /** Plant pot: the vanilla decorated pot (breaks at once, pottery sound). */
    private static BlockBehaviour.Properties hsPot() {
        return BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_RED).strength(0.0f, 0.0f)
                .sound(SoundType.DECORATED_POT).pushReaction(PushReaction.DESTROY).noOcclusion();
    }

    /** Covering: the stone of the block it is cut from, carpet-like (no occlusion, popped by pistons). */
    private static BlockBehaviour.Properties hsCovering() {
        return hsStone().noOcclusion().pushReaction(PushReaction.DESTROY);
    }

    private static BlockBehaviour.Properties hsSign() {
        return BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).forceSolidOn()
                .noCollission().strength(1.0f).sound(SoundType.WOOD);
    }

    /** hsGlass() plus the vanilla-glass flags, so the block behind really does render. */
    private static BlockBehaviour.Properties hsGlassTransparent() {
        return hsGlass()
                .isViewBlocking((s, l, p) -> false)
                .isSuffocating((s, l, p) -> false)
                .isRedstoneConductor((s, l, p) -> false);
    }

    private static BlockBehaviour.Properties hsGlass() {
        return BlockBehaviour.Properties.of().mapColor(MapColor.NONE).strength(0.3f)
                .sound(SoundType.GLASS).noOcclusion().requiresCorrectToolForDrops();
    }

    private static BlockBehaviour.Properties hsIronHand() {
        return BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(5.0f, 6.0f)
                .sound(SoundType.METAL).noOcclusion();
    }

    private static BlockBehaviour.Properties hsIronPick() {
        return hsIronHand().requiresCorrectToolForDrops();
    }

    private static BlockBehaviour.Properties hsIronBlock() {
        return BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(5.0f, 6.0f)
                .sound(SoundType.METAL).requiresCorrectToolForDrops();
    }

    private static BlockBehaviour.Properties hsPaneLight() {
        return BlockBehaviour.Properties.of().mapColor(MapColor.NONE).strength(0.3f)
                .sound(SoundType.GLASS).noOcclusion().lightLevel(s -> 15);
    }

    private static BlockBehaviour.Properties hsTrapdoor() {
        return BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).strength(3.0f)
                .sound(SoundType.WOOD).noOcclusion();
    }

    private static BlockBehaviour.Properties hsWood() {
        return BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).strength(2.0f, 3.0f).sound(SoundType.WOOD);
    }

    private static BlockBehaviour.Properties hsPlanks() {
        return BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).strength(2.0f, 3.0f).sound(SoundType.WOOD);
    }

    private static BlockBehaviour.Properties hsLog() {
        return BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).strength(2.0f).sound(SoundType.WOOD);
    }

    private static BlockBehaviour.Properties hsLeafy() {
        return BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).strength(0.2f)
                .sound(SoundType.GRASS).noOcclusion();
    }

    private static BlockBehaviour.Properties trapProps() {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.NONE)
                .strength(0.2f)
                .sound(SoundType.GRASS)
                .noOcclusion()
                .noCollission()
                .pushReaction(PushReaction.DESTROY)
                .isViewBlocking((s, l, p) -> false)
                .isSuffocating((s, l, p) -> false);
    }

    private static Block unionRoomBricksBlock() {
        return new Block(BlockBehaviour.Properties.of()
                .mapColor(MapColor.QUARTZ)
                .strength(0.4f, 6.0f)
                .sound(SoundType.STONE));
    }

    private static UnionRoomSpotlightBlock unionRoomSpotlightBlock() {
        return new UnionRoomSpotlightBlock(BlockBehaviour.Properties.of()
                .mapColor(MapColor.QUARTZ)
                .strength(0.4f, 6.0f)
                .sound(SoundType.STONE)
                .lightLevel(state -> 15)
                .noOcclusion());
    }

    private static UnionRoomSpotlightDisplayLightBlock unionRoomSpotlightDisplayLightBlock() {
        return new UnionRoomSpotlightDisplayLightBlock(BlockBehaviour.Properties.of()
                .mapColor(MapColor.QUARTZ)
                .strength(0.3f)
                .noOcclusion()
                .noLootTable()
                .noCollission());
    }

    private static Block registerBlock(String name, Block block) {
        registerBlockItem(name, block);
        return Registry.register(BuiltInRegistries.BLOCK, ResourceLocation.fromNamespaceAndPath(CobbleSafari.MOD_ID, name), block);
    }

    private static Block registerBlockWithoutItem(String name, Block block) {
        return Registry.register(BuiltInRegistries.BLOCK, ResourceLocation.fromNamespaceAndPath(CobbleSafari.MOD_ID, name), block);
    }

    private static void registerBlockItem(String name, Block block) {
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(CobbleSafari.MOD_ID, name),
                new BlockItem(block, new Item.Properties()));
    }

    public static void register() {
        CobbleSafari.LOGGER.info("Registering blocks for " + CobbleSafari.MOD_ID);
        ModWoodTypes.register();

        HYPERSPACE_SIGN_ITEM = Registry.register(BuiltInRegistries.ITEM,
                ResourceLocation.fromNamespaceAndPath(CobbleSafari.MOD_ID, "hyperspace_sign"),
                new net.minecraft.world.item.SignItem(new Item.Properties().stacksTo(16),
                        HYPERSPACE_SIGN, HYPERSPACE_WALL_SIGN));
        HYPERSPACE_HANGING_SIGN_ITEM = Registry.register(BuiltInRegistries.ITEM,
                ResourceLocation.fromNamespaceAndPath(CobbleSafari.MOD_ID, "hyperspace_hanging_sign"),
                new net.minecraft.world.item.HangingSignItem(HYPERSPACE_HANGING_SIGN, HYPERSPACE_WALL_HANGING_SIGN,
                        new Item.Properties().stacksTo(16)));

        Registry.register(BuiltInRegistries.ITEM,
                ResourceLocation.fromNamespaceAndPath(CobbleSafari.MOD_ID, "secretbase_pc"),
                new BasePCBlockItem(SECRETBASE_PC, new Item.Properties().rarity(Rarity.RARE)));

        PORTAL_SPAWNER_ITEM = Registry.register(BuiltInRegistries.ITEM,
                ResourceLocation.fromNamespaceAndPath(CobbleSafari.MOD_ID, "portal_spawner"),
                new maxigregrze.cobblesafari.block.dungeon.PortalSpawnerBlockItem(PORTAL_SPAWNER, new Item.Properties()));

        // One item per Lost Item skin, each stamping its skin onto the placed block state.
        //
        // Three items share a single block, so Item.BY_BLOCK - a plain Block -> Item map - can only
        // hold one of them, and whichever registration lands last is the one Block#asItem() reports.
        // The rubbles skin is registered last so that resolution stays on the historical item.
        // Nothing here actually depends on it: pick-block goes through LostItemBlock#getCloneItemStack,
        // the loot table names its items explicitly, and the creative tab accepts these Item fields
        // directly rather than the Block. Keep the order anyway - it is the least surprising answer.
        LOST_ITEM_CLASSIC_ITEM = Registry.register(BuiltInRegistries.ITEM,
                ResourceLocation.fromNamespaceAndPath(CobbleSafari.MOD_ID, "lost_item_classic"),
                new LostItemBlockItem(LOST_ITEM, new Item.Properties(), LostItemSkin.CLASSIC));
        LOST_ITEM_BURIED_ITEM = Registry.register(BuiltInRegistries.ITEM,
                ResourceLocation.fromNamespaceAndPath(CobbleSafari.MOD_ID, "lost_item_buried"),
                new LostItemBlockItem(LOST_ITEM, new Item.Properties(), LostItemSkin.BURIED));
        LOST_ITEM_SHINE_ITEM = Registry.register(BuiltInRegistries.ITEM,
                ResourceLocation.fromNamespaceAndPath(CobbleSafari.MOD_ID, "lost_item_shine"),
                new LostItemBlockItem(LOST_ITEM, new Item.Properties(), LostItemSkin.SHINE));
        LOST_ITEM_RUBBLES_ITEM = Registry.register(BuiltInRegistries.ITEM,
                ResourceLocation.fromNamespaceAndPath(CobbleSafari.MOD_ID, "lost_item"),
                new LostItemBlockItem(LOST_ITEM, new Item.Properties(), LostItemSkin.RUBBLES));
        LOST_ITEM_FLOATING_ITEM = Registry.register(BuiltInRegistries.ITEM,
                ResourceLocation.fromNamespaceAndPath(CobbleSafari.MOD_ID, "lost_item_floating"),
                new LostItemBlockItem(LOST_ITEM, new Item.Properties(), LostItemSkin.FLOATING));

        Registry.register(BuiltInRegistries.ITEM,
                ResourceLocation.fromNamespaceAndPath(CobbleSafari.MOD_ID, "incubator"),
                new IncubatorBlockItem(INCUBATOR, new Item.Properties()));

        Registry.register(BuiltInRegistries.ITEM,
                ResourceLocation.fromNamespaceAndPath(CobbleSafari.MOD_ID, "emptyphone"),
                new maxigregrze.cobblesafari.item.EmptyPhoneItem(EMPTYPHONE, new Item.Properties()));

        // Needs a custom BlockItem for the scaffolding-style placement, so it cannot go through
        // registerBlock's plain BlockItem.
        Registry.register(BuiltInRegistries.ITEM,
                ResourceLocation.fromNamespaceAndPath(CobbleSafari.MOD_ID, "belltower_bridge"),
                new BelltowerBridgeBlockItem(BELLTOWER_BRIDGE, new Item.Properties()));

        // Leaf piles compost like pink petals, the vanilla leaf-carpet analogue.
        ComposterBlock.COMPOSTABLES.put(RED_MAPLE_LEAVES_PILE.asItem(), 0.3F);
        ComposterBlock.COMPOSTABLES.put(ORANGE_MAPLE_LEAVES_PILE.asItem(), 0.3F);
        ComposterBlock.COMPOSTABLES.put(YELLOW_MAPLE_LEAVES_PILE.asItem(), 0.3F);
    }
}
