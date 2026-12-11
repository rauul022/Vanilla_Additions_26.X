package com.ragon.vanillaadditions.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;

import com.ragon.vanillaadditions.block.entity.PedestalBlockEntity;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.phys.Vec3;

public class PedestalBlockEntityRenderer implements
        BlockEntityRenderer<PedestalBlockEntity, PedestalRenderState> {

    /* ======================================================= */
    /* RENDER PARAMETERS                                       */
    /* ======================================================= */

    private static final float ITEM_SCALE = 0.5f;

    private static final float ROTATION_SPEED = 1.0f;

    private static final float FLOAT_AMPLITUDE = 0.05f;

    private static final float FLOAT_SPEED = 0.08f;

    private static final double ITEM_HEIGHT = 1.5;

    private final ItemModelResolver itemModelResolver;

    /* ======================================================= */
    /* CONSTRUCTOR                                             */
    /* ======================================================= */

    public PedestalBlockEntityRenderer(
            BlockEntityRendererProvider.Context context) {

        this.itemModelResolver = context.itemModelResolver();
    }

    /* ======================================================= */
    /* CREATE RENDER STATE                                     */
    /* ======================================================= */

    @Override
    public PedestalRenderState createRenderState() {

        return new PedestalRenderState();
    }

    /* ======================================================= */
    /* EXTRACT RENDER STATE                                    */
    /* ======================================================= */

    @Override
    public void extractRenderState(
            PedestalBlockEntity blockEntity,
            PedestalRenderState state,
            float partialTick,
            Vec3 cameraPosition,
            ModelFeatureRenderer.CrumblingOverlay breakProgress) {

        BlockEntityRenderer.super.extractRenderState(
                blockEntity,
                state,
                partialTick,
                cameraPosition,
                breakProgress
        );

        /* ITEM MODEL */

        this.itemModelResolver.updateForTopItem(
                state.itemState,
                blockEntity.getItem(),
                ItemDisplayContext.FIXED,
                blockEntity.getLevel(),
                null,
                0
        );

        /* ANIMATION */

        double time = blockEntity.getLevel() == null
                ? 0
                : blockEntity.getLevel().getGameTime()
                + partialTick;

        state.rotation = (float)
                ((time * ROTATION_SPEED) % 360.0);

        state.floatingOffset = (float)
                Math.sin(time * FLOAT_SPEED)
                * FLOAT_AMPLITUDE;
    }

    /* ======================================================= */
    /* SUBMIT RENDER                                           */
    /* ======================================================= */

    @Override
    public void submit(
            PedestalRenderState state,
            PoseStack poseStack,
            SubmitNodeCollector collector,
            CameraRenderState camera) {

        if (state.itemState.isEmpty()) {
            return;
        }

        poseStack.pushPose();

        /* POSITION */

        poseStack.translate(
                0.5,
                ITEM_HEIGHT + state.floatingOffset,
                0.5
        );

        /* ROTATION */

        poseStack.rotateDegrees(
                Axis.YP,
                state.rotation
        );

        /* SCALE */

        poseStack.scale(
                ITEM_SCALE,
                ITEM_SCALE,
                ITEM_SCALE
        );

        /* RENDER ITEM */

        state.itemState.submit(
                poseStack,
                collector,
                state.lightCoords,
                OverlayTexture.NO_OVERLAY,
                0
        );

        poseStack.popPose();
    }
}
