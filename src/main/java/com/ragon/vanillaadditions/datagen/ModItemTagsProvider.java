package com.ragon.vanillaadditions.datagen;

import com.ragon.vanillaadditions.VanillaAdditions;
import com.ragon.vanillaadditions.block.ModBlocks;
import com.ragon.vanillaadditions.item.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.DyeColor;
import net.neoforged.neoforge.common.data.ItemTagsProvider;

import java.util.concurrent.CompletableFuture;

public class ModItemTagsProvider extends ItemTagsProvider {
    public ModItemTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, VanillaAdditions.MOD_ID);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {




        /* ======================================================= */
        /* SULFUR CUBE */
        /* ======================================================= */

        // Bloques que puede absorber el Sulfur Cube
        tag(ItemTags.create(
                Identifier.withDefaultNamespace("sulfur_cube_swallowable")
        ))
                .add(ModItems.getRK(ModBlocks.TERRACOTTA_BRICKS.get().asItem()))
                .add(ModItems.getRK(ModBlocks.LEAD_ORE.get().asItem()))
                .add(ModItems.getRK(ModBlocks.DEEPSLATE_LEAD_ORE.get().asItem()))
                .add(ModItems.getRK(ModBlocks.RAW_LEAD_BLOCK.get().asItem()));

        // Comportamiento normal (regular)
        tag(ItemTags.create(
                Identifier.withDefaultNamespace("sulfur_cube_archetype/regular")
        ))
                .add(ModItems.getRK(ModBlocks.TERRACOTTA_BRICKS.get().asItem()))
                .add(ModItems.getRK(ModBlocks.LEAD_ORE.get().asItem()))
                .add(ModItems.getRK(ModBlocks.DEEPSLATE_LEAD_ORE.get().asItem()))
                .add(ModItems.getRK(ModBlocks.RAW_LEAD_BLOCK.get().asItem()));



        // Terracotta bricks de los 16 colores
        for (DyeColor color : DyeColor.values()) {
            // Permitir que el Sulfur Cube los absorba
            tag(ItemTags.create(
                    Identifier.withDefaultNamespace("sulfur_cube_swallowable")
            ))
                    .add(ModItems.getRK(
                            ModBlocks.COLOURED_TERRACOTTA_BRICKS.get(color).get().asItem()
                    ));
            // Asignar comportamiento normal
            tag(ItemTags.create(
                    Identifier.withDefaultNamespace("sulfur_cube_archetype/regular")
            ))
                    .add(ModItems.getRK(
                            ModBlocks.COLOURED_TERRACOTTA_BRICKS.get(color).get().asItem()
                    ));
        }


    }
}
