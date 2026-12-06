package com.ragon.vanillaadditions.datagen;

import com.ragon.vanillaadditions.VanillaAdditions;
import com.ragon.vanillaadditions.block.ModBlocks;
import com.ragon.vanillaadditions.block.custom.BlueBerryBushBlock;
import com.ragon.vanillaadditions.block.custom.FoulBerryBushBlock;
import com.ragon.vanillaadditions.block.custom.FruitLeavesBlock;
import com.ragon.vanillaadditions.block.custom.PizzaBlock;
import com.ragon.vanillaadditions.item.ModItems;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.blockstates.PropertyDispatch;
import net.minecraft.client.data.models.model.*;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.blockstates.MultiPartGenerator;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;

public class ModModelProvider extends ModelProvider {
    public ModModelProvider(PackOutput output) {
        super(output, VanillaAdditions.MOD_ID);
    }




    private void createLogWall(
            BlockModelGenerators blockModels,
            Block log,
            Block wall
    ) {

        TextureMapping texture = new TextureMapping()
                .put(
                        TextureSlot.WALL,
                        TextureMapping.getBlockTexture(log)
                );

        Identifier post = ModelTemplates.WALL_POST.create(
                wall,
                texture,
                blockModels.modelOutput
        );

        Identifier side = ModelTemplates.WALL_LOW_SIDE.create(
                wall,
                texture,
                blockModels.modelOutput
        );

        Identifier sideTall = ModelTemplates.WALL_TALL_SIDE.create(
                wall,
                texture,
                blockModels.modelOutput
        );

        Identifier inventory = ModelTemplates.WALL_INVENTORY.create(
                wall,
                texture,
                blockModels.modelOutput
        );

        blockModels.blockStateOutput.accept(
                BlockModelGenerators.createWall(
                        wall,
                        BlockModelGenerators.plainVariant(post),
                        BlockModelGenerators.plainVariant(side),
                        BlockModelGenerators.plainVariant(sideTall)
                )
        );

        blockModels.registerSimpleItemModel(
                wall,
                inventory
        );
    }



    private static void createMetalFramedGlass(
            BlockModelGenerators blockModels,
            Block glass,
            Block pane
    ) {
        // 1. Glass block - Cubo normal
        blockModels.createTrivialCube(glass);
        // 2. Texturas del panel
        TextureMapping textures = new TextureMapping()
                .put(
                        TextureSlot.PANE,
                        TextureMapping.getBlockTexture(glass)
                )
                .put(
                        TextureSlot.EDGE,
                        new Material(
                                Identifier.fromNamespaceAndPath(
                                        VanillaAdditions.MOD_ID,
                                        "block/metal_framed_glass_pane_top"
                                )
                        )
                );
        // 3. Modelos del panel
        Identifier post = ModelTemplates.STAINED_GLASS_PANE_POST
                .create(pane, textures, blockModels.modelOutput);

        Identifier side = ModelTemplates.STAINED_GLASS_PANE_SIDE
                .create(pane, textures, blockModels.modelOutput);

        Identifier sideAlt = ModelTemplates.STAINED_GLASS_PANE_SIDE_ALT
                .create(pane, textures, blockModels.modelOutput);

        Identifier noSide = ModelTemplates.STAINED_GLASS_PANE_NOSIDE
                .create(pane, textures, blockModels.modelOutput);

        Identifier noSideAlt = ModelTemplates.STAINED_GLASS_PANE_NOSIDE_ALT
                .create(pane, textures, blockModels.modelOutput);
        // 4. Blockstate - Conexiones del panel
        blockModels.blockStateOutput.accept(
                MultiPartGenerator.multiPart(pane)
                        .with(BlockModelGenerators.plainVariant(post))

                        .with(
                                BlockModelGenerators.condition(BlockStateProperties.NORTH, true),
                                BlockModelGenerators.plainVariant(side)
                        )
                        .with(
                                BlockModelGenerators.condition(BlockStateProperties.EAST, true),
                                BlockModelGenerators.plainVariant(side)
                                        .with(BlockModelGenerators.Y_ROT_90)
                        )
                        .with(
                                BlockModelGenerators.condition(BlockStateProperties.SOUTH, true),
                                BlockModelGenerators.plainVariant(sideAlt)
                        )
                        .with(
                                BlockModelGenerators.condition(BlockStateProperties.WEST, true),
                                BlockModelGenerators.plainVariant(sideAlt)
                                        .with(BlockModelGenerators.Y_ROT_90)
                        )

                        .with(
                                BlockModelGenerators.condition(BlockStateProperties.NORTH, false),
                                BlockModelGenerators.plainVariant(noSide)
                        )
                        .with(
                                BlockModelGenerators.condition(BlockStateProperties.EAST, false),
                                BlockModelGenerators.plainVariant(noSideAlt)
                        )
                        .with(
                                BlockModelGenerators.condition(BlockStateProperties.SOUTH, false),
                                BlockModelGenerators.plainVariant(noSideAlt)
                                        .with(BlockModelGenerators.Y_ROT_90)
                        )
                        .with(
                                BlockModelGenerators.condition(BlockStateProperties.WEST, false),
                                BlockModelGenerators.plainVariant(noSide)
                                        .with(BlockModelGenerators.Y_ROT_270)
                        )
        );
        // 5. Modelo plano para el item del panel
        Identifier paneItemModel = ModelTemplates.FLAT_ITEM.create(
                ModelLocationUtils.getModelLocation(pane.asItem()),
                TextureMapping.layer0(TextureMapping.getBlockTexture(glass)),
                blockModels.modelOutput
        );
        blockModels.registerSimpleItemModel(pane, paneItemModel);
    }



