package com.ragon.vanillaadditions.datagen;

import com.ragon.vanillaadditions.VanillaAdditions;
import com.ragon.vanillaadditions.block.ModBlocks;
import com.ragon.vanillaadditions.block.ModTerrain;
import com.ragon.vanillaadditions.block.ModVerticalSlabs;
import com.ragon.vanillaadditions.item.ModItems;
import net.minecraft.data.recipes.*;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.AbstractCookingRecipe;
import net.minecraft.world.item.crafting.CookingBookCategory;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.advancements.Advancement;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.item.crafting.Recipe;

import java.util.List;

public class ModRecipeProvider extends RecipeProvider {
    public ModRecipeProvider(
            BootstrapContext<Recipe<?>> recipeOutput,
            BootstrapContext<Advancement> advancementOutput
    ) {
        super(recipeOutput, advancementOutput);
    }


    private void metalRecipe(ItemLike result, int count, ItemLike a, ItemLike b, String... pattern) {
        var builder = shaped(RecipeCategory.MISC, result, count).define('A', a);
        if (b != null) builder.define('B', b);
        for (String row : pattern) builder.pattern(row);
        builder.unlockedBy(getHasName(a), has(a)).save(output);
    }

    private void waxMetal(ItemLike base, ItemLike waxed) {
        shapeless(RecipeCategory.MISC, waxed).requires(base).requires(Items.HONEYCOMB)
                .unlockedBy(getHasName(base), has(base)).save(output);
    }

