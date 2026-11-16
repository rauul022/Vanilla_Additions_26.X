package com.ragon.vanillaadditions.datagen;

import com.ragon.vanillaadditions.VanillaAdditions;
import com.ragon.vanillaadditions.block.ModBlocks;
import com.ragon.vanillaadditions.item.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.crafting.AbstractCookingRecipe;
import net.minecraft.world.item.crafting.CookingBookCategory;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends RecipeProvider {
    public ModRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
        super(registries, output);
    }

    public static class Runner extends RecipeProvider.Runner {
        public Runner(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> registries) {
            super(packOutput, registries);
        }

        @Override
        protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
            return new ModRecipeProvider(registries, output);
        }

        @Override
        public String getName() {
            return "TutorialMod Recipes";
        }
    }

    @Override
    protected void buildRecipes() {
        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.RAW_LEAD_BLOCK.get())
                .pattern("AAA")
                .pattern("AAA")
                .pattern("AAA")
                .define('A', ModItems.RAW_LEAD.get())
                .unlockedBy(getHasName(ModItems.RAW_LEAD.get()), has(ModItems.RAW_LEAD))
                .group("azurite")
                .save(output);

        shapeless(RecipeCategory.MISC, ModItems.RAW_LEAD.get(), 9)
                .requires(ModBlocks.RAW_LEAD_BLOCK)
                .unlockedBy(getHasName(ModBlocks.RAW_LEAD_BLOCK.get()), has(ModBlocks.RAW_LEAD_BLOCK))
                .group("azurite")
                .save(output);

