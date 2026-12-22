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

public class TerrainStairBlock extends StairBlock {
    final Soil soil;

    public TerrainStairBlock(Soil soil, Properties props) {
        super(soil.base.defaultBlockState(), soil == Soil.DIRT ? props.randomTicks() : props);
        this.soil = soil;
    }



    // Rebaja ambas pisadas del camino un píxel y conserva las esquinas vanilla.
    private static final java.util.Map<VoxelShape, VoxelShape> PATH_SHAPES = new java.util.concurrent.ConcurrentHashMap<>();
    @Override protected VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext ctx) {
        VoxelShape shape = super.getShape(state, world, pos, ctx);
        if (soil != Soil.PATH) return shape;
        return PATH_SHAPES.computeIfAbsent(shape, original -> {
            VoxelShape result = Shapes.empty();
            for (var b : original.toAabbs()) {
                result = Shapes.or(result, Shapes.box(b.minX, Math.max(0, b.minY - 0.0625),
                        b.minZ, b.maxX, b.maxY - 0.0625, b.maxZ));
            }
            return result.optimize();
        });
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