    /* ======================================================= */
    /* DOUBLE HEIGHT BERRY BUSH MODEL                          */
    /* ======================================================= */

    private void createFoulBerryBush(
            BlockModelGenerators blockModels,
            Block block) {

        int maxAge = FoulBerryBushBlock.MAX_AGE;

        int doubleHeightAge =
                FoulBerryBushBlock.DOUBLE_HEIGHT_AGE;

        Identifier[] lowerModels =
                new Identifier[maxAge + 1];

        Identifier[] upperModels =
                new Identifier[maxAge + 1];

        /* =================================================== */
        /* SINGLE HEIGHT STAGES: 0, 1                          */
        /* =================================================== */

        for (int age = 0; age < doubleHeightAge; age++) {

            String suffix = "_stage" + age;

            lowerModels[age] =
                    ModelTemplates.CROSS.createWithSuffix(
                            block,
                            suffix,
                            TextureMapping.cross(
                                    TextureMapping.getBlockTexture(
                                            block,
                                            suffix
                                    )
                            ),
                            blockModels.modelOutput
                    );

            // Fallback for unused upper states.
            upperModels[age] = lowerModels[age];
        }

        /* =================================================== */
        /* DOUBLE HEIGHT STAGES: 2, 3, 4, 5                    */
        /* =================================================== */

        for (int age = doubleHeightAge; age <= maxAge; age++) {

            String bottomSuffix =
                    "_stage" + age + "_bottom";

            String topSuffix =
                    "_stage" + age + "_top";

            // Lower half model
            lowerModels[age] =
                    ModelTemplates.CROSS.createWithSuffix(
                            block,
                            bottomSuffix,
                            TextureMapping.cross(
                                    TextureMapping.getBlockTexture(
                                            block,
                                            bottomSuffix
                                    )
                            ),
                            blockModels.modelOutput
                    );

            // Upper half model
            upperModels[age] =
                    ModelTemplates.CROSS.createWithSuffix(
                            block,
                            topSuffix,
                            TextureMapping.cross(
                                    TextureMapping.getBlockTexture(
                                            block,
                                            topSuffix
                                    )
                            ),
                            blockModels.modelOutput
                    );
        }

        /* =================================================== */
        /* BLOCKSTATE GENERATION                               */
        /* =================================================== */

        blockModels.blockStateOutput.accept(

                MultiVariantGenerator.dispatch(block)

                        .with(
                                PropertyDispatch.initial(
                                                FoulBerryBushBlock.AGE,
                                                FoulBerryBushBlock.HALF
                                        )

                                        .generate((age, half) ->

                                                BlockModelGenerators.plainVariant(

                                                        half == DoubleBlockHalf.LOWER
                                                                ? lowerModels[age]
                                                                : upperModels[age]
                                                )
                                        )
                        )
        );
    }



