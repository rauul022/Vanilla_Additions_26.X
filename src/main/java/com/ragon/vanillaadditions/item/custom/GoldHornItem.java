package com.ragon.vanillaadditions.item.custom;

import com.ragon.vanillaadditions.component.UpdateComponents;
import com.ragon.vanillaadditions.item.ModItems;
import com.ragon.vanillaadditions.sound.ModSounds;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.GameEvent;

public class GoldHornItem extends Item {
    public static final int COOLDOWN_TICKS=140;
    public GoldHornItem(Properties properties) { super(properties); }
    public static int variant(ItemStack stack) {
        return Math.clamp(stack.getOrDefault(UpdateComponents.GOLD_HORN_VARIANT.get(),0),0,9);
    }
    public static ItemStack createVariant(int n) {
        ItemStack stack=new ItemStack(ModItems.GOLD_HORN.get());
        stack.set(UpdateComponents.GOLD_HORN_VARIANT.get(),Math.clamp(n,0,9));
        return stack;
    }
    @Override public Component getName(ItemStack stack) {
        return Component.translatable("item.vanillaadditions.gold_horn.variant",Component.translatable("instrument.vanillaadditions.gold_horn."+variant(stack)));
    }
    @Override public ItemUseAnimation getUseAnimation(ItemStack stack) { return ItemUseAnimation.TOOT_HORN; }
    @Override public int getUseDuration(ItemStack stack, LivingEntity user) { return COOLDOWN_TICKS; }
    @Override public InteractionResult use(Level level, Player player, InteractionHand hand) {
        ItemStack stack=player.getItemInHand(hand);
        if (player.getCooldowns().isOnCooldown(stack)) return InteractionResult.FAIL;
        player.startUsingItem(hand);
        if (!level.isClientSide()) {
            ModSounds.Tune tune=player.isShiftKeyDown()?ModSounds.Tune.BASS:player.getXRot()<=-45f?ModSounds.Tune.HARMONY:ModSounds.Tune.MELODY;
            level.playSound(null,player.getX(),player.getY(),player.getZ(),ModSounds.get(tune,variant(stack)),SoundSource.PLAYERS,16f,1f);
            player.awardStat(Stats.ITEM_USED.get(this));
            player.gameEvent(GameEvent.INSTRUMENT_PLAY);
        }
        player.getCooldowns().addCooldown(stack,COOLDOWN_TICKS);
        return InteractionResult.CONSUME;
    }
}
