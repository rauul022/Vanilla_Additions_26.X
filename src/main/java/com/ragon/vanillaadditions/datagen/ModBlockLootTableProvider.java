package com.ragon.vanillaadditions.datagen;

import com.ragon.vanillaadditions.block.ModBlocks;
import com.ragon.vanillaadditions.block.ModVerticalSlabs;
import com.ragon.vanillaadditions.block.custom.*;
import com.ragon.vanillaadditions.block.head.ModMobHeads;
import com.ragon.vanillaadditions.block.head.ModSkullType;
import com.ragon.vanillaadditions.item.ModItems;
import net.minecraft.advancements.predicates.StatePropertiesPredicate;
import net.minecraft.core.Holder;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.BeetrootBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DoublePlantBlock;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.minecraft.data.loot.LootTableSubProvider;
import net.minecraft.world.level.storage.loot.predicates.MatchBlock;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;

import java.util.Set;
import java.util.stream.Stream;

public class ModBlockLootTableProvider extends BlockLootSubProvider {
    public ModBlockLootTableProvider(
            LootTableSubProvider.Context output
    ) {
        super(
                Set.of(),
                FeatureFlags.REGISTRY.allFlags(),
                output
        );
    }

    @Override
    protected void generate() {
        // VERTICAL SLABS
        ModVerticalSlabs.blocks().forEach(slab ->
                add(slab, createSlabItemTable(slab))
        );



        /* ======================================================= */
        /* LEAD ORE */
        /* ======================================================= */
        dropSelf(ModBlocks.RAW_LEAD_BLOCK.get());
        add(ModBlocks.LEAD_ORE.get(),
                createMultipleOreDrops(ModBlocks.LEAD_ORE.get(), ModItems.RAW_LEAD.get(), 2, 4));
        add(ModBlocks.DEEPSLATE_LEAD_ORE.get(),
                createMultipleOreDrops(ModBlocks.DEEPSLATE_LEAD_ORE.get(), ModItems.RAW_LEAD.get(), 3, 7));



        // PEDESTAL
        dropSelf(ModBlocks.PEDESTAL.get());

        // ALLOY FURNACE
        dropSelf(ModBlocks.ALLOY_FURNACE.get());










        /* ======================================================= */
        /* BLUE BERRY BUSH                                         */
        /* ======================================================= */

        this.add(
                ModBlocks.BLUE_BERRY_BUSH.get(),
                this::createBlueBerryBushDrops
        );

        /* ======================================================= */
        /* FOUL BERRY BUSH                                         */
        /* ======================================================= */

        this.add(
                ModBlocks.FOUL_BERRY_BUSH.get(),
                this::createFoulBerryBushDrops
        );




        /* ======================================================= */
        /* JADE                                                    */
        /* ======================================================= */

        add(
                ModBlocks.JADE_ORE.get(),
                createMultipleOreDrops(
                        ModBlocks.JADE_ORE.get(),
                        ModItems.JADE.get(),
                        4, 9
                )
        );

        add(
                ModBlocks.DEEPSLATE_JADE_ORE.get(),
                createMultipleOreDrops(
                        ModBlocks.DEEPSLATE_JADE_ORE.get(),
                        ModItems.JADE.get(),
                        4, 9
                )
        );

        /* JADE BLOCKSET */

        dropSelf(ModBlocks.JADE_BLOCK.get());
        dropSelf(ModBlocks.JADE_STAIRS.get());
        add(ModBlocks.JADE_SLAB.get(),createSlabItemTable(ModBlocks.JADE_SLAB.get()));
        dropSelf(ModBlocks.JADE_WALL.get());

        dropSelf(ModBlocks.JADE_BRICKS.get());
        dropSelf(ModBlocks.JADE_BRICK_STAIRS.get());
        add(ModBlocks.JADE_BRICK_SLAB.get(),createSlabItemTable(ModBlocks.JADE_BRICK_SLAB.get()));
        dropSelf(ModBlocks.JADE_BRICK_WALL.get());

        dropSelf(ModBlocks.JADE_TILES.get());
        dropSelf(ModBlocks.JADE_TILE_STAIRS.get());
        add(ModBlocks.JADE_TILE_SLAB.get(),createSlabItemTable(ModBlocks.JADE_TILE_SLAB.get()));
        dropSelf(ModBlocks.JADE_TILE_WALL.get());


        /* CONCRETE WALLS */

        ModBlocks.CONCRETE_WALLS.values().forEach(
                wall -> dropSelf(wall.get())
        );

        /* SAWMILL */

        dropSelf(ModBlocks.SAWMILL.get());



        // PENDIENTE RECOLOCAR:
        add(ModBlocks.ALUMINIUM_ORE.get(), createMultipleOreDrops(ModBlocks.ALUMINIUM_ORE.get(), ModItems.RAW_ALUMINIUM.get(), 2, 4));
        add(ModBlocks.DEEPSLATE_ALUMINIUM_ORE.get(), createMultipleOreDrops(ModBlocks.DEEPSLATE_ALUMINIUM_ORE.get(), ModItems.RAW_ALUMINIUM.get(), 3, 7));
        dropSelf(ModBlocks.RAW_ALUMINIUM_BLOCK.get());
        dropSelf(ModBlocks.ALUMINIUM_BLOCK.get());
        dropSelf(ModBlocks.ANDESITE_BRICKS.get());
        dropSelf(ModBlocks.ANDESITE_BRICK_STAIRS.get());
        dropSelf(ModBlocks.ANDESITE_BRICK_WALL.get());
        add(ModBlocks.ANDESITE_BRICK_SLAB.get(), createSlabItemTable(ModBlocks.ANDESITE_BRICK_SLAB.get()));
        dropSelf(ModBlocks.POLISHED_ANDESITE_WALL.get());
        dropSelf(ModBlocks.CRACKED_ANDESITE_BRICKS.get());
        dropSelf(ModBlocks.MOSSY_ANDESITE_BRICKS.get());
        dropSelf(ModBlocks.ANDESITE_PILLAR.get());
        dropSelf(ModBlocks.DIORITE_BRICKS.get());
        dropSelf(ModBlocks.DIORITE_BRICK_STAIRS.get());
        dropSelf(ModBlocks.DIORITE_BRICK_WALL.get());
        add(ModBlocks.DIORITE_BRICK_SLAB.get(), createSlabItemTable(ModBlocks.DIORITE_BRICK_SLAB.get()));
        dropSelf(ModBlocks.POLISHED_DIORITE_WALL.get());
        dropSelf(ModBlocks.CRACKED_DIORITE_BRICKS.get());
        dropSelf(ModBlocks.MOSSY_DIORITE_BRICKS.get());
        dropSelf(ModBlocks.DIORITE_PILLAR.get());
        dropSelf(ModBlocks.GRANITE_BRICKS.get());
        dropSelf(ModBlocks.GRANITE_BRICK_STAIRS.get());
        dropSelf(ModBlocks.GRANITE_BRICK_WALL.get());
        add(ModBlocks.GRANITE_BRICK_SLAB.get(), createSlabItemTable(ModBlocks.GRANITE_BRICK_SLAB.get()));
        dropSelf(ModBlocks.POLISHED_GRANITE_WALL.get());
        dropSelf(ModBlocks.CRACKED_GRANITE_BRICKS.get());
        dropSelf(ModBlocks.MOSSY_GRANITE_BRICKS.get());
        dropSelf(ModBlocks.GRANITE_PILLAR.get());
        dropSelf(ModBlocks.CHISELED_AMETHYST.get());
        dropSelf(ModBlocks.CHISELED_RUBY.get());
        dropSelf(ModBlocks.CHISELED_MORION.get());
        dropSelf(ModBlocks.CHISELED_SAPPHIRE.get());
        dropSelf(ModBlocks.COFFEE_BEAN_BAG.get());
        dropSelf(ModBlocks.COFFEE_ROAST_BAG.get());
        add(ModBlocks.CHOCOLATE_CAKE.get(), LootTable.lootTable());
        add(ModBlocks.BUTTER_LAYER.get(), LootTable.lootTable());
        add(
                ModBlocks.COFFEE_PLANT.get(),
                block -> applyExplosionDecay(
                        block,
                        LootTable.lootTable()
                                .withPool(
                                        LootPool.lootPool()
                                                .when(
                                                        MatchBlock.blockMatches(
                                                                this.blocks,
                                                                block,
                                                                StatePropertiesPredicate.Builder
                                                                        .properties()
                                                                        .hasProperty(
                                                                                CoffeePlantBlock.HALF,
                                                                                DoubleBlockHalf.LOWER
                                                                        )
                                                                        .hasProperty(
                                                                                CoffeePlantBlock.AGE,
                                                                                CoffeePlantBlock.MAX_AGE
                                                                        )
                                                        )
                                                )
                                                .add(
                                                        LootItem.lootTableItem(
                                                                ModItems.COFFEE_CHERRY.get()
                                                        )
                                                )
                                                .apply(
                                                        SetItemCountFunction.setCount(
                                                                ContextIntProviders.between(2, 4)
                                                        )
                                                )
                                )
                )
        );


        // PTE
        for (var holder : ModBlocks.manualResourceBlocks()) {
            Block block = holder.get();
            if (SpecialResourcesProvider.handlesLoot(block) || SpecialResourcesProvider.noLoot(block)) continue;
            if (block instanceof com.ragon.vanillaadditions.block.custom.IronChestBlock) {
                add(block, createNameableBlockEntityTable(block));
            } else if (block instanceof net.minecraft.world.level.block.DoorBlock) {
                add(block, createDoorTable(block));
            } else if (block instanceof net.minecraft.world.level.block.SlabBlock) {
                add(block, createSlabItemTable(block));
            } else {
                dropSelf(block);
            }
        }














        /* ======================================================= */
        /* FRUIT LEAVES */
        /* ======================================================= */

        add(
                ModBlocks.APPLE_LEAVES.get(),
                block -> createLeavesDrops(
                        block,
                        Blocks.OAK_SAPLING,
                        NORMAL_LEAVES_SAPLING_CHANCES
                )
        );

        add(
                ModBlocks.PEAR_LEAVES.get(),
                block -> createLeavesDrops(
                        block,
                        Blocks.OAK_SAPLING,
                        NORMAL_LEAVES_SAPLING_CHANCES
                )
        );

        add(
                ModBlocks.ORANGE_LEAVES.get(),
                block -> createLeavesDrops(
                        block,
                        Blocks.OAK_SAPLING,
                        NORMAL_LEAVES_SAPLING_CHANCES
                )
        );


        /* ======================================================= */
        /* TALL FLOWERS                                            */
        /* ======================================================= */

        add(
                ModBlocks.DAHLIA.get(),
                createSinglePropConditionTable(
                        ModBlocks.DAHLIA.get(),
                        DoublePlantBlock.HALF,
                        DoubleBlockHalf.LOWER
                )
        );

        add(
                ModBlocks.BLACK_DAHLIA.get(),
                createSinglePropConditionTable(
                        ModBlocks.BLACK_DAHLIA.get(),
                        DoublePlantBlock.HALF,
                        DoubleBlockHalf.LOWER
                )
        );







        /* ======================================================= */
        /* CROPS LOOT TABLES                                       */
        /* ======================================================= */

        /* ======================================================= */
        /* CABBAGE CROP                                            */
        /* ======================================================= */

        add(
                ModBlocks.CABBAGE_CROP.get(),

                createStandardCropDrops(
                        ModBlocks.CABBAGE_CROP.get(),
                        ModItems.CABBAGE.get(),
                        ModItems.CABBAGE_SEEDS.get(),
                        CabbageCrop.AGE,
                        6
                )
        );

        /* ======================================================= */
        /* ONION CROP                                              */
        /* ======================================================= */

        add(
                ModBlocks.ONION_CROP.get(),

                createStandardCropDrops(
                        ModBlocks.ONION_CROP.get(),
                        ModItems.ONION.get(),
                        ModItems.ONION.get(),
                        BeetrootBlock.AGE,
                        3
                )
        );

        /* ======================================================= */
        /* TOMATO CROP                                             */
        /* ======================================================= */

        dropOther(
                ModBlocks.TOMATO_CROP.get(),
                ModItems.TOMATO_SEEDS.get()
        );

        /* ======================================================= */
        /* CORN CROP                                               */
        /* ======================================================= */

        add(
                ModBlocks.CORN_CROP.get(),

                createCornCropDrops(
                        ModBlocks.CORN_CROP.get()
                )
        );

        /* ======================================================= */
        /* RICE ROOT                                               */
        /* ======================================================= */

        dropOther(
                ModBlocks.RICE_CROP.get(),
                ModItems.RICE.get()
        );

        /* ======================================================= */
        /* RICE PANICLES                                           */
        /* ======================================================= */

        add(
                ModBlocks.RICE_PANICLES.get(),

                createRicePanicleDrops(
                        ModBlocks.RICE_PANICLES.get()
                )
        );

        /* ======================================================= */
        /* CAULIFLOWER CROP                                        */
        /* ======================================================= */

        add(
                ModBlocks.CAULIFLOWER_CROP.get(),

                createStandardCropDrops(
                        ModBlocks.CAULIFLOWER_CROP.get(),
                        ModItems.CAULIFLOWER.get(),
                        ModItems.CAULIFLOWER_SEEDS.get(),
                        CauliflowerCrop.AGE,
                        CauliflowerCrop.MAX_AGE
                )
        );
        


        /* ======================================================= */
        /* WILD CROPS LOOT TABLES                                  */
        /* ======================================================= */

        /* WILD CARROTS */

        add(
                ModBlocks.WILD_CARROTS.get(),

                createWildCropDrops(
                        Items.CARROT,
                        Items.CARROT
                )
        );

        /* WILD POTATOES */

        add(
                ModBlocks.WILD_POTATOES.get(),

                createWildCropDrops(
                        Items.POTATO,
                        Items.POTATO
                )
        );

        /* WILD BEETROOTS */

        add(
                ModBlocks.WILD_BEETROOTS.get(),

                createWildCropDrops(
                        Items.BEETROOT_SEEDS,
                        Items.BEETROOT
                )
        );

        /* WILD CABBAGES */

        add(
                ModBlocks.WILD_CABBAGES.get(),

                createWildCropDrops(
                        ModItems.CABBAGE_SEEDS.get(),
                        ModItems.CABBAGE.get()
                )
        );

        /* WILD ONIONS */

        add(
                ModBlocks.WILD_ONIONS.get(),

                createWildCropDrops(
                        ModItems.ONION.get(),
                        ModItems.ONION.get()
                )
        );

        /* WILD CORN */

        add(
                ModBlocks.WILD_CORN.get(),

                createWildCropDrops(
                        ModItems.CORN_SEEDS.get(),
                        ModItems.CORN.get()
                )
        );

        /* WILD TOMATOES */

        add(
                ModBlocks.WILD_TOMATOES.get(),

                createWildCropDrops(
                        ModItems.TOMATO_SEEDS.get(),
                        ModItems.TOMATO.get()
                )
        );

        /* ======================================================= */
        /* WILD RICE - DOUBLE HEIGHT                               */
        /* ======================================================= */

        add(
                ModBlocks.WILD_RICE.get(),

                createWildRiceDrops(
                        ModBlocks.WILD_RICE.get()
                )
        );



        /* ======================================================= */
        /* CROP CRATES LOOT TABLES                                 */
        /* ======================================================= */

        dropSelf(ModBlocks.POTATO_CRATE.get());
        dropSelf(ModBlocks.CARROT_CRATE.get());
        dropSelf(ModBlocks.BEETROOT_CRATE.get());

        dropSelf(ModBlocks.CABBAGE_CRATE.get());
        dropSelf(ModBlocks.ONION_CRATE.get());
        dropSelf(ModBlocks.TOMATO_CRATE.get());
        dropSelf(ModBlocks.CORN_CRATE.get());

        /* ======================================================= */
        /* RICE BAG                                                */
        /* ======================================================= */

        dropSelf(ModBlocks.RICE_BAG.get());

        /* ======================================================= */
        /* FRUIT BLOCKS LOOT TABLES                                */
        /* ======================================================= */

        dropSelf(ModBlocks.APPLE_BLOCK.get());
        dropSelf(ModBlocks.GOLDEN_APPLE_BLOCK.get());
        dropSelf(ModBlocks.ORANGE_BLOCK.get());
        dropSelf(ModBlocks.PEAR_BLOCK.get());







        /* ======================================================= */
        /* MOB HEADS                                               */
        /* ======================================================= */

        for (ModSkullType type : ModSkullType.values()) {

            var head =
                    ModMobHeads.HEADS.get(type).get();

            var wall =
                    ModMobHeads.WALL_HEADS.get(type).get();

            // Standing head
            dropSelf(head);

            // Wall head drops the standing head item
            dropOther(wall, head);
        }







        /* ======================================================= */
        /* CHALK BLOCK SET LOOT TABLES                             */
        /* ======================================================= */

        /* NATURAL CHALK */

        createChalkSetDrops(
                ModBlocks.CHALK_SET
        );

        /* NATURAL POLISHED CHALK */

        createChalkSetDrops(
                ModBlocks.POLISHED_CHALK_SET
        );

        /* NATURAL CHALK TILES */

        createChalkSetDrops(
                ModBlocks.CHALK_TILES_SET
        );

        /* ======================================================= */
        /* COLOURED CHALK BLOCK SETS                                */
        /* ======================================================= */

        for (DyeColor color : DyeColor.values()) {

            createChalkSetDrops(
                    ModBlocks.COLOURED_CHALK.get(color)
            );

            createChalkSetDrops(
                    ModBlocks.COLOURED_POLISHED_CHALK.get(color)
            );

            createChalkSetDrops(
                    ModBlocks.COLOURED_CHALK_TILES.get(color)
            );
        }


        /* ======================================================= */
        /* GEODES                                                  */
        /* ======================================================= */
        /* ======================================================= */
        /* RUBY LOOT TABLES                                        */
        /* ======================================================= */
        // Ruby Block
        dropSelf(ModBlocks.RUBY_BLOCK.get());
        // Budding Ruby: no drops
        add(ModBlocks.BUDDING_RUBY.get(), LootTable.lootTable());
        // Ruby Buds: Silk Touch
        add(ModBlocks.SMALL_RUBY_BUD.get(),
                createSilkTouchOnlyTable(ModBlocks.SMALL_RUBY_BUD.get()));
        add(ModBlocks.MEDIUM_RUBY_BUD.get(),
                createSilkTouchOnlyTable(ModBlocks.MEDIUM_RUBY_BUD.get()));
        add(ModBlocks.LARGE_RUBY_BUD.get(),
                createSilkTouchOnlyTable(ModBlocks.LARGE_RUBY_BUD.get()));
        // Ruby Cluster: drops 4 shards (or the cluster with Silk Touch)
        add(ModBlocks.RUBY_CLUSTER.get(),
                createSilkTouchDispatchTable(
                        ModBlocks.RUBY_CLUSTER.get(),
                        LootItem.lootTableItem(ModItems.RUBY_SHARD.get())
                                .apply(SetItemCountFunction.setCount(
                                        ContextIntProviders.exactly(4)
                                ))
                )
        );
        /* ======================================================= */
        /* MORION LOOT TABLES                                      */
        /* ======================================================= */
        // Morion Block
        dropSelf(ModBlocks.MORION_BLOCK.get());
        // Budding Morion: no drops
        add(ModBlocks.BUDDING_MORION.get(), LootTable.lootTable());
        // Morion Buds: Silk Touch
        add(ModBlocks.SMALL_MORION_BUD.get(),
                createSilkTouchOnlyTable(ModBlocks.SMALL_MORION_BUD.get()));
        add(ModBlocks.MEDIUM_MORION_BUD.get(),
                createSilkTouchOnlyTable(ModBlocks.MEDIUM_MORION_BUD.get()));
        add(ModBlocks.LARGE_MORION_BUD.get(),
                createSilkTouchOnlyTable(ModBlocks.LARGE_MORION_BUD.get()));
        // Morion Cluster: drops 4 shards (or the cluster with Silk Touch)
        add(ModBlocks.MORION_CLUSTER.get(),
                createSilkTouchDispatchTable(
                        ModBlocks.MORION_CLUSTER.get(),
                        LootItem.lootTableItem(ModItems.MORION_SHARD.get())
                                .apply(SetItemCountFunction.setCount(
                                        ContextIntProviders.exactly(4)
                                ))
                )
        );
        /* ======================================================= */
        /* SAPPHIRE LOOT TABLES                                    */
        /* ======================================================= */
        // Sapphire Block
        dropSelf(ModBlocks.SAPPHIRE_BLOCK.get());
        // Budding Sapphire: no drops
        add(ModBlocks.BUDDING_SAPPHIRE.get(), LootTable.lootTable());
        // Sapphire Buds: Silk Touch
        add(ModBlocks.SMALL_SAPPHIRE_BUD.get(),
                createSilkTouchOnlyTable(ModBlocks.SMALL_SAPPHIRE_BUD.get()));
        add(ModBlocks.MEDIUM_SAPPHIRE_BUD.get(),
                createSilkTouchOnlyTable(ModBlocks.MEDIUM_SAPPHIRE_BUD.get()));
        add(ModBlocks.LARGE_SAPPHIRE_BUD.get(),
                createSilkTouchOnlyTable(ModBlocks.LARGE_SAPPHIRE_BUD.get()));
        // Sapphire Cluster: drops 4 shards (or the cluster with Silk Touch)
        add(ModBlocks.SAPPHIRE_CLUSTER.get(),
                createSilkTouchDispatchTable(
                        ModBlocks.SAPPHIRE_CLUSTER.get(),
                        LootItem.lootTableItem(ModItems.SAPPHIRE_SHARD.get())
                                .apply(SetItemCountFunction.setCount(
                                        ContextIntProviders.exactly(4)
                                ))
                )
        );





        /* ======================================================= */
        /* VANILLA LOG WALLS                                       */
        /* ======================================================= */
        ModBlocks.LOG_WALLS.values().forEach(wall ->
                dropSelf(wall.get())
        );


        /* ======================================================= */
        /* METAL FRAMED GLASS - SILK TOUCH */
        /* ======================================================= */
        // Normal glass block
        add(ModBlocks.METAL_FRAMED_GLASS.get(),
                createSilkTouchOnlyTable(
                        ModBlocks.METAL_FRAMED_GLASS.get()
                ));
        // Normal glass pane
        add(ModBlocks.METAL_FRAMED_GLASS_PANE.get(),
                createSilkTouchOnlyTable(
                        ModBlocks.METAL_FRAMED_GLASS_PANE.get()
                ));
        // Normal glass block
        add(ModBlocks.TINTED_METAL_FRAMED_GLASS.get(),
                createSilkTouchOnlyTable(
                        ModBlocks.TINTED_METAL_FRAMED_GLASS.get()
                ));
        // Coloured glass blocks and panes
        for (DyeColor color : DyeColor.values()) {

            Block glass = ModBlocks.COLOURED_METAL_FRAMED_GLASS
                    .get(color).get();

            Block pane = ModBlocks.COLOURED_METAL_FRAMED_GLASS_PANES
                    .get(color).get();

            add(glass, createSilkTouchOnlyTable(glass));
            add(pane, createSilkTouchOnlyTable(pane));
        }



        /* ======================================================= */
        /* VANILLA TERRACOTTA - STAIRS AND SLABS */
        /* ======================================================= */
        /* NORMAL VANILLA TERRACOTTA */
        // Stairs
        dropSelf(ModBlocks.TERRACOTTA_STAIRS.get());
        // Slab
        add(ModBlocks.TERRACOTTA_SLAB.get(),createSlabItemTable(ModBlocks.TERRACOTTA_SLAB.get()));
        // Wall
        dropSelf(ModBlocks.TERRACOTTA_WALL.get());
        /* COLOURED VANILLA TERRACOTTA */
        for (DyeColor color : DyeColor.values()) {
            // Stairs
            dropSelf(ModBlocks.VANILLA_TERRACOTTA_STAIRS.get(color).get());
            // Slabs
            add(ModBlocks.VANILLA_TERRACOTTA_SLABS.get(color).get(),
                    createSlabItemTable(ModBlocks.VANILLA_TERRACOTTA_SLABS.get(color).get()));
            // Walls
            dropSelf(ModBlocks.VANILLA_TERRACOTTA_WALLS.get(color).get());
        }

        /* ======================================================= */
        /* TERRACOTTA BRICKS */
        /* ======================================================= */
        /* NORMAL TERRACOTTA BRICKS - BLOCKS, STAIRS AND SLABS */
        // Full block
        dropSelf(ModBlocks.TERRACOTTA_BRICKS.get());
        // Stairs
        dropSelf(ModBlocks.TERRACOTTA_BRICK_STAIRS.get());
        // Slab
        add(ModBlocks.TERRACOTTA_BRICK_SLAB.get(),
                createSlabItemTable(ModBlocks.TERRACOTTA_BRICK_SLAB.get()));
        // Wall
        dropSelf(ModBlocks.TERRACOTTA_BRICK_WALL.get());
        /* COLOURED TERRACOTTA BRICKS - BLOCKS, STAIRS AND SLABS */
        for (DyeColor color : DyeColor.values()) {
            // Full block
            dropSelf(ModBlocks.COLOURED_TERRACOTTA_BRICKS.get(color).get());
            // Stairs
            dropSelf(ModBlocks.COLOURED_TERRACOTTA_BRICK_STAIRS.get(color).get());
            // Slabs
            add(ModBlocks.COLOURED_TERRACOTTA_BRICK_SLABS.get(color).get(),
                    createSlabItemTable(ModBlocks.COLOURED_TERRACOTTA_BRICK_SLABS.get(color).get()));
            // Walls
            dropSelf(ModBlocks.COLOURED_TERRACOTTA_BRICK_WALLS.get(color).get());
        }

        /* ======================================================= */
        /* TERRACOTTA SHINGLES - LOOT TABLES                        */
        /* ======================================================= */
        dropSelf(ModBlocks.TERRACOTTA_SHINGLES.get());
        for (DyeColor color : DyeColor.values()) {
            dropSelf(
                    ModBlocks.COLOURED_TERRACOTTA_SHINGLES.get(color).get());
        }
    }









