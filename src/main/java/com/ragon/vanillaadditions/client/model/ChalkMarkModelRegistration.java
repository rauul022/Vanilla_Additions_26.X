package com.ragon.vanillaadditions.client.model;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.registries.NeoForgeClientRegistries;
import net.neoforged.neoforge.registries.RegisterEvent;

@EventBusSubscriber(
        modid = "vanillaadditions",
        value = Dist.CLIENT
)
public class ChalkMarkModelRegistration {

    @SubscribeEvent
    public static void registerBlockStateModels(
            RegisterEvent event
    ) {
        event.register(
                NeoForgeClientRegistries.Keys.BLOCK_STATE_MODEL_TYPE,
                ChalkMarkModel.ID,
                () -> ChalkMarkModel.Unbaked.CODEC
        );
    }
}