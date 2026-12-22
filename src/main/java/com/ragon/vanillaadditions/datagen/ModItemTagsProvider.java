package com.ragon.vanillaadditions.datagen;

import com.ragon.vanillaadditions.VanillaAdditions;
import com.ragon.vanillaadditions.block.ModBlocks;
import com.ragon.vanillaadditions.block.ModTerrain;
import com.ragon.vanillaadditions.block.ModVerticalSlabs;
import com.ragon.vanillaadditions.item.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.DyeColor;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.ItemTagsProvider;

import java.util.concurrent.CompletableFuture;

public class ModItemTagsProvider extends ItemTagsProvider {
    public ModItemTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, VanillaAdditions.MOD_ID);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {

        // TERRAIN SLABS
        var terrainSlabs = net.minecraft.tags.TagKey.create(
                net.minecraft.core.registries.Registries.ITEM, Identifier.withDefaultNamespace("slabs"));
        var terrainStairs = net.minecraft.tags.TagKey.create(
                net.minecraft.core.registries.Registries.ITEM, Identifier.withDefaultNamespace("stairs"));
        for (var soil : ModTerrain.Soil.values()) {
            tag(terrainSlabs).add(ModItems.getRK(soil.slab.get().asItem()));
            tag(terrainStairs).add(ModItems.getRK(soil.stairs.get().asItem()));
        }
        tag(terrainSlabs).add(ModItems.getRK(ModTerrain.FARM.get().asItem()));

        // VERTICAL SLABS
        ModVerticalSlabs.blocks().forEach(vertical ->
                tag(ItemTags.create(Identifier.fromNamespaceAndPath(
                        VanillaAdditions.MOD_ID, "vertical_slabs")))
                        .add(ModItems.getRK(vertical.asItem())));





        /* ======================================================= */
        /* SULFUR CUBE */
        /* ======================================================= */
        // Bloques que puede absorber el Sulfur Cube
        tag(ItemTags.create(
                Identifier.withDefaultNamespace("sulfur_cube_swallowable")
        ))
                .add(ModItems.getRK(ModBlocks.TERRACOTTA_BRICKS.get().asItem()))
                .add(ModItems.getRK(ModBlocks.TERRACOTTA_SHINGLES.get().asItem()))
                .add(ModItems.getRK(ModBlocks.LEAD_ORE.get().asItem()))
                .add(ModItems.getRK(ModBlocks.DEEPSLATE_LEAD_ORE.get().asItem()))
                .add(ModItems.getRK(ModBlocks.RAW_LEAD_BLOCK.get().asItem()))
                .add(ModItems.getRK(ModBlocks.JADE_ORE.get().asItem()))
                .add(ModItems.getRK(ModBlocks.DEEPSLATE_JADE_ORE.get().asItem()))
                .add(ModItems.getRK(ModBlocks.JADE_BLOCK.get().asItem()))
                .add(ModItems.getRK(ModBlocks.ALUMINIUM_ORE.get().asItem()))
                .add(ModItems.getRK(ModBlocks.DEEPSLATE_ALUMINIUM_ORE.get().asItem()))
                .add(ModItems.getRK(ModBlocks.RAW_ALUMINIUM_BLOCK.get().asItem()))
                .add(ModItems.getRK(ModBlocks.ALUMINIUM_BLOCK.get().asItem()));
        // Comportamiento normal (regular)
        tag(ItemTags.create(
                Identifier.withDefaultNamespace("sulfur_cube_archetype/regular")
        ))
                .add(ModItems.getRK(ModBlocks.TERRACOTTA_BRICKS.get().asItem()))
                .add(ModItems.getRK(ModBlocks.LEAD_ORE.get().asItem()))
                .add(ModItems.getRK(ModBlocks.DEEPSLATE_LEAD_ORE.get().asItem()))
                .add(ModItems.getRK(ModBlocks.RAW_LEAD_BLOCK.get().asItem()))
                .add(ModItems.getRK(ModBlocks.JADE_ORE.get().asItem()))
                .add(ModItems.getRK(ModBlocks.DEEPSLATE_JADE_ORE.get().asItem()))
                .add(ModItems.getRK(ModBlocks.JADE_BLOCK.get().asItem()))
                .add(ModItems.getRK(ModBlocks.ALUMINIUM_ORE.get().asItem()))
                .add(ModItems.getRK(ModBlocks.DEEPSLATE_ALUMINIUM_ORE.get().asItem()))
                .add(ModItems.getRK(ModBlocks.RAW_ALUMINIUM_BLOCK.get().asItem()))
                .add(ModItems.getRK(ModBlocks.ALUMINIUM_BLOCK.get().asItem()));

        /* ======================================================= */
        /* SULFUR CUBE - TERRACOTTA BRICKS */
        /* ======================================================= */
        for (DyeColor color : DyeColor.values()) {
            // Permitir que el Sulfur Cube los absorba
            tag(ItemTags.create(
                    Identifier.withDefaultNamespace("sulfur_cube_swallowable")
            ))
                    .add(ModItems.getRK(ModBlocks.COLOURED_TERRACOTTA_BRICKS.get(color).get().asItem()))
                    .add(ModItems.getRK(ModBlocks.COLOURED_TERRACOTTA_SHINGLES.get(color).get().asItem()));
            // Asignar comportamiento normal
            tag(ItemTags.create(
                    Identifier.withDefaultNamespace("sulfur_cube_archetype/regular")
            ))
                    .add(ModItems.getRK(ModBlocks.COLOURED_TERRACOTTA_BRICKS.get(color).get().asItem()))
                    .add(ModItems.getRK(ModBlocks.COLOURED_TERRACOTTA_SHINGLES.get(color).get().asItem()));
        }

        /* ======================================================= */
        /* TALL FLOWERS                                            */
        /* ======================================================= */
        // Para poder alimentar y reproducir abejas utilizando nuestras flores
        tag(ItemTags.BEE_FOOD)
                .add(
                        ModBlocks.DAHLIA.get().asItem()
                                .builtInRegistryHolder().key(),

                        ModBlocks.BLACK_DAHLIA.get().asItem()
                                .builtInRegistryHolder().key()
                );








        /* JADE STAIRS */
        tag(ItemTags.create(Identifier.withDefaultNamespace("stairs")))
                .add(
                        ModItems.getRK(ModBlocks.JADE_STAIRS.get().asItem()),
                        ModItems.getRK(ModBlocks.JADE_BRICK_STAIRS.get().asItem()),
                        ModItems.getRK(ModBlocks.JADE_TILE_STAIRS.get().asItem())
                );

        /* JADE SLABS */
        tag(ItemTags.create(Identifier.withDefaultNamespace("slabs")))
                .add(
                        ModItems.getRK(ModBlocks.JADE_SLAB.get().asItem()),
                        ModItems.getRK(ModBlocks.JADE_BRICK_SLAB.get().asItem()),
                        ModItems.getRK(ModBlocks.JADE_TILE_SLAB.get().asItem())
                );

        /* JADE WALLS */
        tag(ItemTags.WALLS).add(
                ModItems.getRK(ModBlocks.JADE_WALL.get().asItem()),
                ModItems.getRK(ModBlocks.JADE_BRICK_WALL.get().asItem()),
                ModItems.getRK(ModBlocks.JADE_TILE_WALL.get().asItem())
        );

        /* CONCRETE WALLS */

        ModBlocks.CONCRETE_WALLS.values().forEach(wall ->
                tag(ItemTags.WALLS)
                        .add(ModItems.getRK(wall.get().asItem()))
        );





        // PTE
        for (var holder : ModItems.ITEMS.getEntries()) {
            var item = holder.get();
            if (!ModItems.hasManualResources(item)) continue;
            String id = net.minecraft.core.registries.BuiltInRegistries.ITEM.getKey(item).getPath();
            for (String name : SpecialResourcesProvider.itemTags(id)) {
                tag(net.minecraft.tags.TagKey.create(net.minecraft.core.registries.Registries.ITEM,
                        Identifier.withDefaultNamespace(name))).add(holder.key());
            }
        }



        // NO ES 100% NECESARIO!!
        /* ======================================================= */
        /* METAL FRAMED GLASS - ITEM TAGS */
        /* ======================================================= */
        // Normal glass
        tag(Tags.BlockItems.GLASS_BLOCKS.item()).add(ModItems.getRK(ModBlocks.METAL_FRAMED_GLASS.get().asItem()));
        tag(Tags.BlockItems.GLASS_BLOCKS_COLORLESS.item()).add(ModItems.getRK(ModBlocks.METAL_FRAMED_GLASS.get().asItem()));
        tag(Tags.BlockItems.GLASS_PANES.item()).add(ModItems.getRK(ModBlocks.METAL_FRAMED_GLASS_PANE.get().asItem()));
        tag(Tags.BlockItems.GLASS_PANES_COLORLESS.item()).add(ModItems.getRK(ModBlocks.METAL_FRAMED_GLASS_PANE.get().asItem()));
        // Tinted glass
        tag(Tags.BlockItems.GLASS_BLOCKS_TINTED.item()).add(ModItems.getRK(ModBlocks.TINTED_METAL_FRAMED_GLASS.get().asItem()));
        // Coloured glass
        for (DyeColor color : DyeColor.values()) {
            tag(Tags.BlockItems.GLASS_BLOCKS.item()).add(ModItems.getRK(ModBlocks.COLOURED_METAL_FRAMED_GLASS.get(color).get().asItem()));
            tag(Tags.BlockItems.GLASS_PANES.item()).add(ModItems.getRK(ModBlocks.COLOURED_METAL_FRAMED_GLASS_PANES.get(color).get().asItem()));
        }
    }
}