    private void buildingRecipes() {
        createStairsRecipe(ModBlocks.POLISHED_END_STONE.get(), ModBlocks.POLISHED_END_STONE_STAIRS.get());
        createStonecuttingRecipe(ModBlocks.POLISHED_END_STONE.get(), ModBlocks.POLISHED_END_STONE_STAIRS.get(), 1);
        createStonecuttingRecipe(Blocks.END_STONE, ModBlocks.POLISHED_END_STONE_STAIRS.get(), 1);
        createSlabsRecipe(ModBlocks.POLISHED_END_STONE.get(), ModBlocks.POLISHED_END_STONE_SLAB.get());
        createStonecuttingRecipe(ModBlocks.POLISHED_END_STONE.get(), ModBlocks.POLISHED_END_STONE_SLAB.get(), 2);
        createStonecuttingRecipe(Blocks.END_STONE, ModBlocks.POLISHED_END_STONE_SLAB.get(), 2);
        createTerracottaWallRecipes(ModBlocks.POLISHED_END_STONE.get(), ModBlocks.POLISHED_END_STONE_WALL.get());
        createStonecuttingRecipe(ModBlocks.POLISHED_END_STONE.get(), ModBlocks.POLISHED_END_STONE_WALL.get(), 1);
        createStonecuttingRecipe(Blocks.END_STONE, ModBlocks.POLISHED_END_STONE_WALL.get(), 1);
        createStonecuttingRecipe(Blocks.END_STONE, ModBlocks.POLISHED_END_STONE.get(), 1);
        createStairsRecipe(ModBlocks.POLISHED_RESIN.get(), ModBlocks.POLISHED_RESIN_STAIRS.get());
        createStonecuttingRecipe(ModBlocks.POLISHED_RESIN.get(), ModBlocks.POLISHED_RESIN_STAIRS.get(), 1);
        createStonecuttingRecipe(Blocks.RESIN_BLOCK, ModBlocks.POLISHED_RESIN_STAIRS.get(), 1);
        createSlabsRecipe(ModBlocks.POLISHED_RESIN.get(), ModBlocks.POLISHED_RESIN_SLAB.get());
        createStonecuttingRecipe(ModBlocks.POLISHED_RESIN.get(), ModBlocks.POLISHED_RESIN_SLAB.get(), 2);
        createStonecuttingRecipe(Blocks.RESIN_BLOCK, ModBlocks.POLISHED_RESIN_SLAB.get(), 2);
        createTerracottaWallRecipes(ModBlocks.POLISHED_RESIN.get(), ModBlocks.POLISHED_RESIN_WALL.get());
        createStonecuttingRecipe(ModBlocks.POLISHED_RESIN.get(), ModBlocks.POLISHED_RESIN_WALL.get(), 1);
        createStonecuttingRecipe(Blocks.RESIN_BLOCK, ModBlocks.POLISHED_RESIN_WALL.get(), 1);
        createStonecuttingRecipe(Blocks.RESIN_BLOCK, ModBlocks.POLISHED_RESIN.get(), 1);
        createBricksRecipe(Blocks.RESIN_BLOCK, ModBlocks.POLISHED_RESIN.get());
        createTerracottaWallRecipes(Blocks.PURPUR_BLOCK, ModBlocks.PURPUR_WALL.get());
        createStonecuttingRecipe(Blocks.PURPUR_BLOCK, ModBlocks.PURPUR_WALL.get(), 1);

        /* PRISMARINE BRICKS */
        createTerracottaWallRecipes(Blocks.PRISMARINE_BRICKS,ModBlocks.PRISMARINE_BRICK_WALL.get());
        createStonecuttingRecipe(Blocks.PRISMARINE_BRICKS,ModBlocks.PRISMARINE_BRICK_WALL.get(), 1);

        createStairsRecipe(Blocks.CUT_SANDSTONE, ModBlocks.CUT_SANDSTONE_STAIRS.get());
        createStonecuttingRecipe(Blocks.CUT_SANDSTONE, ModBlocks.CUT_SANDSTONE_STAIRS.get(), 1);
        createTerracottaWallRecipes(Blocks.CUT_SANDSTONE, ModBlocks.CUT_SANDSTONE_WALL.get());
        createStonecuttingRecipe(Blocks.CUT_SANDSTONE, ModBlocks.CUT_SANDSTONE_WALL.get(), 1);
        createTerracottaWallRecipes(Blocks.SMOOTH_SANDSTONE, ModBlocks.SMOOTH_SANDSTONE_WALL.get());
        createStonecuttingRecipe(Blocks.SMOOTH_SANDSTONE, ModBlocks.SMOOTH_SANDSTONE_WALL.get(), 1);
        /* CUT RED SANDSTONE */
        createStairsRecipe(Blocks.CUT_RED_SANDSTONE,ModBlocks.CUT_RED_SANDSTONE_STAIRS.get());
        createStonecuttingRecipe(Blocks.CUT_RED_SANDSTONE,ModBlocks.CUT_RED_SANDSTONE_STAIRS.get(), 1);
        createTerracottaWallRecipes(Blocks.CUT_RED_SANDSTONE,ModBlocks.CUT_RED_SANDSTONE_WALL.get());
        createStonecuttingRecipe(Blocks.CUT_RED_SANDSTONE,ModBlocks.CUT_RED_SANDSTONE_WALL.get(), 1);
        /* SMOOTH RED SANDSTONE */
        createTerracottaWallRecipes(Blocks.SMOOTH_RED_SANDSTONE,ModBlocks.SMOOTH_RED_SANDSTONE_WALL.get());
        createStonecuttingRecipe(Blocks.SMOOTH_RED_SANDSTONE,ModBlocks.SMOOTH_RED_SANDSTONE_WALL.get(), 1);

        createTerracottaWallRecipes(Blocks.SMOOTH_QUARTZ, ModBlocks.SMOOTH_QUARTZ_WALL.get());
        createStonecuttingRecipe(Blocks.SMOOTH_QUARTZ, ModBlocks.SMOOTH_QUARTZ_WALL.get(), 1);
        createStairsRecipe(Blocks.QUARTZ_BRICKS, ModBlocks.QUARTZ_BRICK_STAIRS.get());
        createStonecuttingRecipe(Blocks.QUARTZ_BRICKS, ModBlocks.QUARTZ_BRICK_STAIRS.get(), 1);
        createSlabsRecipe(Blocks.QUARTZ_BRICKS, ModBlocks.QUARTZ_BRICK_SLAB.get());
        createStonecuttingRecipe(Blocks.QUARTZ_BRICKS, ModBlocks.QUARTZ_BRICK_SLAB.get(), 2);
        createTerracottaWallRecipes(Blocks.QUARTZ_BRICKS, ModBlocks.QUARTZ_BRICK_WALL.get());
        createStonecuttingRecipe(Blocks.QUARTZ_BRICKS, ModBlocks.QUARTZ_BRICK_WALL.get(), 1);
        createStairsRecipe(Blocks.SMOOTH_BASALT, ModBlocks.SMOOTH_BASALT_STAIRS.get());
        createStonecuttingRecipe(Blocks.SMOOTH_BASALT, ModBlocks.SMOOTH_BASALT_STAIRS.get(), 1);
        createSlabsRecipe(Blocks.SMOOTH_BASALT, ModBlocks.SMOOTH_BASALT_SLAB.get());
        createStonecuttingRecipe(Blocks.SMOOTH_BASALT, ModBlocks.SMOOTH_BASALT_SLAB.get(), 2);
        createTerracottaWallRecipes(Blocks.SMOOTH_BASALT, ModBlocks.SMOOTH_BASALT_WALL.get());
        createStonecuttingRecipe(Blocks.SMOOTH_BASALT, ModBlocks.SMOOTH_BASALT_WALL.get(), 1);
        createStairsRecipe(Blocks.END_STONE, ModBlocks.END_STONE_STAIRS.get());
        createStonecuttingRecipe(Blocks.END_STONE, ModBlocks.END_STONE_STAIRS.get(), 1);
        createSlabsRecipe(Blocks.END_STONE, ModBlocks.END_STONE_SLAB.get());
        createStonecuttingRecipe(Blocks.END_STONE, ModBlocks.END_STONE_SLAB.get(), 2);
        createTerracottaWallRecipes(Blocks.END_STONE, ModBlocks.END_STONE_WALL.get());
        createStonecuttingRecipe(Blocks.END_STONE, ModBlocks.END_STONE_WALL.get(), 1);
        createTerracottaWallRecipes(Blocks.DARK_PRISMARINE, ModBlocks.DARK_PRISMARINE_WALL.get());
        createStonecuttingRecipe(Blocks.DARK_PRISMARINE, ModBlocks.DARK_PRISMARINE_WALL.get(), 1);
        createStairsRecipe(Blocks.PACKED_MUD, ModBlocks.PACKED_MUD_STAIRS.get());
        createStonecuttingRecipe(Blocks.PACKED_MUD, ModBlocks.PACKED_MUD_STAIRS.get(), 1);
        createSlabsRecipe(Blocks.PACKED_MUD, ModBlocks.PACKED_MUD_SLAB.get());
        createStonecuttingRecipe(Blocks.PACKED_MUD, ModBlocks.PACKED_MUD_SLAB.get(), 2);
        createTerracottaWallRecipes(Blocks.PACKED_MUD, ModBlocks.PACKED_MUD_WALL.get());
        createStonecuttingRecipe(Blocks.PACKED_MUD, ModBlocks.PACKED_MUD_WALL.get(), 1);
        createStairsRecipe(Blocks.PACKED_ICE, ModBlocks.PACKED_ICE_STAIRS.get());
        createStonecuttingRecipe(Blocks.PACKED_ICE, ModBlocks.PACKED_ICE_STAIRS.get(), 1);
        createSlabsRecipe(Blocks.PACKED_ICE, ModBlocks.PACKED_ICE_SLAB.get());
        createStonecuttingRecipe(Blocks.PACKED_ICE, ModBlocks.PACKED_ICE_SLAB.get(), 2);
        createTerracottaWallRecipes(Blocks.PACKED_ICE, ModBlocks.PACKED_ICE_WALL.get());
        createStonecuttingRecipe(Blocks.PACKED_ICE, ModBlocks.PACKED_ICE_WALL.get(), 1);
        createStairsRecipe(Blocks.LAPIS_BLOCK, ModBlocks.LAPIS_STAIRS.get());
        createStonecuttingRecipe(Blocks.LAPIS_BLOCK, ModBlocks.LAPIS_STAIRS.get(), 1);
        createSlabsRecipe(Blocks.LAPIS_BLOCK, ModBlocks.LAPIS_SLAB.get());
        createStonecuttingRecipe(Blocks.LAPIS_BLOCK, ModBlocks.LAPIS_SLAB.get(), 2);
        createTerracottaWallRecipes(Blocks.LAPIS_BLOCK, ModBlocks.LAPIS_WALL.get());
        createStonecuttingRecipe(Blocks.LAPIS_BLOCK, ModBlocks.LAPIS_WALL.get(), 1);
        createStairsRecipe(ModBlocks.LAPIS_BRICKS.get(), ModBlocks.LAPIS_BRICK_STAIRS.get());
        createStonecuttingRecipe(ModBlocks.LAPIS_BRICKS.get(), ModBlocks.LAPIS_BRICK_STAIRS.get(), 1);
        createSlabsRecipe(ModBlocks.LAPIS_BRICKS.get(), ModBlocks.LAPIS_BRICK_SLAB.get());
        createStonecuttingRecipe(ModBlocks.LAPIS_BRICKS.get(), ModBlocks.LAPIS_BRICK_SLAB.get(), 2);
        createTerracottaWallRecipes(ModBlocks.LAPIS_BRICKS.get(), ModBlocks.LAPIS_BRICK_WALL.get());
        createStonecuttingRecipe(ModBlocks.LAPIS_BRICKS.get(), ModBlocks.LAPIS_BRICK_WALL.get(), 1);
        createStairsRecipe(ModBlocks.LAPIS_TILES.get(), ModBlocks.LAPIS_TILE_STAIRS.get());
        createStonecuttingRecipe(ModBlocks.LAPIS_TILES.get(), ModBlocks.LAPIS_TILE_STAIRS.get(), 1);
        createSlabsRecipe(ModBlocks.LAPIS_TILES.get(), ModBlocks.LAPIS_TILE_SLAB.get());
        createStonecuttingRecipe(ModBlocks.LAPIS_TILES.get(), ModBlocks.LAPIS_TILE_SLAB.get(), 2);
        createTerracottaWallRecipes(ModBlocks.LAPIS_TILES.get(), ModBlocks.LAPIS_TILE_WALL.get());
        createStonecuttingRecipe(ModBlocks.LAPIS_TILES.get(), ModBlocks.LAPIS_TILE_WALL.get(), 1);
        createBricksRecipe(Items.LAPIS_LAZULI, ModBlocks.LAPIS_BRICKS.get());
        updateTwoVertical(Items.LAPIS_LAZULI, ModBlocks.LAPIS_TILES.get());
        createStairsRecipe(Blocks.NETHERRACK, ModBlocks.NETHERRACK_STAIRS.get());
        createStonecuttingRecipe(Blocks.NETHERRACK, ModBlocks.NETHERRACK_STAIRS.get(), 1);
        createSlabsRecipe(Blocks.NETHERRACK, ModBlocks.NETHERRACK_SLAB.get());
        createStonecuttingRecipe(Blocks.NETHERRACK, ModBlocks.NETHERRACK_SLAB.get(), 2);
        createTerracottaWallRecipes(Blocks.NETHERRACK, ModBlocks.NETHERRACK_WALL.get());
        createStonecuttingRecipe(Blocks.NETHERRACK, ModBlocks.NETHERRACK_WALL.get(), 1);
        createStairsRecipe(ModBlocks.POLISHED_NETHERRACK.get(), ModBlocks.POLISHED_NETHERRACK_STAIRS.get());
        createStonecuttingRecipe(ModBlocks.POLISHED_NETHERRACK.get(), ModBlocks.POLISHED_NETHERRACK_STAIRS.get(), 1);
        createStonecuttingRecipe(Blocks.NETHERRACK, ModBlocks.POLISHED_NETHERRACK_STAIRS.get(), 1);
        createSlabsRecipe(ModBlocks.POLISHED_NETHERRACK.get(), ModBlocks.POLISHED_NETHERRACK_SLAB.get());
        createStonecuttingRecipe(ModBlocks.POLISHED_NETHERRACK.get(), ModBlocks.POLISHED_NETHERRACK_SLAB.get(), 2);
        createStonecuttingRecipe(Blocks.NETHERRACK, ModBlocks.POLISHED_NETHERRACK_SLAB.get(), 2);
        createTerracottaWallRecipes(ModBlocks.POLISHED_NETHERRACK.get(), ModBlocks.POLISHED_NETHERRACK_WALL.get());
        createStonecuttingRecipe(ModBlocks.POLISHED_NETHERRACK.get(), ModBlocks.POLISHED_NETHERRACK_WALL.get(), 1);
        createStonecuttingRecipe(Blocks.NETHERRACK, ModBlocks.POLISHED_NETHERRACK_WALL.get(), 1);
        createBricksRecipe(Blocks.NETHERRACK, ModBlocks.POLISHED_NETHERRACK.get());
        createStonecuttingRecipe(Blocks.NETHERRACK, ModBlocks.POLISHED_NETHERRACK.get(), 1);
        createStairsRecipe(ModBlocks.NETHERRACK_BRICKS.get(), ModBlocks.NETHERRACK_BRICK_STAIRS.get());
        createStonecuttingRecipe(ModBlocks.NETHERRACK_BRICKS.get(), ModBlocks.NETHERRACK_BRICK_STAIRS.get(), 1);
        createStonecuttingRecipe(Blocks.NETHERRACK, ModBlocks.NETHERRACK_BRICK_STAIRS.get(), 1);
        createStonecuttingRecipe(ModBlocks.POLISHED_NETHERRACK.get(), ModBlocks.NETHERRACK_BRICK_STAIRS.get(), 1);
        createSlabsRecipe(ModBlocks.NETHERRACK_BRICKS.get(), ModBlocks.NETHERRACK_BRICK_SLAB.get());
        createStonecuttingRecipe(ModBlocks.NETHERRACK_BRICKS.get(), ModBlocks.NETHERRACK_BRICK_SLAB.get(), 2);
        createStonecuttingRecipe(Blocks.NETHERRACK, ModBlocks.NETHERRACK_BRICK_SLAB.get(), 2);
        createStonecuttingRecipe(ModBlocks.POLISHED_NETHERRACK.get(), ModBlocks.NETHERRACK_BRICK_SLAB.get(), 2);
        createTerracottaWallRecipes(ModBlocks.NETHERRACK_BRICKS.get(), ModBlocks.NETHERRACK_BRICK_WALL.get());
        createStonecuttingRecipe(ModBlocks.NETHERRACK_BRICKS.get(), ModBlocks.NETHERRACK_BRICK_WALL.get(), 1);
        createStonecuttingRecipe(Blocks.NETHERRACK, ModBlocks.NETHERRACK_BRICK_WALL.get(), 1);
        createStonecuttingRecipe(ModBlocks.POLISHED_NETHERRACK.get(), ModBlocks.NETHERRACK_BRICK_WALL.get(), 1);
        createBricksRecipe(ModBlocks.POLISHED_NETHERRACK.get(), ModBlocks.NETHERRACK_BRICKS.get());
        createStonecuttingRecipe(Blocks.NETHERRACK, ModBlocks.NETHERRACK_BRICKS.get(), 1);
        createStonecuttingRecipe(ModBlocks.POLISHED_NETHERRACK.get(), ModBlocks.NETHERRACK_BRICKS.get(), 1);
        createStairsRecipe(ModBlocks.NETHERRACK_TILES.get(), ModBlocks.NETHERRACK_TILE_STAIRS.get());
        createStonecuttingRecipe(ModBlocks.NETHERRACK_TILES.get(), ModBlocks.NETHERRACK_TILE_STAIRS.get(), 1);
        createStonecuttingRecipe(Blocks.NETHERRACK, ModBlocks.NETHERRACK_TILE_STAIRS.get(), 1);
        createStonecuttingRecipe(ModBlocks.POLISHED_NETHERRACK.get(), ModBlocks.NETHERRACK_TILE_STAIRS.get(), 1);
        createStonecuttingRecipe(ModBlocks.NETHERRACK_BRICKS.get(), ModBlocks.NETHERRACK_TILE_STAIRS.get(), 1);
        createSlabsRecipe(ModBlocks.NETHERRACK_TILES.get(), ModBlocks.NETHERRACK_TILE_SLAB.get());
        createStonecuttingRecipe(ModBlocks.NETHERRACK_TILES.get(), ModBlocks.NETHERRACK_TILE_SLAB.get(), 2);
        createStonecuttingRecipe(Blocks.NETHERRACK, ModBlocks.NETHERRACK_TILE_SLAB.get(), 2);
        createStonecuttingRecipe(ModBlocks.POLISHED_NETHERRACK.get(), ModBlocks.NETHERRACK_TILE_SLAB.get(), 2);
        createStonecuttingRecipe(ModBlocks.NETHERRACK_BRICKS.get(), ModBlocks.NETHERRACK_TILE_SLAB.get(), 2);
        createTerracottaWallRecipes(ModBlocks.NETHERRACK_TILES.get(), ModBlocks.NETHERRACK_TILE_WALL.get());
        createStonecuttingRecipe(ModBlocks.NETHERRACK_TILES.get(), ModBlocks.NETHERRACK_TILE_WALL.get(), 1);
        createStonecuttingRecipe(Blocks.NETHERRACK, ModBlocks.NETHERRACK_TILE_WALL.get(), 1);
        createStonecuttingRecipe(ModBlocks.POLISHED_NETHERRACK.get(), ModBlocks.NETHERRACK_TILE_WALL.get(), 1);
        createStonecuttingRecipe(ModBlocks.NETHERRACK_BRICKS.get(), ModBlocks.NETHERRACK_TILE_WALL.get(), 1);
        createBricksRecipe(ModBlocks.NETHERRACK_BRICKS.get(), ModBlocks.NETHERRACK_TILES.get());
        createStonecuttingRecipe(Blocks.NETHERRACK, ModBlocks.NETHERRACK_TILES.get(), 1);
        createStonecuttingRecipe(ModBlocks.POLISHED_NETHERRACK.get(), ModBlocks.NETHERRACK_TILES.get(), 1);
        createStonecuttingRecipe(ModBlocks.NETHERRACK_BRICKS.get(), ModBlocks.NETHERRACK_TILES.get(), 1);
        updateTwoVertical(ModBlocks.POLISHED_NETHERRACK.get(), ModBlocks.NETHERRACK_PILLAR.get());
        createStonecuttingRecipe(Blocks.NETHERRACK, ModBlocks.NETHERRACK_PILLAR.get(), 1);
        createStonecuttingRecipe(ModBlocks.POLISHED_NETHERRACK.get(), ModBlocks.NETHERRACK_PILLAR.get(), 1);
        createSlabsRecipe(ModBlocks.CUT_GOLD.get(), ModBlocks.CUT_GOLD_SLAB.get());
        createStonecuttingRecipe(ModBlocks.CUT_GOLD.get(), ModBlocks.CUT_GOLD_SLAB.get(), 2);
        createBricksRecipe(Blocks.GOLD_BLOCK, ModBlocks.CUT_GOLD.get());
        metalRecipe(ModBlocks.CHISELED_GOLD.get(), 1, ModBlocks.CUT_GOLD_SLAB.get(), null, "A", "A");
        createStonecuttingRecipe(Blocks.GOLD_BLOCK, ModBlocks.CUT_GOLD.get(), 4);
        createStonecuttingRecipe(Blocks.GOLD_BLOCK, ModBlocks.CUT_GOLD_SLAB.get(), 8);
        createStonecuttingRecipe(Blocks.GOLD_BLOCK, ModBlocks.CHISELED_GOLD.get(), 4);
        createStonecuttingRecipe(ModBlocks.CUT_GOLD.get(), ModBlocks.CHISELED_GOLD.get(), 1);
        metalRecipe(ModBlocks.GOLD_BARS.get(), 16, Items.GOLD_INGOT, null, "AAA", "AAA");
        metalRecipe(ModBlocks.GOLD_CHAIN.get(), 1, Items.GOLD_NUGGET, Items.GOLD_INGOT, "A", "B", "A");
        metalRecipe(ModBlocks.GOLD_DOOR.get(), 3, Items.GOLD_INGOT, null, "AA", "AA", "AA");
        metalRecipe(ModBlocks.GOLD_TRAPDOOR.get(), 1, Items.GOLD_INGOT, null, "AA", "AA");
        metalRecipe(ModBlocks.GOLD_LANTERN.get(), 1, Items.GOLD_NUGGET, Items.TORCH, "AAA", "ABA", "AAA");
        createSlabsRecipe(ModBlocks.CUT_ROSEGOLD.get(), ModBlocks.CUT_ROSEGOLD_SLAB.get());
        createStonecuttingRecipe(ModBlocks.CUT_ROSEGOLD.get(), ModBlocks.CUT_ROSEGOLD_SLAB.get(), 2);
        createBricksRecipe(ModBlocks.ROSEGOLD_BLOCK.get(), ModBlocks.CUT_ROSEGOLD.get());
        metalRecipe(ModBlocks.CHISELED_ROSEGOLD.get(), 1, ModBlocks.CUT_ROSEGOLD_SLAB.get(), null, "A", "A");
        createStonecuttingRecipe(ModBlocks.ROSEGOLD_BLOCK.get(), ModBlocks.CUT_ROSEGOLD.get(), 4);
        createStonecuttingRecipe(ModBlocks.ROSEGOLD_BLOCK.get(), ModBlocks.CUT_ROSEGOLD_SLAB.get(), 8);
        createStonecuttingRecipe(ModBlocks.ROSEGOLD_BLOCK.get(), ModBlocks.CHISELED_ROSEGOLD.get(), 4);
        createStonecuttingRecipe(ModBlocks.CUT_ROSEGOLD.get(), ModBlocks.CHISELED_ROSEGOLD.get(), 1);
        metalRecipe(ModBlocks.ROSEGOLD_BARS.get(), 16, ModItems.ROSEGOLD_INGOT.get(), null, "AAA", "AAA");
        metalRecipe(ModBlocks.ROSEGOLD_CHAIN.get(), 1, ModItems.ROSEGOLD_NUGGET.get(), ModItems.ROSEGOLD_INGOT.get(), "A", "B", "A");
        metalRecipe(ModBlocks.ROSEGOLD_DOOR.get(), 3, ModItems.ROSEGOLD_INGOT.get(), null, "AA", "AA", "AA");
        metalRecipe(ModBlocks.ROSEGOLD_TRAPDOOR.get(), 1, ModItems.ROSEGOLD_INGOT.get(), null, "AA", "AA");
        metalRecipe(ModBlocks.ROSEGOLD_LANTERN.get(), 1, ModItems.ROSEGOLD_NUGGET.get(), Items.TORCH, "AAA", "ABA", "AAA");
        waxMetal(Blocks.IRON_BLOCK, ModBlocks.WAXED_IRON_BLOCK.get());
        waxMetal(ModBlocks.EXPOSED_IRON_BLOCK.get(), ModBlocks.WAXED_EXPOSED_IRON_BLOCK.get());
        waxMetal(ModBlocks.WEATHERED_IRON_BLOCK.get(), ModBlocks.WAXED_WEATHERED_IRON_BLOCK.get());
        waxMetal(ModBlocks.OXIDIZED_IRON_BLOCK.get(), ModBlocks.WAXED_OXIDIZED_IRON_BLOCK.get());
        waxMetal(Blocks.IRON_BARS, ModBlocks.WAXED_IRON_BARS.get());
        waxMetal(ModBlocks.EXPOSED_IRON_BARS.get(), ModBlocks.WAXED_EXPOSED_IRON_BARS.get());
        waxMetal(ModBlocks.WEATHERED_IRON_BARS.get(), ModBlocks.WAXED_WEATHERED_IRON_BARS.get());
        waxMetal(ModBlocks.OXIDIZED_IRON_BARS.get(), ModBlocks.WAXED_OXIDIZED_IRON_BARS.get());
        waxMetal(Blocks.IRON_CHAIN, ModBlocks.WAXED_IRON_CHAIN.get());
        waxMetal(ModBlocks.EXPOSED_IRON_CHAIN.get(), ModBlocks.WAXED_EXPOSED_IRON_CHAIN.get());
        waxMetal(ModBlocks.WEATHERED_IRON_CHAIN.get(), ModBlocks.WAXED_WEATHERED_IRON_CHAIN.get());
        waxMetal(ModBlocks.OXIDIZED_IRON_CHAIN.get(), ModBlocks.WAXED_OXIDIZED_IRON_CHAIN.get());
        waxMetal(Blocks.IRON_DOOR, ModBlocks.WAXED_IRON_DOOR.get());
        waxMetal(ModBlocks.EXPOSED_IRON_DOOR.get(), ModBlocks.WAXED_EXPOSED_IRON_DOOR.get());
        waxMetal(ModBlocks.WEATHERED_IRON_DOOR.get(), ModBlocks.WAXED_WEATHERED_IRON_DOOR.get());
        waxMetal(ModBlocks.OXIDIZED_IRON_DOOR.get(), ModBlocks.WAXED_OXIDIZED_IRON_DOOR.get());
        waxMetal(Blocks.IRON_TRAPDOOR, ModBlocks.WAXED_IRON_TRAPDOOR.get());
        waxMetal(ModBlocks.EXPOSED_IRON_TRAPDOOR.get(), ModBlocks.WAXED_EXPOSED_IRON_TRAPDOOR.get());
        waxMetal(ModBlocks.WEATHERED_IRON_TRAPDOOR.get(), ModBlocks.WAXED_WEATHERED_IRON_TRAPDOOR.get());
        waxMetal(ModBlocks.OXIDIZED_IRON_TRAPDOOR.get(), ModBlocks.WAXED_OXIDIZED_IRON_TRAPDOOR.get());
        waxMetal(ModBlocks.IRON_GRATE.get(), ModBlocks.WAXED_IRON_GRATE.get());
        waxMetal(ModBlocks.EXPOSED_IRON_GRATE.get(), ModBlocks.WAXED_EXPOSED_IRON_GRATE.get());
        waxMetal(ModBlocks.WEATHERED_IRON_GRATE.get(), ModBlocks.WAXED_WEATHERED_IRON_GRATE.get());
        waxMetal(ModBlocks.OXIDIZED_IRON_GRATE.get(), ModBlocks.WAXED_OXIDIZED_IRON_GRATE.get());
        waxMetal(Blocks.HEAVY_WEIGHTED_PRESSURE_PLATE, ModBlocks.WAXED_IRON_PRESSURE_PLATE.get());
        waxMetal(ModBlocks.EXPOSED_IRON_PRESSURE_PLATE.get(), ModBlocks.WAXED_EXPOSED_IRON_PRESSURE_PLATE.get());
        waxMetal(ModBlocks.WEATHERED_IRON_PRESSURE_PLATE.get(), ModBlocks.WAXED_WEATHERED_IRON_PRESSURE_PLATE.get());
        waxMetal(ModBlocks.OXIDIZED_IRON_PRESSURE_PLATE.get(), ModBlocks.WAXED_OXIDIZED_IRON_PRESSURE_PLATE.get());
        waxMetal(ModBlocks.COPPER_PRESSURE_PLATE.get(), ModBlocks.WAXED_COPPER_PRESSURE_PLATE.get());
        waxMetal(ModBlocks.EXPOSED_COPPER_PRESSURE_PLATE.get(), ModBlocks.WAXED_EXPOSED_COPPER_PRESSURE_PLATE.get());
        waxMetal(ModBlocks.WEATHERED_COPPER_PRESSURE_PLATE.get(), ModBlocks.WAXED_WEATHERED_COPPER_PRESSURE_PLATE.get());
        waxMetal(ModBlocks.OXIDIZED_COPPER_PRESSURE_PLATE.get(), ModBlocks.WAXED_OXIDIZED_COPPER_PRESSURE_PLATE.get());
        metalRecipe(ModBlocks.IRON_GRATE.get(), 4, Blocks.IRON_BLOCK, null, " A ",  "A A", " A ");
        createStonecuttingRecipe(Blocks.IRON_BLOCK, ModBlocks.IRON_GRATE.get(), 4);
        metalRecipe(ModBlocks.COPPER_PRESSURE_PLATE.get(), 1, Items.COPPER_INGOT, null, "AA");
        updateCompress(ModItems.ROSEGOLD_NUGGET.get(), ModItems.ROSEGOLD_INGOT.get());
        metalRecipe(ModItems.ROSEGOLD_APPLE.get(), 1, ModItems.ROSEGOLD_INGOT.get(), Items.APPLE, "AAA", "ABA", "AAA");
        metalRecipe(ModItems.ROSEGOLD_CARROT.get(), 1, ModItems.ROSEGOLD_NUGGET.get(), Items.CARROT, "AAA", "ABA", "AAA");
    }

