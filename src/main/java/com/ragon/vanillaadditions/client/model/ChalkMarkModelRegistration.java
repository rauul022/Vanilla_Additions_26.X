package com.ragon.vanillaadditions.client.model;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterBlockStateModels;

@EventBusSubscriber(
        modid = "vanillaadditions",
        value = Dist.CLIENT
)
public class ChalkMarkModelRegistration {

    @SubscribeEvent
    public static void registerBlockStateModels(
            RegisterBlockStateModels event
    ) {

        event.registerModel(

                ChalkMarkModel.ID,

                ChalkMarkModel.Unbaked.CODEC
        );
    }
}