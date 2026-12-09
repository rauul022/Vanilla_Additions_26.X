package com.ragon.vanillaadditions.event;

import com.ragon.vanillaadditions.effect.ModEffects;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.neoforged.neoforge.event.entity.player.PlayerSpawnPhantomsEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

public final class InsomniaEvents {
    private static final String CUPS = "vanillaadditions_insomnia_cups";
    private static final int[] DURATIONS = {15*60*20,30*60*20,60*60*20};
    private InsomniaEvents() {}
    public static void drink(ServerPlayer player) {
        var old=player.getEffect(ModEffects.INSOMNIA);
        int previous=old==null ? 0 : player.getPersistentData().getIntOr(CUPS,0);
        // Also handle effects granted via /effect or another mod, without downgrading the level.
        if (old!=null) previous=Math.max(previous,1+2*Math.min(old.getAmplifier(),2));
        int cups=Math.min(5,Math.max(0,previous)+1);
        int amplifier=(cups-1)/2;
        player.getPersistentData().putInt(CUPS,cups);
        player.addEffect(new MobEffectInstance(ModEffects.INSOMNIA,DURATIONS[amplifier],amplifier,false,false,true));
    }
    public static void onPhantoms(PlayerSpawnPhantomsEvent event) {
        if (event.getEntity().hasEffect(ModEffects.INSOMNIA)) event.setResult(PlayerSpawnPhantomsEvent.Result.DENY);
    }
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        if (event.getEntity() instanceof ServerPlayer player && !player.hasEffect(ModEffects.INSOMNIA)) {
            player.getPersistentData().remove(CUPS);
        }
    }
}
