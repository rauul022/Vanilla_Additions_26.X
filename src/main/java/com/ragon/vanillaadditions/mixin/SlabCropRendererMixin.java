package com.ragon.vanillaadditions.mixin;

import com.ragon.vanillaadditions.block.custom.SlabCrops;
import net.minecraft.client.renderer.block.BlockAndTintGetter;
import net.minecraft.client.renderer.block.BlockQuadOutput;
import net.minecraft.client.renderer.block.ModelBlockRenderer;
import net.minecraft.client.renderer.block.dispatch.BlockStateModel;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(ModelBlockRenderer.class)
public abstract class SlabCropRendererMixin {
    // Los argumentos float originales son x, y, z. Conservar el resto de la transformación.
    @ModifyVariable(method = "tesselateBlock", at = @At("HEAD"), argsOnly = true, ordinal = 1)
    private float vanillaadditions$cropHeight(float value, BlockQuadOutput out, float x, float y, float z,
            BlockAndTintGetter level, BlockPos pos, BlockState state, BlockStateModel model, long seed) {
        return SlabCrops.lowered(level, pos, state) ? value - 0.5F : value;
    }
}
