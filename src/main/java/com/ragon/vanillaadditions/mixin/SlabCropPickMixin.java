package com.ragon.vanillaadditions.mixin;

import com.ragon.vanillaadditions.block.custom.SlabCrops;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Entity.class)
public abstract class SlabCropPickMixin {
    // Al apuntar de lado, la parte visible puede ocupar la celda inferior.
    // Examinar únicamente el tramo libre hasta el primer impacto de Minecraft.
    @Inject(method = "pick(DFZ)Lnet/minecraft/world/phys/HitResult;", at = @At("RETURN"), cancellable = true)
    private void vanillaadditions$pickCrop(double reach, float partialTick, boolean fluids,
                                         CallbackInfoReturnable<HitResult> result) {
        Entity viewer = (Entity)(Object)this;
        if (fluids || reach > 64 || !viewer.level().isClientSide()) return;
        var start = viewer.getEyePosition(partialTick);
        var end = result.getReturnValue().getLocation();
        BlockHitResult crop = BlockGetter.traverseBlocks(start, end, viewer, (entity, cell) -> {
            var level = entity.level();
            var here = level.getBlockState(cell);
            if (!SlabCrops.low(here) && !SlabCrops.lowered(level, cell, here)) return null;
            var above = cell.above().immutable();
            var plant = level.getBlockState(above);
            if (!SlabCrops.lowered(level, above, plant)) return null;
            return plant.getShape(level, above, CollisionContext.of(entity)).clip(start, end, above);
        }, entity -> null);
        if (crop != null) result.setReturnValue(crop);
    }
}
