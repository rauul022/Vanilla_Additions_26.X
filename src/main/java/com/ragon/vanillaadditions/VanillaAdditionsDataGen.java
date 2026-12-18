package com.ragon.vanillaadditions;

import com.ragon.vanillaadditions.datagen.*;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;

@EventBusSubscriber(modid = VanillaAdditions.MOD_ID)
public class VanillaAdditionsDataGen {

    /* ======================================================= */
    /* REGISTRY DATA GENERATION                                */
    /* ======================================================= */

    @SubscribeEvent
    public static void gatherRegistryData(
            GatherDataRegistryEntriesEvent event
    ) {

        event.lootTable(
                new LootTableProvider.SubProviderEntry(
                        ModBlockLootTableProvider::new,
                        LootContextParamSets.BLOCK
                )
        );

        event.recipe(ModRecipeProvider::new);
    }

    /* ======================================================= */
    /* CLIENT DATA GENERATION                                  */
    /* ======================================================= */

    @SubscribeEvent
    public static void gatherClientData(
            GatherDataEvent.Client event
    ) {

        DataGenerator generator = event.getGenerator();
        PackOutput packOutput = generator.getPackOutput();

        var lookupProvider =
                event.getDefaultPackGenerator()
                        .getReloadableLookupProvider();

        generator.addProvider(
                true,
                new ModModelProvider(packOutput)
        );

        generator.addProvider(
                true,
                new ModBlockTagsProvider(
                        packOutput,
                        lookupProvider
                )
        );

        generator.addProvider(
                true,
                new ModItemTagsProvider(
                        packOutput,
                        lookupProvider
                )
        );

        generator.addProvider(true, new SpecialResourcesProvider(packOutput));

    }
}