    /* ======================================================= */
    /* FRUIT LEAVES MODEL GENERATOR */
    /* ======================================================= */
    private void createFruitLeaves(
            BlockModelGenerators blockModels,
            Block block,
            String name
    ) {

        // Custom fruit leaves model
        Identifier fruitModel =
                Identifier.fromNamespaceAndPath(
                        VanillaAdditions.MOD_ID,
                        "block/" + name
                );

        // Vanilla oak leaves model
        Identifier emptyModel =
                Identifier.fromNamespaceAndPath(
                        "minecraft",
                        "block/oak_leaves"
                );

        // Blockstate generation
        blockModels.blockStateOutput.accept(
                MultiVariantGenerator.dispatch(block)
                        .with(
                                PropertyDispatch.initial(
                                                FruitLeavesBlock.FRUITING
                                        )
                                        .select(
                                                true,
                                                BlockModelGenerators.plainVariant(
                                                        fruitModel
                                                )
                                        )
                                        .select(
                                                false,
                                                BlockModelGenerators.plainVariant(
                                                        emptyModel
                                                )
                                        )
                        )
        );

        // Block item model with foliage tint
        blockModels.registerSimpleTintedItemModel(
                block,
                fruitModel,
                ItemModelUtils.constantTint(0xFF77AB2F)
        );
    }


    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
        /* ======================================================= */
        /* ======================================================= */
        /* ITEMS */
        /* ======================================================= */
        /* ======================================================= */
        itemModels.generateFlatItem(ModItems.FRIED_EGG.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.TOMATO.get(), ModelTemplates.FLAT_ITEM);

        itemModels.generateFlatItem(ModItems.RAW_LEAD.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.LEAD_INGOT.get(), ModelTemplates.FLAT_ITEM);




        /* ======================================================= */
        /* ======================================================= */
        /* BLOCKS */
        /* ======================================================= */
        /* ======================================================= */
        blockModels.createTrivialCube(ModBlocks.LEAD_ORE.get());
        blockModels.createTrivialCube(ModBlocks.DEEPSLATE_LEAD_ORE.get());
        blockModels.createTrivialCube(ModBlocks.RAW_LEAD_BLOCK.get());



        // PEDESTAL
        blockModels.createNonTemplateModelBlock(ModBlocks.PEDESTAL.get());





        // ========================================
        // PIZZA - BLOCKSTATES + FACING
        // ========================================
        blockModels.blockStateOutput.accept(
                MultiVariantGenerator.dispatch(ModBlocks.PIZZA.get())
                        .with(
                                PropertyDispatch.initial(PizzaBlock.BITES)
                                        .select(0, BlockModelGenerators.plainVariant(
                                                Identifier.fromNamespaceAndPath(
                                                        VanillaAdditions.MOD_ID,
                                                        "block/pizza_0"
                                                )
                                        ))
                                        .select(1, BlockModelGenerators.plainVariant(
                                                Identifier.fromNamespaceAndPath(
                                                        VanillaAdditions.MOD_ID,
                                                        "block/pizza_1"
                                                )
                                        ))
                                        .select(2, BlockModelGenerators.plainVariant(
                                                Identifier.fromNamespaceAndPath(
                                                        VanillaAdditions.MOD_ID,
                                                        "block/pizza_2"
                                                )
                                        ))
                                        .select(3, BlockModelGenerators.plainVariant(
                                                Identifier.fromNamespaceAndPath(
                                                        VanillaAdditions.MOD_ID,
                                                        "block/pizza_3"
                                                )
                                        ))
                        )
                        .with(BlockModelGenerators.ROTATION_HORIZONTAL_FACING)
        );
        // ========================================
        // PIZZA - BLOCKITEM 2D
        // ========================================
        blockModels.registerSimpleFlatItemModel(
                ModItems.PIZZA.get()
        );


