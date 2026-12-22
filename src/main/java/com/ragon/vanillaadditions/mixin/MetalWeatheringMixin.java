package com.ragon.vanillaadditions.mixin;

import com.ragon.vanillaadditions.event.MetalWeathering;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockBehaviour.BlockStateBase.class)
public abstract class MetalWeatheringMixin {
    @Inject(method = "isRandomlyTicking", at = @At("RETURN"), cancellable = true)
    private void va$weatherable(CallbackInfoReturnable<Boolean> ci) {
        if (!ci.getReturnValue() && MetalWeathering.ticks((BlockState)(Object)this)) ci.setReturnValue(true);
    }

    @Inject(method = "randomTick", at = @At("HEAD"))
    private void va$weather(ServerLevel level, BlockPos pos, RandomSource random, CallbackInfo ci) {
        MetalWeathering.tick(level, pos, (BlockState)(Object)this, random);
    }
}