    /* ======================================================= */
    /* WILD RICE DROPS HELPER                                  */
    /* ======================================================= */

    private LootTable.Builder createWildRiceDrops(
            Block block
    ) {

        LootItemCondition.Builder lowerHalf =
                MatchBlock.blockMatches(
                        this.blocks,
                        block,
                        StatePropertiesPredicate.Builder
                                .properties()
                                .hasProperty(
                                        DoublePlantBlock.HALF,
                                        DoubleBlockHalf.LOWER
                                )
                );

        return LootTable.lootTable()

                /* =========================================== */
                /* RICE DROP - 80%                             */
                /* =========================================== */

                .withPool(
                        applyExplosionCondition(
                                ModItems.RICE.get(),

                                LootPool.lootPool()

                                        .setRolls(
                                                ContextIntProviders.exactly(1)
                                        )

                                        .when(lowerHalf)

                                        .when(
                                                LootItemRandomChanceCondition
                                                        .randomChance(0.80f)
                                        )

                                        .add(
                                                LootItem.lootTableItem(
                                                        ModItems.RICE.get()
                                                )
                                        )
                        )
                )

                /* =========================================== */
                /* RICE PANICLE DROP - 20%                     */
                /* =========================================== */

                .withPool(
                        applyExplosionCondition(
                                ModItems.RICE_PANICLE.get(),

                                LootPool.lootPool()

                                        .setRolls(
                                                ContextIntProviders.exactly(1)
                                        )

                                        .when(lowerHalf)

                                        .when(
                                                LootItemRandomChanceCondition
                                                        .randomChance(0.20f)
                                        )

                                        .add(
                                                LootItem.lootTableItem(
                                                        ModItems.RICE_PANICLE.get()
                                                )
                                        )
                        )
                );
    }



