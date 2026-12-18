package com.ragon.vanillaadditions.sound;

import com.ragon.vanillaadditions.VanillaAdditions;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import java.util.ArrayList;
import java.util.List;

public final class ModSounds {
    public static final DeferredRegister<SoundEvent> SOUNDS = DeferredRegister.create(Registries.SOUND_EVENT, VanillaAdditions.MOD_ID);

    /* MUSICAL INSTRUMENTS */
    public static final DeferredHolder<SoundEvent, SoundEvent> LUTE_SOUND = registerInstrumentSound("lute_sound");
    public static final List<DeferredHolder<SoundEvent, SoundEvent>> FLUTE_CALLS = registerFluteCalls();
    private static DeferredHolder<SoundEvent, SoundEvent> registerInstrumentSound(String name) {
        return SOUNDS.register(name, () -> SoundEvent.createFixedRangeEvent(Identifier.fromNamespaceAndPath(VanillaAdditions.MOD_ID,name),64f));
    }
    private static List<DeferredHolder<SoundEvent, SoundEvent>> registerFluteCalls() {
        var calls = new ArrayList<DeferredHolder<SoundEvent,SoundEvent>>();
        for (int i=0;i<10;i++) calls.add(registerInstrumentSound("flute_call"+i));
        return List.copyOf(calls);
    }

    // GOLD GOAT HORNS
    public enum Tune { BASS, HARMONY, MELODY }
    private static final List<DeferredHolder<SoundEvent, SoundEvent>> BASS=registerTunes("bass");
    private static final List<DeferredHolder<SoundEvent, SoundEvent>> HARMONY=registerTunes("harmony");
    private static final List<DeferredHolder<SoundEvent, SoundEvent>> MELODY=registerTunes("melody");
    private static List<DeferredHolder<SoundEvent, SoundEvent>> registerTunes(String type) {
        List<DeferredHolder<SoundEvent, SoundEvent>> result=new ArrayList<>(10);
        for (int i=0;i<10;i++) {
            String path="gold_horn."+type+"."+i;
            result.add(SOUNDS.register(path, () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(VanillaAdditions.MOD_ID,path))));
        }
        return List.copyOf(result);
    }
    public static SoundEvent get(Tune tune,int index) {
        return switch(tune) { case BASS -> BASS.get(index).get(); case HARMONY -> HARMONY.get(index).get(); case MELODY -> MELODY.get(index).get(); };
    }

    private ModSounds() {}
    public static void register(IEventBus bus) { SOUNDS.register(bus); }
}
