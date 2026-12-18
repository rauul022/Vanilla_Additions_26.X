package com.ragon.vanillaadditions.event;

import com.ragon.vanillaadditions.block.ModBlocks;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.BlockEntityTypes;
import net.neoforged.neoforge.event.BlockEntityTypeAddBlocksEvent;

public final class PotBlockEntityEvents {
    public static void addDecoratedPots(BlockEntityTypeAddBlocksEvent event) {
        ModBlocks.DECORATED_POTS.values().forEach(block -> event.modify(BlockEntityTypes.DECORATED_POT, block.get()));
    }
}
