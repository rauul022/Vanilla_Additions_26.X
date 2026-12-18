package com.ragon.vanillaadditions.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import com.ragon.vanillaadditions.client.renderer.ColoredDecoratedPotRenderer;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.DecoratedPotRenderer;
import net.minecraft.client.renderer.blockentity.state.DecoratedPotRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.resources.model.sprite.SpriteGetter;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.entity.DecoratedPotBlockEntity;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.EnumMap;
import java.util.Map;

@Mixin(DecoratedPotRenderer.class)
public abstract class DecoratedPotRendererMixin {
    @Unique private EntityModelSet vanillaadditions$models;
    @Unique private SpriteGetter vanillaadditions$sprites;
    @Unique private Map<DyeColor, ColoredDecoratedPotRenderer> vanillaadditions$renderers;

    @Inject(method = "<init>(Lnet/minecraft/client/model/geom/EntityModelSet;Lnet/minecraft/client/resources/model/sprite/SpriteGetter;)V",
            at = @At("RETURN"))
    private void vanillaadditions$initialize(EntityModelSet models, SpriteGetter sprites, CallbackInfo ci) {
        this.vanillaadditions$models = models;
        this.vanillaadditions$sprites = sprites;
        this.vanillaadditions$renderers = new EnumMap<>(DyeColor.class);
    }

    @Inject(method = "createRenderState()Lnet/minecraft/client/renderer/blockentity/state/DecoratedPotRenderState;",
            at = @At("HEAD"), cancellable = true)
    private void vanillaadditions$createState(CallbackInfoReturnable<DecoratedPotRenderState> cir) {
        cir.setReturnValue(new ColoredDecoratedPotRenderer.State());
    }

    @Inject(method = "extractRenderState(Lnet/minecraft/world/level/block/entity/DecoratedPotBlockEntity;Lnet/minecraft/client/renderer/blockentity/state/DecoratedPotRenderState;FLnet/minecraft/world/phys/Vec3;Lnet/minecraft/client/renderer/feature/ModelFeatureRenderer$CrumblingOverlay;)V",
            at = @At("TAIL"))
    private void vanillaadditions$extractColor(DecoratedPotBlockEntity blockEntity,
            DecoratedPotRenderState state, float partialTicks, Vec3 cameraPosition,
            ModelFeatureRenderer.CrumblingOverlay breakProgress, CallbackInfo ci) {
        if (state instanceof ColoredDecoratedPotRenderer.State colored) {
            colored.color = ColoredDecoratedPotRenderer.getColor(blockEntity.getBlockState().getBlock());
        }
    }

    @Inject(method = "submit(Lnet/minecraft/client/renderer/blockentity/state/DecoratedPotRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V",
            at = @At("HEAD"), cancellable = true)
    private void vanillaadditions$submitColored(DecoratedPotRenderState state, PoseStack poseStack,
            SubmitNodeCollector collector, CameraRenderState camera, CallbackInfo ci) {
        // A colored delegate inherits this method: do not delegate recursively.
        if ((Object) this instanceof ColoredDecoratedPotRenderer) return;
        if (!(state instanceof ColoredDecoratedPotRenderer.State colored) || colored.color == null) return;
        ColoredDecoratedPotRenderer renderer = vanillaadditions$renderers.computeIfAbsent(colored.color,
                color -> new ColoredDecoratedPotRenderer(vanillaadditions$models, vanillaadditions$sprites, color));
        renderer.submit(state, poseStack, collector, camera);
        ci.cancel();
    }
}
