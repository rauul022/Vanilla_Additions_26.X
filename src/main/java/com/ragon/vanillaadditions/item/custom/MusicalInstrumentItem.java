package com.ragon.vanillaadditions.item.custom;

import com.ragon.vanillaadditions.item.ModItems;
import com.ragon.vanillaadditions.component.UpdateComponents;
import com.ragon.vanillaadditions.sound.ModSounds;

import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.*;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.GameEvent;
public final class MusicalInstrumentItem extends Item {
    public static final int COOLDOWN_TICKS=160;
    private final boolean flute;
    public MusicalInstrumentItem(boolean flute,Properties p){super(p);this.flute=flute;}
    public static int variant(ItemStack s){return Math.clamp(s.getOrDefault(UpdateComponents.FLUTE_CALL.get(),0),0,9);}
    public static ItemStack variantStack(int call){ItemStack s=new ItemStack(ModItems.FLUTE.get());s.set(UpdateComponents.FLUTE_CALL.get(),Math.clamp(call,0,9));return s;}
    @Override public Component getName(ItemStack s){return flute?Component.translatable("item.vanillaadditions.flute.variant",variant(s)):super.getName(s);}
    @Override public ItemUseAnimation getUseAnimation(ItemStack s){return ItemUseAnimation.TOOT_HORN;}
    @Override public int getUseDuration(ItemStack s,LivingEntity user){return COOLDOWN_TICKS;}
    @Override public InteractionResult use(Level l,Player p,InteractionHand hand){ItemStack s=p.getItemInHand(hand);if(p.getCooldowns().isOnCooldown(s))return InteractionResult.FAIL;p.startUsingItem(hand);if(!l.isClientSide()){l.playSound(null,p.getX(),p.getY(),p.getZ(),flute?ModSounds.FLUTE_CALLS.get(variant(s)).get():ModSounds.LUTE_SOUND.get(),SoundSource.PLAYERS,1f,1f);p.awardStat(Stats.ITEM_USED.get(this));p.gameEvent(GameEvent.INSTRUMENT_PLAY);}p.getCooldowns().addCooldown(s,COOLDOWN_TICKS);return InteractionResult.CONSUME;}
}
