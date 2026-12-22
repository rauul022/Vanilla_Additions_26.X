package com.ragon.vanillaadditions.client.renderer;

import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.world.level.block.entity.SignTextSlot;

public interface SignDisplayRenderData {
    ItemStackRenderState vanillaadditions$itemState(SignTextSlot side);
    boolean vanillaadditions$isSkull(SignTextSlot side);
    void vanillaadditions$setSkull(SignTextSlot side, boolean skull);
}