        // ========================================
        // ALLOY FURNACE - BLOCKSTATE CON FACING
        // ========================================
        blockModels.blockStateOutput.accept(
                MultiVariantGenerator.dispatch(
                        ModBlocks.ALLOY_FURNACE.get(),
                        BlockModelGenerators.plainVariant(
                                Identifier.fromNamespaceAndPath(
                                        VanillaAdditions.MOD_ID,
                                        "block/alloy_furnace"
                                )
                        )
                ).with(BlockModelGenerators.ROTATION_HORIZONTAL_FACING)
        );
        // ========================================
        // ALLOY FURNACE - BLOCKITEM 3D
        // ========================================

        blockModels.registerSimpleItemModel(
                ModBlocks.ALLOY_FURNACE.get(),
                Identifier.fromNamespaceAndPath(
                        VanillaAdditions.MOD_ID,
                        "block/alloy_furnace"
                )
        );







        /* ======================================================= */
        /* BLUE BERRY BUSH                                         */
        /* ======================================================= */

        blockModels.createCrossBlock(
                ModBlocks.BLUE_BERRY_BUSH.get(),
                BlockModelGenerators.PlantType.NOT_TINTED,
                BlueBerryBushBlock.AGE,
                0, 1, 2, 3
        );

        /* ======================================================= */
        /* FOUL BERRY BUSH                                         */
        /* ======================================================= */

        createFoulBerryBush(
                blockModels,
                ModBlocks.FOUL_BERRY_BUSH.get()
        );

        /* ======================================================= */
        /* FOUL BERRIES - ITEM                                     */
        /* ======================================================= */

        itemModels.generateFlatItem(
                ModItems.FOUL_BERRIES.get(),
                ModelTemplates.FLAT_ITEM
        );








        /* ======================================================= */
        /* NORMAL FRUITS */
        /* ======================================================= */

        itemModels.generateFlatItem(
                ModItems.PEAR.get(),
                ModelTemplates.FLAT_ITEM
        );

        itemModels.generateFlatItem(
                ModItems.ORANGE.get(),
                ModelTemplates.FLAT_ITEM
        );


        /* ======================================================= */
        /* GOLDEN FRUITS */
        /* ======================================================= */

        itemModels.generateFlatItem(
                ModItems.GOLDEN_PEAR.get(),
                ModelTemplates.FLAT_ITEM
        );

        itemModels.generateFlatItem(
                ModItems.GOLDEN_ORANGE.get(),
                ModelTemplates.FLAT_ITEM
        );


        /* ======================================================= */
        /* ROTTEN FRUITS */
        /* ======================================================= */

        itemModels.generateFlatItem(
                ModItems.ROTTEN_APPLE.get(),
                ModelTemplates.FLAT_ITEM
        );

        itemModels.generateFlatItem(
                ModItems.ROTTEN_PEAR.get(),
                ModelTemplates.FLAT_ITEM
        );

        itemModels.generateFlatItem(
                ModItems.ROTTEN_ORANGE.get(),
                ModelTemplates.FLAT_ITEM
        );

        /* ======================================================= */
        /* FRUIT LEAVES */
        /* ======================================================= */

        createFruitLeaves(
                blockModels,
                ModBlocks.APPLE_LEAVES.get(),
                "apple_leaves"
        );

        createFruitLeaves(
                blockModels,
                ModBlocks.PEAR_LEAVES.get(),
                "pear_leaves"
        );

        createFruitLeaves(
                blockModels,
                ModBlocks.ORANGE_LEAVES.get(),
                "orange_leaves"
        );



        /* ======================================================= */
        /* TALL FLOWERS                                            */
        /* ======================================================= */

        blockModels.createDoublePlantWithDefaultItem(
                ModBlocks.DAHLIA.get(),
                BlockModelGenerators.PlantType.NOT_TINTED
        );