    /* ======================================================= */
    /* WILD CROP DROPS HELPER                                  */
    /* ======================================================= */

    private LootTable.Builder createWildCropDrops(
            ItemLike seed,
            ItemLike crop
    ) {

        return LootTable.lootTable()

                /* =========================================== */
                /* SEED DROP - 80%                             */
                /* =========================================== */

                .withPool(
                        applyExplosionCondition(
                                seed,

                                LootPool.lootPool()

                                        .setRolls(
                                                ContextIntProviders.exactly(1)
                                        )

                                        .when(
                                                LootItemRandomChanceCondition
                                                        .randomChance(0.80f)
                                        )

                                        .add(
                                                LootItem.lootTableItem(seed)
                                        )
                        )
                )

                /* =========================================== */
                /* CROP DROP - 20%                             */
                /* =========================================== */

                .withPool(
                        applyExplosionCondition(
                                crop,

                                LootPool.lootPool()

                                        .setRolls(
                                                ContextIntProviders.exactly(1)
                                        )

                                        .when(
                                                LootItemRandomChanceCondition
                                                        .randomChance(0.20f)
                                        )

                                        .add(
                                                LootItem.lootTableItem(crop)
                                        )
                        )
                );
    }


    /* ======================================================= */
    /* RICE PANICLES DROPS                                     */
    /* ======================================================= */