    @Override
    protected void buildRecipes() {
        buildingRecipes();
        /* ======================================================= */
        /* SAWMILL                                                 */
        /* ======================================================= */

        shaped(
                RecipeCategory.DECORATIONS,
                ModBlocks.SAWMILL.get()
        )
                .pattern(" I ")
                .pattern("PPP")
                .define('I', Items.IRON_INGOT)
                .define('P', ItemTags.PLANKS)
                .unlockedBy(
                        "has_iron_ingot",
                        has(Items.IRON_INGOT)
                )
                .save(output);








        // TERRAIN SLABS
        for (var soil : ModTerrain.Soil.values()) {
            if (soil == ModTerrain.Soil.PATH) continue;
            createSlabsRecipe(soil.base, soil.slab.get());
            createStairsRecipe(soil.base, soil.stairs.get());
        }





        /* ======================================================= */
        /* VERTICAL SLABS                                          */
        /* ======================================================= */
        ModVerticalSlabs.entries().forEach(
                (horizontal, vertical) -> {

                    String path = ModVerticalSlabs.id(horizontal).getPath();

                    // Horizontal -> Vertical
                    shapeless(RecipeCategory.BUILDING_BLOCKS, vertical)
                            .requires(horizontal)
                            .unlockedBy("has_horizontal_slab", has(horizontal))
                            .save(output);

                    // Vertical -> Horizontal
                    shapeless(RecipeCategory.BUILDING_BLOCKS, horizontal)
                            .requires(vertical)
                            .unlockedBy("has_vertical_slab", has(vertical))
                            .save(output, "vanillaadditions:" + path + "_to_horizontal");
                });



        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.RAW_LEAD_BLOCK.get())
                .pattern("AAA")
                .pattern("AAA")
                .pattern("AAA")
                .define('A', ModItems.RAW_LEAD.get())
                .unlockedBy(getHasName(ModItems.RAW_LEAD.get()), has(ModItems.RAW_LEAD.get()))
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
        /* JADE BLOCKSET                                           */
        /* ======================================================= */

// 9 Jade <-> 1 Jade Block
        updateCompress(
                ModItems.JADE.get(),
                ModBlocks.JADE_BLOCK.get()
        );

// 4 Jade -> 4 Jade Bricks
        createBricksRecipe(
                ModItems.JADE.get(),
                ModBlocks.JADE_BRICKS.get()
        );

// 2 Jade -> 2 Jade Tiles
        updateTwoVertical(
                ModItems.JADE.get(),
                ModBlocks.JADE_TILES.get()
        );

