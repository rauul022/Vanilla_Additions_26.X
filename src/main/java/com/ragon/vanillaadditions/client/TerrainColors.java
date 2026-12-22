package com.ragon.vanillaadditions.client;

import com.ragon.vanillaadditions.block.ModTerrain.Soil;
import java.util.List;
import com.ragon.vanillaadditions.block.ModVerticalSlabs;
import net.minecraft.client.color.block.BlockTintSources;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;

public final class TerrainColors {
    private TerrainColors() {}
    public static void register(RegisterColorHandlersEvent.BlockTintSources event) {
        event.register(List.of(BlockTintSources.grassBlock()), Soil.GRASS.slab.get(), Soil.GRASS.stairs.get());
        var upright = ModVerticalSlabs.entries().get(Soil.GRASS.slab.get());
        if (upright != null) event.register(List.of(BlockTintSources.grassBlock()), upright);
    }
}

