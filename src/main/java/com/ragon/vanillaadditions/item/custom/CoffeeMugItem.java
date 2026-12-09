package com.ragon.vanillaadditions.item.custom;

import com.ragon.vanillaadditions.event.InsomniaEvents;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class CoffeeMugItem extends Item {
    public CoffeeMugItem(Properties properties) { super(properties); }
    @Override public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity user) {
        ItemStack result=super.finishUsingItem(stack,level,user);
        if (user instanceof ServerPlayer player) InsomniaEvents.drink(player);
        // Item.Properties.usingConvertsTo handles the empty mug (including creative semantics).
        return result;
    }
}
