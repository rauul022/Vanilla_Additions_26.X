package com.ragon.vanillaadditions.block;

import com.ragon.vanillaadditions.VanillaAdditions;
import com.ragon.vanillaadditions.block.custom.*;
import com.ragon.vanillaadditions.item.ModItems;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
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
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.core.Direction;
import net.minecraft.world.item.DoubleHighBlockItem;
import net.minecraft.world.item.StandingAndWallBlockItem;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import com.ragon.vanillaadditions.fluid.ModFluids;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.Collections;
import java.util.Collection;
import java.util.function.Supplier;
import net.minecraft.core.registries.Registries;
import java.util.Optional;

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
                    .requiresCorrectToolForDrops().sound(BlockSoundSets.STONE)));
    public static final DeferredBlock<Block> DEEPSLATE_LEAD_ORE = registerBlock("deepslate_lead_ore",
            properties -> new DropExperienceBlock(UniformInt.of(3,5), properties.strength(5f)
                    .requiresCorrectToolForDrops().sound(BlockSoundSets.DEEPSLATE)));
    public static final DeferredBlock<Block> RAW_LEAD_BLOCK = registerBlock("raw_lead_block",
            properties -> new Block(properties.strength(4f)
                    .requiresCorrectToolForDrops().sound(BlockSoundSets.IRON)));



    public static final DeferredBlock<Block> PEDESTAL = registerBlock("pedestal",
            properties -> new PedestalBlock(properties.strength(2F).
                    requiresCorrectToolForDrops().sound(BlockSoundSets.SOUL_SAND)));



    public static final DeferredBlock<PizzaBlock> PIZZA =
            BLOCKS.registerBlock(
                    "pizza",
                    PizzaBlock::new,
                    properties -> properties
                            .strength(0.5f)
                            .noOcclusion()
                            .noLootTable()
                            .sound(BlockSoundSets.WOOL)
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
                            .sound(BlockSoundSets.IRON)
            );


    /* ======================================================= */
    /* SAWMILL                                                 */
    /* ======================================================= */

    public static final DeferredBlock<SawmillBlock> SAWMILL =
            registerBlock(
                    "sawmill",
                    p -> new SawmillBlock(
                            p.strength(2.5f)
                                    .sound(BlockSoundSets.WOOD)
                    )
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
                            .sound(BlockSoundSets.SWEET_BERRY_BUSH)
                            .pushReaction(PushReaction.POPPED)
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
                            .sound(BlockSoundSets.SWEET_BERRY_BUSH)
                            .pushReaction(PushReaction.POPPED)
            );





    /* ======================================================= */
    /* JADE BLOCKSET                                           */
    /* ======================================================= */
    public static final DeferredBlock<Block> JADE_ORE = registerBlock("jade_ore", properties -> new DropExperienceBlock(UniformInt.of(3, 5), properties.strength(5f).requiresCorrectToolForDrops().sound(BlockSoundSets.STONE)));

    public static final DeferredBlock<Block> DEEPSLATE_JADE_ORE = registerBlock("deepslate_jade_ore", properties -> new DropExperienceBlock(UniformInt.of(3, 5), properties.strength(5f).requiresCorrectToolForDrops().sound(BlockSoundSets.DEEPSLATE)));


    public static final DeferredBlock<Block> JADE_BLOCK =
            registerBlock("jade_block", p -> new Block(
                    p.strength(3f, 6f)
                            .requiresCorrectToolForDrops()
                            .sound(BlockSoundSets.STONE)));

    public static final DeferredBlock<StairBlock> JADE_STAIRS =
            registerBlock("jade_stairs", p -> new StairBlock(
                    JADE_BLOCK.get().defaultBlockState(),
                    p.strength(3f, 6f)
                            .requiresCorrectToolForDrops()
                            .sound(BlockSoundSets.STONE)));

    public static final DeferredBlock<SlabBlock> JADE_SLAB =
            registerBlock("jade_slab", p -> new SlabBlock(
                    p.strength(3f, 6f)
                            .requiresCorrectToolForDrops()
                            .sound(BlockSoundSets.STONE)));

    public static final DeferredBlock<WallBlock> JADE_WALL =
            registerBlock("jade_wall", p -> new WallBlock(
                    p.strength(3f, 6f)
                            .requiresCorrectToolForDrops()
                            .sound(BlockSoundSets.STONE)));

    /* JADE BRICKS */

    public static final DeferredBlock<Block> JADE_BRICKS =
            registerBlock("jade_bricks", p -> new Block(
                    p.strength(3f, 6f)
                            .requiresCorrectToolForDrops()
                            .sound(BlockSoundSets.STONE)));

    public static final DeferredBlock<StairBlock> JADE_BRICK_STAIRS =
            registerBlock("jade_brick_stairs", p -> new StairBlock(
                    JADE_BRICKS.get().defaultBlockState(),
                    p.strength(3f, 6f)
                            .requiresCorrectToolForDrops()
                            .sound(BlockSoundSets.STONE)));

    public static final DeferredBlock<SlabBlock> JADE_BRICK_SLAB =
            registerBlock("jade_brick_slab", p -> new SlabBlock(
                    p.strength(3f, 6f)
                            .requiresCorrectToolForDrops()
                            .sound(BlockSoundSets.STONE)));

    public static final DeferredBlock<WallBlock> JADE_BRICK_WALL =
            registerBlock("jade_brick_wall", p -> new WallBlock(
                    p.strength(3f, 6f)
                            .requiresCorrectToolForDrops()
                            .sound(BlockSoundSets.STONE)));

    /* JADE TILES */

    public static final DeferredBlock<Block> JADE_TILES =
            registerBlock("jade_tiles", p -> new Block(
                    p.strength(3f, 6f)
                            .requiresCorrectToolForDrops()
                            .sound(BlockSoundSets.STONE)));

    public static final DeferredBlock<StairBlock> JADE_TILE_STAIRS =
            registerBlock("jade_tile_stairs", p -> new StairBlock(
                    JADE_TILES.get().defaultBlockState(),
                    p.strength(3f, 6f)
                            .requiresCorrectToolForDrops()
                            .sound(BlockSoundSets.STONE)));

    public static final DeferredBlock<SlabBlock> JADE_TILE_SLAB =
            registerBlock("jade_tile_slab", p -> new SlabBlock(
                    p.strength(3f, 6f)
                            .requiresCorrectToolForDrops()
                            .sound(BlockSoundSets.STONE)));

    public static final DeferredBlock<WallBlock> JADE_TILE_WALL =
            registerBlock("jade_tile_wall", p -> new WallBlock(
                    p.strength(3f, 6f)
                            .requiresCorrectToolForDrops()
                            .sound(BlockSoundSets.STONE)));




    // PENDIENTE RECOLOCAR

    public static final DeferredBlock<Block> ALUMINIUM_ORE = registerBlock("aluminium_ore", properties -> new DropExperienceBlock(UniformInt.of(3, 5), properties.strength(5f).requiresCorrectToolForDrops().sound(BlockSoundSets.STONE)));

    public static final DeferredBlock<Block> DEEPSLATE_ALUMINIUM_ORE = registerBlock("deepslate_aluminium_ore", properties -> new DropExperienceBlock(UniformInt.of(3, 5), properties.strength(5f).requiresCorrectToolForDrops().sound(BlockSoundSets.DEEPSLATE)));

    public static final DeferredBlock<Block> RAW_ALUMINIUM_BLOCK = registerBlock("raw_aluminium_block", properties -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(BlockSoundSets.IRON)));

    public static final DeferredBlock<Block> ALUMINIUM_BLOCK = registerBlock("aluminium_block", properties -> new Block(properties.mapColor(MapColor.METAL).strength(5f, 6f).requiresCorrectToolForDrops().sound(BlockSoundSets.METAL)));

    public static final DeferredBlock<Block> ANDESITE_BRICKS = registerBlock("andesite_bricks", properties -> new Block(properties.strength(1.5f, 6f).requiresCorrectToolForDrops().sound(BlockSoundSets.STONE)));

    public static final DeferredBlock<StairBlock> ANDESITE_BRICK_STAIRS = registerBlock("andesite_brick_stairs", properties -> new StairBlock(ANDESITE_BRICKS.get().defaultBlockState(), properties.strength(1.5f, 6f).requiresCorrectToolForDrops().sound(BlockSoundSets.STONE)));

    public static final DeferredBlock<WallBlock> ANDESITE_BRICK_WALL = registerBlock("andesite_brick_wall", properties -> new WallBlock(properties.strength(1.5f, 6f).requiresCorrectToolForDrops().sound(BlockSoundSets.STONE)));

    public static final DeferredBlock<SlabBlock> ANDESITE_BRICK_SLAB = registerBlock("andesite_brick_slab", properties -> new SlabBlock(properties.strength(1.5f, 6f).requiresCorrectToolForDrops().sound(BlockSoundSets.STONE)));

    public static final DeferredBlock<WallBlock> POLISHED_ANDESITE_WALL = registerBlock("polished_andesite_wall", properties -> new WallBlock(properties.strength(1.5f, 6f).requiresCorrectToolForDrops().sound(BlockSoundSets.STONE)));

    public static final DeferredBlock<Block> CRACKED_ANDESITE_BRICKS = registerBlock("cracked_andesite_bricks", properties -> new Block(properties.strength(1.5f, 6f).requiresCorrectToolForDrops().sound(BlockSoundSets.STONE)));

    public static final DeferredBlock<Block> MOSSY_ANDESITE_BRICKS = registerBlock("mossy_andesite_bricks", properties -> new Block(properties.strength(1.5f, 6f).requiresCorrectToolForDrops().sound(BlockSoundSets.STONE)));

    public static final DeferredBlock<RotatedPillarBlock> ANDESITE_PILLAR = registerBlock("andesite_pillar", properties -> new RotatedPillarBlock(properties.strength(1.5f, 6f).requiresCorrectToolForDrops().sound(BlockSoundSets.STONE)));

    public static final DeferredBlock<Block> DIORITE_BRICKS = registerBlock("diorite_bricks", properties -> new Block(properties.strength(1.5f, 6f).requiresCorrectToolForDrops().sound(BlockSoundSets.STONE)));

    public static final DeferredBlock<StairBlock> DIORITE_BRICK_STAIRS = registerBlock("diorite_brick_stairs", properties -> new StairBlock(DIORITE_BRICKS.get().defaultBlockState(), properties.strength(1.5f, 6f).requiresCorrectToolForDrops().sound(BlockSoundSets.STONE)));

    public static final DeferredBlock<WallBlock> DIORITE_BRICK_WALL = registerBlock("diorite_brick_wall", properties -> new WallBlock(properties.strength(1.5f, 6f).requiresCorrectToolForDrops().sound(BlockSoundSets.STONE)));

    public static final DeferredBlock<SlabBlock> DIORITE_BRICK_SLAB = registerBlock("diorite_brick_slab", properties -> new SlabBlock(properties.strength(1.5f, 6f).requiresCorrectToolForDrops().sound(BlockSoundSets.STONE)));

    public static final DeferredBlock<WallBlock> POLISHED_DIORITE_WALL = registerBlock("polished_diorite_wall", properties -> new WallBlock(properties.strength(1.5f, 6f).requiresCorrectToolForDrops().sound(BlockSoundSets.STONE)));

    public static final DeferredBlock<Block> CRACKED_DIORITE_BRICKS = registerBlock("cracked_diorite_bricks", properties -> new Block(properties.strength(1.5f, 6f).requiresCorrectToolForDrops().sound(BlockSoundSets.STONE)));

    public static final DeferredBlock<Block> MOSSY_DIORITE_BRICKS = registerBlock("mossy_diorite_bricks", properties -> new Block(properties.strength(1.5f, 6f).requiresCorrectToolForDrops().sound(BlockSoundSets.STONE)));

    public static final DeferredBlock<RotatedPillarBlock> DIORITE_PILLAR = registerBlock("diorite_pillar", properties -> new RotatedPillarBlock(properties.strength(1.5f, 6f).requiresCorrectToolForDrops().sound(BlockSoundSets.STONE)));

    public static final DeferredBlock<Block> GRANITE_BRICKS = registerBlock("granite_bricks", properties -> new Block(properties.strength(1.5f, 6f).requiresCorrectToolForDrops().sound(BlockSoundSets.STONE)));

    public static final DeferredBlock<StairBlock> GRANITE_BRICK_STAIRS = registerBlock("granite_brick_stairs", properties -> new StairBlock(GRANITE_BRICKS.get().defaultBlockState(), properties.strength(1.5f, 6f).requiresCorrectToolForDrops().sound(BlockSoundSets.STONE)));

    public static final DeferredBlock<WallBlock> GRANITE_BRICK_WALL = registerBlock("granite_brick_wall", properties -> new WallBlock(properties.strength(1.5f, 6f).requiresCorrectToolForDrops().sound(BlockSoundSets.STONE)));

    public static final DeferredBlock<SlabBlock> GRANITE_BRICK_SLAB = registerBlock("granite_brick_slab", properties -> new SlabBlock(properties.strength(1.5f, 6f).requiresCorrectToolForDrops().sound(BlockSoundSets.STONE)));

    public static final DeferredBlock<WallBlock> POLISHED_GRANITE_WALL = registerBlock("polished_granite_wall", properties -> new WallBlock(properties.strength(1.5f, 6f).requiresCorrectToolForDrops().sound(BlockSoundSets.STONE)));

    public static final DeferredBlock<Block> CRACKED_GRANITE_BRICKS = registerBlock("cracked_granite_bricks", properties -> new Block(properties.strength(1.5f, 6f).requiresCorrectToolForDrops().sound(BlockSoundSets.STONE)));

    public static final DeferredBlock<Block> MOSSY_GRANITE_BRICKS = registerBlock("mossy_granite_bricks", properties -> new Block(properties.strength(1.5f, 6f).requiresCorrectToolForDrops().sound(BlockSoundSets.STONE)));

    public static final DeferredBlock<RotatedPillarBlock> GRANITE_PILLAR = registerBlock("granite_pillar", properties -> new RotatedPillarBlock(properties.strength(1.5f, 6f).requiresCorrectToolForDrops().sound(BlockSoundSets.STONE)));

    public static final DeferredBlock<Block> CHISELED_AMETHYST = registerBlock("chiseled_amethyst", properties -> new Block(properties.strength(1.5f).requiresCorrectToolForDrops().sound(BlockSoundSets.AMETHYST_BLOCK)));

    public static final DeferredBlock<Block> CHISELED_RUBY = registerBlock("chiseled_ruby", properties -> new Block(properties.strength(1.5f).requiresCorrectToolForDrops().sound(BlockSoundSets.AMETHYST_BLOCK)));

    public static final DeferredBlock<Block> CHISELED_MORION = registerBlock("chiseled_morion", properties -> new Block(properties.strength(1.5f).requiresCorrectToolForDrops().sound(BlockSoundSets.AMETHYST_BLOCK)));

    public static final DeferredBlock<Block> CHISELED_SAPPHIRE = registerBlock("chiseled_sapphire", properties -> new Block(properties.strength(1.5f).requiresCorrectToolForDrops().sound(BlockSoundSets.AMETHYST_BLOCK)));

    public static final DeferredBlock<Block> COFFEE_BEAN_BAG = registerBlock("coffee_bean_bag", properties -> new Block(properties.strength(0.8f).sound(BlockSoundSets.WOOL)));

    public static final DeferredBlock<Block> COFFEE_ROAST_BAG = registerBlock("coffee_roast_bag", properties -> new Block(properties.strength(0.8f).sound(BlockSoundSets.WOOL)));

    public static final DeferredBlock<ChocolateCakeBlock> CHOCOLATE_CAKE = BLOCKS.registerBlock("chocolate_cake", ChocolateCakeBlock::new, p -> p.strength(0.5f).noOcclusion().sound(BlockSoundSets.WOOL).pushReaction(PushReaction.POPPED));

    public static final DeferredBlock<CoffeePlantBlock> COFFEE_PLANT = BLOCKS.registerBlock("coffee_plant", CoffeePlantBlock::new, p -> p.mapColor(MapColor.PLANT).randomTicks().noCollision().noOcclusion().sound(BlockSoundSets.SWEET_BERRY_BUSH).pushReaction(PushReaction.POPPED));

    public static final DeferredBlock<ButterLayerBlock> BUTTER_LAYER = BLOCKS.registerBlock("butter_layer", ButterLayerBlock::new, p -> p.noCollision().noOcclusion().instabreak().sound(BlockSoundSets.SLIME_BLOCK).pushReaction(PushReaction.POPPED));



    /* GEODE BLOCKSETS, LEAD, CORALS, RAILS AND POTS */
    // These blocks have hand-authored JSON in src/main/resources. Keep datagen off their IDs.
    private static final Map<String, DeferredBlock<? extends Block>> MANUAL_RESOURCE_BLOCKS = new LinkedHashMap<>();
    public static boolean hasManualResources(Block block) {
        var key = BuiltInRegistries.BLOCK.getKey(block);
        return key.getNamespace().equals(VanillaAdditions.MOD_ID) && MANUAL_RESOURCE_BLOCKS.containsKey(key.getPath());
    }
    public static boolean hasManualResourceId(String id) {
        return MANUAL_RESOURCE_BLOCKS.containsKey(id);
    }
    public static Collection<DeferredBlock<? extends Block>> manualResourceBlocks() {
        return Collections.unmodifiableCollection(MANUAL_RESOURCE_BLOCKS.values());
    }
    private static <T extends Block> DeferredBlock<T> registerResourceBlock(String name, Function<BlockBehaviour.Properties,T> factory, Supplier<BlockBehaviour.Properties> properties, boolean withItem) {
        DeferredBlock<T> block = BLOCKS.registerBlock(name, factory, () -> {
            var p = properties.get();
            // Ensure copied vanilla properties use this block's own hand-authored loot table.
            if (!Set.of("milk", "chocolate", "raw_turkey", "cooked_turkey").contains(name)) {
                p.overrideLootTable(Optional.of(ResourceKey.create(Registries.LOOT_TABLE,
                        Identifier.fromNamespaceAndPath(VanillaAdditions.MOD_ID, "blocks/" + name))));
            }
            return p;
        });
        MANUAL_RESOURCE_BLOCKS.put(name, block);
        if (withItem) ModItems.registerResourceItem(name, p -> new BlockItem(block.get(), p.useBlockDescriptionPrefix()));
        return block;
    }
    private static Supplier<BlockBehaviour.Properties> copyResourceProperties(Supplier<? extends Block> block) {
        return () -> BlockBehaviour.Properties.ofFullCopy(block.get());
    }

    /* LEAD AND ALLOYS */
    public static final DeferredBlock<Block> LEAD_BLOCK = registerResourceBlock("lead_block", Block::new, copyResourceProperties(() -> Blocks.IRON_BLOCK), true);
    public static final DeferredBlock<StairBlock> LEAD_STAIRS = registerResourceBlock("lead_stairs", p -> new StairBlock(LEAD_BLOCK.get().defaultBlockState(), p), copyResourceProperties(() -> Blocks.IRON_BLOCK), true);
    public static final DeferredBlock<SlabBlock> LEAD_SLAB = registerResourceBlock("lead_slab", SlabBlock::new, copyResourceProperties(() -> Blocks.IRON_BLOCK), true);
    public static final DeferredBlock<IronBarsBlock> LEAD_BARS = registerResourceBlock("lead_bars", IronBarsBlock::new, copyResourceProperties(() -> Blocks.IRON_BARS), true);
    public static final DeferredBlock<DoorBlock> LEAD_DOOR = registerResourceBlock("lead_door", p -> new DoorBlock(BlockSetType.IRON, p), copyResourceProperties(() -> Blocks.IRON_DOOR), false);
    public static final DeferredBlock<TrapDoorBlock> LEAD_TRAPDOOR = registerResourceBlock("lead_trapdoor", p -> new TrapDoorBlock(BlockSetType.IRON, p), copyResourceProperties(() -> Blocks.IRON_TRAPDOOR), true);
    static { ModItems.registerResourceItem("lead_door", p -> new DoubleHighBlockItem(LEAD_DOOR.get(), p.useBlockDescriptionPrefix())); }
    public static final DeferredBlock<Block> RAW_ROSEGOLD_BLOCK = registerResourceBlock("raw_rosegold_block", Block::new, copyResourceProperties(() -> Blocks.RAW_IRON_BLOCK), true);
    public static final DeferredBlock<Block> ROSEGOLD_BLOCK = registerResourceBlock("rosegold_block", Block::new, copyResourceProperties(() -> Blocks.IRON_BLOCK), true);
    public static final DeferredBlock<Block> RAW_STEEL_BLOCK = registerResourceBlock("raw_steel_block", Block::new, copyResourceProperties(() -> Blocks.RAW_IRON_BLOCK), true);
    public static final DeferredBlock<Block> STEEL_BLOCK = registerResourceBlock("steel_block", Block::new, copyResourceProperties(() -> Blocks.IRON_BLOCK), true);
    public static final DeferredBlock<Block> CRACKED_TUFF_BRICKS = registerResourceBlock("cracked_tuff_bricks", Block::new, copyResourceProperties(() -> Blocks.TUFF_BRICKS), true);
    public static final DeferredBlock<GlazedTerracottaBlock> GLAZED_TERRACOTTA =
            registerResourceBlock(
                    "glazed_terracotta",
                    GlazedTerracottaBlock::new,
                    copyResourceProperties(() -> Blocks.GLAZED_TERRACOTTA.white()),
                    true
            );

    /* TURKEY */
    public static final DeferredBlock<TurkeyBlock> RAW_TURKEY = registerResourceBlock("raw_turkey", p -> new TurkeyBlock(false,p), () -> BlockBehaviour.Properties.of().strength(.5f).noOcclusion().noLootTable(), true);
    public static final DeferredBlock<TurkeyBlock> COOKED_TURKEY = registerResourceBlock("cooked_turkey", p -> new TurkeyBlock(true,p), () -> BlockBehaviour.Properties.of().strength(.5f).noOcclusion().noLootTable(), true);

    /* FLUID BLOCKS */
    public static final DeferredBlock<LiquidBlock> MILK = registerResourceBlock("milk", p -> new LiquidBlock(ModFluids.MILK.get(),p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.WATER).noLootTable(), false);
    public static final DeferredBlock<LiquidBlock> CHOCOLATE = registerResourceBlock("chocolate", p -> new LiquidBlock(ModFluids.CHOCOLATE.get(),p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.WATER).noLootTable(), false);

    /* CORAL FAMILIES */
    public static final List<String> CORAL_NAMES = List.of("acan","branch","chrome","finger","moss","petal","pillow","rock","silk","star");
    public record CoralSet(DeferredBlock<CoralBlock> block, DeferredBlock<CoralPlantBlock> plant, DeferredBlock<CoralFanBlock> fan, DeferredBlock<CoralWallFanBlock> wallFan,
                           DeferredBlock<Block> deadBlock, DeferredBlock<BaseCoralPlantBlock> deadPlant, DeferredBlock<BaseCoralFanBlock> deadFan, DeferredBlock<BaseCoralWallFanBlock> deadWallFan) {}
    public static final Map<String, CoralSet> CORALS = new LinkedHashMap<>();
    private static CoralSet registerCoralSet(String name) {
        String n = name + "_coral", d = "dead_" + n;
        var db = registerResourceBlock(d+"_block", Block::new, copyResourceProperties(() -> Blocks.DEAD_TUBE_CORAL_BLOCK), true);
        var dp = registerResourceBlock(d, BaseCoralPlantBlock::new, copyResourceProperties(() -> Blocks.DEAD_TUBE_CORAL), true);
        var df = registerResourceBlock(d+"_fan", BaseCoralFanBlock::new, copyResourceProperties(() -> Blocks.DEAD_TUBE_CORAL_FAN), false);
        var dw = registerResourceBlock(d+"_wall_fan", BaseCoralWallFanBlock::new, copyResourceProperties(() -> Blocks.DEAD_TUBE_CORAL_WALL_FAN), false);
        ModItems.registerResourceItem(d+"_fan", p -> new StandingAndWallBlockItem(df.get(), dw.get(), Direction.DOWN, p.useBlockDescriptionPrefix()));
        var b = registerResourceBlock(n+"_block", p -> new CoralBlock(db.get(),p), copyResourceProperties(() -> Blocks.TUBE_CORAL_BLOCK), true);
        var pl = registerResourceBlock(n, p -> new CoralPlantBlock(dp.get(),p), copyResourceProperties(() -> Blocks.TUBE_CORAL), true);
        var f = registerResourceBlock(n+"_fan", p -> new CoralFanBlock(df.get(),p), copyResourceProperties(() -> Blocks.TUBE_CORAL_FAN), false);
        var w = registerResourceBlock(n+"_wall_fan", p -> new CoralWallFanBlock(dw.get(),p), copyResourceProperties(() -> Blocks.TUBE_CORAL_WALL_FAN), false);
        ModItems.registerResourceItem(n+"_fan", p -> new StandingAndWallBlockItem(f.get(), w.get(), Direction.DOWN, p.useBlockDescriptionPrefix()));
        return new CoralSet(b,pl,f,w,db,dp,df,dw);
    }
    static { CORAL_NAMES.forEach(name -> CORALS.put(name, registerCoralSet(name))); }

    /* COPPER RAILS */
    public static final List<DeferredBlock<CopperRailBlock>> COPPER_RAILS = new ArrayList<>();
    private static DeferredBlock<CopperRailBlock> registerCopperRail(String name, int oxidation, boolean waxed) {
        var rail = registerResourceBlock(name, p -> new CopperRailBlock(oxidation,waxed,p), () -> {
            var p = BlockBehaviour.Properties.ofFullCopy(Blocks.POWERED_RAIL);
            if (!waxed && oxidation < 3) p.randomTicks();
            return p;
        }, true);
        COPPER_RAILS.add(rail);
        return rail;
    }
    public static final DeferredBlock<CopperRailBlock> COPPER_RAIL = registerCopperRail("copper_rail", 0, false);
    public static final DeferredBlock<CopperRailBlock> EXPOSED_COPPER_RAIL = registerCopperRail("exposed_copper_rail", 1, false);
    public static final DeferredBlock<CopperRailBlock> WEATHERED_COPPER_RAIL = registerCopperRail("weathered_copper_rail", 2, false);
    public static final DeferredBlock<CopperRailBlock> OXIDIZED_COPPER_RAIL = registerCopperRail("oxidized_copper_rail", 3, false);
    public static final DeferredBlock<CopperRailBlock> WAXED_COPPER_RAIL = registerCopperRail("waxed_copper_rail", 0, true);
    public static final DeferredBlock<CopperRailBlock> WAXED_EXPOSED_COPPER_RAIL = registerCopperRail("waxed_exposed_copper_rail", 1, true);
    public static final DeferredBlock<CopperRailBlock> WAXED_WEATHERED_COPPER_RAIL = registerCopperRail("waxed_weathered_copper_rail", 2, true);
    public static final DeferredBlock<CopperRailBlock> WAXED_OXIDIZED_COPPER_RAIL = registerCopperRail("waxed_oxidized_copper_rail", 3, true);
    public static final DeferredBlock<RailCrossingBlock> RAIL_CROSSING = registerResourceBlock("rail_crossing", RailCrossingBlock::new, copyResourceProperties(() -> Blocks.POWERED_RAIL), true);

    /* COLORED FLOWER POTS AND DECORATED POTS */
    public static final Map<DyeColor, DeferredBlock<FlowerPotBlock>> FLOWER_POTS = new EnumMap<>(DyeColor.class);
    public static final Map<DyeColor, DeferredBlock<DecoratedPotBlock>> DECORATED_POTS = new EnumMap<>(DyeColor.class);
    public record Potted(DyeColor color, Block plant, DeferredBlock<FlowerPotBlock> block) {}
    public static final List<Potted> POTTED = new ArrayList<>();
    private static final Set<String> POTTED_IDS=Set.of("potted_oak_sapling","potted_spruce_sapling","potted_birch_sapling","potted_jungle_sapling","potted_acacia_sapling","potted_dark_oak_sapling","potted_mangrove_propagule","potted_cherry_sapling","potted_pale_oak_sapling","potted_fern","potted_dandelion","potted_poppy","potted_blue_orchid","potted_allium","potted_azure_bluet","potted_red_tulip","potted_orange_tulip","potted_white_tulip","potted_pink_tulip","potted_oxeye_daisy","potted_cornflower","potted_lily_of_the_valley","potted_wither_rose","potted_red_mushroom","potted_brown_mushroom","potted_dead_bush","potted_cactus","potted_bamboo","potted_azalea_bush","potted_flowering_azalea_bush","potted_crimson_fungus","potted_warped_fungus","potted_crimson_roots","potted_warped_roots","potted_torchflower","potted_open_eyeblossom","potted_closed_eyeblossom");
    private static void registerColoredPots() {
        for (DyeColor c:DyeColor.values()) {
            String color=c.getName();
            var empty=registerResourceBlock(color+"_flower_pot",FlowerPotBlock::new,copyResourceProperties(()->Blocks.FLOWER_POT),true);
            FLOWER_POTS.put(c,empty);
            DECORATED_POTS.put(c,registerResourceBlock(color+"_decorated_pot",DecoratedPotBlock::new,copyResourceProperties(()->Blocks.DECORATED_POT),true));
            // All vanilla potted plants, discovered from the registry before mod block registration.
            for (Block b: BuiltInRegistries.BLOCK) {
                if (!(b instanceof FlowerPotBlock fp) || b==Blocks.FLOWER_POT) continue;
                if (!BuiltInRegistries.BLOCK.getKey(b).getNamespace().equals("minecraft")) continue;
                Block plant=fp.getPotted();
                String pth=BuiltInRegistries.BLOCK.getKey(b).getPath();
                if(!POTTED_IDS.contains(pth))continue;
                var full=registerResourceBlock(color+"_"+pth,p->new FlowerPotBlock(empty,()->plant,p),copyResourceProperties(()->b),false);
                POTTED.add(new Potted(c,plant,full));
            }
        }
    }
    static { registerColoredPots(); }

















    /* ======================================================= */
    /* CROPS                                                   */
    /* ======================================================= */

    /* ======================================================= */
    /* CABBAGE CROP                                            */
    /* ======================================================= */

    public static final DeferredBlock<CabbageCrop> CABBAGE_CROP =
            BLOCKS.registerBlock("cabbage_crop",
                    properties -> new CabbageCrop(
                            properties
                                    .noCollision()
                                    .noOcclusion()
                                    .instabreak()
                                    .randomTicks()
                                    .sound(BlockSoundSets.CROP)
                                    .pushReaction(PushReaction.POPPED)
                    ));

    /* ======================================================= */
    /* ONION CROP                                              */
    /* ======================================================= */

    public static final DeferredBlock<OnionCrop> ONION_CROP =
            BLOCKS.registerBlock("onion_crop",
                    properties -> new OnionCrop(
                            properties
                                    .noCollision()
                                    .noOcclusion()
                                    .instabreak()
                                    .randomTicks()
                                    .sound(BlockSoundSets.CROP)
                                    .pushReaction(PushReaction.POPPED)
                    ));

    /* ======================================================= */
    /* TOMATO CROP                                             */
    /* ======================================================= */

    public static final DeferredBlock<TomatoCrop> TOMATO_CROP =
            BLOCKS.registerBlock("tomato_crop",
                    properties -> new TomatoCrop(
                            properties
                                    .noCollision()
                                    .noOcclusion()
                                    .instabreak()
                                    .randomTicks()
                                    .sound(BlockSoundSets.CROP)
                                    .pushReaction(PushReaction.POPPED)
                    ));

    /* ======================================================= */
    /* CORN CROP                                               */
    /* ======================================================= */

    public static final DeferredBlock<CornCrop> CORN_CROP =
            BLOCKS.registerBlock("corn_crop",
                    properties -> new CornCrop(
                            properties
                                    .noCollision()
                                    .noOcclusion()
                                    .instabreak()
                                    .randomTicks()
                                    .sound(BlockSoundSets.CROP)
                                    .pushReaction(PushReaction.POPPED)
                    ));

    /* ======================================================= */
    /* RICE CROP - ROOT                                        */
    /* ======================================================= */

    public static final DeferredBlock<RiceRoot> RICE_CROP =
            BLOCKS.registerBlock("rice_crop",
                    properties -> new RiceRoot(
                            properties
                                    .noCollision()
                                    .noOcclusion()
                                    .instabreak()
                                    .randomTicks()
                                    .sound(BlockSoundSets.CROP)
                                    .pushReaction(PushReaction.POPPED)
                    ));

    /* ======================================================= */
    /* RICE CROP - PANICLES                                    */
    /* ======================================================= */

    public static final DeferredBlock<RicePanicles> RICE_PANICLES =
            BLOCKS.registerBlock("rice_panicles",
                    properties -> new RicePanicles(
                            properties
                                    .noCollision()
                                    .noOcclusion()
                                    .instabreak()
                                    .randomTicks()
                                    .sound(BlockSoundSets.CROP)
                                    .pushReaction(PushReaction.POPPED)
                    ));

    /* ======================================================= */
    /* CAULIFLOWER CROP                                        */
    /* ======================================================= */

    public static final DeferredBlock<CauliflowerCrop> CAULIFLOWER_CROP =
            BLOCKS.registerBlock(
                    "cauliflower_crop",
                    properties -> new CauliflowerCrop(
                            properties
                                    .noCollision()
                                    .noOcclusion()
                                    .instabreak()
                                    .randomTicks()
                                    .sound(BlockSoundSets.CROP)
                                    .pushReaction(PushReaction.POPPED)
                    )
            );



    /* ======================================================= */
    /* WILD CROPS                                              */
    /* ======================================================= */

    /* WILD CARROTS */

    public static final DeferredBlock<WildPlant> WILD_CARROTS =
            registerWildCrop("wild_carrots");

    /* WILD POTATOES */

    public static final DeferredBlock<WildPlant> WILD_POTATOES =
            registerWildCrop("wild_potatoes");

    /* WILD BEETROOTS */

    public static final DeferredBlock<WildPlant> WILD_BEETROOTS =
            registerWildCrop("wild_beetroots");

    /* WILD CABBAGES */

    public static final DeferredBlock<WildPlant> WILD_CABBAGES =
            registerWildCrop("wild_cabbages");

    /* WILD ONIONS */

    public static final DeferredBlock<WildPlant> WILD_ONIONS =
            registerWildCrop("wild_onions");

    /* WILD CORN */

    public static final DeferredBlock<WildPlant> WILD_CORN =
            registerWildCrop("wild_corn");

    /* WILD TOMATOES */

    public static final DeferredBlock<WildPlant> WILD_TOMATOES =
            registerWildCrop("wild_tomatoes");

    /* ======================================================= */
    /* WILD RICE - DOUBLE HEIGHT                               */
    /* ======================================================= */

    public static final DeferredBlock<DoublePlantBlock> WILD_RICE =
            BLOCKS.registerBlock("wild_rice",
                    properties -> new DoublePlantBlock(
                            properties
                                    .noCollision()
                                    .noOcclusion()
                                    .instabreak()
                                    .sound(BlockSoundSets.GRASS)
                                    .pushReaction(PushReaction.POPPED)
                    ));

    // PENDIENTE WILD CAULIFLOWER






    /* ======================================================= */
    /* CROP CRATES                                             */
    /* ======================================================= */

    /* POTATO CRATE */

    public static final DeferredBlock<Block> POTATO_CRATE =
            registerCropCrate("potato_crate");

    /* CARROT CRATE */

    public static final DeferredBlock<Block> CARROT_CRATE =
            registerCropCrate("carrot_crate");

    /* BEETROOT CRATE */

    public static final DeferredBlock<Block> BEETROOT_CRATE =
            registerCropCrate("beetroot_crate");

    /* CABBAGE CRATE */

    public static final DeferredBlock<Block> CABBAGE_CRATE =
            registerCropCrate("cabbage_crate");

    /* ONION CRATE */

    public static final DeferredBlock<Block> ONION_CRATE =
            registerCropCrate("onion_crate");

    /* TOMATO CRATE */

    public static final DeferredBlock<Block> TOMATO_CRATE =
            registerCropCrate("tomato_crate");

    /* CORN CRATE */

    public static final DeferredBlock<Block> CORN_CRATE =
            registerCropCrate("corn_crate");

    /* ======================================================= */
    /* RICE BAG                                                */
    /* ======================================================= */

    public static final DeferredBlock<Block> RICE_BAG =
            registerBlock("rice_bag",
                    properties -> new Block(
                            properties
                                    .strength(0.8f)
                                    .sound(BlockSoundSets.WOOL)
                    ));


    /* ======================================================= */
    /* FRUIT BLOCKS                                            */
    /* ======================================================= */

    /* APPLE BLOCK */

    public static final DeferredBlock<Block> APPLE_BLOCK =
            registerFruitBlock("apple_block");

    /* GOLDEN APPLE BLOCK */

    public static final DeferredBlock<Block> GOLDEN_APPLE_BLOCK =
            registerFruitBlock("golden_apple_block");

    /* ORANGE BLOCK */

    public static final DeferredBlock<Block> ORANGE_BLOCK =
            registerFruitBlock("orange_block");

    /* PEAR BLOCK */

    public static final DeferredBlock<Block> PEAR_BLOCK =
            registerFruitBlock("pear_block");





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
                            .sound(BlockSoundSets.GRASS)
                            .offsetType(BlockBehaviour.OffsetType.XZ)
                            .pushReaction(PushReaction.POPPED)
            );
    public static final DeferredBlock<TallFlowerBlock> BLACK_DAHLIA =
            BLOCKS.registerBlock("black_dahlia",
                    TallFlowerBlock::new,
                    properties -> properties
                            .mapColor(MapColor.PLANT)
                            .noCollision()
                            .noOcclusion()
                            .instabreak()
                            .sound(BlockSoundSets.GRASS)
                            .offsetType(BlockBehaviour.OffsetType.XZ)
                            .pushReaction(PushReaction.POPPED)
            );















    /* ======================================================= */
    /* CHALK BLOCK SETS                                        */
    /* ======================================================= */

    public record ChalkBlockSet(
            DeferredBlock<Block> block,
            DeferredBlock<StairBlock> stairs,
            DeferredBlock<SlabBlock> slab,
            DeferredBlock<WallBlock> wall
    ) {}

    /* ======================================================= */
    /* NATURAL CHALK                                           */
    /* ======================================================= */

    public static final ChalkBlockSet CHALK_SET =
            registerChalkSet("chalk");

    public static final DeferredBlock<Block> CHALK =
            CHALK_SET.block();

    public static final DeferredBlock<StairBlock> CHALK_STAIRS =
            CHALK_SET.stairs();

    public static final DeferredBlock<SlabBlock> CHALK_SLAB =
            CHALK_SET.slab();

    public static final DeferredBlock<WallBlock> CHALK_WALL =
            CHALK_SET.wall();

    /* ======================================================= */
    /* NATURAL POLISHED CHALK                                  */
    /* ======================================================= */

    public static final ChalkBlockSet POLISHED_CHALK_SET =
            registerChalkSet("polished_chalk");

    public static final DeferredBlock<Block> POLISHED_CHALK =
            POLISHED_CHALK_SET.block();

    public static final DeferredBlock<StairBlock> POLISHED_CHALK_STAIRS =
            POLISHED_CHALK_SET.stairs();

    public static final DeferredBlock<SlabBlock> POLISHED_CHALK_SLAB =
            POLISHED_CHALK_SET.slab();

    public static final DeferredBlock<WallBlock> POLISHED_CHALK_WALL =
            POLISHED_CHALK_SET.wall();

    /* ======================================================= */
    /* NATURAL CHALK TILES                                      */
    /* ======================================================= */

    public static final ChalkBlockSet CHALK_TILES_SET =
            registerChalkSet("chalk_tiles");

    public static final DeferredBlock<Block> CHALK_TILES =
            CHALK_TILES_SET.block();

    public static final DeferredBlock<StairBlock> CHALK_TILES_STAIRS =
            CHALK_TILES_SET.stairs();

    public static final DeferredBlock<SlabBlock> CHALK_TILES_SLAB =
            CHALK_TILES_SET.slab();

    public static final DeferredBlock<WallBlock> CHALK_TILES_WALL =
            CHALK_TILES_SET.wall();

    /* ======================================================= */
    /* COLOURED CHALK BLOCK SETS                                */
    /* ======================================================= */

    public static final Map<DyeColor, ChalkBlockSet> COLOURED_CHALK =
            new EnumMap<>(DyeColor.class);

    public static final Map<DyeColor, ChalkBlockSet> COLOURED_POLISHED_CHALK =
            new EnumMap<>(DyeColor.class);

    public static final Map<DyeColor, ChalkBlockSet> COLOURED_CHALK_TILES =
            new EnumMap<>(DyeColor.class);

    static {
        for (DyeColor color : DyeColor.values()) {

            String prefix = color.getSerializedName() + "_";

            COLOURED_CHALK.put(
                    color,
                    registerChalkSet(prefix + "chalk")
            );

            COLOURED_POLISHED_CHALK.put(
                    color,
                    registerChalkSet(prefix + "polished_chalk")
            );

            COLOURED_CHALK_TILES.put(
                    color,
                    registerChalkSet(prefix + "chalk_tiles")
            );
        }
    }




    /* ======================================================= */
    /* MULTIFACE CHALK MARK                                    */
    /* ======================================================= */

    public static final DeferredBlock<ChalkMarkBlock> CHALK_MARK =

            BLOCKS.registerBlock(

                    "chalk_mark",

                    ChalkMarkBlock::new,

                    () -> BlockBehaviour.Properties.of()

                            .instabreak()
                            .noCollision()
                            .noOcclusion()
                            .noLootTable()

                            .sound(BlockSoundSets.STONE)

                            .pushReaction(PushReaction.POPPED)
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
                                    .sound(BlockSoundSets.AMETHYST_BLOCK)
                    )
            );
    // Budding Ruby
    public static final DeferredBlock<RubyBuddingBlock> BUDDING_RUBY =
            BLOCKS.registerBlock("budding_ruby",
                    properties -> new RubyBuddingBlock(
                            properties
                                    .strength(1.5f)
                                    .sound(BlockSoundSets.AMETHYST_BLOCK)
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
                                    .sound(BlockSoundSets.SMALL_AMETHYST_BUD)
                                    .noOcclusion()
                                    .lightLevel(state -> 1)
                                    .pushReaction(PushReaction.POPPED)
                    )
            );
    // Medium Ruby Bud
    public static final DeferredBlock<AmethystClusterBlock> MEDIUM_RUBY_BUD =
            BLOCKS.registerBlock("medium_ruby_bud",
                    properties -> new AmethystClusterBlock(
                            4, 3,
                            properties
                                    .strength(1.5f)
                                    .sound(BlockSoundSets.MEDIUM_AMETHYST_BUD)
                                    .noOcclusion()
                                    .lightLevel(state -> 2)
                                    .pushReaction(PushReaction.POPPED)
                    )
            );
    // Large Ruby Bud
    public static final DeferredBlock<AmethystClusterBlock> LARGE_RUBY_BUD =
            BLOCKS.registerBlock("large_ruby_bud",
                    properties -> new AmethystClusterBlock(
                            5, 3,
                            properties
                                    .strength(1.5f)
                                    .sound(BlockSoundSets.LARGE_AMETHYST_BUD)
                                    .noOcclusion()
                                    .lightLevel(state -> 4)
                                    .pushReaction(PushReaction.POPPED)
                    )
            );
    // Ruby Cluster
    public static final DeferredBlock<AmethystClusterBlock> RUBY_CLUSTER =
            BLOCKS.registerBlock("ruby_cluster",
                    properties -> new AmethystClusterBlock(
                            7, 3,
                            properties
                                    .strength(1.5f)
                                    .sound(BlockSoundSets.AMETHYST_CLUSTER)
                                    .noOcclusion()
                                    .lightLevel(state -> 5)
                                    .pushReaction(PushReaction.POPPED)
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
                                    .sound(BlockSoundSets.AMETHYST_BLOCK)
                    )
            );
    // Budding Morion
    public static final DeferredBlock<MorionBuddingBlock> BUDDING_MORION =
            BLOCKS.registerBlock("budding_morion",
                    properties -> new MorionBuddingBlock(
                            properties
                                    .strength(1.5f)
                                    .sound(BlockSoundSets.AMETHYST_BLOCK)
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
                                    .sound(BlockSoundSets.SMALL_AMETHYST_BUD)
                                    .noOcclusion()
                                    .lightLevel(state -> 1)
                                    .pushReaction(PushReaction.POPPED)
                    )
            );
    // Medium Morion Bud
    public static final DeferredBlock<AmethystClusterBlock> MEDIUM_MORION_BUD =
            BLOCKS.registerBlock("medium_morion_bud",
                    properties -> new AmethystClusterBlock(
                            4, 3,
                            properties
                                    .strength(1.5f)
                                    .sound(BlockSoundSets.MEDIUM_AMETHYST_BUD)
                                    .noOcclusion()
                                    .lightLevel(state -> 2)
                                    .pushReaction(PushReaction.POPPED)
                    )
            );
    // Large Morion Bud
    public static final DeferredBlock<AmethystClusterBlock> LARGE_MORION_BUD =
            BLOCKS.registerBlock("large_morion_bud",
                    properties -> new AmethystClusterBlock(
                            5, 3,
                            properties
                                    .strength(1.5f)
                                    .sound(BlockSoundSets.LARGE_AMETHYST_BUD)
                                    .noOcclusion()
                                    .lightLevel(state -> 4)
                                    .pushReaction(PushReaction.POPPED)
                    )
            );
    // Morion Cluster
    public static final DeferredBlock<AmethystClusterBlock> MORION_CLUSTER =
            BLOCKS.registerBlock("morion_cluster",
                    properties -> new AmethystClusterBlock(
                            7, 3,
                            properties
                                    .strength(1.5f)
                                    .sound(BlockSoundSets.AMETHYST_CLUSTER)
                                    .noOcclusion()
                                    .lightLevel(state -> 5)
                                    .pushReaction(PushReaction.POPPED)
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
                                    .sound(BlockSoundSets.AMETHYST_BLOCK)
                    )
            );
    // Budding Sapphire
    public static final DeferredBlock<SapphireBuddingBlock> BUDDING_SAPPHIRE =
            BLOCKS.registerBlock("budding_sapphire",
                    properties -> new SapphireBuddingBlock(
                            properties
                                    .strength(1.5f)
                                    .sound(BlockSoundSets.AMETHYST_BLOCK)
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
                                    .sound(BlockSoundSets.SMALL_AMETHYST_BUD)
                                    .noOcclusion()
                                    .lightLevel(state -> 1)
                                    .pushReaction(PushReaction.POPPED)
                    )
            );
    // Medium Sapphire Bud
    public static final DeferredBlock<AmethystClusterBlock> MEDIUM_SAPPHIRE_BUD =
            BLOCKS.registerBlock("medium_sapphire_bud",
                    properties -> new AmethystClusterBlock(
                            4, 3,
                            properties
                                    .strength(1.5f)
                                    .sound(BlockSoundSets.MEDIUM_AMETHYST_BUD)
                                    .noOcclusion()
                                    .lightLevel(state -> 2)
                                    .pushReaction(PushReaction.POPPED)
                    )
            );
    // Large Sapphire Bud
    public static final DeferredBlock<AmethystClusterBlock> LARGE_SAPPHIRE_BUD =
            BLOCKS.registerBlock("large_sapphire_bud",
                    properties -> new AmethystClusterBlock(
                            5, 3,
                            properties
                                    .strength(1.5f)
                                    .sound(BlockSoundSets.LARGE_AMETHYST_BUD)
                                    .noOcclusion()
                                    .lightLevel(state -> 4)
                                    .pushReaction(PushReaction.POPPED)
                    )
            );
    // Sapphire Cluster
    public static final DeferredBlock<AmethystClusterBlock> SAPPHIRE_CLUSTER =
            BLOCKS.registerBlock("sapphire_cluster",
                    properties -> new AmethystClusterBlock(
                            7, 3,
                            properties
                                    .strength(1.5f)
                                    .sound(BlockSoundSets.AMETHYST_CLUSTER)
                                    .noOcclusion()
                                    .lightLevel(state -> 5)
                                    .pushReaction(PushReaction.POPPED)
                    )
            );

    // BLOCKSETS GEODES
    public static final DeferredBlock<Block> AMETHYST_BRICKS = registerResourceBlock("amethyst_bricks", Block::new, copyResourceProperties(() -> Blocks.AMETHYST_BLOCK), true);
    public static final DeferredBlock<StairBlock> AMETHYST_BRICKS_STAIRS = registerResourceBlock("amethyst_bricks_stairs", p -> new StairBlock(AMETHYST_BRICKS.get().defaultBlockState(), p), copyResourceProperties(() -> Blocks.AMETHYST_BLOCK), true);
    public static final DeferredBlock<SlabBlock> AMETHYST_BRICKS_SLAB = registerResourceBlock("amethyst_bricks_slab", SlabBlock::new, copyResourceProperties(() -> Blocks.AMETHYST_BLOCK), true);
    public static final DeferredBlock<WallBlock> AMETHYST_BRICKS_WALL = registerResourceBlock("amethyst_bricks_wall", WallBlock::new, copyResourceProperties(() -> Blocks.AMETHYST_BLOCK), true);
    public static final DeferredBlock<Block> AMETHYST_TILES = registerResourceBlock("amethyst_tiles", Block::new, copyResourceProperties(() -> Blocks.AMETHYST_BLOCK), true);
    public static final DeferredBlock<StairBlock> AMETHYST_TILES_STAIRS = registerResourceBlock("amethyst_tiles_stairs", p -> new StairBlock(AMETHYST_TILES.get().defaultBlockState(), p), copyResourceProperties(() -> Blocks.AMETHYST_BLOCK), true);
    public static final DeferredBlock<SlabBlock> AMETHYST_TILES_SLAB = registerResourceBlock("amethyst_tiles_slab", SlabBlock::new, copyResourceProperties(() -> Blocks.AMETHYST_BLOCK), true);
    public static final DeferredBlock<WallBlock> AMETHYST_TILES_WALL = registerResourceBlock("amethyst_tiles_wall", WallBlock::new, copyResourceProperties(() -> Blocks.AMETHYST_BLOCK), true);
    public static final DeferredBlock<Block> RUBY_BRICKS = registerResourceBlock("ruby_bricks", Block::new, copyResourceProperties(RUBY_BLOCK), true);
    public static final DeferredBlock<StairBlock> RUBY_BRICKS_STAIRS = registerResourceBlock("ruby_bricks_stairs", p -> new StairBlock(RUBY_BRICKS.get().defaultBlockState(), p), copyResourceProperties(RUBY_BLOCK), true);
    public static final DeferredBlock<SlabBlock> RUBY_BRICKS_SLAB = registerResourceBlock("ruby_bricks_slab", SlabBlock::new, copyResourceProperties(RUBY_BLOCK), true);
    public static final DeferredBlock<WallBlock> RUBY_BRICKS_WALL = registerResourceBlock("ruby_bricks_wall", WallBlock::new, copyResourceProperties(RUBY_BLOCK), true);
    public static final DeferredBlock<Block> RUBY_TILES = registerResourceBlock("ruby_tiles", Block::new, copyResourceProperties(RUBY_BLOCK), true);
    public static final DeferredBlock<StairBlock> RUBY_TILES_STAIRS = registerResourceBlock("ruby_tiles_stairs", p -> new StairBlock(RUBY_TILES.get().defaultBlockState(), p), copyResourceProperties(RUBY_BLOCK), true);
    public static final DeferredBlock<SlabBlock> RUBY_TILES_SLAB = registerResourceBlock("ruby_tiles_slab", SlabBlock::new, copyResourceProperties(RUBY_BLOCK), true);
    public static final DeferredBlock<WallBlock> RUBY_TILES_WALL = registerResourceBlock("ruby_tiles_wall", WallBlock::new, copyResourceProperties(RUBY_BLOCK), true);
    public static final DeferredBlock<Block> SAPPHIRE_BRICKS = registerResourceBlock("sapphire_bricks", Block::new, copyResourceProperties(SAPPHIRE_BLOCK), true);
    public static final DeferredBlock<StairBlock> SAPPHIRE_BRICKS_STAIRS = registerResourceBlock("sapphire_bricks_stairs", p -> new StairBlock(SAPPHIRE_BRICKS.get().defaultBlockState(), p), copyResourceProperties(SAPPHIRE_BLOCK), true);
    public static final DeferredBlock<SlabBlock> SAPPHIRE_BRICKS_SLAB = registerResourceBlock("sapphire_bricks_slab", SlabBlock::new, copyResourceProperties(SAPPHIRE_BLOCK), true);
    public static final DeferredBlock<WallBlock> SAPPHIRE_BRICKS_WALL = registerResourceBlock("sapphire_bricks_wall", WallBlock::new, copyResourceProperties(SAPPHIRE_BLOCK), true);
    public static final DeferredBlock<Block> SAPPHIRE_TILES = registerResourceBlock("sapphire_tiles", Block::new, copyResourceProperties(SAPPHIRE_BLOCK), true);
    public static final DeferredBlock<StairBlock> SAPPHIRE_TILES_STAIRS = registerResourceBlock("sapphire_tiles_stairs", p -> new StairBlock(SAPPHIRE_TILES.get().defaultBlockState(), p), copyResourceProperties(SAPPHIRE_BLOCK), true);
    public static final DeferredBlock<SlabBlock> SAPPHIRE_TILES_SLAB = registerResourceBlock("sapphire_tiles_slab", SlabBlock::new, copyResourceProperties(SAPPHIRE_BLOCK), true);
    public static final DeferredBlock<WallBlock> SAPPHIRE_TILES_WALL = registerResourceBlock("sapphire_tiles_wall", WallBlock::new, copyResourceProperties(SAPPHIRE_BLOCK), true);
    public static final DeferredBlock<Block> MORION_BRICKS = registerResourceBlock("morion_bricks", Block::new, copyResourceProperties(MORION_BLOCK), true);
    public static final DeferredBlock<StairBlock> MORION_BRICKS_STAIRS = registerResourceBlock("morion_bricks_stairs", p -> new StairBlock(MORION_BRICKS.get().defaultBlockState(), p), copyResourceProperties(MORION_BLOCK), true);
    public static final DeferredBlock<SlabBlock> MORION_BRICKS_SLAB = registerResourceBlock("morion_bricks_slab", SlabBlock::new, copyResourceProperties(MORION_BLOCK), true);
    public static final DeferredBlock<WallBlock> MORION_BRICKS_WALL = registerResourceBlock("morion_bricks_wall", WallBlock::new, copyResourceProperties(MORION_BLOCK), true);
    public static final DeferredBlock<Block> MORION_TILES = registerResourceBlock("morion_tiles", Block::new, copyResourceProperties(MORION_BLOCK), true);
    public static final DeferredBlock<StairBlock> MORION_TILES_STAIRS = registerResourceBlock("morion_tiles_stairs", p -> new StairBlock(MORION_TILES.get().defaultBlockState(), p), copyResourceProperties(MORION_BLOCK), true);
    public static final DeferredBlock<SlabBlock> MORION_TILES_SLAB = registerResourceBlock("morion_tiles_slab", SlabBlock::new, copyResourceProperties(MORION_BLOCK), true);
    public static final DeferredBlock<WallBlock> MORION_TILES_WALL = registerResourceBlock("morion_tiles_wall", WallBlock::new, copyResourceProperties(MORION_BLOCK), true);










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

    /* POPLAR */
    public static final DeferredBlock<WallBlock> POPLAR_LOG_WALL =
            registerLogWall(Blocks.POPLAR_LOG);

    public static final DeferredBlock<WallBlock> STRIPPED_POPLAR_LOG_WALL =
            registerLogWall(Blocks.STRIPPED_POPLAR_LOG);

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
                                    .sound(BlockSoundSets.GLASS)
                                    .noOcclusion()
                    )
            );
    public static final DeferredBlock<IronBarsBlock> METAL_FRAMED_GLASS_PANE =
            registerBlock("metal_framed_glass_pane",
                    properties -> new IronBarsBlock(
                            properties
                                    .strength(0.3f)
                                    .sound(BlockSoundSets.GLASS)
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
                                    .sound(BlockSoundSets.GLASS)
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
                                            .sound(BlockSoundSets.GLASS)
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
                                            .sound(BlockSoundSets.GLASS)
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
                            .sound(BlockSoundSets.STONE)));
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
                            .sound(BlockSoundSets.STONE))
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
                            .sound(BlockSoundSets.STONE)
            )
    );
    public static final DeferredBlock<SlabBlock>
            TERRACOTTA_SLAB = registerBlock(
            "terracotta_slab",
            properties -> new SlabBlock(
                    properties.strength(1.25f)
                            .requiresCorrectToolForDrops()
                            .sound(BlockSoundSets.STONE)
            )
    );
    public static final DeferredBlock<WallBlock> TERRACOTTA_WALL =
            registerBlock("terracotta_wall",
                    properties -> new WallBlock(
                            properties
                                    .strength(1.25f, 4.2f)
                                    .requiresCorrectToolForDrops()
                                    .sound(BlockSoundSets.STONE)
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
                                    .sound(BlockSoundSets.STONE)
                    )
            );
            VANILLA_TERRACOTTA_STAIRS.put(color, stairs);
            // Register slabs
            DeferredBlock<SlabBlock> slab = registerBlock(
                    color.getName() + "_terracotta_slab",
                    properties -> new SlabBlock(
                            properties.strength(1.25f)
                                    .requiresCorrectToolForDrops()
                                    .sound(BlockSoundSets.STONE)
                    )
            );
            VANILLA_TERRACOTTA_SLABS.put(color, slab);
            // Walls
            DeferredBlock<WallBlock> wall = registerBlock(
                    color.getName() + "_terracotta_wall",
                    properties -> new WallBlock(
                            properties.strength(1.25f, 4.2f)
                                    .requiresCorrectToolForDrops()
                                    .sound(BlockSoundSets.STONE)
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
                    .requiresCorrectToolForDrops().sound(BlockSoundSets.STONE)));
    public static final DeferredBlock<StairBlock>
            TERRACOTTA_BRICK_STAIRS = registerBlock(
            "terracotta_brick_stairs",
            properties -> new StairBlock(
                    TERRACOTTA_BRICKS.get().defaultBlockState(),
                    properties.strength(4f)
                            .requiresCorrectToolForDrops()
                            .sound(BlockSoundSets.STONE)
            )
    );
    public static final DeferredBlock<SlabBlock>
            TERRACOTTA_BRICK_SLAB = registerBlock(
            "terracotta_brick_slab",
            properties -> new SlabBlock(
                    properties.strength(4f)
                            .requiresCorrectToolForDrops()
                            .sound(BlockSoundSets.STONE)
            )
    );
    public static final DeferredBlock<WallBlock> TERRACOTTA_BRICK_WALL =
            registerBlock("terracotta_brick_wall",
                    properties -> new WallBlock(
                            properties
                                    .strength(4.0f)
                                    .requiresCorrectToolForDrops()
                                    .sound(BlockSoundSets.STONE)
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
                            .sound(BlockSoundSets.STONE))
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
                                    .sound(BlockSoundSets.STONE)
                    )
            );
            COLOURED_TERRACOTTA_BRICK_STAIRS.put(color, stairs);
            // Slabs
            DeferredBlock<SlabBlock> slab = registerBlock(
                    color.getName() + "_terracotta_brick_slab",
                    properties -> new SlabBlock(
                            properties.strength(4f)
                                    .requiresCorrectToolForDrops()
                                    .sound(BlockSoundSets.STONE)
                    )
            );
            COLOURED_TERRACOTTA_BRICK_SLABS.put(color, slab);
            // Walls
            DeferredBlock<WallBlock> wall = registerBlock(
                    color.getName() + "_terracotta_brick_wall",
                    properties -> new WallBlock(
                            properties.strength(4f)
                                    .requiresCorrectToolForDrops()
                                    .sound(BlockSoundSets.STONE)
                    )
            );
            COLOURED_TERRACOTTA_BRICK_WALLS.put(color, wall);
        }
    }

    /* ======================================================= */
    /* CONCRETE WALLS                                          */
    /* ======================================================= */

    public static final Map<DyeColor, DeferredBlock<WallBlock>>
            CONCRETE_WALLS = new EnumMap<>(DyeColor.class);

    static {
        for (DyeColor color : DyeColor.values()) {

            CONCRETE_WALLS.put(
                    color,
                    registerBlock(
                            color.getName() + "_concrete_wall",
                            p -> new WallBlock(
                                    p.strength(1.8f, 1.8f)
                                            .requiresCorrectToolForDrops()
                                            .sound(BlockSoundSets.STONE)
                            )
                    )
            );
        }
    }





    /* OTHER REGISTERS */
    public static Block getVanillaConcrete(DyeColor color) {
        return BuiltInRegistries.BLOCK.getValue(
                Identifier.withDefaultNamespace(
                        color.getName() + "_concrete"
                )
        );
    }

    /* ======================================================= */
    /* WILD CROP HELPER                                        */
    /* ======================================================= */
    private static DeferredBlock<WildPlant> registerWildCrop(String name) {

        return registerBlock(name,
                properties -> new WildPlant(
                        properties
                                .noCollision()
                                .noOcclusion()
                                .instabreak()
                                .sound(BlockSoundSets.GRASS)
                                .pushReaction(PushReaction.POPPED)
                ));
    }

    /* ======================================================= */
    /* FRUIT BLOCK HELPER                                      */
    /* ======================================================= */
    private static DeferredBlock<Block> registerFruitBlock(String name) {

        return registerBlock(name,
                properties -> new Block(
                        properties
                                .strength(0.8f)
                                .sound(BlockSoundSets.WOOL)
                ));
    }

    /* ======================================================= */
    /* CROP CRATE HELPER                                       */
    /* ======================================================= */
    private static DeferredBlock<Block> registerCropCrate(String name) {

        return registerBlock(
                name,
                properties -> new CropCrateBlock(
                        properties
                                .strength(2.0f, 3.0f)
                                .sound(BlockSoundSets.WOOD)
                )
        );
    }

    /* ======================================================= */
    /* CHALK BLOCK SET HELPER                                   */
    /* ======================================================= */

    private static ChalkBlockSet registerChalkSet(String name) {

        DeferredBlock<Block> block =
                registerBlock(name,
                        properties -> new Block(
                                properties
                                        .strength(1.25f, 4.0f)
                                        .sound(BlockSoundSets.STONE)
                                        .requiresCorrectToolForDrops()
                        ));

        DeferredBlock<StairBlock> stairs =
                registerBlock(name + "_stairs",
                        properties -> new StairBlock(
                                block.get().defaultBlockState(),
                                properties
                                        .strength(1.25f, 4.0f)
                                        .sound(BlockSoundSets.STONE)
                                        .requiresCorrectToolForDrops()
                        ));

        DeferredBlock<SlabBlock> slab =
                registerBlock(name + "_slab",
                        properties -> new SlabBlock(
                                properties
                                        .strength(1.25f, 4.0f)
                                        .sound(BlockSoundSets.STONE)
                                        .requiresCorrectToolForDrops()
                        ));

        DeferredBlock<WallBlock> wall =
                registerBlock(name + "_wall",
                        properties -> new WallBlock(
                                properties
                                        .strength(1.25f, 4.0f)
                                        .sound(BlockSoundSets.STONE)
                                        .requiresCorrectToolForDrops()
                        ));

        return new ChalkBlockSet(
                block,
                stairs,
                slab,
                wall
        );
    }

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
                            .sound(log.defaultBlockState().getSounds().orElse(BlockSoundSets.WOOD))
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
