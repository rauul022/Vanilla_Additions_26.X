package com.ragon.vanillaadditions.component;

import com.mojang.serialization.Codec;
import com.ragon.vanillaadditions.VanillaAdditions;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.codec.ByteBufCodecs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class UpdateComponents {
    public static final DeferredRegister<DataComponentType<?>> COMPONENTS = DeferredRegister.create(Registries.DATA_COMPONENT_TYPE,VanillaAdditions.MOD_ID);
    public static final DeferredHolder<DataComponentType<?>,DataComponentType<Integer>> GOLD_HORN_VARIANT = COMPONENTS.register("gold_horn_variant", () -> DataComponentType.<Integer>builder().persistent(Codec.intRange(0,9)).networkSynchronized(ByteBufCodecs.VAR_INT).build());
    public static final DeferredHolder<DataComponentType<?>,DataComponentType<Integer>> FLUTE_CALL = COMPONENTS.register("flute_call", () -> DataComponentType.<Integer>builder().persistent(Codec.intRange(0,9)).networkSynchronized(ByteBufCodecs.VAR_INT).build());
    private UpdateComponents() {}
    public static void register(IEventBus bus) { COMPONENTS.register(bus); }
}
