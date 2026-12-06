package com.ragon.vanillaadditions.block.custom;

import com.mojang.serialization.MapCodec;
import com.ragon.vanillaadditions.item.ModItems;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;

import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;

import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;

import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

import net.neoforged.neoforge.event.level.block.BreakBlockEvent;

public class CornCrop extends CropBase {

    public static final MapCodec<CornCrop> CODEC =
            simpleCodec(CornCrop::new);

    public static final IntegerProperty AGE =
            IntegerProperty.create("age", 0, 7);

    public static final EnumProperty<DoubleBlockHalf> HALF =
            BlockStateProperties.DOUBLE_BLOCK_HALF;

    public CornCrop(Properties properties) {
        super(properties);

        registerDefaultState(
                stateDefinition.any()
                        .setValue(AGE, 0)
                        .setValue(HALF, DoubleBlockHalf.LOWER)
        );
    }

    @Override
    public MapCodec<CornCrop> codec() {
        return CODEC;
    }

    @Override
    protected void createBlockStateDefinition(
            StateDefinition.Builder<Block, BlockState> builder
    ) {
        builder.add(AGE, HALF);
    }

    @Override
    protected IntegerProperty ageProperty() {
        return AGE;
    }

    @Override
    protected int maxAge() {
        return 7;
    }

    /* ======================================================= */
    /* HALF HELPERS                                            */
    /* ======================================================= */

    private static boolean isUpper(BlockState state) {

        return state.getValue(HALF)
                == DoubleBlockHalf.UPPER;
    }

    private static BlockPos getRootPos(
            BlockPos pos,
            BlockState state
    ) {
        return isUpper(state)
                ? pos.below()
                : pos;
    }

    private boolean isHalf(
            LevelReader level,
            BlockPos pos,
            DoubleBlockHalf half
    ) {
        BlockState state = level.getBlockState(pos);

        return state.is(this)
                && state.getValue(HALF) == half;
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

        /* Upper half */

        if (isUpper(state)) {

            BlockState below =
                    level.getBlockState(pos.below());

            return below.is(this)
                    && below.getValue(HALF)
                    == DoubleBlockHalf.LOWER
                    && below.getValue(AGE) >= 4;
        }

        /* Lower half requires farmland */

        if (!super.canSurvive(state, level, pos)) {
            return false;
        }

        /* Double-height stages require upper half */

        return age(state) < 4
                || isHalf(
                level,
                pos.above(),
                DoubleBlockHalf.UPPER
        );
    }

    /* ======================================================= */
    /* RANDOM TICKS                                            */
    /* ======================================================= */

    @Override
    protected boolean isRandomlyTicking(BlockState state) {

        return !isUpper(state)
                && age(state) < 7;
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

        BlockPos rootPos =
                getRootPos(pos, state);

        BlockState rootState =
                level.getBlockState(rootPos);

        if (!rootState.is(this)
                || isUpper(rootState)) {

            return false;
        }

        int currentAge = age(rootState);

        if (currentAge >= 7) {
            return false;
        }

        /* Single-height stages */

        if (currentAge < 3) {
            return true;
        }

        /* Transition from one to two blocks */

        if (currentAge == 3) {

            return !level.isOutsideBuildHeight(rootPos.above())
                    && level.isEmptyBlock(rootPos.above());
        }

        /* Already double-height */

        return isHalf(
                level,
                rootPos.above(),
                DoubleBlockHalf.UPPER
        );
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

        BlockPos rootPos =
                getRootPos(pos, state);

        BlockState rootState =
                level.getBlockState(rootPos);

        int nextAge = age(rootState) + 1;

        /* Single-height stages: 0 - 3 */

        if (nextAge < 4) {

            level.setBlock(
                    rootPos,
                    rootState.setValue(AGE, nextAge),
                    UPDATE_ALL
            );

            return;
        }

        /* Double-height stages: 4 - 7 */

        BlockState lowerState =
                rootState
                        .setValue(AGE, nextAge)
                        .setValue(
                                HALF,
                                DoubleBlockHalf.LOWER
                        );

        BlockState upperState =
                defaultBlockState()
                        .setValue(AGE, nextAge)
                        .setValue(
                                HALF,
                                DoubleBlockHalf.UPPER
                        );

        /*
         * Update lower half without immediately checking
         * for a missing upper half.
         */

        level.setBlock(
                rootPos,
                lowerState,
                UPDATE_CLIENTS | UPDATE_KNOWN_SHAPE
        );

        level.setBlock(
                rootPos.above(),
                upperState,
                UPDATE_ALL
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

        int currentAge = age(state);

        if (currentAge < 4) {

            return Block.box(
                    2, 0, 2,
                    14,
                    4 + currentAge * 3,
                    14
            );
        }

        if (isUpper(state)) {

            return Block.box(
                    2, 0, 2,
                    14,
                    7 + (currentAge - 4) * 3,
                    14
            );
        }

        return Block.box(
                2, 0, 2,
                14, 16, 14
        );
    }

    /* ======================================================= */
    /* HARVEST - BREAK BLOCK EVENT                             */
    /* ======================================================= */

    public static void onBreak(BreakBlockEvent event) {

        if (event.isCanceled()) {
            return;
        }

        if (event.getPlayer().isCreative()) {
            return;
        }

        if (!(event.getLevel() instanceof ServerLevel level)) {
            return;
        }

        BlockState brokenState = event.getState();

        if (!(brokenState.getBlock() instanceof CornCrop crop)) {
            return;
        }

        BlockPos rootPos =
                getRootPos(
                        event.getPos(),
                        brokenState
                );

        BlockState rootState =
                level.getBlockState(rootPos);

        if (!rootState.is(crop)) {
            return;
        }

        /* Only intercept mature corn */

        if (rootState.getValue(AGE) != 7) {
            return;
        }

        /* Cancel normal block destruction */

        event.setCanceled(true);
        event.setNotifyClient(true);

        /* Return lower half to AGE 3 */

        level.setBlock(
                rootPos,
                rootState
                        .setValue(AGE, 3)
                        .setValue(
                                HALF,
                                DoubleBlockHalf.LOWER
                        ),
                UPDATE_CLIENTS | UPDATE_KNOWN_SHAPE
        );

        /* Remove upper half */

        if (crop.isHalf(
                level,
                rootPos.above(),
                DoubleBlockHalf.UPPER
        )) {

            level.setBlock(
                    rootPos.above(),
                    Blocks.AIR.defaultBlockState(),
                    UPDATE_ALL
            );
        }

        /* Drop between 1 and 3 corn */

        int amount =
                1 + level.getRandom().nextInt(3);

        drop(
                level,
                rootPos,
                ModItems.CORN.get(),
                amount
        );
    }
}
