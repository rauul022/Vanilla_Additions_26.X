package com.ragon.vanillaadditions.mixin;

import com.ragon.vanillaadditions.block.custom.CopperRailBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.vehicle.minecart.*;
import net.minecraft.world.level.block.BaseRailBlock;
import net.minecraft.world.level.block.state.BlockState;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({
        OldMinecartBehavior.class,
        NewMinecartBehavior.class
})
public abstract class MinecartSpeedMixin {

    @Unique
    private static final double DECELERATION = 0.08;

    @Unique
    private boolean vanillaadditions$wasOnCopper = false;

    @Unique
    private double vanillaadditions$speedLimit = 0.0;

    @Unique
    private long vanillaadditions$lastUpdate = Long.MIN_VALUE;

    @Inject(
            method = "getMaxSpeed",
            at = @At("RETURN"),
            cancellable = true,
            require = 1
    )
    private void vanillaadditions$maxSpeed(
            ServerLevel level,
            CallbackInfoReturnable<Double> cir
    ) {

        AbstractMinecart cart =
                ((MinecartBehaviorAccess) this)
                        .vanillaadditions$cart();

        BlockPos pos = cart.getCurrentBlockPosOrRailBelow();
        BlockState state = level.getBlockState(pos);

        double vanillaLimit = cir.getReturnValue();

        // Reset custom behavior outside rails
        if (!(state.getBlock() instanceof BaseRailBlock)) {
            vanillaadditions$wasOnCopper = false;
            vanillaadditions$speedLimit = 0.0;
            return;
        }

        boolean copper =
                state.getBlock() instanceof CopperRailBlock;

        if (!copper && !vanillaadditions$wasOnCopper) {
            return;
        }

        double target = copper
                ? ((CopperRailBlock) state.getBlock()).speedPerTick()
                : vanillaLimit;

        if (cart.isInWater() && copper) {
            target *= 0.5;
        }

        double currentSpeed =
                cart.getDeltaMovement().horizontalDistance();

        if (!vanillaadditions$wasOnCopper) {
            vanillaadditions$speedLimit = target;
            vanillaadditions$wasOnCopper = true;
        }

        long tick = level.getGameTime();

        if (target >= vanillaadditions$speedLimit) {

            vanillaadditions$speedLimit = target;

        } else if (tick != vanillaadditions$lastUpdate) {

            double currentLimit = Math.min(
                    vanillaadditions$speedLimit,
                    Math.max(target, currentSpeed)
            );

            vanillaadditions$speedLimit = Math.max(
                    target,
                    currentLimit - DECELERATION
            );
        }

        vanillaadditions$lastUpdate = tick;

        cir.setReturnValue(vanillaadditions$speedLimit);

        // Restore vanilla behavior once transition finishes
        if (!copper
                && vanillaadditions$speedLimit <= vanillaLimit) {

            vanillaadditions$wasOnCopper = false;
            vanillaadditions$speedLimit = 0.0;
        }
    }
}