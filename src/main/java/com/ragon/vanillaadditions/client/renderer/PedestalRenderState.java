package com.ragon.vanillaadditions.client.renderer;

import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.item.ItemStackRenderState;

public class PedestalRenderState extends BlockEntityRenderState {

    public final ItemStackRenderState itemState =
            new ItemStackRenderState();

    public float rotation;

    public float floatingOffset;
}