        blockModels.createDoublePlantWithDefaultItem(
                ModBlocks.BLACK_DAHLIA.get(),
                BlockModelGenerators.PlantType.NOT_TINTED
        );








        /* ======================================================= */
        /* GEODES                                                  */
        /* ======================================================= */
        /* ======================================================= */
        /* RUBY MODELS                                             */
        /* ======================================================= */
        // Solid blocks
        blockModels.createTrivialCube(ModBlocks.RUBY_BLOCK.get());
        blockModels.createTrivialCube(ModBlocks.BUDDING_RUBY.get());
        // Ruby crystals
        blockModels.createAmethystCluster(ModBlocks.SMALL_RUBY_BUD.get());
        blockModels.createAmethystCluster(ModBlocks.MEDIUM_RUBY_BUD.get());
        blockModels.createAmethystCluster(ModBlocks.LARGE_RUBY_BUD.get());
        blockModels.createAmethystCluster(ModBlocks.RUBY_CLUSTER.get());
        // Ruby crystals - Item Models (2D)
        itemModels.generateFlatItem(ModItems.SMALL_RUBY_BUD.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.MEDIUM_RUBY_BUD.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.LARGE_RUBY_BUD.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.RUBY_CLUSTER.get(), ModelTemplates.FLAT_ITEM);
        // Ruby Shard
        itemModels.generateFlatItem(
                ModItems.RUBY_SHARD.get(),
                ModelTemplates.FLAT_ITEM
        );
        /* ======================================================= */
        /* MORION MODELS                                           */
        /* ======================================================= */
        // Solid blocks
        blockModels.createTrivialCube(ModBlocks.MORION_BLOCK.get());
        blockModels.createTrivialCube(ModBlocks.BUDDING_MORION.get());
        // Morion crystals
        blockModels.createAmethystCluster(ModBlocks.SMALL_MORION_BUD.get());
        blockModels.createAmethystCluster(ModBlocks.MEDIUM_MORION_BUD.get());
        blockModels.createAmethystCluster(ModBlocks.LARGE_MORION_BUD.get());
        blockModels.createAmethystCluster(ModBlocks.MORION_CLUSTER.get());
        // Morion crystals - Item Models (2D)
        itemModels.generateFlatItem(ModItems.SMALL_MORION_BUD.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.MEDIUM_MORION_BUD.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.LARGE_MORION_BUD.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.MORION_CLUSTER.get(), ModelTemplates.FLAT_ITEM);
        // Morion Shard
        itemModels.generateFlatItem(
                ModItems.MORION_SHARD.get(),
                ModelTemplates.FLAT_ITEM
        );
        /* ======================================================= */
        /* SAPPHIRE MODELS                                         */
        /* ======================================================= */
        // Solid blocks
        blockModels.createTrivialCube(ModBlocks.SAPPHIRE_BLOCK.get());
        blockModels.createTrivialCube(ModBlocks.BUDDING_SAPPHIRE.get());
        // Sapphire crystals
        blockModels.createAmethystCluster(ModBlocks.SMALL_SAPPHIRE_BUD.get());
        blockModels.createAmethystCluster(ModBlocks.MEDIUM_SAPPHIRE_BUD.get());
        blockModels.createAmethystCluster(ModBlocks.LARGE_SAPPHIRE_BUD.get());
        blockModels.createAmethystCluster(ModBlocks.SAPPHIRE_CLUSTER.get());
        // Sapphire crystals - Item Models (2D)
        itemModels.generateFlatItem(ModItems.SMALL_SAPPHIRE_BUD.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.MEDIUM_SAPPHIRE_BUD.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.LARGE_SAPPHIRE_BUD.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.SAPPHIRE_CLUSTER.get(), ModelTemplates.FLAT_ITEM);
        // Sapphire Shard
        itemModels.generateFlatItem(
                ModItems.SAPPHIRE_SHARD.get(),
                ModelTemplates.FLAT_ITEM
        );







        /* ======================================================= */
        /* VANILLA LOG WALLS                                       */
        /* ======================================================= */