    private LootTable.Builder createRicePanicleDrops(
            Block block
    ) {

        LootItemCondition.Builder mature =
                cropAgeCondition(
                        block,
                        RicePanicles.AGE,
                        3
                );

        return LootTable.lootTable()

                .withPool(
                        applyExplosionCondition(
                                ModItems.RICE_PANICLE.get(),

                                LootPool.lootPool()

                                        .setRolls(
                                                ContextIntProviders.exactly(1)
                                        )

                                        .when(mature)

                                        .add(
                                                LootItem.lootTableItem(
                                                                ModItems.RICE_PANICLE.get()
                                                        )

                                                        .apply(
                                                                SetItemCountFunction.setCount(
                                                                        ContextIntProviders.between(1, 2)
                                                                )
                                                        )
                                        )
                        )
                );
    }





    /* ======================================================= */
    /* CORN CROP DROPS                                         */
    /* ======================================================= */

    private LootTable.Builder createCornCropDrops(
            Block block
    ) {

        /* LOWER HALF CONDITION */

        LootItemCondition.Builder lowerHalf =
                MatchBlock.blockMatches(
                        this.blocks,
                        block,
                        StatePropertiesPredicate.Builder
                                .properties()
                                .hasProperty(
                                        CornCrop.HALF,
                                        DoubleBlockHalf.LOWER
                                )
                );

        /* MATURE CORN CONDITION */

        LootItemCondition.Builder mature =
                cropAgeCondition(
                        block,
                        CornCrop.AGE,
                        7
                );

        return LootTable.lootTable()

                /* =========================================== */
                /* IMMATURE CORN - SEEDS                       */
                /* =========================================== */

                .withPool(
                        applyExplosionCondition(
                                ModItems.CORN_SEEDS.get(),

                                LootPool.lootPool()

                                        .setRolls(
                                                ContextIntProviders.exactly(1)
                                        )

                                        .when(lowerHalf)
                                        .when(mature.invert())

                                        .add(
                                                LootItem.lootTableItem(
                                                        ModItems.CORN_SEEDS.get()
                                                )
                                        )
                        )
                )

                /* =========================================== */
                /* MATURE CORN - FALLBACK DROP                 */
                /* =========================================== */

                .withPool(
                        applyExplosionCondition(
                                ModItems.CORN.get(),

                                LootPool.lootPool()

                                        .setRolls(
                                                ContextIntProviders.exactly(1)
                                        )

                                        .when(lowerHalf)
                                        .when(mature)

                                        .add(
                                                LootItem.lootTableItem(
                                                                ModItems.CORN.get()
                                                        )

                                                        .apply(
                                                                SetItemCountFunction.setCount(
                                                                        ContextIntProviders.between(1, 3)
                                                                )
                                                        )
                                        )
                        )
                );
    }