        /* JADE SHAPES */

        createStairsRecipe(
                ModBlocks.JADE_BLOCK.get(),
                ModBlocks.JADE_STAIRS.get()
        );

        createTerracottaWallRecipes(
                ModBlocks.JADE_BLOCK.get(),
                ModBlocks.JADE_WALL.get()
        );

        /* JADE BRICK SHAPES */

        createStairsRecipe(
                ModBlocks.JADE_BRICKS.get(),
                ModBlocks.JADE_BRICK_STAIRS.get()
        );

        createTerracottaWallRecipes(
                ModBlocks.JADE_BRICKS.get(),
                ModBlocks.JADE_BRICK_WALL.get()
        );

        /* JADE TILE SHAPES */

        createStairsRecipe(
                ModBlocks.JADE_TILES.get(),
                ModBlocks.JADE_TILE_STAIRS.get()
        );

        createTerracottaWallRecipes(
                ModBlocks.JADE_TILES.get(),
                ModBlocks.JADE_TILE_WALL.get()
        );

        /* STONECUTTER */

        createStonecuttingRecipe(
                ModBlocks.JADE_BLOCK.get(),
                ModBlocks.JADE_STAIRS.get(), 1
        );

        createStonecuttingRecipe(
                ModBlocks.JADE_BLOCK.get(),
                ModBlocks.JADE_WALL.get(), 1
        );

        createStonecuttingRecipe(
                ModBlocks.JADE_BRICKS.get(),
                ModBlocks.JADE_BRICK_STAIRS.get(), 1
        );

        createStonecuttingRecipe(
                ModBlocks.JADE_BRICKS.get(),
                ModBlocks.JADE_BRICK_WALL.get(), 1
        );

        createStonecuttingRecipe(
                ModBlocks.JADE_TILES.get(),
                ModBlocks.JADE_TILE_STAIRS.get(), 1
        );

        createStonecuttingRecipe(
                ModBlocks.JADE_TILES.get(),
                ModBlocks.JADE_TILE_WALL.get(), 1
        );

        oreSmelting(
                List.of(
                        ModBlocks.JADE_ORE.get(),
                        ModBlocks.DEEPSLATE_JADE_ORE.get()
                ),
                RecipeCategory.MISC,
                CookingBookCategory.MISC,
                ModItems.JADE.get(),
                0.25f, 200, "jade"
        );

        oreBlasting(
                List.of(
                        ModBlocks.JADE_ORE.get(),
                        ModBlocks.DEEPSLATE_JADE_ORE.get()
                ),
                RecipeCategory.MISC,
                CookingBookCategory.MISC,
                ModItems.JADE.get(),
                0.25f, 100, "jade"
        );

