package com.ragon.vanillaadditions.mixin;

import com.ragon.vanillaadditions.block.custom.*;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.VegetationBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.SlabType;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockBehaviour.BlockStateBase.class)
public abstract class TerrainPlantSupportMixin {
    // Solo se vetan posiciones imposibles. Cada cultivo mantiene sus reglas de luz y suelo.
    @Inject(method = "canSurvive", at = @At("HEAD"), cancellable = true)
    private void vanillaadditions$surface(LevelReader level, BlockPos pos,
                                          CallbackInfoReturnable<Boolean> result) {
        BlockState plant = (BlockState)(Object)this;
        if (!(plant.getBlock() instanceof VegetationBlock) && !SlabCrops.isCrop(plant)) return;
        BlockState below = level.getBlockState(pos.below());
        if (below.getBlock() instanceof FarmlandSlabBlock && !SlabCrops.canPlant(below)
                || below.getBlock() instanceof TerrainSlabBlock && below.getValue(SlabBlock.TYPE) == SlabType.BOTTOM)
            result.setReturnValue(false);
    }

    @Inject(method = "getShape(Lnet/minecraft/world/level/BlockGetter;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/phys/shapes/CollisionContext;)Lnet/minecraft/world/phys/shapes/VoxelShape;",
            at = @At("RETURN"), cancellable = true)
    private void vanillaadditions$outline(BlockGetter level, BlockPos pos, CollisionContext ctx,
                                         CallbackInfoReturnable<VoxelShape> result) {
        if (SlabCrops.lowered(level, pos, (BlockState)(Object)this))
            result.setReturnValue(result.getReturnValue().move(0, -0.5, 0));
    }
}
