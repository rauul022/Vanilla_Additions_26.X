package com.ragon.vanillaadditions.block.custom;

import com.ragon.vanillaadditions.block.ModTerrain.Soil;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.*;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.*;

public class TerrainSlabBlock extends SlabBlock {
    final Soil soil;
    private static final VoxelShape LOW = Block.column(16, 0, 7);
    private static final VoxelShape HIGH = Block.column(16, 8, 15);
    private static final VoxelShape FULL = Block.column(16, 0, 15);

    public TerrainSlabBlock(Soil soil, Properties props) {
        super(soil == Soil.DIRT ? props.randomTicks() : props);
        this.soil = soil;
    }

    static VoxelShape shortened(BlockState state) {
        return switch (state.getValue(TYPE)) {
            case TOP -> HIGH;
            case BOTTOM -> LOW;
            case DOUBLE -> FULL;
        };
    }

    @Override protected VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext ctx) {
        return soil == Soil.PATH ? shortened(state) : super.getShape(state, world, pos, ctx);
    }

    @Override protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        TerrainRules.spread(soil, state, level, pos, random);
    }

    @Override protected BlockState updateShape(BlockState state, LevelReader world, ScheduledTickAccess ticks,
            BlockPos pos, Direction dir, BlockPos neighbor, BlockState adjacent, RandomSource random) {
        if (soil == Soil.PATH && dir == Direction.UP && !Blocks.DIRT_PATH.defaultBlockState().canSurvive(world, pos))
            ticks.scheduleTick(pos, this, 1);
        return super.updateShape(state, world, ticks, pos, dir, neighbor, adjacent, random);
    }

    @Override protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (soil == Soil.PATH && !Blocks.DIRT_PATH.defaultBlockState().canSurvive(level, pos))
            TerrainRules.revert(state, level, pos);
    }
}