        ModBlocks.LOG_WALLS.forEach((log, wall) ->
                createLogWall(
                        blockModels,
                        log,
                        wall.get()
                )
        );


        /* ======================================================= */
        /* METAL FRAMED GLASS - BLOCKS AND PANES */
        /* ======================================================= */
        // Normal
        createMetalFramedGlass(blockModels,
                ModBlocks.METAL_FRAMED_GLASS.get(),
                ModBlocks.METAL_FRAMED_GLASS_PANE.get()
        );
        // Tinted glass
        blockModels.createTrivialCube(
                ModBlocks.TINTED_METAL_FRAMED_GLASS.get()
        );
        // Coloured
        for (DyeColor color : DyeColor.values()) {
            createMetalFramedGlass(blockModels,
                    ModBlocks.COLOURED_METAL_FRAMED_GLASS.get(color).get(),
                    ModBlocks.COLOURED_METAL_FRAMED_GLASS_PANES.get(color).get()
            );
        }



        ModBlocks.COLOURED_TERRACOTTA_BRICKS.values().forEach(
                block -> blockModels.createTrivialCube(block.get())
        );

        /* ======================================================= */
        /* TERRACOTTA SHINGLES                                      */
        /* ======================================================= */
        // Uncoloured terracotta shingles
        blockModels.createTrivialCube(
                ModBlocks.TERRACOTTA_SHINGLES.get());
        // Coloured terracotta shingles
        for (DyeColor color : DyeColor.values()) {

            blockModels.createTrivialCube(
                    ModBlocks.COLOURED_TERRACOTTA_SHINGLES.get(color).get());
        }

        /* ======================================================= */
        /* VANILLA TERRACOTTA - STAIRS AND SLABS */
        /* ======================================================= */
        /* NORMAL VANILLA TERRACOTTA  */
        blockModels.familyWithExistingFullBlock(Blocks.TERRACOTTA)
                .stairs(ModBlocks.TERRACOTTA_STAIRS.get())
                .slab(ModBlocks.TERRACOTTA_SLAB.get())
                .wall(ModBlocks.TERRACOTTA_WALL.get());
        /* COLOURED VANILLA TERRACOTTA STAIRS AND SLABS */
        for (DyeColor color : DyeColor.values()) {
            Block baseBlock = ModBlocks.getVanillaTerracotta(color);
            blockModels.familyWithExistingFullBlock(baseBlock)
                    .stairs(ModBlocks.VANILLA_TERRACOTTA_STAIRS.get(color).get())
                    .slab(ModBlocks.VANILLA_TERRACOTTA_SLABS.get(color).get())
                    .wall(ModBlocks.VANILLA_TERRACOTTA_WALLS.get(color).get());
        }

        /* ======================================================= */
        /* TERRACOTTA BRICKS BLOCK, STAIRS AND SLABS */
        /* ======================================================= */
        /* NORMAL TERRACOTTA BRICKS */
        blockModels.createTrivialCube(ModBlocks.TERRACOTTA_BRICKS.get());
        blockModels.familyWithExistingFullBlock(ModBlocks.TERRACOTTA_BRICKS.get())
                .stairs(ModBlocks.TERRACOTTA_BRICK_STAIRS.get())
                .slab(ModBlocks.TERRACOTTA_BRICK_SLAB.get())
                .wall(ModBlocks.TERRACOTTA_BRICK_WALL.get());
        /* COLOURED TERRACOTTA BRICKS BLOCK, STAIRS AND SLABS */
        for (DyeColor color : DyeColor.values()) {
            blockModels.familyWithExistingFullBlock(
                            ModBlocks.COLOURED_TERRACOTTA_BRICKS.get(color).get()
                    )
                    .stairs(ModBlocks.COLOURED_TERRACOTTA_BRICK_STAIRS.get(color).get())
                    .slab(ModBlocks.COLOURED_TERRACOTTA_BRICK_SLABS.get(color).get())
                    .wall(ModBlocks.COLOURED_TERRACOTTA_BRICK_WALLS.get(color).get());
        }



    }
}
