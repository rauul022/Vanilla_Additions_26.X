package com.ragon.vanillaadditions.effect;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;

public final class InsomniaEffect extends MobEffect {
    public InsomniaEffect() { super(MobEffectCategory.BENEFICIAL, 0x996633); }
    // No per-tick stat rewriting. The per-player spawn hook does all the work.
}