        /* JADE SLABS - CRAFTING */

        createSlabsRecipe(
                ModBlocks.JADE_BLOCK.get(),
                ModBlocks.JADE_SLAB.get()
        );

        createSlabsRecipe(
                ModBlocks.JADE_BRICKS.get(),
                ModBlocks.JADE_BRICK_SLAB.get()
        );

        createSlabsRecipe(
                ModBlocks.JADE_TILES.get(),
                ModBlocks.JADE_TILE_SLAB.get()
        );

        /* JADE SLABS - STONECUTTER */

        createStonecuttingRecipe(
                ModBlocks.JADE_BLOCK.get(),
                ModBlocks.JADE_SLAB.get(), 2
        );

        createStonecuttingRecipe(
                ModBlocks.JADE_BRICKS.get(),
                ModBlocks.JADE_BRICK_SLAB.get(), 2
        );

        createStonecuttingRecipe(
                ModBlocks.JADE_TILES.get(),
                ModBlocks.JADE_TILE_SLAB.get(), 2
        );









        // PENDIENTE RECOLOCAR
        updateCompress(ModItems.LEAD_NUGGET.get(), ModItems.LEAD_INGOT.get());

        updateCompress(ModItems.RAW_ALUMINIUM.get(), ModBlocks.RAW_ALUMINIUM_BLOCK.get());

        oreSmelting(List.of(ModItems.RAW_ALUMINIUM.get(), ModBlocks.ALUMINIUM_ORE.get(), ModBlocks.DEEPSLATE_ALUMINIUM_ORE.get()), RecipeCategory.MISC, CookingBookCategory.MISC, ModItems.ALUMINIUM_INGOT.get(), 0.25f, 200, "aluminium");
        oreBlasting(List.of(ModItems.RAW_ALUMINIUM.get(), ModBlocks.ALUMINIUM_ORE.get(), ModBlocks.DEEPSLATE_ALUMINIUM_ORE.get()), RecipeCategory.MISC, CookingBookCategory.MISC, ModItems.ALUMINIUM_INGOT.get(), 0.25f, 100, "aluminium");

        updateCompress(ModItems.ALUMINIUM_NUGGET.get(), ModItems.ALUMINIUM_INGOT.get());

        updateCompress(ModItems.ALUMINIUM_INGOT.get(), ModBlocks.ALUMINIUM_BLOCK.get());

        createBricksRecipe(Blocks.POLISHED_ANDESITE, ModBlocks.ANDESITE_BRICKS.get());
        createStairsRecipe(ModBlocks.ANDESITE_BRICKS.get(), ModBlocks.ANDESITE_BRICK_STAIRS.get());
        createSlabsRecipe(ModBlocks.ANDESITE_BRICKS.get(), ModBlocks.ANDESITE_BRICK_SLAB.get());
        createTerracottaWallRecipes(ModBlocks.ANDESITE_BRICKS.get(), ModBlocks.ANDESITE_BRICK_WALL.get());
        createTerracottaWallRecipes(Blocks.POLISHED_ANDESITE, ModBlocks.POLISHED_ANDESITE_WALL.get());
        oreSmelting(List.of(ModBlocks.ANDESITE_BRICKS.get()), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, ModBlocks.CRACKED_ANDESITE_BRICKS.get(), 0.1f, 200, "andesite_bricks");
        updateMossy(ModBlocks.ANDESITE_BRICKS.get(), ModBlocks.MOSSY_ANDESITE_BRICKS.get());
        updateTwoVertical(Blocks.POLISHED_ANDESITE, ModBlocks.ANDESITE_PILLAR.get());

        createStonecuttingRecipe(Blocks.ANDESITE, ModBlocks.ANDESITE_BRICKS.get(), 1);

        createStonecuttingRecipe(Blocks.ANDESITE, ModBlocks.ANDESITE_BRICK_STAIRS.get(), 1);

        createStonecuttingRecipe(Blocks.ANDESITE, ModBlocks.ANDESITE_BRICK_SLAB.get(), 2);

        createStonecuttingRecipe(Blocks.ANDESITE, ModBlocks.ANDESITE_BRICK_WALL.get(), 1);

        createStonecuttingRecipe(Blocks.ANDESITE, ModBlocks.POLISHED_ANDESITE_WALL.get(), 1);

        createStonecuttingRecipe(Blocks.ANDESITE, ModBlocks.ANDESITE_PILLAR.get(), 1);

        createStonecuttingRecipe(Blocks.POLISHED_ANDESITE, ModBlocks.ANDESITE_BRICKS.get(), 1);

        createStonecuttingRecipe(Blocks.POLISHED_ANDESITE, ModBlocks.ANDESITE_BRICK_STAIRS.get(), 1);

        createStonecuttingRecipe(Blocks.POLISHED_ANDESITE, ModBlocks.ANDESITE_BRICK_SLAB.get(), 2);

        createStonecuttingRecipe(Blocks.POLISHED_ANDESITE, ModBlocks.ANDESITE_BRICK_WALL.get(), 1);

        createStonecuttingRecipe(Blocks.POLISHED_ANDESITE, ModBlocks.POLISHED_ANDESITE_WALL.get(), 1);

        createStonecuttingRecipe(Blocks.POLISHED_ANDESITE, ModBlocks.ANDESITE_PILLAR.get(), 1);

        createStonecuttingRecipe(ModBlocks.ANDESITE_BRICKS.get(), ModBlocks.ANDESITE_BRICK_STAIRS.get(), 1);

        createStonecuttingRecipe(ModBlocks.ANDESITE_BRICKS.get(), ModBlocks.ANDESITE_BRICK_SLAB.get(), 2);

        createStonecuttingRecipe(ModBlocks.ANDESITE_BRICKS.get(), ModBlocks.ANDESITE_BRICK_WALL.get(), 1);

        createBricksRecipe(Blocks.POLISHED_DIORITE, ModBlocks.DIORITE_BRICKS.get());
        createStairsRecipe(ModBlocks.DIORITE_BRICKS.get(), ModBlocks.DIORITE_BRICK_STAIRS.get());
        createSlabsRecipe(ModBlocks.DIORITE_BRICKS.get(), ModBlocks.DIORITE_BRICK_SLAB.get());
        createTerracottaWallRecipes(ModBlocks.DIORITE_BRICKS.get(), ModBlocks.DIORITE_BRICK_WALL.get());
        createTerracottaWallRecipes(Blocks.POLISHED_DIORITE, ModBlocks.POLISHED_DIORITE_WALL.get());
        oreSmelting(List.of(ModBlocks.DIORITE_BRICKS.get()), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, ModBlocks.CRACKED_DIORITE_BRICKS.get(), 0.1f, 200, "diorite_bricks");
        updateMossy(ModBlocks.DIORITE_BRICKS.get(), ModBlocks.MOSSY_DIORITE_BRICKS.get());
        updateTwoVertical(Blocks.POLISHED_DIORITE, ModBlocks.DIORITE_PILLAR.get());

        createStonecuttingRecipe(Blocks.DIORITE, ModBlocks.DIORITE_BRICKS.get(), 1);

        createStonecuttingRecipe(Blocks.DIORITE, ModBlocks.DIORITE_BRICK_STAIRS.get(), 1);

        createStonecuttingRecipe(Blocks.DIORITE, ModBlocks.DIORITE_BRICK_SLAB.get(), 2);

        createStonecuttingRecipe(Blocks.DIORITE, ModBlocks.DIORITE_BRICK_WALL.get(), 1);

        createStonecuttingRecipe(Blocks.DIORITE, ModBlocks.POLISHED_DIORITE_WALL.get(), 1);

        createStonecuttingRecipe(Blocks.DIORITE, ModBlocks.DIORITE_PILLAR.get(), 1);

        createStonecuttingRecipe(Blocks.POLISHED_DIORITE, ModBlocks.DIORITE_BRICKS.get(), 1);

        createStonecuttingRecipe(Blocks.POLISHED_DIORITE, ModBlocks.DIORITE_BRICK_STAIRS.get(), 1);

        createStonecuttingRecipe(Blocks.POLISHED_DIORITE, ModBlocks.DIORITE_BRICK_SLAB.get(), 2);

        createStonecuttingRecipe(Blocks.POLISHED_DIORITE, ModBlocks.DIORITE_BRICK_WALL.get(), 1);

        createStonecuttingRecipe(Blocks.POLISHED_DIORITE, ModBlocks.POLISHED_DIORITE_WALL.get(), 1);

        createStonecuttingRecipe(Blocks.POLISHED_DIORITE, ModBlocks.DIORITE_PILLAR.get(), 1);

        createStonecuttingRecipe(ModBlocks.DIORITE_BRICKS.get(), ModBlocks.DIORITE_BRICK_STAIRS.get(), 1);

        createStonecuttingRecipe(ModBlocks.DIORITE_BRICKS.get(), ModBlocks.DIORITE_BRICK_SLAB.get(), 2);

        createStonecuttingRecipe(ModBlocks.DIORITE_BRICKS.get(), ModBlocks.DIORITE_BRICK_WALL.get(), 1);

