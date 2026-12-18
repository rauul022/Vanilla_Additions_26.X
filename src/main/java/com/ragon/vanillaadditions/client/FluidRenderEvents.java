package com.ragon.vanillaadditions.client;

import com.ragon.vanillaadditions.fluid.ModFluids;

import net.minecraft.client.resources.model.sprite.Material;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.event.RegisterFluidModelsEvent;
import net.minecraft.client.renderer.block.FluidModel;
public final class FluidRenderEvents {
    public static void register(IEventBus bus){bus.addListener(FluidRenderEvents::fluids);}
    private static void fluids(RegisterFluidModelsEvent e){
        e.register(ModFluids.MILK.get(),new FluidModel.Unbaked(new Material(ModFluids.id("block/milk_still")),new Material(ModFluids.id("block/milk_flow")),null,null,null));
        e.register(ModFluids.CHOCOLATE.get(),new FluidModel.Unbaked(new Material(ModFluids.id("block/chocolate_still")),new Material(ModFluids.id("block/chocolate_flow")),null,null,null));
    }
}
