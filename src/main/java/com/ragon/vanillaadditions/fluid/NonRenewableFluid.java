package com.ragon.vanillaadditions.fluid;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.material.*;
import net.neoforged.neoforge.fluids.BaseFlowingFluid;
import java.util.function.Supplier;

public final class NonRenewableFluid extends BaseFlowingFluid {
        private final int distance,delay;
        public NonRenewableFluid(Fluid.Properties p,Supplier<? extends LiquidBlock> b,int distance,int delay){super(p,b);this.distance=distance;this.delay=delay;}
        @Override protected int getSlopeFindDistance(LevelReader l){return distance;}
        @Override protected int getDropOff(LevelReader l){return distance==4?2:1;}
        @Override public int getTickDelay(LevelReader l){return delay;}
        @Override public boolean canConvertToSource(FluidState s,ServerLevel l,BlockPos p){return false;}
    }
