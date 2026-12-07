package com.ragon.vanillaadditions.block.custom;

import com.mojang.serialization.MapCodec;
import com.ragon.vanillaadditions.item.ModItems;

import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.BeetrootBlock;

public class OnionCrop extends BeetrootBlock {

    public static final MapCodec<BeetrootBlock> CODEC =
            simpleCodec(OnionCrop::new);

    public OnionCrop(Properties properties) {
        super(properties);
    }

    @Override
    public MapCodec<BeetrootBlock> codec() {
        return CODEC;
    }

    @Override
    protected ItemLike getBaseSeedId() {
        return ModItems.ONION.get();
    }
}