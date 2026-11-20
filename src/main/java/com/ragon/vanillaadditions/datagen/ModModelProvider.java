package com.ragon.vanillaadditions.datagen;

import com.ragon.vanillaadditions.VanillaAdditions;
import com.ragon.vanillaadditions.block.ModBlocks;
import com.ragon.vanillaadditions.block.custom.PizzaBlock;
import com.ragon.vanillaadditions.item.ModItems;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.blockstates.PropertyDispatch;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

public class ModModelProvider extends ModelProvider {
    public ModModelProvider(PackOutput output) {
        super(output, VanillaAdditions.MOD_ID);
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








        ModBlocks.COLOURED_TERRACOTTA_BRICKS.values().forEach(
                block -> blockModels.createTrivialCube(block.get())
        );

        /* ======================================================= */
        /* VANILLA TERRACOTTA - STAIRS AND SLABS */
        /* ======================================================= */
        /* NORMAL VANILLA TERRACOTTA  */
        blockModels.familyWithExistingFullBlock(Blocks.TERRACOTTA)
                .stairs(ModBlocks.TERRACOTTA_STAIRS.get())
                .slab(ModBlocks.TERRACOTTA_SLAB.get());
        /* COLOURED VANILLA TERRACOTTA STAIRS AND SLABS */
        for (DyeColor color : DyeColor.values()) {
            Block baseBlock = ModBlocks.getVanillaTerracotta(color);
            blockModels.familyWithExistingFullBlock(baseBlock)
                    .stairs(ModBlocks.VANILLA_TERRACOTTA_STAIRS.get(color).get())
                    .slab(ModBlocks.VANILLA_TERRACOTTA_SLABS.get(color).get());
        }

        /* ======================================================= */
        /* TERRACOTTA BRICKS BLOCK, STAIRS AND SLABS */
        /* ======================================================= */
        /* NORMAL TERRACOTTA BRICKS */
        blockModels.createTrivialCube(ModBlocks.TERRACOTTA_BRICKS.get());
        blockModels.familyWithExistingFullBlock(ModBlocks.TERRACOTTA_BRICKS.get())
                .stairs(ModBlocks.TERRACOTTA_BRICK_STAIRS.get())
                .slab(ModBlocks.TERRACOTTA_BRICK_SLAB.get());

        /* COLOURED TERRACOTTA BRICKS BLOCK, STAIRS AND SLABS */
        for (DyeColor color : DyeColor.values()) {
            blockModels.familyWithExistingFullBlock(
                            ModBlocks.COLOURED_TERRACOTTA_BRICKS.get(color).get()
                    )
                    .stairs(ModBlocks.COLOURED_TERRACOTTA_BRICK_STAIRS.get(color).get())
                    .slab(ModBlocks.COLOURED_TERRACOTTA_BRICK_SLABS.get(color).get());
        }



    }
}
