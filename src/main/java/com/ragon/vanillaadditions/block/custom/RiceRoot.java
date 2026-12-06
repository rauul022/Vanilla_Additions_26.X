package com.ragon.vanillaadditions.block.custom;

import com.mojang.serialization.MapCodec;
import com.ragon.vanillaadditions.block.ModBlocks;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;

import net.minecraft.world.item.context.BlockPlaceContext;

import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;

import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;

import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class RiceRoot extends CropBase {

    public static final MapCodec<RiceRoot> CODEC =
            simpleCodec(RiceRoot::new);

    public static final IntegerProperty AGE =
            IntegerProperty.create("age", 0, 4);

    public RiceRoot(Properties properties) {
        super(properties);

        registerDefaultState(
                stateDefinition.any()
                        .setValue(AGE, 0)
        );
    }

    @Override
    public MapCodec<RiceRoot> codec() {
        return CODEC;
    }

    @Override
    protected void createBlockStateDefinition(
            StateDefinition.Builder<Block, BlockState> builder
    ) {
        builder.add(AGE);
    }

    @Override
    protected IntegerProperty ageProperty() {
        return AGE;
    }

    @Override
    protected int maxAge() {
        return 4;
    }

    /* ======================================================= */
    /* SURVIVAL                                                */
    /* ======================================================= */

    @Override
    protected boolean canSurvive(
            BlockState state,
            LevelReader level,
            BlockPos pos
    ) {

        BlockState soil =
                level.getBlockState(pos.below());

        return soil.is(BlockTags.DIRT)
                || soil.is(Blocks.MUD);
    }

    /* ======================================================= */
    /* PLACEMENT - WATER SOURCE ONLY                           */
    /* ======================================================= */

    @Override
    public BlockState getStateForPlacement(
            BlockPlaceContext context
    ) {

        BlockPos pos =
                context.getClickedPos();

        FluidState fluid =
                context.getLevel().getFluidState(pos);

        boolean validWater =
                fluid.is(FluidTags.WATER)
                        && fluid.isSource();

        if (!validWater) {
            return null;
        }

        if (!canSurvive(
                defaultBlockState(),
                context.getLevel(),
                pos
        )) {
            return null;
        }

        return defaultBlockState();
    }

    /* ======================================================= */
    /* WATER                                                   */
    /* ======================================================= */

    @Override
    protected FluidState getFluidState(BlockState state) {

        return Fluids.WATER.getSource(false);
    }

    /* ======================================================= */
    /* NEIGHBOR UPDATES                                        */
    /* ======================================================= */

    @Override
    protected BlockState updateShape(
            BlockState state,
            LevelReader level,
            ScheduledTickAccess ticks,
            BlockPos pos,
            Direction direction,
            BlockPos neighborPos,
            BlockState neighborState,
            RandomSource random
    ) {

        ticks.scheduleTick(
                pos,
                Fluids.WATER,
                Fluids.WATER.getTickDelay(level)
        );

        if (!canSurvive(state, level, pos)) {

            return Blocks.WATER.defaultBlockState();
        }

        return state;
    }

    /* ======================================================= */
    /* GROWTH CONDITIONS                                       */
    /* ======================================================= */

    @Override
    protected boolean canGrow(
            LevelReader level,
            BlockPos pos,
            BlockState state
    ) {

        /* Root is still growing */

        if (age(state) < 4) {
            return true;
        }

        BlockPos upperPos = pos.above();

        if (level.isOutsideBuildHeight(upperPos)) {
            return false;
        }

        BlockState upperState =
                level.getBlockState(upperPos);

        /* Can create new panicles */

        if (upperState.isAir()) {
            return true;
        }

        /* Can grow existing panicles */

        return upperState.is(ModBlocks.RICE_PANICLES.get())
                && upperState.getValue(RicePanicles.AGE) < 3;
    }

    /* ======================================================= */
    /* GROWTH                                                  */
    /* ======================================================= */

    @Override
    protected void grow(
            ServerLevel level,
            BlockPos pos,
            BlockState state
    ) {

        if (!canGrow(level, pos, state)) {
            return;
        }

        /* Root stages 0 - 4 */

        if (age(state) < 4) {

            super.grow(level, pos, state);

            return;
        }

        /* Root is now supporting */

        BlockPos upperPos =
                pos.above();

        BlockState upperState =
                level.getBlockState(upperPos);

        /* Create panicles */

        if (upperState.isAir()) {

            level.setBlock(
                    upperPos,
                    ModBlocks.RICE_PANICLES.get()
                            .defaultBlockState(),
                    UPDATE_ALL
            );

            return;
        }

        /* Grow existing panicles through root bonemeal */

        if (upperState.getBlock()
                instanceof RicePanicles panicles) {

            panicles.grow(
                    level,
                    upperPos,
                    upperState
            );
        }
    }

    /* ======================================================= */
    /* RANDOM TICKS                                            */
    /* ======================================================= */

    @Override
    protected boolean isRandomlyTicking(BlockState state) {

        /*
         * The mature root must continue ticking
         * to generate new panicles after harvesting.
         */

        return true;
    }

    @Override
    protected void randomTick(
            BlockState state,
            ServerLevel level,
            BlockPos pos,
            RandomSource random
    ) {

        /*
         * Existing panicles grow using their own random ticks.
         * The root only creates them.
         */

        if (age(state) == 4
                && !level.isEmptyBlock(pos.above())) {

            return;
        }

        super.randomTick(
                state,
                level,
                pos,
                random
        );
    }

    /* ======================================================= */
    /* SHAPE                                                   */
    /* ======================================================= */

    @Override
    protected VoxelShape getShape(
            BlockState state,
            BlockGetter level,
            BlockPos pos,
            CollisionContext context
    ) {

        int height = switch (age(state)) {
            case 0 -> 3;
            case 1 -> 6;
            case 2 -> 9;
            case 3 -> 12;
            default -> 16;
        };

        return Block.box(
                2, 0, 2,
                14, height, 14
        );
    }
}