        createBricksRecipe(Blocks.POLISHED_GRANITE, ModBlocks.GRANITE_BRICKS.get());
        createStairsRecipe(ModBlocks.GRANITE_BRICKS.get(), ModBlocks.GRANITE_BRICK_STAIRS.get());
        createSlabsRecipe(ModBlocks.GRANITE_BRICKS.get(), ModBlocks.GRANITE_BRICK_SLAB.get());
        createTerracottaWallRecipes(ModBlocks.GRANITE_BRICKS.get(), ModBlocks.GRANITE_BRICK_WALL.get());
        createTerracottaWallRecipes(Blocks.POLISHED_GRANITE, ModBlocks.POLISHED_GRANITE_WALL.get());
        oreSmelting(List.of(ModBlocks.GRANITE_BRICKS.get()), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, ModBlocks.CRACKED_GRANITE_BRICKS.get(), 0.1f, 200, "granite_bricks");
        updateMossy(ModBlocks.GRANITE_BRICKS.get(), ModBlocks.MOSSY_GRANITE_BRICKS.get());
        updateTwoVertical(Blocks.POLISHED_GRANITE, ModBlocks.GRANITE_PILLAR.get());

        createStonecuttingRecipe(Blocks.GRANITE, ModBlocks.GRANITE_BRICKS.get(), 1);

        createStonecuttingRecipe(Blocks.GRANITE, ModBlocks.GRANITE_BRICK_STAIRS.get(), 1);

        createStonecuttingRecipe(Blocks.GRANITE, ModBlocks.GRANITE_BRICK_SLAB.get(), 2);

        createStonecuttingRecipe(Blocks.GRANITE, ModBlocks.GRANITE_BRICK_WALL.get(), 1);

        createStonecuttingRecipe(Blocks.GRANITE, ModBlocks.POLISHED_GRANITE_WALL.get(), 1);

        createStonecuttingRecipe(Blocks.GRANITE, ModBlocks.GRANITE_PILLAR.get(), 1);

        createStonecuttingRecipe(Blocks.POLISHED_GRANITE, ModBlocks.GRANITE_BRICKS.get(), 1);

        createStonecuttingRecipe(Blocks.POLISHED_GRANITE, ModBlocks.GRANITE_BRICK_STAIRS.get(), 1);

        createStonecuttingRecipe(Blocks.POLISHED_GRANITE, ModBlocks.GRANITE_BRICK_SLAB.get(), 2);

        createStonecuttingRecipe(Blocks.POLISHED_GRANITE, ModBlocks.GRANITE_BRICK_WALL.get(), 1);

        createStonecuttingRecipe(Blocks.POLISHED_GRANITE, ModBlocks.POLISHED_GRANITE_WALL.get(), 1);

        createStonecuttingRecipe(Blocks.POLISHED_GRANITE, ModBlocks.GRANITE_PILLAR.get(), 1);

        createStonecuttingRecipe(ModBlocks.GRANITE_BRICKS.get(), ModBlocks.GRANITE_BRICK_STAIRS.get(), 1);

        createStonecuttingRecipe(ModBlocks.GRANITE_BRICKS.get(), ModBlocks.GRANITE_BRICK_SLAB.get(), 2);

        createStonecuttingRecipe(ModBlocks.GRANITE_BRICKS.get(), ModBlocks.GRANITE_BRICK_WALL.get(), 1);

        updateTwoVertical(Blocks.AMETHYST_BLOCK, ModBlocks.CHISELED_AMETHYST.get());

        createStonecuttingRecipe(Blocks.AMETHYST_BLOCK, ModBlocks.CHISELED_AMETHYST.get(), 1);

        updateTwoVertical(ModBlocks.RUBY_BLOCK.get(), ModBlocks.CHISELED_RUBY.get());

        createStonecuttingRecipe(ModBlocks.RUBY_BLOCK.get(), ModBlocks.CHISELED_RUBY.get(), 1);

        updateTwoVertical(ModBlocks.MORION_BLOCK.get(), ModBlocks.CHISELED_MORION.get());

        createStonecuttingRecipe(ModBlocks.MORION_BLOCK.get(), ModBlocks.CHISELED_MORION.get(), 1);

        updateTwoVertical(ModBlocks.SAPPHIRE_BLOCK.get(), ModBlocks.CHISELED_SAPPHIRE.get());

        createStonecuttingRecipe(ModBlocks.SAPPHIRE_BLOCK.get(), ModBlocks.CHISELED_SAPPHIRE.get(), 1);

        shapeless(RecipeCategory.MISC, ModItems.COFFEE_BEANS.get(), 2).requires(ModItems.COFFEE_CHERRY.get()).unlockedBy(getHasName(ModItems.COFFEE_CHERRY.get()), has(ModItems.COFFEE_CHERRY.get())).save(output);
        oreSmelting(List.of(ModItems.COFFEE_BEANS.get()), RecipeCategory.MISC, CookingBookCategory.FOOD, ModItems.COFFEE_BEANS_ROASTED.get(), 0.15f, 200, "coffee");
        SimpleCookingRecipeBuilder.smoking(Ingredient.of(ModItems.COFFEE_BEANS.get()), RecipeCategory.FOOD, ModItems.COFFEE_BEANS_ROASTED.get(), 0.15f, 100).unlockedBy(getHasName(ModItems.COFFEE_BEANS.get()), has(ModItems.COFFEE_BEANS.get())).save(output, "vanillaadditions:coffee_beans_roasted_from_smoking");
        shapeless(RecipeCategory.MISC, ModItems.COFFEE_POWDER.get()).requires(ModItems.COFFEE_BEANS_ROASTED.get()).unlockedBy(getHasName(ModItems.COFFEE_BEANS_ROASTED.get()), has(ModItems.COFFEE_BEANS_ROASTED.get())).save(output);
        shaped(RecipeCategory.MISC, ModItems.MUG.get()).pattern("B B").pattern("BBB").define('B', Items.BRICK).unlockedBy(getHasName(Items.BRICK), has(Items.BRICK)).save(output);