    /* ======================================================= */
    /* STANDARD CROP DROPS                                     */
    /* ======================================================= */

    private LootTable.Builder createStandardCropDrops(
            Block block,
            ItemLike crop,
            ItemLike seed,
            IntegerProperty ageProperty,
            int maxAge
    ) {

        LootItemCondition.Builder mature =
                cropAgeCondition(
                        block,
                        ageProperty,
                        maxAge
                );

        LootTable.Builder table =
                LootTable.lootTable()

                        /* IMMATURE CROP - ONE SEED */

                        .withPool(
                                applyExplosionCondition(
                                        seed,

                                        LootPool.lootPool()

                                                .setRolls(
                                                        ContextIntProviders.exactly(1)
                                                )

                                                .when(mature.invert())

                                                .add(
                                                        LootItem.lootTableItem(seed)
                                                )
                                )
                        )

                        /* MATURE CROP - BETWEEN 2 AND 4 */

                        .withPool(
                                applyExplosionCondition(
                                        crop,

                                        LootPool.lootPool()

                                                .setRolls(
                                                        ContextIntProviders.exactly(1)
                                                )

                                                .when(mature)

                                                .add(
                                                        LootItem.lootTableItem(crop)

                                                                .apply(
                                                                        SetItemCountFunction.setCount(
                                                                                ContextIntProviders.between(2, 4)
                                                                        )
                                                                )
                                                )
                                )
                        );

        /* =================================================== */
        /* EXTRA SEEDS - ONLY IF SEED AND CROP ARE DIFFERENT    */
        /* =================================================== */

        if (crop.asItem() != seed.asItem()) {

            table.withPool(
                    applyExplosionCondition(
                            seed,

                            LootPool.lootPool()

                                    .setRolls(
                                            ContextIntProviders.exactly(1)
                                    )

                                    .when(mature)

                                    .add(
                                            LootItem.lootTableItem(seed)

                                                    .apply(
                                                            SetItemCountFunction.setCount(
                                                                    ContextIntProviders.between(1, 3)
                                                            )
                                                    )
                                    )
                    )
            );
        }

        return table;
    }


