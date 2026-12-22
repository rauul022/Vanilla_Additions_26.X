package com.ragon.vanillaadditions.datagen;

import com.ragon.vanillaadditions.VanillaAdditions;
import com.ragon.vanillaadditions.block.ModBlocks;
import com.ragon.vanillaadditions.block.ModTerrain;
import com.ragon.vanillaadditions.block.ModVerticalSlabs;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.DyeColor;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagsProvider extends BlockTagsProvider {
    public ModBlockTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, VanillaAdditions.MOD_ID);
    }


    /* ======================================================= */
    /* CHALK BLOCK SET TAG HELPER                              */
    /* ======================================================= */

    private void addChalkSetTags(
            ModBlocks.ChalkBlockSet set
    ) {

        /* =================================================== */
        /* MINEABLE WITH PICKAXE                               */
        /* =================================================== */
        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(
                        set.block().key(),
                        set.stairs().key(),
                        set.slab().key(),
                        set.wall().key()
                );

        /* =================================================== */
        /* STAIRS                                              */
        /* =================================================== */

        tag(BlockTags.STAIRS)
                .add(set.stairs().key());

        /* =================================================== */
        /* SLABS                                               */
        /* =================================================== */

        tag(BlockTags.SLABS)
                .add(set.slab().key());

        /* =================================================== */
        /* WALLS                                               */
        /* =================================================== */

        tag(BlockTags.WALLS)
                .add(set.wall().key());
    }


    @Override
    protected void addTags(HolderLookup.Provider provider) {

        // TERRAIN SLABS
        for (var soil : ModTerrain.Soil.values()) {
            tag(BlockTags.SLABS).add(soil.slab.key());
            tag(BlockTags.STAIRS).add(soil.stairs.key());
            tag(BlockTags.MINEABLE_WITH_SHOVEL).add(soil.slab.key(), soil.stairs.key());
            if (soil != ModTerrain.Soil.CLAY && soil != ModTerrain.Soil.PATH) {
                tag(BlockTags.SUPPORTS_VEGETATION).add(soil.slab.key());
            }
        }
        tag(BlockTags.SLABS).add(ModTerrain.FARM.key());
        tag(BlockTags.MINEABLE_WITH_SHOVEL).add(ModTerrain.FARM.key());
        tag(BlockTags.SUPPORTS_CROPS).add(ModTerrain.FARM.key());
        tag(BlockTags.GROWS_CROPS).add(ModTerrain.FARM.key());
        tag(BlockTags.SUPPORTS_VEGETATION).add(ModTerrain.FARM.key());

        // VERTICAL SLABS
        ModVerticalSlabs.entries().forEach((source, vertical) -> {
            var sourceId = BuiltInRegistries.BLOCK.getKey(source);
            var key = ModBlocks.getRk(vertical);
            String path = sourceId.getPath();

            tag(TagKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(
                    VanillaAdditions.MOD_ID, "vertical_slabs"))).add(key);

            // Heurística para las familias vanilla y los slabs actuales de tu mod.
            boolean wood = path.equals("bamboo_mosaic_slab");
            if (path.endsWith("_slab")) {
                String material = path.substring(0, path.length() - "_slab".length());
                wood |= BuiltInRegistries.BLOCK.containsKey(Identifier.fromNamespaceAndPath(
                        sourceId.getNamespace(), material + "_planks"));
            }

            if (wood) {
                tag(BlockTags.MINEABLE_WITH_AXE).add(key);
            } else if (ModTerrain.owns(source) || path.contains("snow_brick")) {
                tag(BlockTags.MINEABLE_WITH_SHOVEL).add(key);
            } else {
                tag(BlockTags.MINEABLE_WITH_PICKAXE).add(key);
            }

            if (sourceId.getNamespace().equals(VanillaAdditions.MOD_ID)) {
                if (path.startsWith("lapis_")) tag(BlockTags.NEEDS_STONE_TOOL).add(key);
                if (path.equals("cut_gold_slab") || path.equals("cut_rosegold_slab")) tag(BlockTags.NEEDS_IRON_TOOL).add(key);
            }
            if (sourceId.getNamespace().equals("minecraft") && path.contains("cut_copper")) {
                tag(BlockTags.NEEDS_STONE_TOOL).add(key);
            }
        });





        /* ======================================================= */
        /* LEAD ORE */
        /* ======================================================= */
        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ModBlocks.getRk(ModBlocks.LEAD_ORE.get()))
                .add(ModBlocks.getRk(ModBlocks.DEEPSLATE_LEAD_ORE.get()))
                .add(ModBlocks.getRk(ModBlocks.RAW_LEAD_BLOCK.get()))
                .add(ModBlocks.getRk(ModBlocks.PEDESTAL.get()))
                .add(ModBlocks.getRk(ModBlocks.ALLOY_FURNACE.get()));



       tag(BlockTags.NEEDS_IRON_TOOL)
                .add(ModBlocks.getRk(ModBlocks.LEAD_ORE.get()))
                .add(ModBlocks.getRk(ModBlocks.DEEPSLATE_LEAD_ORE.get()))
                .add(ModBlocks.getRk(ModBlocks.RAW_LEAD_BLOCK.get()))
                .add(ModBlocks.getRk(ModBlocks.ALLOY_FURNACE.get()));





        /* ======================================================= */
        /* BLUE BERRY BUSH                                         */
        /* ======================================================= */

        tag(BlockTags.BEE_GROWABLES)
                .add(ModBlocks.BLUE_BERRY_BUSH.key());







        /* ======================================================= */
        /* JADE BLOCKSET                                           */
        /* ======================================================= */

        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(
                ModBlocks.JADE_STAIRS.key(),
                ModBlocks.JADE_SLAB.key(),
                ModBlocks.JADE_WALL.key(),

                ModBlocks.JADE_BRICKS.key(),
                ModBlocks.JADE_BRICK_STAIRS.key(),
                ModBlocks.JADE_BRICK_SLAB.key(),
                ModBlocks.JADE_BRICK_WALL.key(),

                ModBlocks.JADE_TILES.key(),
                ModBlocks.JADE_TILE_STAIRS.key(),
                ModBlocks.JADE_TILE_SLAB.key(),
                ModBlocks.JADE_TILE_WALL.key()
        );

        tag(BlockTags.STAIRS).add(
                ModBlocks.JADE_STAIRS.key(),
                ModBlocks.JADE_BRICK_STAIRS.key(),
                ModBlocks.JADE_TILE_STAIRS.key()
        );

        tag(BlockTags.SLABS).add(
                ModBlocks.JADE_SLAB.key(),
                ModBlocks.JADE_BRICK_SLAB.key(),
                ModBlocks.JADE_TILE_SLAB.key()
        );

        tag(BlockTags.WALLS).add(
                ModBlocks.JADE_WALL.key(),
                ModBlocks.JADE_BRICK_WALL.key(),
                ModBlocks.JADE_TILE_WALL.key()
        );


        /* CONCRETE WALLS */

        ModBlocks.CONCRETE_WALLS.values().forEach(wall -> {

            tag(BlockTags.MINEABLE_WITH_PICKAXE)
                    .add(wall.key());

            tag(BlockTags.WALLS)
                    .add(wall.key());
        });

        /* SAWMILL */

        tag(BlockTags.MINEABLE_WITH_AXE)
                .add(ModBlocks.SAWMILL.key());




        // PENDIENTE RECOLOCAR
        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(
                ModBlocks.JADE_ORE.key(),
                ModBlocks.DEEPSLATE_JADE_ORE.key(),
                ModBlocks.JADE_BLOCK.key(),
                ModBlocks.ALUMINIUM_ORE.key(),
                ModBlocks.DEEPSLATE_ALUMINIUM_ORE.key(),
                ModBlocks.RAW_ALUMINIUM_BLOCK.key(),
                ModBlocks.ALUMINIUM_BLOCK.key(),
                ModBlocks.ANDESITE_BRICKS.key(),
                ModBlocks.ANDESITE_BRICK_STAIRS.key(),
                ModBlocks.ANDESITE_BRICK_WALL.key(),
                ModBlocks.ANDESITE_BRICK_SLAB.key(),
                ModBlocks.POLISHED_ANDESITE_WALL.key(),
                ModBlocks.CRACKED_ANDESITE_BRICKS.key(),
                ModBlocks.MOSSY_ANDESITE_BRICKS.key(),
                ModBlocks.ANDESITE_PILLAR.key(),
                ModBlocks.DIORITE_BRICKS.key(),
                ModBlocks.DIORITE_BRICK_STAIRS.key(),
                ModBlocks.DIORITE_BRICK_WALL.key(),
                ModBlocks.DIORITE_BRICK_SLAB.key(),
                ModBlocks.POLISHED_DIORITE_WALL.key(),
                ModBlocks.CRACKED_DIORITE_BRICKS.key(),
                ModBlocks.MOSSY_DIORITE_BRICKS.key(),
                ModBlocks.DIORITE_PILLAR.key(),
                ModBlocks.GRANITE_BRICKS.key(),
                ModBlocks.GRANITE_BRICK_STAIRS.key(),
                ModBlocks.GRANITE_BRICK_WALL.key(),
                ModBlocks.GRANITE_BRICK_SLAB.key(),
                ModBlocks.POLISHED_GRANITE_WALL.key(),
                ModBlocks.CRACKED_GRANITE_BRICKS.key(),
                ModBlocks.MOSSY_GRANITE_BRICKS.key(),
                ModBlocks.GRANITE_PILLAR.key(),
                ModBlocks.CHISELED_AMETHYST.key(),
                ModBlocks.CHISELED_RUBY.key(),
                ModBlocks.CHISELED_MORION.key(),
                ModBlocks.CHISELED_SAPPHIRE.key()
        );
        tag(BlockTags.NEEDS_IRON_TOOL).add(
                ModBlocks.JADE_ORE.key(),
                ModBlocks.DEEPSLATE_JADE_ORE.key(),
                ModBlocks.JADE_BLOCK.key(),
                ModBlocks.ALUMINIUM_ORE.key(),
                ModBlocks.DEEPSLATE_ALUMINIUM_ORE.key(),
                ModBlocks.RAW_ALUMINIUM_BLOCK.key()
        );
        tag(BlockTags.NEEDS_STONE_TOOL).add(ModBlocks.ALUMINIUM_BLOCK.key());
        tag(BlockTags.WALLS).add(
                ModBlocks.ANDESITE_BRICK_WALL.key(),
                ModBlocks.POLISHED_ANDESITE_WALL.key(),
                ModBlocks.DIORITE_BRICK_WALL.key(),
                ModBlocks.POLISHED_DIORITE_WALL.key(),
                ModBlocks.GRANITE_BRICK_WALL.key(),
                ModBlocks.POLISHED_GRANITE_WALL.key()
        );
        tag(BlockTags.STAIRS).add(
                ModBlocks.ANDESITE_BRICK_STAIRS.key(),
                ModBlocks.DIORITE_BRICK_STAIRS.key(),
                ModBlocks.GRANITE_BRICK_STAIRS.key()
        );
        tag(BlockTags.SLABS).add(
                ModBlocks.ANDESITE_BRICK_SLAB.key(),
                ModBlocks.DIORITE_BRICK_SLAB.key(),
                ModBlocks.GRANITE_BRICK_SLAB.key()
        );




        //PTE
        for (var holder : ModBlocks.manualResourceBlocks()) {
            String id = net.minecraft.core.registries.BuiltInRegistries.BLOCK.getKey(holder.get()).getPath();
            for (String name : SpecialResourcesProvider.blockTags(id)) {
                tag(net.minecraft.tags.TagKey.create(net.minecraft.core.registries.Registries.BLOCK,
                        Identifier.withDefaultNamespace(name))).add(holder.key());
            }
        }















        /* ======================================================= */
        /* FRUIT LEAVES */
        /* ======================================================= */
        tag(BlockTags.LEAVES).add(
                        ModBlocks.APPLE_LEAVES.key(),
                        ModBlocks.PEAR_LEAVES.key(),
                        ModBlocks.ORANGE_LEAVES.key()
                );


        /* ======================================================= */
        /* TALL FLOWERS                                            */
        /* ======================================================= */
        tag(BlockTags.FLOWERS).add(
                        ModBlocks.DAHLIA.key(),
                        ModBlocks.BLACK_DAHLIA.key()
                );
        tag(BlockTags.BEE_ATTRACTIVE).add(
                        ModBlocks.DAHLIA.key(),
                        ModBlocks.BLACK_DAHLIA.key()
                );










        /* ======================================================= */
        /* CHALK BLOCK SET TAGS                                    */
        /* ======================================================= */

        /* NATURAL CHALK */

        addChalkSetTags(ModBlocks.CHALK_SET);

        /* NATURAL POLISHED CHALK */

        addChalkSetTags(ModBlocks.POLISHED_CHALK_SET);

        /* NATURAL CHALK TILES */

        addChalkSetTags(ModBlocks.CHALK_TILES_SET);

        /* ======================================================= */
        /* COLOURED CHALK BLOCK SETS                                */
        /* ======================================================= */

        for (DyeColor color : DyeColor.values()) {

            addChalkSetTags(
                    ModBlocks.COLOURED_CHALK.get(color)
            );

            addChalkSetTags(
                    ModBlocks.COLOURED_POLISHED_CHALK.get(color)
            );

            addChalkSetTags(
                    ModBlocks.COLOURED_CHALK_TILES.get(color)
            );
        }

        /* ======================================================= */
        /* CROP CRATES                                             */
        /* ======================================================= */

        tag(BlockTags.MINEABLE_WITH_AXE)
                .add(
                        ModBlocks.POTATO_CRATE.key(),
                        ModBlocks.CARROT_CRATE.key(),
                        ModBlocks.BEETROOT_CRATE.key(),
                        ModBlocks.CABBAGE_CRATE.key(),
                        ModBlocks.ONION_CRATE.key(),
                        ModBlocks.TOMATO_CRATE.key(),
                        ModBlocks.CORN_CRATE.key(),
                        ModBlocks.RICE_BAG.key()
                );

        /* ======================================================= */
        /* FRUIT BLOCKS                                            */
        /* ======================================================= */

        tag(BlockTags.MINEABLE_WITH_AXE)
                .add(
                        ModBlocks.APPLE_BLOCK.key(),
                        ModBlocks.GOLDEN_APPLE_BLOCK.key(),
                        ModBlocks.ORANGE_BLOCK.key(),
                        ModBlocks.PEAR_BLOCK.key()
                );

        /* ======================================================= */
        /* CROPS                                                   */
        /* ======================================================= */

        tag(BlockTags.CROPS)
                .add(
                        ModBlocks.CABBAGE_CROP.key(),
                        ModBlocks.ONION_CROP.key(),
                        ModBlocks.TOMATO_CROP.key(),
                        ModBlocks.CORN_CROP.key(),
                        ModBlocks.RICE_CROP.key(),
                        ModBlocks.RICE_PANICLES.key(),
                        ModBlocks.CAULIFLOWER_CROP.key()
                );

        /* ======================================================= */
        /* MAINTAINS FARMLAND                                      */
        /* ======================================================= */

        tag(BlockTags.MAINTAINS_FARMLAND)
                .add(
                        ModBlocks.COFFEE_PLANT.key(),
                        ModBlocks.CABBAGE_CROP.key(),
                        ModBlocks.ONION_CROP.key(),
                        ModBlocks.TOMATO_CROP.key(),
                        ModBlocks.CORN_CROP.key(),
                        ModBlocks.CAULIFLOWER_CROP.key()
                );



        /* ======================================================= */
        /* VANILLA LOG WALLS                                       */
        /* ======================================================= */
        // Wall connections
        ModBlocks.LOG_WALLS.values().forEach(wall ->
                tag(BlockTags.WALLS)
                        .add(wall.key())
        );
        // Mineable with axe
        ModBlocks.LOG_WALLS.values().forEach(wall ->
                tag(BlockTags.MINEABLE_WITH_AXE)
                        .add(wall.key())
        );




        /* ======================================================= */
        /* METAL FRAMED GLASS - BLOCK TAGS */
        /* ======================================================= */
        // Normal glass
        tag(Tags.BlockItems.GLASS_BLOCKS.block()).add(ModBlocks.getRk(ModBlocks.METAL_FRAMED_GLASS.get()));
        tag(Tags.BlockItems.GLASS_BLOCKS_COLORLESS.block()).add(ModBlocks.getRk(ModBlocks.METAL_FRAMED_GLASS.get()));
        tag(Tags.BlockItems.GLASS_PANES.block()).add(ModBlocks.getRk(ModBlocks.METAL_FRAMED_GLASS_PANE.get()));
        tag(Tags.BlockItems.GLASS_PANES_COLORLESS.block()).add(ModBlocks.getRk(ModBlocks.METAL_FRAMED_GLASS_PANE.get()));
        // Tinted glass
        tag(Tags.BlockItems.GLASS_BLOCKS_TINTED.block()).add(ModBlocks.getRk(ModBlocks.TINTED_METAL_FRAMED_GLASS.get()));
        // Coloured glass
        for (DyeColor color : DyeColor.values()) {
            tag(Tags.BlockItems.GLASS_BLOCKS.block()).add(ModBlocks.getRk(ModBlocks.COLOURED_METAL_FRAMED_GLASS.get(color).get()));
            tag(Tags.BlockItems.GLASS_PANES.block()).add(ModBlocks.getRk(ModBlocks.COLOURED_METAL_FRAMED_GLASS_PANES.get(color).get()));
        }



        /* ======================================================= */
        /* VANILLA TERRACOTTA - STAIRS AND SLABS */
        /* ======================================================= */
        // Normal terracotta - stairs and slabs
        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ModBlocks.getRk(ModBlocks.TERRACOTTA_STAIRS.get()))
                .add(ModBlocks.getRk(ModBlocks.TERRACOTTA_SLAB.get()))
                .add(ModBlocks.getRk(ModBlocks.TERRACOTTA_WALL.get()));
        // Coloured vanilla terracotta - stairs and slabs
        for (DyeColor color : DyeColor.values()) {
            tag(BlockTags.MINEABLE_WITH_PICKAXE)
                    .add(ModBlocks.getRk(ModBlocks.VANILLA_TERRACOTTA_STAIRS.get(color).get()))
                    .add(ModBlocks.getRk(ModBlocks.VANILLA_TERRACOTTA_SLABS.get(color).get()))
                    .add(ModBlocks.getRk(ModBlocks.VANILLA_TERRACOTTA_WALLS.get(color).get()));
        }
        /* ======================================================= */
        /* TERRACOTTA BRICKS */
        /* ======================================================= */
        /* NORMAL TERRACOTTA BRICKS - BLOCKS, STAIRS AND SLABS */
        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ModBlocks.getRk(ModBlocks.TERRACOTTA_BRICKS.get()))
                .add(ModBlocks.getRk(ModBlocks.TERRACOTTA_BRICK_STAIRS.get()))
                .add(ModBlocks.getRk(ModBlocks.TERRACOTTA_BRICK_SLAB.get()))
                .add(ModBlocks.getRk(ModBlocks.TERRACOTTA_BRICK_WALL.get()));
        /* COLOURED TERRACOTTA BRICKS - BLOCKS, STAIRS AND SLABS */
        for (DyeColor color : DyeColor.values()) {
            tag(BlockTags.MINEABLE_WITH_PICKAXE)
                    .add(ModBlocks.getRk(ModBlocks.COLOURED_TERRACOTTA_BRICKS.get(color).get()))
                    .add(ModBlocks.getRk(ModBlocks.COLOURED_TERRACOTTA_BRICK_STAIRS.get(color).get()))
                    .add(ModBlocks.getRk(ModBlocks.COLOURED_TERRACOTTA_BRICK_SLABS.get(color).get()))
                    .add(ModBlocks.getRk(ModBlocks.COLOURED_TERRACOTTA_BRICK_WALLS.get(color).get()));
        }
        /* ======================================================= */
        /* TERRACOTTA - WALLS                                      */
        /* ======================================================= */
        /* NORMAL TERRACOTTA WALLS */
        tag(BlockTags.WALLS).add(ModBlocks.TERRACOTTA_WALL.key(),ModBlocks.TERRACOTTA_BRICK_WALL.key());
        /* COLOURED TERRACOTTA WALLS */
        for (DyeColor color : DyeColor.values()) {
            tag(BlockTags.WALLS).add(
                            ModBlocks.VANILLA_TERRACOTTA_WALLS.get(color).key(),
                            ModBlocks.COLOURED_TERRACOTTA_BRICK_WALLS.get(color).key());
        }
        /* ======================================================= */
        /* TERRACOTTA SHINGLES */
        /* ======================================================= */
        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.getRk(ModBlocks.TERRACOTTA_SHINGLES.get()));
        for (DyeColor color : DyeColor.values()) {
            tag(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.getRk(ModBlocks.COLOURED_TERRACOTTA_SHINGLES.get(color).get()));
        }
    }
}

