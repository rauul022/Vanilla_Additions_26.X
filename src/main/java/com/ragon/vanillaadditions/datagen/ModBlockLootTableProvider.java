package com.ragon.vanillaadditions.datagen;

import com.ragon.vanillaadditions.block.ModBlocks;
import com.ragon.vanillaadditions.block.custom.BlueBerryBushBlock;
import com.ragon.vanillaadditions.block.custom.FoulBerryBushBlock;
import com.ragon.vanillaadditions.item.ModItems;
import net.minecraft.advancements.predicates.StatePropertiesPredicate;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DoublePlantBlock;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemBlockStatePropertyCondition;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;

import java.util.Set;

public class ModBlockLootTableProvider extends BlockLootSubProvider {
    public ModBlockLootTableProvider(HolderLookup.Provider registries) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(),registries);
    }

    @Override
    protected void generate() {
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
                                        ConstantValue.exactly(4)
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
                                        ConstantValue.exactly(4)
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
                                        ConstantValue.exactly(4)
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


    private LootTable.Builder createBlueBerryBushDrops(Block block) {

        LootTable.Builder table = LootTable.lootTable();

        for (int age = 2; age <= 3; age++) {

            table.withPool(
                    LootPool.lootPool()

                            // Check growth stage
                            .when(
                                    LootItemBlockStatePropertyCondition
                                            .hasBlockStateProperties(block)
                                            .setProperties(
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
                                            UniformGenerator.between(
                                                    age - 1,
                                                    age
                                            )
                                    )
                            )

                            // Fortune enchantment
                            .apply(
                                    ApplyBonusCount.addUniformBonusCount(
                                            registries
                                                    .lookupOrThrow(Registries.ENCHANTMENT)
                                                    .getOrThrow(Enchantments.FORTUNE)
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
                                    LootItemBlockStatePropertyCondition
                                            .hasBlockStateProperties(block)

                                            .setProperties(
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
                                            UniformGenerator.between(
                                                    minBerries,
                                                    maxBerries
                                            )
                                    )
                            )
            );
        }

        return this.applyExplosionDecay(block, table);
    }





    protected LootTable.Builder createMultipleOreDrops(Block block, Item item, float minDrops, float maxDrops) {
        HolderLookup.RegistryLookup<Enchantment> enchantments = this.registries.lookupOrThrow(Registries.ENCHANTMENT);
        return this.createSilkTouchDispatchTable(block, this.applyExplosionDecay(block,
                LootItem.lootTableItem(item)
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(minDrops, maxDrops)))
                        .apply(ApplyBonusCount.addOreBonusCount(enchantments.getOrThrow(Enchantments.FORTUNE)))));
    }

    @Override
    protected Iterable<Block> getKnownBlocks(){
        return ModBlocks.BLOCKS.getEntries().stream().map(Holder::value)::iterator;
    }
}
