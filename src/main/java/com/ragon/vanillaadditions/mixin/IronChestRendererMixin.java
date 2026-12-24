package com.ragon.vanillaadditions.mixin;

import com.ragon.vanillaadditions.VanillaAdditions;
import com.ragon.vanillaadditions.block.custom.IronChestBlock;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.blockentity.ChestRenderer;
import net.minecraft.client.renderer.blockentity.state.ChestRenderState;
import net.minecraft.client.resources.model.sprite.SpriteId;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ChestRenderer.class)
public abstract class IronChestRendererMixin {
    @Inject(method = "getCustomSprite", at = @At("HEAD"), cancellable = true)
    private void va$iron(BlockEntity entity, ChestRenderState state, CallbackInfoReturnable<SpriteId> cir) {
        if (entity.getBlockState().getBlock() instanceof IronChestBlock chest) {
            String suffix = state.type == net.minecraft.world.level.block.state.properties.ChestType.SINGLE
                    ? "" : "_" + state.type.getSerializedName();
            cir.setReturnValue(Sheets.CHEST_MAPPER.apply(
                    Identifier.fromNamespaceAndPath(VanillaAdditions.MOD_ID, chest.texture + suffix)));
        }
    }
}
