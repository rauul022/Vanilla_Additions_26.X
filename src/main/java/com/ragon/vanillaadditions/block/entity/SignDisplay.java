package com.ragon.vanillaadditions.block.entity;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.SignTextSlot;

public interface SignDisplay {
    ItemStack vanillaadditions$getDisplay(SignTextSlot side);
    void vanillaadditions$setDisplay(SignTextSlot side, ItemStack stack);
}
