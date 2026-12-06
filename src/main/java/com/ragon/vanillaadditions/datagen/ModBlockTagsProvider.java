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
