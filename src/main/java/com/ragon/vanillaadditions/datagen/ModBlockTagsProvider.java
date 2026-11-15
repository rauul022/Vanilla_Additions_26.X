package com.ragon.vanillaadditions.datagen;

import com.ragon.vanillaadditions.VanillaAdditions;
import com.ragon.vanillaadditions.block.ModBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagsProvider extends BlockTagsProvider {
    public ModBlockTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, VanillaAdditions.MOD_ID);
    }


    @Override
    protected void addTags(HolderLookup.Provider provider) {
       tag(BlockTags.MINEABLE_WITH_PICKAXE)
               .add(ModBlocks.LEAD_ORE.get())
               .add(ModBlocks.DEEPSLATE_LEAD_ORE.get())
               .add(ModBlocks.RAW_LEAD_BLOCK.get());

       tag(BlockTags.NEEDS_IRON_TOOL)
               .add(ModBlocks.LEAD_ORE.get())
               .add(ModBlocks.DEEPSLATE_LEAD_ORE.get())
               .add(ModBlocks.RAW_LEAD_BLOCK.get());



    }
}
