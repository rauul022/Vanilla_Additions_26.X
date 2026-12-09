package com.ragon.vanillaadditions.datagen;

import com.ragon.vanillaadditions.VanillaAdditions;
import com.ragon.vanillaadditions.block.ModBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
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
                        set.block().getKey(),
                        set.stairs().getKey(),
                        set.slab().getKey(),
                        set.wall().getKey()
                );

        /* =================================================== */
        /* STAIRS                                              */
        /* =================================================== */

        tag(BlockTags.STAIRS)
                .add(set.stairs().getKey());

        /* =================================================== */
        /* SLABS                                               */
        /* =================================================== */

        tag(BlockTags.SLABS)
                .add(set.slab().getKey());

        /* =================================================== */
        /* WALLS                                               */
        /* =================================================== */

        tag(BlockTags.WALLS)
                .add(set.wall().getKey());
    }


    @Override
    protected void addTags(HolderLookup.Provider provider) {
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
                .add(ModBlocks.BLUE_BERRY_BUSH.getKey());





        // PENDIENTE RECOLOCAR
        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(
                ModBlocks.JADE_ORE.getKey(),
                ModBlocks.DEEPSLATE_JADE_ORE.getKey(),
                ModBlocks.RAW_JADE_BLOCK.getKey(),
                ModBlocks.ALUMINIUM_ORE.getKey(),
                ModBlocks.DEEPSLATE_ALUMINIUM_ORE.getKey(),
                ModBlocks.RAW_ALUMINIUM_BLOCK.getKey(),
                ModBlocks.ALUMINIUM_BLOCK.getKey(),
                ModBlocks.ANDESITE_BRICKS.getKey(),
                ModBlocks.ANDESITE_BRICK_STAIRS.getKey(),
                ModBlocks.ANDESITE_BRICK_WALL.getKey(),
                ModBlocks.ANDESITE_BRICK_SLAB.getKey(),
                ModBlocks.POLISHED_ANDESITE_WALL.getKey(),
                ModBlocks.CRACKED_ANDESITE_BRICKS.getKey(),
                ModBlocks.MOSSY_ANDESITE_BRICKS.getKey(),
                ModBlocks.ANDESITE_PILLAR.getKey(),
                ModBlocks.DIORITE_BRICKS.getKey(),
                ModBlocks.DIORITE_BRICK_STAIRS.getKey(),
                ModBlocks.DIORITE_BRICK_WALL.getKey(),
                ModBlocks.DIORITE_BRICK_SLAB.getKey(),
                ModBlocks.POLISHED_DIORITE_WALL.getKey(),
                ModBlocks.CRACKED_DIORITE_BRICKS.getKey(),
                ModBlocks.MOSSY_DIORITE_BRICKS.getKey(),
                ModBlocks.DIORITE_PILLAR.getKey(),
                ModBlocks.GRANITE_BRICKS.getKey(),
                ModBlocks.GRANITE_BRICK_STAIRS.getKey(),
                ModBlocks.GRANITE_BRICK_WALL.getKey(),
                ModBlocks.GRANITE_BRICK_SLAB.getKey(),
                ModBlocks.POLISHED_GRANITE_WALL.getKey(),
                ModBlocks.CRACKED_GRANITE_BRICKS.getKey(),
                ModBlocks.MOSSY_GRANITE_BRICKS.getKey(),
                ModBlocks.GRANITE_PILLAR.getKey(),
                ModBlocks.CHISELED_AMETHYST.getKey(),
                ModBlocks.CHISELED_RUBY.getKey(),
                ModBlocks.CHISELED_MORION.getKey(),
                ModBlocks.CHISELED_SAPPHIRE.getKey()
        );
        tag(BlockTags.NEEDS_IRON_TOOL).add(
                ModBlocks.JADE_ORE.getKey(),
                ModBlocks.DEEPSLATE_JADE_ORE.getKey(),
                ModBlocks.RAW_JADE_BLOCK.getKey(),
                ModBlocks.ALUMINIUM_ORE.getKey(),
                ModBlocks.DEEPSLATE_ALUMINIUM_ORE.getKey(),
                ModBlocks.RAW_ALUMINIUM_BLOCK.getKey()
        );
        tag(BlockTags.NEEDS_STONE_TOOL).add(ModBlocks.ALUMINIUM_BLOCK.getKey());
        tag(BlockTags.WALLS).add(
                ModBlocks.ANDESITE_BRICK_WALL.getKey(),
                ModBlocks.POLISHED_ANDESITE_WALL.getKey(),
                ModBlocks.DIORITE_BRICK_WALL.getKey(),
                ModBlocks.POLISHED_DIORITE_WALL.getKey(),
                ModBlocks.GRANITE_BRICK_WALL.getKey(),
                ModBlocks.POLISHED_GRANITE_WALL.getKey()
        );
        tag(BlockTags.STAIRS).add(
                ModBlocks.ANDESITE_BRICK_STAIRS.getKey(),
                ModBlocks.DIORITE_BRICK_STAIRS.getKey(),
                ModBlocks.GRANITE_BRICK_STAIRS.getKey()
        );
        tag(BlockTags.SLABS).add(
                ModBlocks.ANDESITE_BRICK_SLAB.getKey(),
                ModBlocks.DIORITE_BRICK_SLAB.getKey(),
                ModBlocks.GRANITE_BRICK_SLAB.getKey()
        );

















        /* ======================================================= */
        /* FRUIT LEAVES */
        /* ======================================================= */
        tag(BlockTags.LEAVES).add(
                        ModBlocks.APPLE_LEAVES.getKey(),
                        ModBlocks.PEAR_LEAVES.getKey(),
                        ModBlocks.ORANGE_LEAVES.getKey()
                );


        /* ======================================================= */
        /* TALL FLOWERS                                            */
        /* ======================================================= */
        tag(BlockTags.FLOWERS).add(
                        ModBlocks.DAHLIA.getKey(),
                        ModBlocks.BLACK_DAHLIA.getKey()
                );
        tag(BlockTags.BEE_ATTRACTIVE).add(
                        ModBlocks.DAHLIA.getKey(),
                        ModBlocks.BLACK_DAHLIA.getKey()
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
                        ModBlocks.POTATO_CRATE.getKey(),
                        ModBlocks.CARROT_CRATE.getKey(),
                        ModBlocks.BEETROOT_CRATE.getKey(),
                        ModBlocks.CABBAGE_CRATE.getKey(),
                        ModBlocks.ONION_CRATE.getKey(),
                        ModBlocks.TOMATO_CRATE.getKey(),
                        ModBlocks.CORN_CRATE.getKey(),
                        ModBlocks.RICE_BAG.getKey()
                );

        /* ======================================================= */
        /* FRUIT BLOCKS                                            */
        /* ======================================================= */

        tag(BlockTags.MINEABLE_WITH_AXE)
                .add(
                        ModBlocks.APPLE_BLOCK.getKey(),
                        ModBlocks.GOLDEN_APPLE_BLOCK.getKey(),
                        ModBlocks.ORANGE_BLOCK.getKey(),
                        ModBlocks.PEAR_BLOCK.getKey()
                );

        /* ======================================================= */
        /* CROPS                                                   */
        /* ======================================================= */

        tag(BlockTags.CROPS)
                .add(
                        ModBlocks.CABBAGE_CROP.getKey(),
                        ModBlocks.ONION_CROP.getKey(),
                        ModBlocks.TOMATO_CROP.getKey(),
                        ModBlocks.CORN_CROP.getKey(),
                        ModBlocks.RICE_CROP.getKey(),
                        ModBlocks.RICE_PANICLES.getKey(),
                        ModBlocks.CAULIFLOWER_CROP.getKey()
                );

        /* ======================================================= */
        /* MAINTAINS FARMLAND                                      */
        /* ======================================================= */

        tag(BlockTags.MAINTAINS_FARMLAND)
                .add(
                        ModBlocks.CABBAGE_CROP.getKey(),
                        ModBlocks.ONION_CROP.getKey(),
                        ModBlocks.TOMATO_CROP.getKey(),
                        ModBlocks.CORN_CROP.getKey(),
                        ModBlocks.CAULIFLOWER_CROP.getKey()
                );



        /* ======================================================= */
        /* VANILLA LOG WALLS                                       */
        /* ======================================================= */
        // Wall connections
        ModBlocks.LOG_WALLS.values().forEach(wall ->
                tag(BlockTags.WALLS)
                        .add(wall.getKey())
        );
        // Mineable with axe
        ModBlocks.LOG_WALLS.values().forEach(wall ->
                tag(BlockTags.MINEABLE_WITH_AXE)
                        .add(wall.getKey())
        );




        /* ======================================================= */
        /* METAL FRAMED GLASS - BLOCK TAGS */
        /* ======================================================= */
        // Normal glass
        tag(Tags.Blocks.GLASS_BLOCKS).add(ModBlocks.getRk(ModBlocks.METAL_FRAMED_GLASS.get()));
        tag(Tags.Blocks.GLASS_BLOCKS_COLORLESS).add(ModBlocks.getRk(ModBlocks.METAL_FRAMED_GLASS.get()));
        tag(Tags.Blocks.GLASS_PANES).add(ModBlocks.getRk(ModBlocks.METAL_FRAMED_GLASS_PANE.get()));
        tag(Tags.Blocks.GLASS_PANES_COLORLESS).add(ModBlocks.getRk(ModBlocks.METAL_FRAMED_GLASS_PANE.get()));
        // Tinted glass
        tag(Tags.Blocks.GLASS_BLOCKS_TINTED).add(ModBlocks.getRk(ModBlocks.TINTED_METAL_FRAMED_GLASS.get()));
        // Coloured glass
        for (DyeColor color : DyeColor.values()) {
            tag(Tags.Blocks.GLASS_BLOCKS).add(ModBlocks.getRk(ModBlocks.COLOURED_METAL_FRAMED_GLASS.get(color).get()));
            tag(Tags.Blocks.GLASS_PANES).add(ModBlocks.getRk(ModBlocks.COLOURED_METAL_FRAMED_GLASS_PANES.get(color).get()));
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
        tag(BlockTags.WALLS).add(ModBlocks.TERRACOTTA_WALL.getKey(),ModBlocks.TERRACOTTA_BRICK_WALL.getKey());
        /* COLOURED TERRACOTTA WALLS */
        for (DyeColor color : DyeColor.values()) {
            tag(BlockTags.WALLS).add(
                            ModBlocks.VANILLA_TERRACOTTA_WALLS.get(color).getKey(),
                            ModBlocks.COLOURED_TERRACOTTA_BRICK_WALLS.get(color).getKey());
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
