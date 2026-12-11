package com.ragon.vanillaadditions.block.custom;

import com.ragon.vanillaadditions.item.ModItems;

import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.BeetrootBlock;

public class OnionCrop extends BeetrootBlock {

    public OnionCrop(Properties properties) {
        super(properties);
    }

    @Override
    protected ItemLike getBaseSeedId() {
        return ModItems.ONION.get();
    }
}