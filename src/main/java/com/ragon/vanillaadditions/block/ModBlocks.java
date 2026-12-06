package com.ragon.vanillaadditions.block;

import com.ragon.vanillaadditions.VanillaAdditions;
import com.ragon.vanillaadditions.block.custom.*;
import com.ragon.vanillaadditions.item.ModItems;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(VanillaAdditions.MOD_ID);


    /* ======================================================= */
    /* LEAD ORE */
    /* ======================================================= */
    public static final DeferredBlock<Block> LEAD_ORE = registerBlock("lead_ore",
            properties -> new DropExperienceBlock(UniformInt.of(3,5), properties.strength(5f)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> DEEPSLATE_LEAD_ORE = registerBlock("deepslate_lead_ore",
            properties -> new DropExperienceBlock(UniformInt.of(3,5), properties.strength(5f)
                    .requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE)));
    public static final DeferredBlock<Block> RAW_LEAD_BLOCK = registerBlock("raw_lead_block",
            properties -> new Block(properties.strength(4f)
                    .requiresCorrectToolForDrops().sound(SoundType.IRON)));



    public static final DeferredBlock<Block> PEDESTAL = registerBlock("pedestal",
            properties -> new PedestalBlock(properties.strength(2F).
                    requiresCorrectToolForDrops().sound(SoundType.SOUL_SAND)));



    public static final DeferredBlock<PizzaBlock> PIZZA =
            BLOCKS.registerBlock(
                    "pizza",
                    PizzaBlock::new,
                    properties -> properties
                            .strength(0.5f)
                            .noOcclusion()
                            .noLootTable()
                            .sound(SoundType.WOOL)
            );


    // ========================================
    // ALLOY FURNACE
    // ========================================

    public static final DeferredBlock<AlloyFurnaceBlock> ALLOY_FURNACE =
            BLOCKS.registerBlock(
                    "alloy_furnace",
                    AlloyFurnaceBlock::new,
                    properties -> properties
                            .strength(3.5f)
                            .requiresCorrectToolForDrops()
                            .sound(SoundType.IRON)
            );










    /* ======================================================= */
    /* BLUE BERRY BUSH                                         */
    /* ======================================================= */

    public static final DeferredBlock<BlueBerryBushBlock> BLUE_BERRY_BUSH =
            BLOCKS.registerBlock(
                    "blue_berry_bush",
                    BlueBerryBushBlock::new,
                    properties -> properties
                            .mapColor(MapColor.PLANT)
                            .randomTicks()
                            .noCollision()
                            .noOcclusion()
                            .sound(SoundType.SWEET_BERRY_BUSH)
                            .pushReaction(PushReaction.DESTROY)
            );

    /* ======================================================= */
    /* FOUL BERRY BUSH                                         */
    /* ======================================================= */

    public static final DeferredBlock<FoulBerryBushBlock> FOUL_BERRY_BUSH =
            BLOCKS.registerBlock(
                    "foul_berry_bush",
                    FoulBerryBushBlock::new,
                    properties -> properties
                            .mapColor(MapColor.PLANT)
                            .randomTicks()
                            .noCollision()
                            .noOcclusion()
                            .sound(SoundType.SWEET_BERRY_BUSH)
                            .pushReaction(PushReaction.DESTROY)
            );









    /* ======================================================= */
    /* FRUIT LEAVES */
    /* ======================================================= */

    public static final DeferredBlock<FruitLeavesBlock> APPLE_LEAVES =
            registerFruitLeaves("apple_leaves",
                    FruitLeavesBlock.FruitType.APPLE);

    public static final DeferredBlock<FruitLeavesBlock> PEAR_LEAVES =
            registerFruitLeaves("pear_leaves",
                    FruitLeavesBlock.FruitType.PEAR);

    public static final DeferredBlock<FruitLeavesBlock> ORANGE_LEAVES =
            registerFruitLeaves("orange_leaves",
                    FruitLeavesBlock.FruitType.ORANGE);



    /* ======================================================= */
    /* TALL FLOWERS                                            */
    /* ======================================================= */
    public static final DeferredBlock<TallFlowerBlock> DAHLIA =
            BLOCKS.registerBlock("dahlia",
                    TallFlowerBlock::new,
                    properties -> properties
                            .mapColor(MapColor.PLANT)
                            .noCollision()
                            .noOcclusion()
                            .instabreak()
                            .sound(SoundType.GRASS)
                            .offsetType(BlockBehaviour.OffsetType.XZ)
                            .pushReaction(PushReaction.DESTROY)
            );
    public static final DeferredBlock<TallFlowerBlock> BLACK_DAHLIA =
            BLOCKS.registerBlock("black_dahlia",
                    TallFlowerBlock::new,
                    properties -> properties
                            .mapColor(MapColor.PLANT)
                            .noCollision()
                            .noOcclusion()
                            .instabreak()
                            .sound(SoundType.GRASS)
                            .offsetType(BlockBehaviour.OffsetType.XZ)
                            .pushReaction(PushReaction.DESTROY)
            );










    /* ======================================================= */
    /* GEODES                                                  */
    /* ======================================================= */
    /* ======================================================= */
    /* RUBY BLOCKS                                             */
    /* ======================================================= */
    // Ruby Block
    public static final DeferredBlock<Block> RUBY_BLOCK =
            BLOCKS.registerBlock("ruby_block",
                    properties -> new Block(
                            properties
                                    .strength(1.5f)
                                    .sound(SoundType.AMETHYST)
                    )
            );
    // Budding Ruby
    public static final DeferredBlock<RubyBuddingBlock> BUDDING_RUBY =
            BLOCKS.registerBlock("budding_ruby",
                    properties -> new RubyBuddingBlock(
                            properties
                                    .strength(1.5f)
                                    .sound(SoundType.AMETHYST)
                                    .randomTicks()
                    )
            );
    // Small Ruby Bud
    public static final DeferredBlock<AmethystClusterBlock> SMALL_RUBY_BUD =
            BLOCKS.registerBlock("small_ruby_bud",
                    properties -> new AmethystClusterBlock(
                            3, 4,
                            properties
                                    .strength(1.5f)
                                    .sound(SoundType.SMALL_AMETHYST_BUD)
                                    .noOcclusion()
                                    .lightLevel(state -> 1)
                                    .pushReaction(PushReaction.DESTROY)
                    )
            );
    // Medium Ruby Bud
    public static final DeferredBlock<AmethystClusterBlock> MEDIUM_RUBY_BUD =
            BLOCKS.registerBlock("medium_ruby_bud",
                    properties -> new AmethystClusterBlock(
                            4, 3,
                            properties
                                    .strength(1.5f)
                                    .sound(SoundType.MEDIUM_AMETHYST_BUD)
                                    .noOcclusion()
                                    .lightLevel(state -> 2)
                                    .pushReaction(PushReaction.DESTROY)
                    )
            );
    // Large Ruby Bud
    public static final DeferredBlock<AmethystClusterBlock> LARGE_RUBY_BUD =
            BLOCKS.registerBlock("large_ruby_bud",
                    properties -> new AmethystClusterBlock(
                            5, 3,
                            properties
                                    .strength(1.5f)
                                    .sound(SoundType.LARGE_AMETHYST_BUD)
                                    .noOcclusion()
                                    .lightLevel(state -> 4)
                                    .pushReaction(PushReaction.DESTROY)
                    )
            );
    // Ruby Cluster
    public static final DeferredBlock<AmethystClusterBlock> RUBY_CLUSTER =
            BLOCKS.registerBlock("ruby_cluster",
                    properties -> new AmethystClusterBlock(
                            7, 3,
                            properties
                                    .strength(1.5f)
                                    .sound(SoundType.AMETHYST_CLUSTER)
                                    .noOcclusion()
                                    .lightLevel(state -> 5)
                                    .pushReaction(PushReaction.DESTROY)
                    )
            );

    /* ======================================================= */
    /* MORION BLOCKS                                           */
    /* ======================================================= */
    // Morion Block
    public static final DeferredBlock<Block> MORION_BLOCK =
            BLOCKS.registerBlock("morion_block",
                    properties -> new Block(
                            properties
                                    .strength(1.5f)
                                    .sound(SoundType.AMETHYST)
                    )
            );
    // Budding Morion
    public static final DeferredBlock<MorionBuddingBlock> BUDDING_MORION =
            BLOCKS.registerBlock("budding_morion",
                    properties -> new MorionBuddingBlock(
                            properties
                                    .strength(1.5f)
                                    .sound(SoundType.AMETHYST)
                                    .randomTicks()
                    )
            );
    // Small Morion Bud
    public static final DeferredBlock<AmethystClusterBlock> SMALL_MORION_BUD =
            BLOCKS.registerBlock("small_morion_bud",
                    properties -> new AmethystClusterBlock(
                            3, 4,
                            properties
                                    .strength(1.5f)
                                    .sound(SoundType.SMALL_AMETHYST_BUD)
                                    .noOcclusion()
                                    .lightLevel(state -> 1)
                                    .pushReaction(PushReaction.DESTROY)
                    )
            );
    // Medium Morion Bud
    public static final DeferredBlock<AmethystClusterBlock> MEDIUM_MORION_BUD =
            BLOCKS.registerBlock("medium_morion_bud",
                    properties -> new AmethystClusterBlock(
                            4, 3,
                            properties
                                    .strength(1.5f)
                                    .sound(SoundType.MEDIUM_AMETHYST_BUD)
                                    .noOcclusion()
                                    .lightLevel(state -> 2)
                                    .pushReaction(PushReaction.DESTROY)
                    )
            );
    // Large Morion Bud
    public static final DeferredBlock<AmethystClusterBlock> LARGE_MORION_BUD =
            BLOCKS.registerBlock("large_morion_bud",
                    properties -> new AmethystClusterBlock(
                            5, 3,
                            properties
                                    .strength(1.5f)
                                    .sound(SoundType.LARGE_AMETHYST_BUD)
                                    .noOcclusion()
                                    .lightLevel(state -> 4)
                                    .pushReaction(PushReaction.DESTROY)
                    )
            );
    // Morion Cluster
    public static final DeferredBlock<AmethystClusterBlock> MORION_CLUSTER =
            BLOCKS.registerBlock("morion_cluster",
                    properties -> new AmethystClusterBlock(
                            7, 3,
                            properties
                                    .strength(1.5f)
                                    .sound(SoundType.AMETHYST_CLUSTER)
                                    .noOcclusion()
                                    .lightLevel(state -> 5)
                                    .pushReaction(PushReaction.DESTROY)
                    )
            );

    /* ======================================================= */
    /* SAPPHIRE BLOCKS                                         */
    /* ======================================================= */
    // Sapphire Block
    public static final DeferredBlock<Block> SAPPHIRE_BLOCK =
            BLOCKS.registerBlock("sapphire_block",
                    properties -> new Block(
                            properties
                                    .strength(1.5f)
                                    .sound(SoundType.AMETHYST)
                    )
            );
    // Budding Sapphire
    public static final DeferredBlock<SapphireBuddingBlock> BUDDING_SAPPHIRE =
            BLOCKS.registerBlock("budding_sapphire",
                    properties -> new SapphireBuddingBlock(
                            properties
                                    .strength(1.5f)
                                    .sound(SoundType.AMETHYST)
                                    .randomTicks()
                    )
            );
    // Small Sapphire Bud
    public static final DeferredBlock<AmethystClusterBlock> SMALL_SAPPHIRE_BUD =
            BLOCKS.registerBlock("small_sapphire_bud",
                    properties -> new AmethystClusterBlock(
                            3, 4,
                            properties
                                    .strength(1.5f)
                                    .sound(SoundType.SMALL_AMETHYST_BUD)
                                    .noOcclusion()
                                    .lightLevel(state -> 1)
                                    .pushReaction(PushReaction.DESTROY)
                    )
            );
    // Medium Sapphire Bud
    public static final DeferredBlock<AmethystClusterBlock> MEDIUM_SAPPHIRE_BUD =
            BLOCKS.registerBlock("medium_sapphire_bud",
                    properties -> new AmethystClusterBlock(
                            4, 3,
                            properties
                                    .strength(1.5f)
                                    .sound(SoundType.MEDIUM_AMETHYST_BUD)
                                    .noOcclusion()
                                    .lightLevel(state -> 2)
                                    .pushReaction(PushReaction.DESTROY)
                    )
            );
    // Large Sapphire Bud
    public static final DeferredBlock<AmethystClusterBlock> LARGE_SAPPHIRE_BUD =
            BLOCKS.registerBlock("large_sapphire_bud",
                    properties -> new AmethystClusterBlock(
                            5, 3,
                            properties
                                    .strength(1.5f)
                                    .sound(SoundType.LARGE_AMETHYST_BUD)
                                    .noOcclusion()
                                    .lightLevel(state -> 4)
                                    .pushReaction(PushReaction.DESTROY)
                    )
            );
    // Sapphire Cluster
    public static final DeferredBlock<AmethystClusterBlock> SAPPHIRE_CLUSTER =
            BLOCKS.registerBlock("sapphire_cluster",
                    properties -> new AmethystClusterBlock(
                            7, 3,
                            properties
                                    .strength(1.5f)
                                    .sound(SoundType.AMETHYST_CLUSTER)
                                    .noOcclusion()
                                    .lightLevel(state -> 5)
                                    .pushReaction(PushReaction.DESTROY)
                    )
            );









    /* ======================================================= */
    /* VANILLA LOG WALLS                                       */
    /* ======================================================= */

    public static final Map<Block, DeferredBlock<WallBlock>> LOG_WALLS =
            new LinkedHashMap<>();

    /* OAK */
    public static final DeferredBlock<WallBlock> OAK_LOG_WALL =
            registerLogWall(Blocks.OAK_LOG);

    public static final DeferredBlock<WallBlock> STRIPPED_OAK_LOG_WALL =
            registerLogWall(Blocks.STRIPPED_OAK_LOG);

    /* SPRUCE */
    public static final DeferredBlock<WallBlock> SPRUCE_LOG_WALL =
            registerLogWall(Blocks.SPRUCE_LOG);

    public static final DeferredBlock<WallBlock> STRIPPED_SPRUCE_LOG_WALL =
            registerLogWall(Blocks.STRIPPED_SPRUCE_LOG);

    /* BIRCH */
    public static final DeferredBlock<WallBlock> BIRCH_LOG_WALL =
            registerLogWall(Blocks.BIRCH_LOG);

    public static final DeferredBlock<WallBlock> STRIPPED_BIRCH_LOG_WALL =
            registerLogWall(Blocks.STRIPPED_BIRCH_LOG);

    /* JUNGLE */
    public static final DeferredBlock<WallBlock> JUNGLE_LOG_WALL =
            registerLogWall(Blocks.JUNGLE_LOG);

    public static final DeferredBlock<WallBlock> STRIPPED_JUNGLE_LOG_WALL =
            registerLogWall(Blocks.STRIPPED_JUNGLE_LOG);

    /* ACACIA */
    public static final DeferredBlock<WallBlock> ACACIA_LOG_WALL =
            registerLogWall(Blocks.ACACIA_LOG);

    public static final DeferredBlock<WallBlock> STRIPPED_ACACIA_LOG_WALL =
            registerLogWall(Blocks.STRIPPED_ACACIA_LOG);

    /* DARK OAK */
    public static final DeferredBlock<WallBlock> DARK_OAK_LOG_WALL =
            registerLogWall(Blocks.DARK_OAK_LOG);

    public static final DeferredBlock<WallBlock> STRIPPED_DARK_OAK_LOG_WALL =
            registerLogWall(Blocks.STRIPPED_DARK_OAK_LOG);

    /* MANGROVE */
    public static final DeferredBlock<WallBlock> MANGROVE_LOG_WALL =
            registerLogWall(Blocks.MANGROVE_LOG);

    public static final DeferredBlock<WallBlock> STRIPPED_MANGROVE_LOG_WALL =
            registerLogWall(Blocks.STRIPPED_MANGROVE_LOG);

    /* CHERRY */
    public static final DeferredBlock<WallBlock> CHERRY_LOG_WALL =
            registerLogWall(Blocks.CHERRY_LOG);

    public static final DeferredBlock<WallBlock> STRIPPED_CHERRY_LOG_WALL =
            registerLogWall(Blocks.STRIPPED_CHERRY_LOG);

    /* PALE OAK */
    public static final DeferredBlock<WallBlock> PALE_OAK_LOG_WALL =
            registerLogWall(Blocks.PALE_OAK_LOG);

    public static final DeferredBlock<WallBlock> STRIPPED_PALE_OAK_LOG_WALL =
            registerLogWall(Blocks.STRIPPED_PALE_OAK_LOG);

    /* CRIMSON */
    public static final DeferredBlock<WallBlock> CRIMSON_STEM_WALL =
            registerLogWall(Blocks.CRIMSON_STEM);

    public static final DeferredBlock<WallBlock> STRIPPED_CRIMSON_STEM_WALL =
            registerLogWall(Blocks.STRIPPED_CRIMSON_STEM);

    /* WARPED */
    public static final DeferredBlock<WallBlock> WARPED_STEM_WALL =
            registerLogWall(Blocks.WARPED_STEM);

    public static final DeferredBlock<WallBlock> STRIPPED_WARPED_STEM_WALL =
            registerLogWall(Blocks.STRIPPED_WARPED_STEM);

    /* BAMBOO */
    public static final DeferredBlock<WallBlock> BAMBOO_BLOCK_WALL =
            registerLogWall(Blocks.BAMBOO_BLOCK);

    public static final DeferredBlock<WallBlock> STRIPPED_BAMBOO_BLOCK_WALL =
            registerLogWall(Blocks.STRIPPED_BAMBOO_BLOCK);





    /* ======================================================= */
    /* METAL FRAMED GLASS - NORMAL */
    /* ======================================================= */
    public static final DeferredBlock<TransparentBlock> METAL_FRAMED_GLASS =
            registerBlock("metal_framed_glass",
                    properties -> new TransparentBlock(
                            properties
                                    .strength(0.3f)
                                    .sound(SoundType.GLASS)
                                    .noOcclusion()
                    )
            );
    public static final DeferredBlock<IronBarsBlock> METAL_FRAMED_GLASS_PANE =
            registerBlock("metal_framed_glass_pane",
                    properties -> new IronBarsBlock(
                            properties
                                    .strength(0.3f)
                                    .sound(SoundType.GLASS)
                                    .noOcclusion()
                    )
            );

    /* ======================================================= */
    /* METAL FRAMED GLASS - NORMAL */
    /* ======================================================= */
    public static final DeferredBlock<TintedGlassBlock> TINTED_METAL_FRAMED_GLASS =
            registerBlock("tinted_metal_framed_glass",
                    properties -> new TintedGlassBlock(
                            properties
                                    .strength(0.3f)
                                    .sound(SoundType.GLASS)
                                    .noOcclusion()
                    )
            );

    /* ======================================================= */
    /* METAL FRAMED GLASS - COLOURED */
    /* ======================================================= */
    public static final Map<DyeColor, DeferredBlock<TransparentBlock>>
            COLOURED_METAL_FRAMED_GLASS = new EnumMap<>(DyeColor.class);

    public static final Map<DyeColor, DeferredBlock<IronBarsBlock>>
            COLOURED_METAL_FRAMED_GLASS_PANES = new EnumMap<>(DyeColor.class);
    static {
        for (DyeColor color : DyeColor.values()) {
            String name = color.getSerializedName();
            // Glass Block
            COLOURED_METAL_FRAMED_GLASS.put(color,
                    registerBlock(name + "_metal_framed_glass",
                            properties -> new TransparentBlock(
                                    properties
                                            .strength(0.3f)
                                            .sound(SoundType.GLASS)
                                            .noOcclusion()
                            )
                    )
            );
            // Glass Pane
            COLOURED_METAL_FRAMED_GLASS_PANES.put(color,
                    registerBlock(name + "_metal_framed_glass_pane",
                            properties -> new IronBarsBlock(
                                    properties
                                            .strength(0.3f)
                                            .sound(SoundType.GLASS)
                                            .noOcclusion()
                            )
                    )
            );
        }
    }




    /* ======================================================= */
    /* TERRACOTTA SHINGLES                                      */
    /* ======================================================= */
    /* NORMAL TERRACOTTA SHINGLES - BLOCK */
    public static final DeferredBlock<Block> TERRACOTTA_SHINGLES =
            registerBlock("terracotta_shingles",
                    properties -> new Block(properties.strength(4f)
                            .requiresCorrectToolForDrops()
                            .sound(SoundType.STONE)));
    /* COLOURED TERRACOTTA SHINGLES - BLOCKS */
    public static final Map<DyeColor, DeferredBlock<Block>>
            COLOURED_TERRACOTTA_SHINGLES = new EnumMap<>(DyeColor.class);
    static {
        for (DyeColor color : DyeColor.values()) {
            String name = color.getName() + "_terracotta_shingles";
            DeferredBlock<Block> block = registerBlock(
                    name,
                    properties -> new Block(properties
                            .strength(4f)
                            .requiresCorrectToolForDrops()
                            .sound(SoundType.STONE))
            );
            COLOURED_TERRACOTTA_SHINGLES.put(color, block);
        }
    }

    /* ======================================================= */
    /* VANILLA TERRACOTTA - STAIRS AND SLABS */
    /* ======================================================= */
    /* GET VANILLA TERRACOTTA BY COLOR */
    public static Block getVanillaTerracotta(DyeColor color) {
        return Blocks.DYED_TERRACOTTA.pick(color);
    }
    /* VANILLA TERRACOTTA STAIRS AND SLABS */
    public static final DeferredBlock<StairBlock>
            TERRACOTTA_STAIRS = registerBlock(
            "terracotta_stairs",
            properties -> new StairBlock(
                    Blocks.TERRACOTTA.defaultBlockState(),
                    properties.strength(1.25f)
                            .requiresCorrectToolForDrops()
                            .sound(SoundType.STONE)
            )
    );
    public static final DeferredBlock<SlabBlock>
            TERRACOTTA_SLAB = registerBlock(
            "terracotta_slab",
            properties -> new SlabBlock(
                    properties.strength(1.25f)
                            .requiresCorrectToolForDrops()
                            .sound(SoundType.STONE)
            )
    );
    public static final DeferredBlock<WallBlock> TERRACOTTA_WALL =
            registerBlock("terracotta_wall",
                    properties -> new WallBlock(
                            properties
                                    .strength(1.25f, 4.2f)
                                    .requiresCorrectToolForDrops()
                                    .sound(SoundType.STONE)
                    ));
    /* COLOURED VANILLA TERRACOTTA STAIRS AND SLABS */
    public static final Map<DyeColor, DeferredBlock<StairBlock>>
            VANILLA_TERRACOTTA_STAIRS = new EnumMap<>(DyeColor.class);
    public static final Map<DyeColor, DeferredBlock<SlabBlock>>
            VANILLA_TERRACOTTA_SLABS = new EnumMap<>(DyeColor.class);
    public static final Map<DyeColor, DeferredBlock<WallBlock>>
            VANILLA_TERRACOTTA_WALLS = new EnumMap<>(DyeColor.class);
    static {
        for (DyeColor color : DyeColor.values()) {
            // Get vanilla terracotta block
            Block baseBlock = getVanillaTerracotta(color);
            // Register stairs
            DeferredBlock<StairBlock> stairs = registerBlock(
                    color.getName() + "_terracotta_stairs",
                    properties -> new StairBlock(
                            baseBlock.defaultBlockState(),
                            properties.strength(1.25f)
                                    .requiresCorrectToolForDrops()
                                    .sound(SoundType.STONE)
                    )
            );
            VANILLA_TERRACOTTA_STAIRS.put(color, stairs);
            // Register slabs
            DeferredBlock<SlabBlock> slab = registerBlock(
                    color.getName() + "_terracotta_slab",
                    properties -> new SlabBlock(
                            properties.strength(1.25f)
                                    .requiresCorrectToolForDrops()
                                    .sound(SoundType.STONE)
                    )
            );
            VANILLA_TERRACOTTA_SLABS.put(color, slab);
            // Walls
            DeferredBlock<WallBlock> wall = registerBlock(
                    color.getName() + "_terracotta_wall",
                    properties -> new WallBlock(
                            properties.strength(1.25f, 4.2f)
                                    .requiresCorrectToolForDrops()
                                    .sound(SoundType.STONE)
                    )
            );
            VANILLA_TERRACOTTA_WALLS.put(color, wall);
        }
    }

    /* ======================================================= */
    /* TERRACOTTA BRICKS */
    /* ======================================================= */
    /* NORMAL TERRACOTTA BRICKS - BLOCKS, STAIRS AND SLABS */
    public static final DeferredBlock<Block> TERRACOTTA_BRICKS = registerBlock("terracotta_bricks",
            properties -> new Block(properties.strength(4f)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<StairBlock>
            TERRACOTTA_BRICK_STAIRS = registerBlock(
            "terracotta_brick_stairs",
            properties -> new StairBlock(
                    TERRACOTTA_BRICKS.get().defaultBlockState(),
                    properties.strength(4f)
                            .requiresCorrectToolForDrops()
                            .sound(SoundType.STONE)
            )
    );
    public static final DeferredBlock<SlabBlock>
            TERRACOTTA_BRICK_SLAB = registerBlock(
            "terracotta_brick_slab",
            properties -> new SlabBlock(
                    properties.strength(4f)
                            .requiresCorrectToolForDrops()
                            .sound(SoundType.STONE)
            )
    );
    public static final DeferredBlock<WallBlock> TERRACOTTA_BRICK_WALL =
            registerBlock("terracotta_brick_wall",
                    properties -> new WallBlock(
                            properties
                                    .strength(4.0f)
                                    .requiresCorrectToolForDrops()
                                    .sound(SoundType.STONE)
                    ));
    /* COLOURED TERRACOTTA BRICKS - BLOCKS */
    public static final Map<DyeColor, DeferredBlock<Block>>
            COLOURED_TERRACOTTA_BRICKS = new EnumMap<>(DyeColor.class);
    static {
        for (DyeColor color : DyeColor.values()) {
            String name = color.getName() + "_terracotta_bricks";
            DeferredBlock<Block> block = registerBlock(
                    name,
                    properties -> new Block(properties
                            .strength(4f)
                            .requiresCorrectToolForDrops()
                            .sound(SoundType.STONE))
            );
            COLOURED_TERRACOTTA_BRICKS.put(color, block);
        }
    }
    /* COLOURED TERRACOTTA BRICKS - STAIRS AND SLABS */
    public static final Map<DyeColor, DeferredBlock<StairBlock>>
            COLOURED_TERRACOTTA_BRICK_STAIRS = new EnumMap<>(DyeColor.class);
    public static final Map<DyeColor, DeferredBlock<SlabBlock>>
            COLOURED_TERRACOTTA_BRICK_SLABS = new EnumMap<>(DyeColor.class);
    public static final Map<DyeColor, DeferredBlock<WallBlock>>
            COLOURED_TERRACOTTA_BRICK_WALLS = new EnumMap<>(DyeColor.class);
    static {
        for (DyeColor color : DyeColor.values()) {
            // Base block
            DeferredBlock<Block> baseBlock = COLOURED_TERRACOTTA_BRICKS.get(color);
            // Stairs
            DeferredBlock<StairBlock> stairs = registerBlock(
                    color.getName() + "_terracotta_brick_stairs",
                    properties -> new StairBlock(
                            baseBlock.get().defaultBlockState(),
                            properties.strength(4f)
                                    .requiresCorrectToolForDrops()
                                    .sound(SoundType.STONE)
                    )
            );
            COLOURED_TERRACOTTA_BRICK_STAIRS.put(color, stairs);
            // Slabs
            DeferredBlock<SlabBlock> slab = registerBlock(
                    color.getName() + "_terracotta_brick_slab",
                    properties -> new SlabBlock(
                            properties.strength(4f)
                                    .requiresCorrectToolForDrops()
                                    .sound(SoundType.STONE)
                    )
            );
            COLOURED_TERRACOTTA_BRICK_SLABS.put(color, slab);
            // Walls
            DeferredBlock<WallBlock> wall = registerBlock(
                    color.getName() + "_terracotta_brick_wall",
                    properties -> new WallBlock(
                            properties.strength(4f)
                                    .requiresCorrectToolForDrops()
                                    .sound(SoundType.STONE)
                    )
            );
            COLOURED_TERRACOTTA_BRICK_WALLS.put(color, wall);
        }
    }



    /* OTHER REGISTERS */
    private static DeferredBlock<WallBlock> registerLogWall(Block log) {

        String name = BuiltInRegistries.BLOCK
                .getKey(log)
                .getPath() + "_wall";

        boolean netherWood =
                log == Blocks.CRIMSON_STEM ||
                        log == Blocks.STRIPPED_CRIMSON_STEM ||
                        log == Blocks.WARPED_STEM ||
                        log == Blocks.STRIPPED_WARPED_STEM;

        DeferredBlock<WallBlock> wall =
                registerBlock(name, properties -> {

                    properties
                            .strength(2.0F, 3.0F)
                            .sound(log.defaultBlockState().getSoundType())
                            .forceSolidOn();

                    if (!netherWood) {
                        properties.ignitedByLava();
                    }

                    return new WallBlock(properties);
                });

        LOG_WALLS.put(log, wall);

        return wall;
    }

    private static DeferredBlock<FruitLeavesBlock> registerFruitLeaves(
            String name,
            FruitLeavesBlock.FruitType fruitType
    ) {
        DeferredBlock<FruitLeavesBlock> block =
                BLOCKS.registerBlock(
                        name,
                        properties -> new FruitLeavesBlock(
                                fruitType,
                                properties
                        ),
                        () -> BlockBehaviour.Properties.ofFullCopy(
                                Blocks.OAK_LEAVES
                        )
                );

        registerBlockItem(name, block);

        return block;
    }

    public static ResourceKey<Block> getRk(Block block) {
        return BuiltInRegistries.BLOCK.getResourceKey(block).get();
    }

    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Function<BlockBehaviour.Properties, T> function) {
        DeferredBlock<T> toReturn = BLOCKS.registerBlock(name, function);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block) {
        ModItems.ITEMS.registerItem(name, properties -> new BlockItem(block.get(), properties.useBlockDescriptionPrefix()));
    }

    public static void register(IEventBus eventBus){
        BLOCKS.register(eventBus);
    }
}
