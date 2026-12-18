package com.ragon.vanillaadditions.effect;

import com.ragon.vanillaadditions.VanillaAdditions;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.effect.MobEffect;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModEffects {
    public static final DeferredRegister<MobEffect> EFFECTS = DeferredRegister.create(Registries.MOB_EFFECT, VanillaAdditions.MOD_ID);
    public static final DeferredHolder<MobEffect, InsomniaEffect> INSOMNIA = EFFECTS.register("insomnia", InsomniaEffect::new);
    public static final DeferredHolder<MobEffect, SatiatedEffect> SATIATED = EFFECTS.register("satiated", SatiatedEffect::new);
    private ModEffects() {}
    public static void register(IEventBus bus) { EFFECTS.register(bus); }
}