        // pte ordenar
        // Geode building sets: full block -> bricks -> tiles, including stonecutting.
        for (String material : java.util.List.of("amethyst", "ruby", "sapphire", "morion")) {
            Block mineral = material.equals("amethyst") ? Blocks.AMETHYST_BLOCK
                    : SpecialResourcesProvider.block(material + "_block");
            Block bricks = SpecialResourcesProvider.block(material + "_bricks");
            Block tiles = SpecialResourcesProvider.block(material + "_tiles");
            createBricksRecipe(mineral, bricks);
            createBricksRecipe(bricks, tiles);
            createStonecuttingRecipe(mineral, bricks, 1);
            createStonecuttingRecipe(bricks, tiles, 1);
            createStonecuttingRecipe(mineral, tiles, 1);
            for (String form : java.util.List.of("bricks", "tiles")) {
                String id = material + "_" + form;
                Block base = SpecialResourcesProvider.block(id);
                Block stairs = SpecialResourcesProvider.block(id + "_stairs");
                Block slab = SpecialResourcesProvider.block(id + "_slab");
                Block wall = SpecialResourcesProvider.block(id + "_wall");
                shaped(RecipeCategory.BUILDING_BLOCKS, stairs, 4)
                        .pattern("A  ").pattern("AA ").pattern("AAA").define('A', base)
                        .unlockedBy(getHasName(base), has(base)).save(output);
                createSlabsRecipe(base, slab);
                createTerracottaWallRecipes(base, wall);
                createStonecuttingRecipe(base, stairs, 1);
                createStonecuttingRecipe(base, slab, 2);
                createStonecuttingRecipe(base, wall, 1);
            }
        }
        updateCompress(ModItems.LEAD_INGOT.get(), ModBlocks.LEAD_BLOCK.get());
        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.LEAD_STAIRS.get(), 4)
                .pattern("A  ").pattern("AA ").pattern("AAA").define('A', ModBlocks.LEAD_BLOCK.get())
                .unlockedBy("has_lead_block", has(ModBlocks.LEAD_BLOCK.get())).save(output);
        createSlabsRecipe(ModBlocks.LEAD_BLOCK.get(), ModBlocks.LEAD_SLAB.get());
        createStonecuttingRecipe(ModBlocks.LEAD_BLOCK.get(), ModBlocks.LEAD_STAIRS.get(), 1);
        createStonecuttingRecipe(ModBlocks.LEAD_BLOCK.get(), ModBlocks.LEAD_SLAB.get(), 2);
        shaped(RecipeCategory.DECORATIONS, ModBlocks.LEAD_BARS.get(), 16)
                .pattern("AAA").pattern("AAA").define('A', ModItems.LEAD_INGOT.get())
                .unlockedBy("has_lead_ingot", has(ModItems.LEAD_INGOT.get())).save(output);
        shaped(RecipeCategory.DECORATIONS, ModBlocks.LEAD_DOOR.get(), 3)
                .pattern("AA").pattern("AA").pattern("AA").define('A', ModItems.LEAD_INGOT.get())
                .unlockedBy("has_lead_ingot", has(ModItems.LEAD_INGOT.get())).save(output);
        shaped(RecipeCategory.DECORATIONS, ModBlocks.LEAD_TRAPDOOR.get(), 2)
                .pattern("AAA").pattern("AAA").define('A', ModItems.LEAD_INGOT.get())
                .unlockedBy("has_lead_ingot", has(ModItems.LEAD_INGOT.get())).save(output);
        shaped(RecipeCategory.TRANSPORTATION, ModBlocks.COPPER_RAIL.get(), 6)
                .pattern("C C").pattern("CSC").pattern("CRC")
                .define('C', Items.COPPER_INGOT).define('S', Items.STICK).define('R', Items.REDSTONE)
                .unlockedBy("has_copper_ingot", has(Items.COPPER_INGOT)).save(output);
        for (String id : java.util.List.of("copper_rail", "exposed_copper_rail", "weathered_copper_rail", "oxidized_copper_rail")) {
            Block rail = SpecialResourcesProvider.block(id);
            createWaxedRailRecipe(rail, SpecialResourcesProvider.block("waxed_" + id));
        }
        oreSmelting(List.of(ModItems.RAW_TURKEY_PIECE.get()), RecipeCategory.FOOD, CookingBookCategory.FOOD,
                ModItems.COOKED_TURKEY_PIECE.get(), 0.35f, 200, "turkey");
        oreSmelting(List.of(ModBlocks.RAW_TURKEY.get()), RecipeCategory.FOOD, CookingBookCategory.FOOD,
                ModBlocks.COOKED_TURKEY.get(), 0.35f, 200, "turkey");
        oreSmelting(List.of(Blocks.TERRACOTTA), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS,
                ModBlocks.GLAZED_TERRACOTTA.get(), 0.1f, 200, "terracotta");
        oreSmelting(List.of(Blocks.TUFF_BRICKS), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS,
                ModBlocks.CRACKED_TUFF_BRICKS.get(), 0.1f, 200, "tuff_bricks");








        /* ======================================================= */
        /* TALL FLOWER DYES                                        */
        /* ======================================================= */
        // Dahlia -> 2 Magenta Dye
        shapeless(
                RecipeCategory.MISC,
                Items.DYE.pick(DyeColor.RED),
                2
        )
                .requires(ModBlocks.DAHLIA.get())
                .unlockedBy("has_dahlia",
                        has(ModBlocks.DAHLIA.get()))
                .save(output, "vanillaadditions:red_dye_from_dahlia");
        // Black Dahlia -> 2 Black Dye
        shapeless(
                RecipeCategory.MISC,
                Items.DYE.pick(DyeColor.BLACK),
                2
        )
                .requires(ModBlocks.BLACK_DAHLIA.get())
                .unlockedBy("has_black_dahlia",
                        has(ModBlocks.BLACK_DAHLIA.get()))
                .save(output, "vanillaadditions:black_dye_from_black_dahlia");







        /* ======================================================= */
        /* CHALK RECIPES                                           */
        /* ======================================================= */

        /* ======================================================= */
        /* NATURAL CHALK                                           */
        /* ======================================================= */

        createChalkFamilyRecipes(
                ModBlocks.CHALK_SET,
                ModBlocks.POLISHED_CHALK_SET,
                ModBlocks.CHALK_TILES_SET
        );

        /* ======================================================= */
        /* COLOURED CHALK                                          */
        /* ======================================================= */

        for (DyeColor color : DyeColor.values()) {

            /* GET BLOCK SETS */

            ModBlocks.ChalkBlockSet chalk =
                    ModBlocks.COLOURED_CHALK.get(color);

            ModBlocks.ChalkBlockSet polished =
                    ModBlocks.COLOURED_POLISHED_CHALK.get(color);

            ModBlocks.ChalkBlockSet tiles =
                    ModBlocks.COLOURED_CHALK_TILES.get(color);

            /* NATURAL CHALK -> COLOURED CHALK */

            shaped(
                    RecipeCategory.BUILDING_BLOCKS,
                    chalk.block().get(),
                    8
            )
                    .pattern("CCC")
                    .pattern("CDC")
                    .pattern("CCC")
                    .define('C', ModBlocks.CHALK.get())
                    .define('D', Items.DYE.pick(color))
                    .group("coloured_chalk")
                    .unlockedBy(
                            "has_chalk",
                            has(ModBlocks.CHALK.get())
                    )
                    .save(output);

            /* COLOURED BLOCK SET RECIPES */

            createChalkFamilyRecipes(
                    chalk,
                    polished,
                    tiles
            );
        }





        /* ======================================================= */
        /* VANILLA LOG WALLS                                       */
        /* ======================================================= */
        ModBlocks.LOG_WALLS.forEach((log, wall) ->
                createLogWallRecipe(
                        log,
                        wall.get()
                )
        );

        /* ======================================================= */
        /* CONCRETE WALLS                                          */
        /* ======================================================= */

        ModBlocks.CONCRETE_WALLS.forEach((color, wall) -> {

            Block concrete = ModBlocks.getVanillaConcrete(color);

            // Crafting Table
            createTerracottaWallRecipes(
                    concrete,
                    wall.get()
            );

            // Stonecutter
            createStonecuttingRecipe(
                    concrete,
                    wall.get(),
                    1
            );
        });


        /* ======================================================= */
        /* VANILLA TERRACOTTA - STAIRS AND SLABS */
        /* ======================================================= */
        /* NORMAL VANILLA TERRACOTTA */
        createStairsRecipe(Blocks.TERRACOTTA,ModBlocks.TERRACOTTA_STAIRS.get());
        createSlabsRecipe(Blocks.TERRACOTTA,ModBlocks.TERRACOTTA_SLAB.get());
        createTerracottaWallRecipes(Blocks.TERRACOTTA,ModBlocks.TERRACOTTA_WALL.get());
        /* COLOURED VANILLA TERRACOTTA */
        for (DyeColor color : DyeColor.values()) {
            Block baseBlock = ModBlocks.getVanillaTerracotta(color);
            // Stairs
            createStairsRecipe(baseBlock,ModBlocks.VANILLA_TERRACOTTA_STAIRS.get(color).get());
            // Slabs
            createSlabsRecipe(baseBlock,ModBlocks.VANILLA_TERRACOTTA_SLABS.get(color).get());
            // Walls
            createTerracottaWallRecipes(ModBlocks.getVanillaTerracotta(color),ModBlocks.VANILLA_TERRACOTTA_WALLS.get(color).get());
        }

        /* ======================================================= */
        /* TERRACOTTA BRICKS */
        /* ======================================================= */
        /* NORMAL TERRACOTTA BRICKS - BLOCKS, STAIRS AND SLABS */
        // Full block: 4 terracotta -> 4 bricks
        createBricksRecipe(Blocks.TERRACOTTA,ModBlocks.TERRACOTTA_BRICKS.get());
        // Stairs
        createStairsRecipe(ModBlocks.TERRACOTTA_BRICKS.get(),ModBlocks.TERRACOTTA_BRICK_STAIRS.get());
        // Slabs
        createSlabsRecipe(ModBlocks.TERRACOTTA_BRICKS.get(),ModBlocks.TERRACOTTA_BRICK_SLAB.get());
        // Walls
        createTerracottaWallRecipes(ModBlocks.TERRACOTTA_BRICKS.get(),ModBlocks.TERRACOTTA_BRICK_WALL.get());
        /* COLOURED TERRACOTTA BRICKS - BLOCKS, STAIRS AND SLABS */
        for (DyeColor color : DyeColor.values()) {
            // Vanilla terracotta of the corresponding color
            Block baseBlock = ModBlocks.getVanillaTerracotta(color);
            // Registered terracotta bricks block
            Block bricks = ModBlocks.COLOURED_TERRACOTTA_BRICKS.get(color).get();
            // Full block: 4 coloured terracotta -> 4 bricks
            createBricksRecipe(baseBlock,bricks);
            // Stairs: 6 bricks -> 4 stairs
            createStairsRecipe(bricks,ModBlocks.COLOURED_TERRACOTTA_BRICK_STAIRS.get(color).get());
            // Slabs: 3 bricks -> 6 slabs
            createSlabsRecipe(bricks,ModBlocks.COLOURED_TERRACOTTA_BRICK_SLABS.get(color).get());
            // Walls: 6 bricks -> 6 walls
            createTerracottaWallRecipes(ModBlocks.COLOURED_TERRACOTTA_BRICKS.get(color).get(),ModBlocks.COLOURED_TERRACOTTA_BRICK_WALLS.get(color).get());
        }

        /* ======================================================= */
        /* TERRACOTTA SHINGLES - RECIPES                             */
        /* ======================================================= */
        createTerracottaShinglesRecipes(
                Blocks.TERRACOTTA,
                ModBlocks.TERRACOTTA_SHINGLES.get());
        for (DyeColor color : DyeColor.values()) {
            createTerracottaShinglesRecipes(
                    ModBlocks.getVanillaTerracotta(color),
                    ModBlocks.COLOURED_TERRACOTTA_SHINGLES.get(color).get());
        }


        /* ======================================================= */
        /* STONE CUTTER RECIPES                                    */
        /* ======================================================= */

        /* ======================================================= */
        /* VANILLA TERRACOTTA - STAIRS, SLABS AND WALLS              */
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
        // Walls: 1 terracotta -> 1 wall
        createStonecuttingRecipe(
                Blocks.TERRACOTTA,
                ModBlocks.TERRACOTTA_WALL.get(),
                1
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
            // Walls
            createStonecuttingRecipe(
                    baseBlock,
                    ModBlocks.VANILLA_TERRACOTTA_WALLS.get(color).get(),
                    1
            );
        }

        /* ======================================================= */
        /* TERRACOTTA BRICKS                                       */
        /* ======================================================= */
        /* NORMAL TERRACOTTA BRICKS - BLOCKS, STAIRS, SLABS AND WALLS */
        // Bricks: 1 terracotta -> 1 terracotta bricks
        createStonecuttingRecipe(
                Blocks.TERRACOTTA,
                ModBlocks.TERRACOTTA_BRICKS.get(),
                1
        );
        // Stairs: 1 brick block -> 1 stair
        createStonecuttingRecipe(
                ModBlocks.TERRACOTTA_BRICKS.get(),
                ModBlocks.TERRACOTTA_BRICK_STAIRS.get(),
                1
        );
        // Slabs: 1 brick block -> 2 slabs
        createStonecuttingRecipe(
                ModBlocks.TERRACOTTA_BRICKS.get(),
                ModBlocks.TERRACOTTA_BRICK_SLAB.get(),
                2
        );
        // Walls: 1 brick block -> 1 wall
        createStonecuttingRecipe(
                ModBlocks.TERRACOTTA_BRICKS.get(),
                ModBlocks.TERRACOTTA_BRICK_WALL.get(),
                1
        );
        /* COLOURED TERRACOTTA BRICKS - BLOCKS, STAIRS, SLABS AND WALLS */
        for (DyeColor color : DyeColor.values()) {
            // Vanilla terracotta
            Block baseBlock = ModBlocks.getVanillaTerracotta(color);
            // Terracotta bricks
            Block bricks = ModBlocks.COLOURED_TERRACOTTA_BRICKS
                    .get(color).get();
            // Bricks: 1 terracotta -> 1 brick block
            createStonecuttingRecipe(
                    baseBlock,
                    bricks,
                    1
            );
            // Stairs: 1 brick block -> 1 stair
            createStonecuttingRecipe(
                    bricks,
                    ModBlocks.COLOURED_TERRACOTTA_BRICK_STAIRS.get(color).get(),
                    1
            );
            // Slabs: 1 brick block -> 2 slabs
            createStonecuttingRecipe(
                    bricks,
                    ModBlocks.COLOURED_TERRACOTTA_BRICK_SLABS.get(color).get(),
                    2
            );
            // Walls: 1 brick block -> 1 wall
            createStonecuttingRecipe(
                    bricks,
                    ModBlocks.COLOURED_TERRACOTTA_BRICK_WALLS.get(color).get(),
                    1
            );
        }

        /* ======================================================= */
        /* TERRACOTTA SHINGLES                                      */
        /* ======================================================= */
        /* NORMAL TERRACOTTA SHINGLES */
        // Shingles: 1 terracotta -> 1 terracotta shingles
        createStonecuttingRecipe(
                Blocks.TERRACOTTA,
                ModBlocks.TERRACOTTA_SHINGLES.get(),
                1
        );
        /* COLOURED TERRACOTTA SHINGLES */
        for (DyeColor color : DyeColor.values()) {
            // Vanilla terracotta
            Block baseBlock = ModBlocks.getVanillaTerracotta(color);
            // Terracotta shingles
            Block shingles = ModBlocks.COLOURED_TERRACOTTA_SHINGLES
                    .get(color).get();
            // Shingles: 1 terracotta -> 1 terracotta shingles
            createStonecuttingRecipe(
                    baseBlock,
                    shingles,
                    1
            );
        }







    }

    /* ======================================================= */
    /* RECIPE HELPERS */
    /* ======================================================= */
    private void createWaxedRailRecipe(Block rail, Block waxed) {
        shapeless(RecipeCategory.TRANSPORTATION, waxed).requires(rail).requires(Items.HONEYCOMB)
                .unlockedBy(getHasName(rail), has(rail)).save(output);
    }

    private void updateCompress(ItemLike small, ItemLike large) {
        shaped(RecipeCategory.MISC, large).pattern("AAA").pattern("AAA").pattern("AAA")
                .define('A', small).unlockedBy(getHasName(small), has(small))
                .save(output, VanillaAdditions.MOD_ID + ":" + getItemName(large) + "_from_" + getItemName(small));
        shapeless(RecipeCategory.MISC, small, 9).requires(large)
                .unlockedBy(getHasName(large), has(large))
                .save(output, VanillaAdditions.MOD_ID + ":" + getItemName(small) + "_from_" + getItemName(large));
    }
    private void updateTwoVertical(ItemLike base, ItemLike result) {
        shaped(RecipeCategory.BUILDING_BLOCKS, result, 2).pattern("A").pattern("A")
                .define('A', base).unlockedBy(getHasName(base), has(base)).save(output);
    }
    private void updateMossy(ItemLike base, ItemLike result) {
        shapeless(RecipeCategory.BUILDING_BLOCKS, result).requires(base).requires(Items.VINE)
                .unlockedBy(getHasName(base), has(base)).save(output, VanillaAdditions.MOD_ID + ":" + getItemName(result) + "_from_vine");
        shapeless(RecipeCategory.BUILDING_BLOCKS, result).requires(base).requires(Items.MOSS_BLOCK)
                .unlockedBy(getHasName(base), has(base)).save(output, VanillaAdditions.MOD_ID + ":" + getItemName(result) + "_from_moss_block");
    }


    /* ======================================================= */
    /* CHALK STONECUTTER RECIPE HELPER                         */
    /* ======================================================= */

    private void createChalkStonecuttingRecipe(
            ItemLike input,
            ItemLike result,
            int count
    ) {

        SingleItemRecipeBuilder.stonecutting(
                        Ingredient.of(input),
                        RecipeCategory.BUILDING_BLOCKS,
                        result,
                        count
                )
                .unlockedBy(
                        getHasName(input),
                        has(input)
                )
                .save(
                        output,
                        "vanillaadditions:"
                                + getItemName(result)
                                + "_from_"
                                + getItemName(input)
                                + "_stonecutting"
                );
    }

    /* ======================================================= */
    /* CHALK SHAPE RECIPES HELPER                              */
    /* ======================================================= */

    private void createChalkShapeRecipes(
            ModBlocks.ChalkBlockSet set
    ) {

        Block base = set.block().get();
        Block stairs = set.stairs().get();
        Block slab = set.slab().get();
        Block wall = set.wall().get();

        /* =================================================== */
        /* STAIRS - CRAFTING                                   */
        /* =================================================== */

        shaped(
                RecipeCategory.BUILDING_BLOCKS,
                stairs,
                4
        )
                .pattern("C  ")
                .pattern("CC ")
                .pattern("CCC")
                .define('C', base)
                .unlockedBy(
                        getHasName(base),
                        has(base)
                )
                .save(output);

        /* =================================================== */
        /* SLABS - CRAFTING                                    */
        /* =================================================== */

        shaped(
                RecipeCategory.BUILDING_BLOCKS,
                slab,
                6
        )
                .pattern("CCC")
                .define('C', base)
                .unlockedBy(
                        getHasName(base),
                        has(base)
                )
                .save(output);

        /* =================================================== */
        /* WALLS - CRAFTING                                    */
        /* =================================================== */

        shaped(
                RecipeCategory.BUILDING_BLOCKS,
                wall,
                6
        )
                .pattern("CCC")
                .pattern("CCC")
                .define('C', base)
                .unlockedBy(
                        getHasName(base),
                        has(base)
                )
                .save(output);

        /* =================================================== */
        /* STONECUTTER                                         */
        /* =================================================== */

        createChalkStonecuttingRecipe(
                base,
                stairs,
                1
        );

        createChalkStonecuttingRecipe(
                base,
                slab,
                2
        );

        createChalkStonecuttingRecipe(
                base,
                wall,
                1
        );
    }

    /* ======================================================= */
    /* CHALK POLISHING RECIPE HELPER                           */
    /* ======================================================= */

    private void createChalkPolishingRecipe(
            ItemLike input,
            ItemLike result
    ) {

        shaped(
                RecipeCategory.BUILDING_BLOCKS,
                result,
                4
        )
                .pattern("CC")
                .pattern("CC")
                .define('C', input)
                .unlockedBy(
                        getHasName(input),
                        has(input)
                )
                .save(output);
    }

    /* ======================================================= */
    /* CHALK FAMILY RECIPES HELPER                             */
    /* ======================================================= */

    private void createChalkFamilyRecipes(
            ModBlocks.ChalkBlockSet chalk,
            ModBlocks.ChalkBlockSet polished,
            ModBlocks.ChalkBlockSet tiles
    ) {

        /* CHALK -> POLISHED CHALK */

        createChalkPolishingRecipe(
                chalk.block().get(),
                polished.block().get()
        );

        /* POLISHED CHALK -> CHALK TILES */

        createChalkPolishingRecipe(
                polished.block().get(),
                tiles.block().get()
        );

        /* STAIRS, SLABS AND WALLS */

        createChalkShapeRecipes(chalk);
        createChalkShapeRecipes(polished);
        createChalkShapeRecipes(tiles);

        /* STONECUTTER - FAMILY CONVERSIONS */

        createChalkStonecuttingRecipe(
                chalk.block().get(),
                polished.block().get(),
                1
        );

        createChalkStonecuttingRecipe(
                polished.block().get(),
                tiles.block().get(),
                1
        );
    }

    private void createLogWallRecipe(Block log, Block wall) {

        shaped(RecipeCategory.BUILDING_BLOCKS, wall, 6)
                .pattern("###")
                .pattern("###")
                .define('#', log)
                .unlockedBy(getHasName(log), has(log))
                .save(output);
    }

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
    /* WALLS: 6 BLOCKS -> 6 WALLS */
    private void createTerracottaWallRecipes(
            Block baseBlock,
            Block wallBlock) {
        shaped(RecipeCategory.BUILDING_BLOCKS, wallBlock, 6)
                .pattern("AAA")
                .pattern("AAA")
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

    /* ======================================================= */
    /* TERRACOTTA SHINGLES RECIPE HELPER */
    /* ======================================================= */
    private void createTerracottaShinglesRecipes(
            Block baseBlock,
            Block shinglesBlock) {

        shaped(RecipeCategory.BUILDING_BLOCKS, shinglesBlock, 2)
                .pattern("A")
                .pattern("A")
                .define('A', baseBlock)
                .unlockedBy(getHasName(baseBlock), has(baseBlock))
                .save(output);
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
