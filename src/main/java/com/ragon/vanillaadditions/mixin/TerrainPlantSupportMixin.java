package com.ragon.vanillaadditions.mixin;

import com.ragon.vanillaadditions.block.custom.FarmlandSlabBlock;
import com.ragon.vanillaadditions.block.custom.TerrainSlabBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.VegetationBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.SlabType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(VegetationBlock.class)
public abstract class TerrainPlantSupportMixin {
    // Las etiquetas de soporte no pueden distinguir las dos alturas.
    @Inject(method = "canSurvive", at = @At("HEAD"), cancellable = true)
    private void vanillaadditions$checkSurface(BlockState plant, LevelReader world, BlockPos pos,
                                                CallbackInfoReturnable<Boolean> result) {
        BlockState below = world.getBlockState(pos.below());
        if ((below.getBlock() instanceof FarmlandSlabBlock && below.getValue(SlabBlock.TYPE) != SlabType.TOP)
                || (below.getBlock() instanceof TerrainSlabBlock && below.getValue(SlabBlock.TYPE) == SlabType.BOTTOM)) {
            result.setReturnValue(false);
        }
    }
}
