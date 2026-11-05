package maxigregrze.cobblesafari.init;

import maxigregrze.cobblesafari.CobbleSafari;
import maxigregrze.cobblesafari.dungeon.hyperspace.obstacle.ShardClusterSettings;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class ModCreativeTabs {

    private ModCreativeTabs() {}

    public static final ResourceKey<CreativeModeTab> CREATIVE_UTILITIES_KEY = ResourceKey.create(
            BuiltInRegistries.CREATIVE_MODE_TAB.key(),
            ResourceLocation.fromNamespaceAndPath(CobbleSafari.MOD_ID, "creative_utilities"));
    public static final ResourceKey<CreativeModeTab> ITEMS_KEY = ResourceKey.create(
            BuiltInRegistries.CREATIVE_MODE_TAB.key(),
            ResourceLocation.fromNamespaceAndPath(CobbleSafari.MOD_ID, "items"));
    public static final ResourceKey<CreativeModeTab> UTILITY_BLOCKS_KEY = ResourceKey.create(
            BuiltInRegistries.CREATIVE_MODE_TAB.key(),
            ResourceLocation.fromNamespaceAndPath(CobbleSafari.MOD_ID, "utility_blocks"));
    public static final ResourceKey<CreativeModeTab> DECORATIVE_BLOCKS_KEY = ResourceKey.create(
            BuiltInRegistries.CREATIVE_MODE_TAB.key(),
            ResourceLocation.fromNamespaceAndPath(CobbleSafari.MOD_ID, "decorative_blocks"));

    public static final CreativeModeTab CREATIVE_UTILITIES_TAB = CreativeModeTab.builder(CreativeModeTab.Row.TOP, 0)
            .title(Component.translatable("itemGroup.cobblesafari.creative_utilities"))
            .icon(() -> new ItemStack(ModBlocks.PORTAL_SPAWNER_ITEM))
            .displayItems((params, output) -> {
                output.accept(ModBlocks.CREATIVE_STATUE);
                output.accept(ModBlocks.VOID_BLOCK);
                output.accept(ModBlocks.LIQUID_BARRIER);
                output.accept(ModBlocks.HOOPA_RING_PORTAL);
                // The Portal Spawner replaces the creative portal here (action plan 188, S1); the
                // creative portal stays registered for existing worlds.
                output.accept(ModBlocks.PORTAL_SPAWNER_ITEM);
                // Ultra Wormhole (action plan 183). The device and the spawn anchor are structure
                // authoring tools; the exit portal is decorative when placed by hand.
                output.accept(ModBlocks.ULTRA_ENTRANCE_PORTAL);
                output.accept(ModBlocks.ULTRA_WORMHOLE);
                output.accept(ModBlocks.ULTRA_SPAWN_ANCHOR);
                output.accept(ModItems.TICKET_DUNGEON);
                output.accept(ModItems.TICKET_SAFARI);
                output.accept(ModItems.TICKET_WONDERTRADE);
                output.accept(ModItems.TICKET_GTS);
                output.accept(ModBlocks.LOST_NOTES);
                output.accept(ModBlocks.LOST_ITEM_RUBBLES_ITEM);
                output.accept(ModBlocks.LOST_ITEM_CLASSIC_ITEM);
                output.accept(ModBlocks.LOST_ITEM_BURIED_ITEM);
                output.accept(ModBlocks.LOST_ITEM_FLOATING_ITEM);
                output.accept(ModBlocks.LOST_ITEM_SHINE_ITEM);
                output.accept(ModBlocks.OBSTACLE_BOULDER);
                output.accept(ModBlocks.OBSTACLE_BRAMBLES);
                output.accept(ModBlocks.OBSTACLE_SLUDGE);
                output.accept(ModBlocks.OBSTACLE_SHARDCLUSTER);
                output.accept(ModItems.LOST_ITEM_TEMPLATE);
                output.accept(ModItems.EGG_CREATIVE);
                output.accept(ModBlocks.AUSPICIOUS_POKEBALL);
                output.accept(ModBlocks.AUSPICIOUS_POKEBALL_SMALL);
                output.accept(ModBlocks.AUSPICIOUS_POKEBALL_GOLD);
                output.accept(ModBlocks.TELEPORT_PAD);
                output.accept(ModItems.TINKHAMMER);
                output.accept(ModBlocks.CSBOSS_TRIGGER);
                output.accept(ModBlocks.CSBOSS_MIMIC_BLOCK);
                output.accept(ModBlocks.CSBOSS_PLATFORM);
                output.accept(ModBlocks.BALM_DISPENSER);
                output.accept(ModBlocks.BALM_DISPENSER_DISTORTION);
                output.accept(ModBlocks.DISTORTION_STONEBRICKS_DOOR);
                output.accept(ModBlocks.DISTORTION_PORTAL);
                output.accept(ModBlocks.GIRATINA_CORE);
                output.accept(ModBlocks.VANISHING_DISTORTION_FLOWER);
                output.accept(ModBlocks.APPEARING_DISTORTION_FLOWER);
                output.accept(ModItems.FLAG_CREATIVE);
                output.accept(ModBlocks.UNDERGROUND_PC);
                output.accept(ModBlocks.UNDERGROUND_DIGSITE);
                output.accept(ModBlocks.UNION_ROOM_EXIT_TELEPORTER);
                output.accept(ModBlocks.LIGHTNINGSPOT);
                output.accept(ModItems.ROTOM_APP_UNLOCK_ALL);
                output.accept(ModItems.ROTOM_SKIN_UNLOCK_ALL);
            })
            .build();

    public static final CreativeModeTab ITEMS_TAB = CreativeModeTab.builder(CreativeModeTab.Row.TOP, 1)
            .title(Component.translatable("itemGroup.cobblesafari.items"))
            .icon(() -> new ItemStack(ModItems.ROTOM_PHONE))
            .displayItems((params, output) -> {
                // Rotom
                output.accept(ModItems.ROTOM_PHONE);
                // Rotie Earpiece variant only makes sense (and is only craftable) with Accessories.
                boolean accessories = maxigregrze.cobblesafari.platform.Services.PLATFORM.isModLoaded("accessories");
                if (accessories) {
                    output.accept(ModItems.ROTOM_EARPIECE);
                }
                output.accept(ModBlocks.EMPTYPHONE);
                if (accessories) {
                    output.accept(ModItems.EMPTY_EARPIECE);
                }
                output.accept(ModItems.ROTOM_APP_UNLOCK_GTS);
                output.accept(ModItems.ROTOM_APP_UNLOCK_WONDER);
                output.accept(ModItems.ROTOM_APP_UNLOCK_UNION);
                output.accept(ModItems.ROTOM_APP_UNLOCK_SKIN);
                output.accept(ModItems.ROTOM_APP_UNLOCK_SETTINGS);
                // One dynamic skin disc per disc-obtainable bundled skin (blank disc never shown).
                for (String skinId : ModItems.SKIN_UNLOCK_TARGETS) {
                    ItemStack disc = new ItemStack(ModItems.ROTOM_SKIN_UNLOCK);
                    disc.set(ModComponents.SKIN_UNLOCK_TARGET, skinId);
                    output.accept(disc);
                }
                output.accept(ModItems.TICKET_WONDERTRADE);
                output.accept(ModItems.TICKET_GTS);
                // Safari
                output.accept(ModItems.TINKAGEAR);
                output.accept(ModItems.MUD_BALL);
                output.accept(ModItems.BAIT);
                output.accept(ModItems.WILD_EGG_BASE);
                ModItems.WILD_EGGS.values().forEach(output::accept);
                output.accept(ModItems.SHINY_INCENSE);
                output.accept(ModItems.SUPER_SHINY_INCENSE);
                output.accept(ModItems.ULTRA_SHINY_INCENSE);
                output.accept(ModItems.REPEL);
                output.accept(ModItems.PERFUME_UNCOMMON);
                output.accept(ModItems.PERFUME_RARE);
                output.accept(ModItems.PERFUME_ULTRARARE);
                // Boss balms
                output.accept(ModItems.BALM);
                output.accept(ModItems.BALM_DISTORTION);
                // Hoopa portal (no dungeon of its own)
                output.accept(ModItems.INGREDIENT_DUNGEON_PORTAL);
                output.accept(ModItems.DONUT_DUNGEON_PORTAL);
                // Underground
                output.accept(ModItems.INGREDIENT_DUNGEON_UNDERGROUND);
                output.accept(ModItems.DONUT_DUNGEON_UNDERGROUND);
                output.accept(ModItems.HEART_SCALE);
                output.accept(ModItems.STAR_PIECE);
                output.accept(ModItems.SPHERE_BLUE_S);
                output.accept(ModItems.SPHERE_BLUE_L);
                output.accept(ModItems.SPHERE_RED_S);
                output.accept(ModItems.SPHERE_RED_L);
                output.accept(ModItems.SPHERE_GREEN_S);
                output.accept(ModItems.SPHERE_GREEN_L);
                output.accept(ModItems.SPHERE_PALE_S);
                output.accept(ModItems.SPHERE_PALE_L);
                output.accept(ModItems.SPHERE_PRISM_S);
                output.accept(ModItems.SPHERE_PRISM_L);
                output.accept(ModItems.FLAG_REGULAR);
                output.accept(ModItems.FLAG_BRONZE);
                output.accept(ModItems.FLAG_SILVER);
                output.accept(ModItems.FLAG_GOLD);
                output.accept(ModItems.FLAG_PLATINUM);
                output.accept(ModItems.FOSSIL_RANDOM);
                output.accept(ModItems.FOSSIL_PERFECT);
                output.accept(ModItems.FOSSIL_IV_MAX);
                output.accept(ModItems.FOSSIL_HIDDEN_ABILITY);
                output.accept(ModItems.FOSSIL_SHINY);
                output.accept(ModItems.LUCKY_MINING_HELMET);
                // Distortion
                output.accept(ModItems.INGREDIENT_DUNGEON_DISTORTION);
                output.accept(ModItems.DONUT_DUNGEON_DISTORTION);
                output.accept(ModItems.REDCHAIN_RANDOM_BALL);
                output.accept(ModItems.REDCHAIN_RANDOM_EV);
                output.accept(ModItems.REDCHAIN_RANDOM_GENDER);
                output.accept(ModItems.REDCHAIN_RANDOM_IV);
                output.accept(ModItems.REDCHAIN_RANDOM_LEVEL);
                output.accept(ModItems.REDCHAIN_RANDOM_SHINY);
                output.accept(ModItems.REDCHAIN_FRAGMENT);
                output.accept(ModItems.RED_CHAIN_CORE);
                output.accept(ModItems.RED_CHAIN);
                // Belltower
                output.accept(ModItems.INGREDIENT_DUNGEON_JUMP);
                output.accept(ModItems.DONUT_DUNGEON_JUMP);
                output.accept(ModItems.RAINBOW_FEATHER);
                output.accept(ModItems.HOOH_ASHES);
                // Hyperspace
                output.accept(ModItems.INGREDIENT_DUNGEON_PARIS);
                output.accept(ModItems.DONUT_DUNGEON_PARIS);
                output.accept(ModItems.HYPERBERRY_ENIGMA);
                output.accept(ModItems.HYPERBERRY_TAMATO);
                output.accept(ModItems.HYPERBERRY_GREPA);
                output.accept(ModItems.HYPERBERRY_HONDEW);
                output.accept(ModItems.HYPERBERRY_QUALOT);
                output.accept(ModItems.HYPERBERRY_KELPSY);
                output.accept(ModItems.HYPERBERRY_POMEG);
                output.accept(ModItems.HYPERBERRY_SALAC);
                output.accept(ModItems.HYPERBERRY_APICOT);
                output.accept(ModItems.HYPERBERRY_PETAYA);
                output.accept(ModItems.HYPERBERRY_GANLON);
                output.accept(ModItems.HYPERBERRY_LIECHI);
                output.accept(ModItems.HYPERBERRY_STARF);
                output.accept(ModItems.HYPERBERRY_LANSAT);
                output.accept(ModItems.DONUT_MIX);
                output.accept(ModItems.BUTTER_LUMINOSIAN);
                output.accept(ModItems.BUTTER_GREAT);
                output.accept(ModItems.BUTTER_AMAZING);
                output.accept(ModItems.BUTTER_SUPREME);
                output.accept(ModItems.BUTTER_HYPERSPACE);
                output.accept(ModItems.DONUT);
                output.accept(ModItems.DONUT_RANDOM);
                for (Item item : ModItems.DONUT_RANDOMS.values()) {
                    output.accept(item);
                }
                // Mega shards only drop from shard clusters: hidden when the server disables them.
                if (ShardClusterSettings.clientEnabled()) {
                    output.accept(ModItems.MEGASHARD);
                }
                output.accept(ModItems.HYPERSPACE_BOAT);
                output.accept(ModItems.HYPERSPACE_CHEST_BOAT);
                // Ultra Space
                output.accept(ModItems.INGREDIENT_DUNGEON_ULTRASPACE);
                output.accept(ModItems.DONUT_DUNGEON_ULTRASPACE);
                output.accept(ModItems.POIPOLE_ARROW);
                output.accept(ModItems.BLACEPHALON_BOMB);
                output.accept(ModItems.XURKITREE_BOMB);
                output.accept(ModItems.CELESTEELA_CANON);
                output.accept(ModItems.KARTANA_CANON);
                output.accept(ModItems.STAKATAKA_SHIELD);
                output.accept(ModItems.NIHILEGO_HAT);
                output.accept(ModItems.RECON_ARMOR_HELMET);
                output.accept(ModItems.RECON_ARMOR_CHESTPLATE);
                output.accept(ModItems.RECON_ARMOR_LEGGINGS);
                output.accept(ModItems.RECON_ARMOR_BOOTS);
                output.accept(ModItems.GLUTON_ARMOR_HELMET);
                output.accept(ModItems.GLUTON_ARMOR_CHESTPLATE);
                output.accept(ModItems.GLUTON_ARMOR_LEGGINGS);
                output.accept(ModItems.GLUTON_ARMOR_BOOTS);
                output.accept(ModItems.BUZZWOLE_SEEDS);
                output.accept(ModItems.BUZZWOLE_FRUIT);
                output.accept(ModBlocks.BUZZWOLE_PLANT_GROWN);
                output.accept(ModItems.PHEROMOSA_SEEDS);
                output.accept(ModItems.PHEROMOSA_FRUIT);
                output.accept(ModBlocks.PHEROMOSA_PLANT_GROWN);
            })
            .build();

    public static final CreativeModeTab UTILITY_BLOCKS_TAB = CreativeModeTab.builder(CreativeModeTab.Row.TOP, 2)
            .title(Component.translatable("itemGroup.cobblesafari.utility_blocks"))
            .icon(() -> new ItemStack(ModBlocks.SAFARI_EGG_NEST))
            .displayItems((params, output) -> {
                output.accept(ModBlocks.SAFARI_TELEPORTER);
                output.accept(ModBlocks.ONLINE_FEATURE_PC_UNION);
                output.accept(ModBlocks.ONLINE_FEATURE_PC_GTS);
                output.accept(ModBlocks.ONLINE_FEATURE_PC_WONDER);
                output.accept(ModBlocks.INCUBATOR);
                output.accept(ModBlocks.SECRETBASE_PC);
                output.accept(ModBlocks.SURVIVAL_TELEPORT_PAD);
                output.accept(ModBlocks.SAFARI_EGG_NEST);
                output.accept(ModBlocks.WHIRLWIND);
                output.accept(ModBlocks.BELLTOWER_TRELLIS);
                output.accept(ModBlocks.BELLTOWER_RAMP);
                output.accept(ModBlocks.POKEMON_STATUE);
                output.accept(ModBlocks.MUD_PILE);
                output.accept(ModBlocks.SLUDGE_PILE);
                output.accept(ModBlocks.VOLCANIC_CRATER);
                output.accept(ModBlocks.HOT_GEYSER);
                output.accept(ModBlocks.DRACONIC_CRATER);
                output.accept(ModBlocks.TRAP_DARKNESS);
                output.accept(ModBlocks.TRAP_DARKNESS_HARD);
                output.accept(ModBlocks.TRAP_EXPLOSION);
                output.accept(ModBlocks.TRAP_EXPLOSION_HARD);
                output.accept(ModBlocks.TRAP_FART);
                output.accept(ModBlocks.TRAP_FART_HARD);
                output.accept(ModBlocks.TRAP_FIRE);
                output.accept(ModBlocks.TRAP_FIRE_HARD);
                output.accept(ModBlocks.TRAP_GRAVITY);
                output.accept(ModBlocks.TRAP_GRAVITY_HARD);
                output.accept(ModBlocks.TRAP_MOVE);
                output.accept(ModBlocks.TRAP_MOVE_HARD);
                output.accept(ModBlocks.TRAP_ROCK);
                output.accept(ModBlocks.TRAP_ROCK_HARD);
                output.accept(ModBlocks.TRAP_SLOW);
                output.accept(ModBlocks.TRAP_SLOW_HARD);
                output.accept(ModBlocks.TRAP_TELEPORT);
                output.accept(ModBlocks.TRAP_TELEPORT_HARD);
                output.accept(ModBlocks.TRAP_WIND);
                output.accept(ModBlocks.TRAP_WIND_HARD);
            })
            .build();

    public static final CreativeModeTab DECORATIVE_BLOCKS_TAB = CreativeModeTab.builder(CreativeModeTab.Row.TOP, 3)
            .title(Component.translatable("itemGroup.cobblesafari.decorative_blocks"))
            .icon(() -> new ItemStack(ModBlocks.PIKACHU_STATUE))
            .displayItems((params, output) -> {
                // Safari decor
                output.accept(ModBlocks.MAGNETIC_CRYSTAL);
                output.accept(ModBlocks.MAGNETIC_CLUSTER);
                output.accept(ModBlocks.RUSTED_IRON_BLOCK);
                output.accept(ModBlocks.COMPACTED_TRASH_BLOCK);
                output.accept(ModBlocks.RUST_CLUMP);
                output.accept(ModBlocks.ICICLE);
                output.accept(ModBlocks.AIR_KELP);
                output.accept(ModBlocks.AIR_TUBE_CORAL_FAN);
                output.accept(ModBlocks.AIR_BRAIN_CORAL_FAN);
                output.accept(ModBlocks.AIR_BUBBLE_CORAL_FAN);
                output.accept(ModBlocks.AIR_FIRE_CORAL_FAN);
                output.accept(ModBlocks.AIR_HORN_CORAL_FAN);
                output.accept(ModBlocks.AIR_TUBE_CORAL);
                output.accept(ModBlocks.AIR_BRAIN_CORAL);
                output.accept(ModBlocks.AIR_BUBBLE_CORAL);
                output.accept(ModBlocks.AIR_FIRE_CORAL);
                output.accept(ModBlocks.AIR_HORN_CORAL);
                output.accept(ModBlocks.TINKAGEAR_BLOCK);
                output.accept(ModBlocks.PUNCHINGBAG);
                output.accept(ModBlocks.KARATE_MANNEQUIN);
                output.accept(ModBlocks.TOMBSTONE);
                output.accept(ModBlocks.TOMBSTONE_SMALL);
                // Underground building
                output.accept(ModBlocks.UNDERGROUND_SMOOTH_STONE);
                output.accept(ModBlocks.UNDERGROUND_STONE);
                output.accept(ModBlocks.UNDERGROUND_STONE_TRANSITION);
                output.accept(ModBlocks.UNDERGROUND_HARDSTONE);
                output.accept(ModBlocks.UNDERGROUND_HARDSTONE_STAIRS);
                output.accept(ModBlocks.UNDERGROUND_POLISHED_HARDSTONE);
                output.accept(ModBlocks.UNDERGROUND_STONEBRICKS);
                output.accept(ModBlocks.UNDERGROUND_CRACKED_STONEBRICKS);
                output.accept(ModBlocks.UNDERGROUND_TIMBER_VERTICAL_SMALL);
                output.accept(ModBlocks.UNDERGROUND_TIMBER_VERTICAL_LARGE);
                output.accept(ModBlocks.UNDERGROUND_TIMBER_VERTICAL_LARGE_LIGHT);
                output.accept(ModBlocks.UNDERGROUND_TIMBER_HORIZONTAL);
                output.accept(ModBlocks.UNDERGROUND_TIMBER_CORNER_HORIZONTAL);
                output.accept(ModBlocks.UNDERGROUND_TIMBER_CORNER_VERTICAL);
                output.accept(ModBlocks.UNDERGROUND_TIMBER_CORNER_VERTICAL_SMALL);
                output.accept(ModBlocks.UNDERGROUND_SECRET);
                output.accept(ModBlocks.UNDERGROUND_BOULDER);
                for (String type : ModBlocks.SPHERE_BLOCKS.keySet()) {
                    output.accept(ModBlocks.SPHERE_BLOCKS.get(type));
                    output.accept(ModBlocks.SPHERE_SLABS.get(type));
                    output.accept(ModBlocks.SPHERE_STAIRS.get(type));
                }
                // Distortion rock-block family
                output.accept(ModBlocks.DISTORTION_ROCK_BLOCK);
                output.accept(ModBlocks.DISTORTION_ROCK_BLOCK_STONEBRICKS);
                output.accept(ModBlocks.DISTORTION_ROCK_BLOCK_STONEBRICKS_STAIRS);
                output.accept(ModBlocks.DISTORTION_ROCK_BLOCK_STONEBRICKS_SLAB);
                output.accept(ModBlocks.DISTORTION_ROCK_BLOCK_CHISELED);
                output.accept(ModBlocks.DISTORTION_ROCK_BLOCK_CRACKED);
                // Distortion terrain
                output.accept(ModBlocks.DISTORTION_ROCK);
                output.accept(ModBlocks.DISTORTION_STONE);
                output.accept(ModBlocks.DISTORTION_STONE_BRICKS);
                output.accept(ModBlocks.DISTORTION_STONE_BRICKS_RUNE);
                output.accept(ModBlocks.DISTORTION_STONEBRICKS_RUBBLE);
                output.accept(ModBlocks.DISTORTION_STONE_BRICKS_STAIRS);
                output.accept(ModBlocks.DISTORTION_STONE_BRICKS_SLAB);
                output.accept(ModBlocks.DISTORTION_STONE_BRICKS_CRACKED);
                output.accept(ModBlocks.DISTORTION_ROCK_VERTICAL);
                output.accept(ModBlocks.DISTORTION_ROCK_UPSIDEDOWN);
                output.accept(ModBlocks.DISTORTION_ROCK_DEEP);
                output.accept(ModBlocks.DISTORTION_ROCK_DEEP_VERTICAL);
                output.accept(ModBlocks.DISTORTION_ROCK_DEEP_UPSIDEDOWN);
                output.accept(ModBlocks.DISTORTION_ROCK_FLAT);
                output.accept(ModBlocks.DISTORTION_ROCK_FLAT_VERTICAL);
                output.accept(ModBlocks.DISTORTION_ROCK_FLAT_UPSIDEDOWN);
                output.accept(ModBlocks.DISTORTION_ROCK_FLOATING);
                output.accept(ModBlocks.DISTORTION_BOULDER);
                output.accept(ModBlocks.SUSPICIOUS_DISTORTION_ROCK);
                output.accept(ModBlocks.DISTORTION_WEED);
                output.accept(ModBlocks.DISTORTION_WEED_SPAWN);
                output.accept(ModBlocks.DISTORTION_FLOWER);
                output.accept(ModBlocks.DISTORTION_FLOWER_CARPET);
                // Belltower construction set (plan 170), in build order
                output.accept(ModBlocks.BELLTOWER_BEAM);
                output.accept(ModBlocks.BELLTOWER_ROD);
                output.accept(ModBlocks.BELLTOWER_ROOFTILES);
                output.accept(ModBlocks.BELLTOWER_TOPPER);
                output.accept(ModBlocks.BELLTOWER_BELL);
                output.accept(ModBlocks.BELLTOWER_LADDER);
                output.accept(ModBlocks.BELLTOWER_BRIDGE);
                // Maple trees (Belltower entrance)
                output.accept(ModBlocks.RED_MAPLE_LEAVES);
                output.accept(ModBlocks.RED_MAPLE_SAPLING);
                output.accept(ModBlocks.RED_MAPLE_LEAVES_PILE);
                output.accept(ModBlocks.ORANGE_MAPLE_LEAVES);
                output.accept(ModBlocks.ORANGE_MAPLE_SAPLING);
                output.accept(ModBlocks.ORANGE_MAPLE_LEAVES_PILE);
                output.accept(ModBlocks.YELLOW_MAPLE_LEAVES);
                output.accept(ModBlocks.YELLOW_MAPLE_SAPLING);
                output.accept(ModBlocks.YELLOW_MAPLE_LEAVES_PILE);
                // Hyperspace Lumiose
                output.accept(ModBlocks.HYPERSPACE_PILLAR_1);
                output.accept(ModBlocks.HYPERSPACE_PILLAR_2);
                output.accept(ModBlocks.HYPERSPACE_FLOOR);
                output.accept(ModBlocks.HYPERSPACE_FLOOR_STAIRS);
                output.accept(ModBlocks.HYPERSPACE_FLOOR_SLAB);
                output.accept(ModBlocks.HYPERSPACE_FLOOR_PLAIN);
                output.accept(ModBlocks.HYPERSPACE_FLOOR_PLAIN_STAIRS);
                output.accept(ModBlocks.HYPERSPACE_FLOOR_PLAIN_SLAB);
                output.accept(ModBlocks.HYPERSPACE_ROAD);
                output.accept(ModBlocks.HYPERSPACE_ROAD_STAIRS);
                output.accept(ModBlocks.HYPERSPACE_ROAD_SLAB);
                output.accept(ModBlocks.HYPERSPACE_ROAD_PLAIN);
                output.accept(ModBlocks.HYPERSPACE_ROAD_PLAIN_STAIRS);
                output.accept(ModBlocks.HYPERSPACE_ROAD_PLAIN_SLAB);
                output.accept(ModBlocks.HYPERSPACE_MANHOLE);
                output.accept(ModBlocks.HYPERSPACE_WALL);
                output.accept(ModBlocks.HYPERSPACE_WALL_PLAIN);
                output.accept(ModBlocks.HYPERSPACE_WALL_BOTTOM);
                output.accept(ModBlocks.HYPERSPACE_WALL_BOTTOM_GRATE);
                output.accept(ModBlocks.HYPERSPACE_WALL_BRICKS);
                output.accept(ModBlocks.HYPERSPACE_CHAMFER);
                output.accept(ModBlocks.HYPERSPACE_WINDOW);
                output.accept(ModBlocks.HYPERSPACE_BRICK_WINDOW);
                output.accept(ModBlocks.HYPERSPACE_BRICK2_WINDOW);
                output.accept(ModBlocks.HYPERSPACE_PLAIN_WINDOW);
                output.accept(ModBlocks.HYPERSPACE_WINDOW_TOPPER);
                output.accept(ModBlocks.HYPERSPACE_CANOPY_STAIRS);
                output.accept(ModBlocks.HYPERSPACE_CANOPY_SLAB);
                output.accept(ModBlocks.HYPERSPACE_BRICK_STAIRS);
                // Roof tiles, ridges, coverings, slab roof (plan 194)
                output.accept(ModBlocks.HYPERSPACE_TILE);
                output.accept(ModBlocks.HYPERSPACE_TILE_STAIRS);
                output.accept(ModBlocks.HYPERSPACE_TILE_SLAB);
                output.accept(ModBlocks.HYPERSPACE_FLOOR_RIDGE);
                output.accept(ModBlocks.HYPERSPACE_WALL_RIDGE);
                output.accept(ModBlocks.HYPERSPACE_WALL_PLAIN_RIDGE);
                output.accept(ModBlocks.HYPERSPACE_WALL_BRICKS_RIDGE);
                output.accept(ModBlocks.HYPERSPACE_WALL_BOTTOM_RIDGE);
                output.accept(ModBlocks.HYPERSPACE_CANOPY_RIDGE);
                output.accept(ModBlocks.HYPERSPACE_TILE_RIDGE);
                output.accept(ModBlocks.HYPERSPACE_ROAD_COVERING);
                output.accept(ModBlocks.HYPERSPACE_WALL_COVERING);
                output.accept(ModBlocks.HYPERSPACE_WALL_BRICKS_COVERING);
                output.accept(ModBlocks.HYPERSPACE_FLOOR_COVERING);
                output.accept(ModBlocks.HYPERSPACE_FLOOR_PLAIN_COVERING);
                output.accept(ModBlocks.HYPERSPACE_TILE_COVERING);
                output.accept(ModBlocks.HYPERSPACE_SLAB_ROOF);
                output.accept(ModBlocks.HYPERSPACE_CHIMNEY);
                output.accept(ModBlocks.HYPERSPACE_WALL_BRICKS_WALL);
                output.accept(ModBlocks.HYPERSPACE_WALL_BOTTOM_WALL);
                output.accept(ModBlocks.HYPERSPACE_PLANTER);
                output.accept(ModBlocks.HYPERSPACE_FOUNTAIN);

                // Kalos family (plan 163) - mirrors the hyperspace structural blocks above.
                // Same display names on purpose; the texture is what tells them apart.
                output.accept(ModBlocks.KALOS_PILLAR_1);
                output.accept(ModBlocks.KALOS_PILLAR_2);
                output.accept(ModBlocks.KALOS_FLOOR);
                output.accept(ModBlocks.KALOS_FLOOR_STAIRS);
                output.accept(ModBlocks.KALOS_FLOOR_SLAB);
                output.accept(ModBlocks.KALOS_FLOOR_PLAIN);
                output.accept(ModBlocks.KALOS_FLOOR_PLAIN_STAIRS);
                output.accept(ModBlocks.KALOS_FLOOR_PLAIN_SLAB);
                output.accept(ModBlocks.KALOS_ROAD);
                output.accept(ModBlocks.KALOS_ROAD_STAIRS);
                output.accept(ModBlocks.KALOS_ROAD_SLAB);
                output.accept(ModBlocks.KALOS_ROAD_PLAIN);
                output.accept(ModBlocks.KALOS_ROAD_PLAIN_STAIRS);
                output.accept(ModBlocks.KALOS_ROAD_PLAIN_SLAB);
                output.accept(ModBlocks.KALOS_MANHOLE);
                output.accept(ModBlocks.KALOS_WALL);
                output.accept(ModBlocks.KALOS_WALL_PLAIN);
                output.accept(ModBlocks.KALOS_WALL_BOTTOM);
                output.accept(ModBlocks.KALOS_WALL_BOTTOM_GRATE);
                output.accept(ModBlocks.KALOS_WALL_BRICKS);
                output.accept(ModBlocks.KALOS_CHAMFER);
                output.accept(ModBlocks.KALOS_WINDOW_TOPPER);
                output.accept(ModBlocks.KALOS_CANOPY_STAIRS);
                output.accept(ModBlocks.KALOS_CANOPY_SLAB);
                output.accept(ModBlocks.KALOS_BRICK_STAIRS);
                output.accept(ModBlocks.KALOS_WINDOW);
                output.accept(ModBlocks.KALOS_BRICK_WINDOW);
                output.accept(ModBlocks.KALOS_BRICK2_WINDOW);
                output.accept(ModBlocks.KALOS_PLAIN_WINDOW);
                output.accept(ModBlocks.KALOS_WINDOW_TRANS);
                output.accept(ModBlocks.KALOS_BRICK_WINDOW_TRANS);
                output.accept(ModBlocks.KALOS_BRICK2_WINDOW_TRANS);
                output.accept(ModBlocks.KALOS_PLAIN_WINDOW_TRANS);
                output.accept(ModBlocks.KALOS_CANOPY_STAIRS_TRANS);
                output.accept(ModBlocks.KALOS_CANOPY_SLAB_TRANS);
                output.accept(ModBlocks.KALOS_WINDOW_TOPPER_TRANS);
                output.accept(ModBlocks.KALOS_TILE);
                output.accept(ModBlocks.KALOS_TILE_STAIRS);
                output.accept(ModBlocks.KALOS_TILE_SLAB);
                output.accept(ModBlocks.KALOS_FLOOR_RIDGE);
                output.accept(ModBlocks.KALOS_WALL_RIDGE);
                output.accept(ModBlocks.KALOS_WALL_PLAIN_RIDGE);
                output.accept(ModBlocks.KALOS_WALL_BRICKS_RIDGE);
                output.accept(ModBlocks.KALOS_WALL_BOTTOM_RIDGE);
                output.accept(ModBlocks.KALOS_CANOPY_RIDGE);
                output.accept(ModBlocks.KALOS_TILE_RIDGE);
                output.accept(ModBlocks.KALOS_ROAD_COVERING);
                output.accept(ModBlocks.KALOS_WALL_COVERING);
                output.accept(ModBlocks.KALOS_WALL_BRICKS_COVERING);
                output.accept(ModBlocks.KALOS_FLOOR_COVERING);
                output.accept(ModBlocks.KALOS_FLOOR_PLAIN_COVERING);
                output.accept(ModBlocks.KALOS_TILE_COVERING);
                output.accept(ModBlocks.KALOS_SLAB_ROOF);
                output.accept(ModBlocks.KALOS_CHIMNEY);
                output.accept(ModBlocks.KALOS_WALL_BRICKS_WALL);
                output.accept(ModBlocks.KALOS_WALL_BOTTOM_WALL);
                output.accept(ModBlocks.KALOS_PLANTER);
                output.accept(ModBlocks.KALOS_FOUNTAIN);
                output.accept(ModBlocks.HYPERSPACE_BARRIER);
                output.accept(ModBlocks.HYPERSPACE_CONE);
                output.accept(ModBlocks.HYPERSPACE_FLAG_SMALL);
                output.accept(ModBlocks.HYPERSPACE_IRONRAILS);
                output.accept(ModBlocks.HYPERSPACE_SCAFFOLDING_PLATFORM);
                output.accept(ModBlocks.HYPERSPACE_SCAFFOLDING);
                output.accept(ModBlocks.HYPERSPACE_PLATFORM);
                output.accept(ModBlocks.HYPERSPACE_SHUTTERS);
                output.accept(ModBlocks.HYPERSPACE_SLAB);
                output.accept(ModBlocks.HYPERSPACE_DOOR);
                output.accept(ModBlocks.HYPERSPACE_FLAG_LARGE);
                output.accept(ModBlocks.HYPERSPACE_LAMPPOST);
                output.accept(ModBlocks.HYPERSPACE_FLOWERPOT);
                output.accept(ModBlocks.HYPERSPACE_LADDER);
                output.accept(ModBlocks.HYPERSPACE_RAMP);
                output.accept(ModBlocks.HYPERSPACE_SCAFFOLDING_STAIRS);
                output.accept(ModBlocks.HYPERSPACE_TRASHCAN);
                output.accept(ModBlocks.HYPERSPACE_CHAIR);
                output.accept(ModBlocks.HYPERSPACE_TABLE);
                output.accept(ModBlocks.HYPERSPACE_HANDRAIL);
                output.accept(ModBlocks.HYPERSPACE_FENCE);
                output.accept(ModBlocks.HYPERSPACE_BENCH);
                output.accept(ModBlocks.HYPERSPACE_POTTEDPLANT);
                output.accept(ModBlocks.HYPERSPACE_POSTERS);
                // Nature blocks (plan 140)
                output.accept(ModBlocks.HYPERSPACE_LOG);
                output.accept(ModBlocks.HYPERSPACE_LEAVES);
                output.accept(ModBlocks.HYPERSPACE_SAPLING);
                output.accept(ModBlocks.HYPERSPACE_SAPLING_FLOWERED);
                output.accept(ModBlocks.HYPERSPACE_BUSH);
                output.accept(ModBlocks.HYPERSPACE_BUSH_FLOWERED);
                output.accept(ModBlocks.HYPERSPACE_BUSH_CUBE);
                output.accept(ModBlocks.HYPERSPACE_BUSH_CONE);
                output.accept(ModBlocks.HYPERSPACE_FLOWERS);
                output.accept(ModBlocks.HYPERSPACE_SCAFFOLDING_TUBE);
                output.accept(ModBlocks.HYPERSPACE_CRATE);
                // Wood blocks (plan 140 § 15)
                output.accept(ModBlocks.HYPERSPACE_LOG_STRIPPED);
                output.accept(ModBlocks.HYPERSPACE_PLANKS);
                output.accept(ModBlocks.HYPERSPACE_WOOD_STAIRS);
                output.accept(ModBlocks.HYPERSPACE_WOOD_SLAB);
                output.accept(ModBlocks.HYPERSPACE_WOOD_FENCE);
                output.accept(ModBlocks.HYPERSPACE_WOOD_FENCE_GATE);
                output.accept(ModBlocks.HYPERSPACE_WOOD_DOOR);
                output.accept(ModBlocks.HYPERSPACE_WOOD_TRAPDOOR);
                // Wood variants (plan 140 § 16)
                output.accept(ModBlocks.HYPERSPACE_WOOD_BUTTON);
                output.accept(ModBlocks.HYPERSPACE_WOOD_PRESSURE_PLATE);
                output.accept(ModBlocks.HYPERSPACE_SIGN_ITEM);
                output.accept(ModBlocks.HYPERSPACE_HANGING_SIGN_ITEM);
                output.accept(ModBlocks.MEGA_SHARD_BLOCK);
                // Megapolis
                output.accept(ModBlocks.MEGAPOLIS_LIGHT);
                output.accept(ModBlocks.MEGAPOLIS_STAIRS);
                output.accept(ModBlocks.MEGAPOLIS_BARRICADE);
                output.accept(ModBlocks.MEGAPOLIS_WALL);
                output.accept(ModBlocks.MEGAPOLIS_WALL_LARGE);
                output.accept(ModBlocks.MEGAPOLIS_ORNED_WALL);
                output.accept(ModBlocks.MEGAPOLIS_BLOCK);
                output.accept(ModBlocks.MEGAPOLIS_LAMP);
                output.accept(ModBlocks.MEGAPOLIS_ROAD);
                output.accept(ModBlocks.MEGAPOLIS_ROAD_PATTERN);
                output.accept(ModBlocks.MEGAPOLIS_DOOR);
                output.accept(ModBlocks.MEGAPOLIS_DOOR_ALT);
                output.accept(ModBlocks.MEGAPOLIS_BEAM);
                // Ultra Space set (plan 185)
                output.accept(ModBlocks.ULTRASPACE_SAND);
                output.accept(ModBlocks.ULTRASPACE_SAND_PATH);
                output.accept(ModBlocks.ULTRASPACE_SAND_PATTERN);
                output.accept(ModBlocks.ULTRASPACE_SANDSTONE);
                output.accept(ModBlocks.ULTRASPACE_SAND_CRYSTALIZED);
                output.accept(ModBlocks.ULTRASPACE_CRYSTAL);
                output.accept(ModBlocks.ULTRASPACE_CRYSTAL_BLOCK);
                output.accept(ModBlocks.ULTRASPACE_DEEPSTONE);
                output.accept(ModBlocks.ULTRASPACE_DEEPESTSTONE);
                output.accept(ModBlocks.ULTRASPACE_BULB);
                output.accept(ModBlocks.ULTRASPACE_STEM);
                output.accept(ModBlocks.ULTRASPACE_STALAGMITE);
                output.accept(ModBlocks.ULTRASPACE_FLESH);
                output.accept(ModBlocks.ULTRASPACE_BUSH);
                output.accept(ModBlocks.ULTRASPACE_LEAVES);
                output.accept(ModBlocks.ULTRASPACE_BONSAI_STEM);
                output.accept(ModBlocks.ULTRASPACE_BONSAI);
                output.accept(ModBlocks.ULTRASPACE_CABLE);
                output.accept(ModBlocks.ULTRASPACE_CABLE_STRAP);
                output.accept(ModBlocks.ULTRASPACE_CABLE_ZIP);
                output.accept(ModBlocks.ULTRASPACE_CABLE_STAIRS);
                output.accept(ModBlocks.ULTRASPACE_VINES);
                output.accept(ModBlocks.ULTRASPACE_VINES_BLOCK);
                // Ultra Warp Dive props (plan 189)
                output.accept(ModBlocks.ULTRAWARPDIVE_POSITIVE);
                output.accept(ModBlocks.ULTRAWARPDIVE_NEGATIVE);
                output.accept(ModBlocks.ULTRAWARPDIVE_ROCKS);
                // Union room decor + statues
                output.accept(ModBlocks.UNION_ROOM_WALL);
                output.accept(ModBlocks.UNION_ROOM_FLOOR);
                output.accept(ModBlocks.UNION_ROOM_LIGHT);
                output.accept(ModBlocks.UNION_ROOM_LIGHT_LINE);
                output.accept(ModBlocks.UNION_ROOM_PILLAR);
                output.accept(ModBlocks.UNION_ROOM_SCREEN);
                output.accept(ModBlocks.UNION_ROOM_SCREEN_LEFT);
                output.accept(ModBlocks.UNION_ROOM_SCREEN_RIGHT);
                output.accept(ModBlocks.UNION_ROOM_CROWD);
                output.accept(ModBlocks.UNION_ROOM_POKEBALL);
                output.accept(ModBlocks.UNION_ROOM_SPOT);
                output.accept(ModBlocks.UNION_ROOM_GLOBE);
                output.accept(ModBlocks.ONLINE_FEATURE_PC);
                output.accept(ModBlocks.BULBASAUR_STATUE);
                output.accept(ModBlocks.CHARMANDER_STATUE);
                output.accept(ModBlocks.PIKACHU_STATUE);
                output.accept(ModBlocks.SQUIRTLE_STATUE);
                output.accept(ModBlocks.UNION_ROOM_BRICKS_GREEN);
                output.accept(ModBlocks.UNION_ROOM_BRICKS_YELLOW);
                output.accept(ModBlocks.UNION_ROOM_BRICKS_BLUE);
                output.accept(ModBlocks.UNION_ROOM_BRICKS_RED);
                output.accept(ModBlocks.UNION_ROOM_SPOTLIGHT_GREEN);
                output.accept(ModBlocks.UNION_ROOM_SPOTLIGHT_YELLOW);
                output.accept(ModBlocks.UNION_ROOM_SPOTLIGHT_BLUE);
                output.accept(ModBlocks.UNION_ROOM_SPOTLIGHT_RED);
            })
            .build();

    public static void register() {
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, CREATIVE_UTILITIES_KEY, CREATIVE_UTILITIES_TAB);
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, ITEMS_KEY, ITEMS_TAB);
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, UTILITY_BLOCKS_KEY, UTILITY_BLOCKS_TAB);
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, DECORATIVE_BLOCKS_KEY, DECORATIVE_BLOCKS_TAB);
    }
}
