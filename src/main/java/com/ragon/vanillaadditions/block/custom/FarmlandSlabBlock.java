package com.ragon.vanillaadditions.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.*;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.SlabType;
import net.minecraft.world.level.gamerules.GameRules;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.shapes.*;
import static net.minecraft.world.level.block.FarmlandBlock.MOISTURE;

public final class FarmlandSlabBlock extends SlabBlock {
    public FarmlandSlabBlock(Properties props) {
        super(props.randomTicks());
        registerDefaultState(defaultBlockState().setValue(MOISTURE, 0));
    }

    @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(MOISTURE);
    }

    @Override protected VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext ctx) {
        return TerrainSlabBlock.shortened(state);
    }

    public static BlockState hydrate(BlockState state) {
        if (state.getValue(TYPE) == SlabType.DOUBLE)
            return Blocks.FARMLAND.defaultBlockState().setValue(MOISTURE, state.getValue(MOISTURE));
        return state.getValue(TYPE) == SlabType.TOP && state.getValue(WATERLOGGED)
                ? state.setValue(MOISTURE, 7) : state;
    }

    @Override public BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockState result = super.getStateForPlacement(context);
        return result == null ? null : hydrate(result);
    }

    @Override public boolean placeLiquid(LevelAccessor world, BlockPos pos, BlockState state, FluidState fluid) {
        if (!super.placeLiquid(world, pos, state, fluid)) return false;
        if (world instanceof ServerLevel server) {
            BlockState now = server.getBlockState(pos);
            if (now.is(this)) {
                if (now.getValue(TYPE) == SlabType.BOTTOM) removeFloodedCrop(server, pos);
                else server.setBlock(pos, hydrate(now), Block.UPDATE_CLIENTS);
            }
        }
        return true;
    }

    private static void removeFloodedCrop(ServerLevel level, BlockPos pos) {
        BlockState plant = level.getBlockState(pos.above());
        if (plant.is(BlockTags.CROPS) || plant.getBlock() instanceof CropBlock)
            level.destroyBlock(pos.above(), true);
    }

    @Override protected BlockState updateShape(BlockState state, LevelReader world, ScheduledTickAccess ticks,
            BlockPos pos, Direction dir, BlockPos neighbor, BlockState adjacent, RandomSource random) {
        if (dir == Direction.UP) ticks.scheduleTick(pos, this, 1);
        return super.updateShape(state, world, ticks, pos, dir, neighbor, adjacent, random);
    }

    @Override protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (state.getValue(TYPE) == SlabType.BOTTOM && state.getValue(WATERLOGGED))
            removeFloodedCrop(level, pos);
        if (!Blocks.FARMLAND.defaultBlockState().canSurvive(level, pos)) TerrainRules.revert(state, level, pos);
    }

    @Override protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (state.getValue(TYPE) == SlabType.BOTTOM && state.getValue(WATERLOGGED)) {
            removeFloodedCrop(level, pos);
            if (state.getValue(MOISTURE) != 0) level.setBlock(pos, state.setValue(MOISTURE, 0), Block.UPDATE_CLIENTS);
            return;
        }
        boolean wet = state.getValue(WATERLOGGED) || level.isRainingAt(pos.above())
                || level.findBlocksIn(pos.offset(-4, 0, -4), pos.offset(4, 1, 4))
                   .filterState(s -> s.getFluidState().is(FluidTags.WATER)).anyMatched();
        int old = state.getValue(MOISTURE);
        int next = wet ? 7 : Math.max(0, old - 1);
        if (old != next) level.setBlock(pos, state.setValue(MOISTURE, next), Block.UPDATE_CLIENTS);
        else if (!wet && old == 0 && !level.getBlockState(pos.above()).is(BlockTags.MAINTAINS_FARMLAND))
            TerrainRules.revert(state, level, pos);
    }

    @Override public void fallOn(Level world, BlockState state, BlockPos pos, Entity entity, double distance) {
        if (world instanceof ServerLevel server && entity instanceof LivingEntity
                && world.getRandom().nextFloat() < distance - 0.5
                && entity.getBbWidth() * entity.getBbWidth() * entity.getBbHeight() > 0.512
                && (entity instanceof Player player ? server.mayInteract(player, pos)
                    : server.getGameRules().get(GameRules.MOB_GRIEFING))) {
            TerrainRules.revert(state, server, pos);
        }
        super.fallOn(world, state, pos, entity, distance);
    }
}