    /* ======================================================= */
    /* CROP AGE CONDITION HELPER                               */
    /* ======================================================= */

    private LootItemCondition.Builder cropAgeCondition(
            Block block,
            IntegerProperty ageProperty,
            int age
    ) {
        return MatchBlock.blockMatches(
                this.blocks,
                block,
                StatePropertiesPredicate.Builder.properties()
                        .hasProperty(ageProperty, age)
        );
    }


    /* ======================================================= */
    /* CHALK BLOCK SET DROP HELPER                             */
    /* ======================================================= */

    private void createChalkSetDrops(
            ModBlocks.ChalkBlockSet set
    ) {

        /* BLOCK */

        dropSelf(set.block().get());

        /* STAIRS */

        dropSelf(set.stairs().get());

        /* SLABS */

        add(
                set.slab().get(),
                createSlabItemTable(set.slab().get())
        );

        /* WALLS */

        dropSelf(set.wall().get());
    }


    private LootTable.Builder createBlueBerryBushDrops(Block block) {

        LootTable.Builder table = LootTable.lootTable();

        for (int age = 2; age <= 3; age++) {

            table.withPool(
                    LootPool.lootPool()

                            // Check growth stage
                            .when(
                                    MatchBlock.blockMatches(
                                            this.blocks,
                                            block,
                                            StatePropertiesPredicate.Builder
                                                    .properties()
                                                    .hasProperty(
                                                            BlueBerryBushBlock.AGE,
                                                            age
                                                    )
                                    )
                            )

                            // Drop blueberries
                            .add(
                                    LootItem.lootTableItem(
                                            ModItems.BLUE_BERRIES.get()
                                    )
                            )

                            // Set number of berries
                            .apply(
                                    SetItemCountFunction.setCount(
                                            ContextIntProviders.between(
                                                    age - 1,
                                                    age
                                            )
                                    )
                            )

                            // Fortune enchantment
                            .apply(
                                    ApplyBonusCount.addUniformBonusCount(
                                            this.enchantments.getOrThrow(Enchantments.FORTUNE)
                                    )
                            )
            );
        }

        return this.applyExplosionDecay(block, table);
    }

