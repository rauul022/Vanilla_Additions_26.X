package com.ragon.vanillaadditions;

import com.mojang.serialization.MapCodec;
import com.ragon.vanillaadditions.block.entity.ModBlockEntities;
import com.ragon.vanillaadditions.client.FluidRenderEvents;
import com.ragon.vanillaadditions.client.renderer.ColoredDecoratedPotRenderer;
import com.ragon.vanillaadditions.client.renderer.PedestalBlockEntityRenderer;

import com.ragon.vanillaadditions.client.screen.SawmillScreen;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.renderer.special.SpecialModelRenderer;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;
import net.neoforged.neoforge.registries.DeferredRegister;

@Mod(value = VanillaAdditions.MOD_ID, dist = Dist.CLIENT)
public class VanillaAdditionsClient {

    /* ======================================================= */
    /* BLOCK ENTITY RENDERERS                                  */
    /* ======================================================= */

    public static final DependentDeferredRegister.BlockEntityRenderers
            BLOCK_ENTITY_RENDERERS =
            DependentDeferredRegister.createBlockEntityRenderers(
                    VanillaAdditions.MOD_ID
            );

    public static final DeferredRegister<
            MapCodec<? extends SpecialModelRenderer.Unbaked<?>>
            > SPECIAL_MODEL_RENDERERS =
            DeferredRegister.create(
                    ClientRegistries.SPECIAL_MODEL_RENDERER_TYPE,
                    VanillaAdditions.MOD_ID
            );

    static {
        BLOCK_ENTITY_RENDERERS.registerRenderer(
                ModBlockEntities.PEDESTAL_BE,
                PedestalBlockEntityRenderer::new
        );
        SPECIAL_MODEL_RENDERERS.register(
                "colored_decorated_pot",
                () -> ColoredDecoratedPotRenderer.Unbaked.CODEC
        );
    }

    /* ======================================================= */
    /* CONSTRUCTOR                                             */
    /* ======================================================= */

    public VanillaAdditionsClient(
            IEventBus modEventBus,
            ModContainer container
    ) {

        BLOCK_ENTITY_RENDERERS.register(modEventBus);
        SPECIAL_MODEL_RENDERERS.register(modEventBus);
        SawmillScreen.register(modEventBus);
        com.ragon.vanillaadditions.client.screen.MetalChestScreen.register(modEventBus);
        FluidRenderEvents.register(modEventBus);
        modEventBus.addListener(com.ragon.vanillaadditions.client.TerrainColors::register);

        container.registerExtensionPoint(
                IConfigScreenFactory.class,
                ConfigurationScreen::new
        );
    }
}