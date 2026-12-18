package com.ragon.vanillaadditions.fluid;

import com.ragon.vanillaadditions.VanillaAdditions;
import com.ragon.vanillaadditions.block.ModBlocks;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.material.*;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.*;

public final class ModFluids {
    public static final DeferredRegister<Fluid> FLUIDS=DeferredRegister.create(Registries.FLUID,VanillaAdditions.MOD_ID);
    public static final DeferredHolder<Fluid,NonRenewableFluid> MILK=FLUIDS.register("milk",()->new NonRenewableFluid(Fluid.Properties.of().bucketItem(ResourceKey.create(Registries.ITEM,net.minecraft.resources.Identifier.withDefaultNamespace("milk_bucket"))).soundEvent(SoundEvents.BUCKET_FILL),()->(LiquidBlock)ModBlocks.MILK.get(),6,5));
    public static final DeferredHolder<Fluid,NonRenewableFluid> CHOCOLATE=FLUIDS.register("chocolate",()->new NonRenewableFluid(Fluid.Properties.of().bucketItem(ModFluids.itemKey("chocolate_bucket")).soundEvent(SoundEvents.BUCKET_FILL),()->(LiquidBlock)ModBlocks.CHOCOLATE.get(),4,15));
    public static void register(IEventBus b){FLUIDS.register(b);}
    public static net.minecraft.resources.Identifier id(String path) { return net.minecraft.resources.Identifier.fromNamespaceAndPath(VanillaAdditions.MOD_ID,path); }
    public static ResourceKey<Item> itemKey(String path) { return ResourceKey.create(Registries.ITEM,id(path)); }
}
