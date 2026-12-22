package com.ragon.vanillaadditions.mixin;

import com.ragon.vanillaadditions.client.renderer.SignDisplayRenderData;
import net.minecraft.client.renderer.blockentity.state.SignRenderState;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.world.level.block.entity.SignTextSlot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(SignRenderState.class)
public abstract class SignRenderStateMixin implements SignDisplayRenderData {
    @Unique private final ItemStackRenderState vanillaadditions$front = new ItemStackRenderState();
    @Unique private final ItemStackRenderState vanillaadditions$back = new ItemStackRenderState();

    @Unique
    private boolean vanillaadditions$frontSkull;

    @Unique
    private boolean vanillaadditions$backSkull;

    @Override
    public boolean vanillaadditions$isSkull(SignTextSlot side) {
        return side == SignTextSlot.FRONT
                ? vanillaadditions$frontSkull
                : vanillaadditions$backSkull;
    }

    @Override
    public void vanillaadditions$setSkull(SignTextSlot side, boolean skull) {
        if (side == SignTextSlot.FRONT) {
            vanillaadditions$frontSkull = skull;
        } else {
            vanillaadditions$backSkull = skull;
        }
    }

    @Override
    public ItemStackRenderState vanillaadditions$itemState(SignTextSlot side) {
        return side == SignTextSlot.FRONT ? vanillaadditions$front : vanillaadditions$back;
    }
}
