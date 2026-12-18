package com.ragon.vanillaadditions.mixin;
import com.ragon.vanillaadditions.block.custom.CopperRailBlock;
import com.ragon.vanillaadditions.block.custom.RailCrossingBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.vehicle.minecart.*;
import net.minecraft.world.level.block.BaseRailBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.RailShape;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
@Mixin({OldMinecartBehavior.class,NewMinecartBehavior.class}) public abstract class MinecartSpeedMixin {
    @Inject(method="getMaxSpeed",at=@At("RETURN"),cancellable=true,require=0)
    private void vanillaadditions$maxSpeed(ServerLevel level,CallbackInfoReturnable<Double> cir){
        var cart=((MinecartBehaviorAccess)this).vanillaadditions$cart();BlockPos pos=cart.blockPosition();BlockState s=level.getBlockState(pos);if(!(s.getBlock() instanceof BaseRailBlock))s=level.getBlockState(pos.below());
        if(!(s.getBlock() instanceof BaseRailBlock))return;
        double target=s.getBlock() instanceof CopperRailBlock rail?rail.speedPerTick():cir.getReturnValue();double current=cart.getDeltaMovement().horizontalDistance();
        if(s.getBlock() instanceof RailCrossingBlock){var v=cart.getDeltaMovement();boolean northSouth=s.getValue(RailCrossingBlock.SHAPE)==RailShape.NORTH_SOUTH;if(northSouth?Math.abs(v.x)>Math.abs(v.z):Math.abs(v.z)>Math.abs(v.x)){cart.setDeltaMovement(0,v.y,0);cir.setReturnValue(0.0);return;}}
        cir.setReturnValue(Math.max(target,current-.08));
    }
}
