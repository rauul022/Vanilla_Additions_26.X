package com.ragon.vanillaadditions.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Transformation;
import com.ragon.vanillaadditions.block.entity.SignDisplay;
import com.ragon.vanillaadditions.client.renderer.SignDisplayRenderData;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.AbstractSignRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.HangingSignRenderState;
import net.minecraft.client.renderer.blockentity.state.SignRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.AbstractSkullBlock;
import net.minecraft.world.level.block.WallSignBlock;
import net.minecraft.world.level.block.entity.SignBlockEntity;
import net.minecraft.world.level.block.entity.SignTextSlot;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractSignRenderer.class)
public abstract class AbstractSignRendererMixin {
    @Unique private ItemModelResolver vanillaadditions$resolver;

    @Inject(method = "<init>", at = @At("RETURN"))
    private void vanillaadditions$init(BlockEntityRendererProvider.Context context, CallbackInfo ci) {
        vanillaadditions$resolver = context.itemModelResolver();
    }

    @Inject(method = "extractRenderState(Lnet/minecraft/world/level/block/entity/SignBlockEntity;Lnet/minecraft/client/renderer/blockentity/state/SignRenderState;FLnet/minecraft/world/phys/Vec3;Lnet/minecraft/client/renderer/feature/ModelFeatureRenderer$CrumblingOverlay;)V", at = @At("TAIL"))
    private void vanillaadditions$extract(SignBlockEntity sign, SignRenderState state, float tick,
            Vec3 camera, ModelFeatureRenderer.CrumblingOverlay overlay, CallbackInfo ci) {
        SignDisplayRenderData data = (SignDisplayRenderData) state;
        SignDisplay display = (SignDisplay) sign;
        for (SignTextSlot side : SignTextSlot.values()) {
            ItemStackRenderState item = data.vanillaadditions$itemState(side);
            item.clear();
            if (side == SignTextSlot.BACK && sign.getBlockState().getBlock() instanceof WallSignBlock) continue;
            ItemStack stack = display.vanillaadditions$getDisplay(side);
            if (stack.isEmpty()) continue;
            boolean isSkull =
                    stack.getItem() instanceof BlockItem blockItem
                            && blockItem.getBlock() instanceof AbstractSkullBlock;

            data.vanillaadditions$setSkull(side, isSkull);

            ItemDisplayContext context = isSkull
                    ? ItemDisplayContext.NONE
                    : ItemDisplayContext.FIXED;

            vanillaadditions$resolver.updateForTopItem(
                    item,
                    stack,
                    context,
                    sign.getLevel(),
                    null,
                    sign.getBlockPos().hashCode()
            );
            // Solo cambia el estado visual de este fotograma.
            if (side == SignTextSlot.FRONT) state.frontText = null;
            else state.backText = null;
        }
    }

    @Inject(method = "submit(Lnet/minecraft/client/renderer/blockentity/state/SignRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V", at = @At("TAIL"))
    private void vanillaadditions$submit(SignRenderState state, PoseStack poses,
            SubmitNodeCollector collector, CameraRenderState camera, CallbackInfo ci) {
        SignDisplayRenderData data = (SignDisplayRenderData) state;
        boolean hanging = state instanceof HangingSignRenderState;
        // La matriz del texto usa 1/96 de bloque o 0.0140625 por unidad y tiene Y invertida.
        float unit = hanging ? 0.0140625F : 1.0F / 96.0F;
        float size = (hanging ? 0.48F : 0.46F) / unit;
        for (SignTextSlot side : SignTextSlot.values()) {
            ItemStackRenderState item = data.vanillaadditions$itemState(side);
            if (item.isEmpty()) continue;
            Transformation face = side == SignTextSlot.FRONT
                    ? state.transformations.frontText() : state.transformations.backText();
            poses.pushPose();
            poses.mulPose(face);
            // Detect whether the model is flat or three-dimensional
            var bounds = item.getModelBoundingBox();
            boolean flat = bounds.getZsize() < 0.20;
            // Model thickness
            float depth = size;
            // Embed the model slightly into the sign
            float inset = flat
                    ? (hanging ? 0.013F : 0.008F)
                    : 0.035F;
            // Position according to the actual model geometry
            float z = -(float) bounds.minZ * depth - inset / unit;

            // Vertical offset for mob heads
            float yOffset = data.vanillaadditions$isSkull(side)
                    ? -0.10F / unit
                    : 0.0F;
            poses.translate(0.0F, yOffset, z);
            poses.scale(size, -size, depth);
            item.submit(poses, collector, state.lightCoords, OverlayTexture.NO_OVERLAY, 0);
            poses.popPose();
        }
    }
}