    private LootTable.Builder createFoulBerryBushDrops(
            Block block) {

        LootTable.Builder table = LootTable.lootTable();

        for (int age = FoulBerryBushBlock.HARVEST_AGE;
             age <= FoulBerryBushBlock.MAX_AGE;
             age++) {

            int minBerries =
                    age == FoulBerryBushBlock.MAX_AGE ? 4 : 2;

            int maxBerries =
                    age == FoulBerryBushBlock.MAX_AGE ? 6 : 4;

            table.withPool(

                    LootPool.lootPool()

                            .when(
                                    MatchBlock.blockMatches(
                                            this.blocks,
                                            block,
                                            StatePropertiesPredicate.Builder
                                                    .properties()
                                                    .hasProperty(
                                                            FoulBerryBushBlock.AGE,
                                                            age
                                                    )
                                                    .hasProperty(
                                                            FoulBerryBushBlock.HALF,
                                                            DoubleBlockHalf.LOWER
                                                    )
                                    )
                            )

                            .add(
                                    LootItem.lootTableItem(
                                            ModItems.FOUL_BERRIES.get()
                                    )
                            )

                            .apply(
                                    SetItemCountFunction.setCount(
                                            ContextIntProviders.between(
                                                    minBerries,
                                                    maxBerries
                                            )
                                    )
                            )
            );
        }

        return this.applyExplosionDecay(block, table);
    }





    protected LootTable.Builder createMultipleOreDrops(
            Block block,
            Item item,
            int minDrops,
            int maxDrops
    ) {
        return this.createSilkTouchDispatchTable(
                block,
                this.applyExplosionDecay(
                        block,
                        LootItem.lootTableItem(item)
                                .apply(
                                        SetItemCountFunction.setCount(
                                                ContextIntProviders.between(
                                                        minDrops,
                                                        maxDrops
                                                )
                                        )
                                )
                                .apply(
                                        ApplyBonusCount.addOreBonusCount(
                                                this.enchantments.getOrThrow(
                                                        Enchantments.FORTUNE
                                                )
                                        )
                                )
                )
        );
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return () -> Stream.<Block>concat(
                ModBlocks.BLOCKS.getEntries().stream().map(Holder::value)
                        .filter(block -> !SpecialResourcesProvider.handlesLoot(block)),
                ModVerticalSlabs.blocks().stream()
        ).iterator();
    }
}