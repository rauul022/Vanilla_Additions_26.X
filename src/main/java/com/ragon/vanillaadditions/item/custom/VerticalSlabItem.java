package com.ragon.vanillaadditions.item.custom;

import com.ragon.vanillaadditions.block.custom.VerticalSlabBlock;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;

public class VerticalSlabItem extends BlockItem {

    private final VerticalSlabBlock verticalSlab;

    public VerticalSlabItem(
            VerticalSlabBlock block,
            Properties properties
    ) {
        super(block, properties);
        this.verticalSlab = block;
    }

    @Override
    public Component getName(ItemStack stack) {
        return verticalSlab.getName();
    }
}