//        shapeless(RecipeCategory.MISC, ModItems.AZURITE.get(), 18)
//                .requires(ModBlocks.AZURITE_BLOCK)
//                .requires(Items.BLAZE_POWDER)
//                .unlockedBy(getHasName(ModBlocks.AZURITE_BLOCK.get()), has(ModBlocks.AZURITE_BLOCK))
//                .group("azurite")
//                .save(output, "tutorialmod:azurite_from_blaze_powder");

        List<ItemLike> LEAD_SMELTABLES = List.of(ModItems.RAW_LEAD, ModBlocks.LEAD_ORE,ModBlocks.DEEPSLATE_LEAD_ORE);

        oreSmelting(LEAD_SMELTABLES, RecipeCategory.MISC, CookingBookCategory.MISC, ModItems.LEAD_INGOT.get(), 0.25f, 200, "azurite");
        oreBlasting(LEAD_SMELTABLES, RecipeCategory.MISC, CookingBookCategory.MISC, ModItems.LEAD_INGOT.get(), 0.25f, 100, "azurite");




        /* ======================================================= */
        /* VANILLA TERRACOTTA - STAIRS AND SLABS */
        /* ======================================================= */
        /* NORMAL VANILLA TERRACOTTA */
        createStairsRecipe(Blocks.TERRACOTTA,ModBlocks.TERRACOTTA_STAIRS.get());
        createSlabsRecipe(Blocks.TERRACOTTA,ModBlocks.TERRACOTTA_SLAB.get());
        /* COLOURED VANILLA TERRACOTTA */
        for (DyeColor color : DyeColor.values()) {
            Block baseBlock = ModBlocks.getVanillaTerracotta(color);
            // Stairs
            createStairsRecipe(baseBlock,ModBlocks.VANILLA_TERRACOTTA_STAIRS.get(color).get());
            // Slabs
            createSlabsRecipe(baseBlock,ModBlocks.VANILLA_TERRACOTTA_SLABS.get(color).get());
        }

        /* ======================================================= */
        /* TERRACOTTA BRICKS */
        /* ======================================================= */
        /* NORMAL TERRACOTTA BRICKS - BLOCKS, STAIRS AND SLABS */
        /*
        // Full block: 4 terracotta -> 4 bricks
        createBricksRecipe(Blocks.TERRACOTTA,ModBlocks.TERRACOTTA_BRICKS_NORMAL.get());
        // Stairs
        createStairsRecipe(ModBlocks.TERRACOTTA_BRICKS_NORMAL.get(),ModBlocks.TERRACOTTA_BRICK_STAIRS_NORMAL.get());
        // Slabs
        createSlabsRecipe(ModBlocks.TERRACOTTA_BRICKS_NORMAL.get(),ModBlocks.TERRACOTTA_BRICK_SLAB_NORMAL.get());
        */

        /* COLOURED TERRACOTTA BRICKS - BLOCKS, STAIRS AND SLABS */
        for (DyeColor color : DyeColor.values()) {
            // Vanilla terracotta of the corresponding color
            Block baseBlock = ModBlocks.getVanillaTerracotta(color);
            // Registered terracotta bricks block
            Block bricks = ModBlocks.TERRACOTTA_BRICKS.get(color).get();
            // Full block: 4 coloured terracotta -> 4 bricks
            createBricksRecipe(baseBlock,bricks);
            // Stairs: 6 bricks -> 4 stairs
            createStairsRecipe(bricks,ModBlocks.TERRACOTTA_BRICK_STAIRS.get(color).get());
            // Slabs: 3 bricks -> 6 slabs
            createSlabsRecipe(bricks,ModBlocks.TERRACOTTA_BRICK_SLABS.get(color).get());
        }


        /* ======================================================= */
        /* STONECUTTER RECIPES */
        /* ======================================================= */


        /* ======================================================= */
        /* VANILLA TERRACOTTA - STAIRS AND SLABS */
        /* ======================================================= */
        /* NORMAL VANILLA TERRACOTTA */
        // Stairs: 1 terracotta -> 1 stair
        createStonecuttingRecipe(
                Blocks.TERRACOTTA,
                ModBlocks.TERRACOTTA_STAIRS.get(),
                1
        );
        // Slabs: 1 terracotta -> 2 slabs
        createStonecuttingRecipe(
                Blocks.TERRACOTTA,
                ModBlocks.TERRACOTTA_SLAB.get(),
                2
        );

        /* COLOURED VANILLA TERRACOTTA */
        for (DyeColor color : DyeColor.values()) {
            Block baseBlock = ModBlocks.getVanillaTerracotta(color);
            // Stairs
            createStonecuttingRecipe(
                    baseBlock,
                    ModBlocks.VANILLA_TERRACOTTA_STAIRS.get(color).get(),
                    1
            );
            // Slabs
            createStonecuttingRecipe(
                    baseBlock,
                    ModBlocks.VANILLA_TERRACOTTA_SLABS.get(color).get(),
                    2
            );
        }

        /* ======================================================= */
        /* TERRACOTTA BRICKS */
        /* ======================================================= */
        /* NORMAL TERRACOTTA BRICKS - BLOCKS, STAIRS AND SLABS */
        /*
        // Bricks: 1 terracotta -> 1 terracotta bricks
        createStonecuttingRecipe(
                Blocks.TERRACOTTA,
                ModBlocks.TERRACOTTA_BRICKS_NORMAL.get(),
                1
        );
        // Stairs
        createStonecuttingRecipe(
                ModBlocks.TERRACOTTA_BRICKS_NORMAL.get(),
                ModBlocks.TERRACOTTA_BRICK_STAIRS_NORMAL.get(),
                1
        );
        // Slabs
        createStonecuttingRecipe(
                ModBlocks.TERRACOTTA_BRICKS_NORMAL.get(),
                ModBlocks.TERRACOTTA_BRICK_SLAB_NORMAL.get(),
                2
        );
        */

        /* COLOURED TERRACOTTA BRICKS - BLOCKS, STAIRS AND SLABS */
        for (DyeColor color : DyeColor.values()) {
            // Vanilla terracotta
            Block baseBlock = ModBlocks.getVanillaTerracotta(color);
            // Terracotta bricks
            Block bricks = ModBlocks.TERRACOTTA_BRICKS.get(color).get();
            // Bricks: 1 terracotta -> 1 brick block
            createStonecuttingRecipe(
                    baseBlock,
                    bricks,
                    1
            );
            // Stairs: 1 brick block -> 1 stair
            createStonecuttingRecipe(
                    bricks,
                    ModBlocks.TERRACOTTA_BRICK_STAIRS.get(color).get(),
                    1
            );
            // Slabs: 1 brick block -> 2 slabs
            createStonecuttingRecipe(
                    bricks,
                    ModBlocks.TERRACOTTA_BRICK_SLABS.get(color).get(),
                    2
            );
        }









    }

    /* ======================================================= */
    /* RECIPE HELPERS */
    /* ======================================================= */

    /* STAIRS: 6 BLOCKS -> 4 STAIRS */
    private void createStairsRecipe(ItemLike baseBlock, ItemLike stairs) {

        shaped(RecipeCategory.BUILDING_BLOCKS, stairs, 4)
                .pattern("A  ")
                .pattern("AA ")
                .pattern("AAA")
                .define('A', baseBlock)
                .unlockedBy(getHasName(baseBlock), has(baseBlock))
                .save(output);
    }

    /* SLABS: 3 BLOCKS -> 6 SLABS */
    private void createSlabsRecipe(ItemLike baseBlock, ItemLike slab) {

        shaped(RecipeCategory.BUILDING_BLOCKS, slab, 6)
                .pattern("AAA")
                .define('A', baseBlock)
                .unlockedBy(getHasName(baseBlock), has(baseBlock))
                .save(output);
    }

    /* BRICKS: 4 BLOCKS -> 4 BRICKS */
    private void createBricksRecipe(ItemLike baseBlock, ItemLike bricks) {

        shaped(RecipeCategory.BUILDING_BLOCKS, bricks, 4)
                .pattern("AA")
                .pattern("AA")
                .define('A', baseBlock)
                .unlockedBy(getHasName(baseBlock), has(baseBlock))
                .save(output);
    }

    /* ======================================================= */
    /* STONECUTTER RECIPE HELPER */
    /* ======================================================= */

    private void createStonecuttingRecipe(
            ItemLike baseBlock,
            ItemLike result,
            int count
    ) {

        SingleItemRecipeBuilder.stonecutting(
                        Ingredient.of(baseBlock),
                        RecipeCategory.BUILDING_BLOCKS,
                        result,
                        count
                )
                .unlockedBy(getHasName(baseBlock), has(baseBlock))
                .save(
                        output,
                        VanillaAdditions.MOD_ID + ":" +
                                getItemName(result) + "_from_" +
                                getItemName(baseBlock) + "_stonecutting"
                );
    }




    @Override
    protected <T extends AbstractCookingRecipe> void oreCooking(AbstractCookingRecipe.Factory<T> factory, List<ItemLike> smeltables,
                                                                RecipeCategory craftingCategory, CookingBookCategory cookingCategory, ItemLike result,
                                                                float experience, int cookingTime, String group, String fromDesc) {
        for(ItemLike itemlike : smeltables) {
            SimpleCookingRecipeBuilder.generic(Ingredient.of(itemlike), craftingCategory, cookingCategory, result, experience, cookingTime, factory).group(group).unlockedBy(getHasName(itemlike), has(itemlike))
                    .save(output, VanillaAdditions.MOD_ID + ":" + getItemName(result) + fromDesc + "_" + getItemName(itemlike));
        }
    }
}
