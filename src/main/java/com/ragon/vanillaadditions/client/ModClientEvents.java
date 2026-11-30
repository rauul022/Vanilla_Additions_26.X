package com.ragon.vanillaadditions.client;

import com.ragon.vanillaadditions.VanillaAdditions;
import com.ragon.vanillaadditions.block.ModBlocks;
import net.minecraft.client.color.block.BlockTintSources;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;

import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;

import java.util.List;

@EventBusSubscriber(
        modid = VanillaAdditions.MOD_ID,
        value = Dist.CLIENT
)
public class ModClientEvents {

    /* =================================================== */
    /* FRUIT LEAVES TINTING */
    /* =================================================== */

    @SubscribeEvent
    public static void registerBlockTintSources(
            RegisterColorHandlersEvent.BlockTintSources event
    ) {

        event.register(

                List.of(BlockTintSources.foliage()),

                ModBlocks.APPLE_LEAVES.get(),
                ModBlocks.PEAR_LEAVES.get(),
                ModBlocks.ORANGE_LEAVES.get()
        );
    }
}