package com.ragon.vanillaadditions.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.level.block.BonemealSource;

public abstract class CropBase extends Block
        implements BonemealableBlock {

    protected CropBase(Properties properties) {
        super(properties);
    }

    /* ======================================================= */
    /* AGE                                                     */
    /* ======================================================= */

    protected abstract IntegerProperty ageProperty();

    protected abstract int maxAge();

    protected int age(BlockState state) {
        return state.getValue(ageProperty());
    }

    protected boolean canGrow(
            LevelReader level,
            BlockPos pos,
            BlockState state
    ) {
        return age(state) < maxAge();
    }

    /* ======================================================= */
    /* GROWTH                                                  */
    /* ======================================================= */

    protected void grow(
            ServerLevel level,
            BlockPos pos,
            BlockState state
    ) {
        if (canGrow(level, pos, state)) {

            level.setBlock(
                    pos,
                    state.setValue(
                            ageProperty(),
                            age(state) + 1
                    ),
                    UPDATE_ALL
            );
        }
    }

    @Override
    protected boolean isRandomlyTicking(BlockState state) {
        return age(state) < maxAge();
    }

    @Override
    protected void randomTick(
            BlockState state,
            ServerLevel level,
            BlockPos pos,
            RandomSource random
    ) {
        if (level.getMaxLocalRawBrightness(pos) >= 9
                && random.nextInt(5) == 0) {

            grow(level, pos, state);
        }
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
        BlockState soil = level.getBlockState(pos.below());
        if (soil.getBlock() instanceof FarmlandSlabBlock) return SlabCrops.canPlant(soil);
        return soil.is(Blocks.FARMLAND) || soil.is(net.minecraft.tags.BlockTags.SUPPORTS_CROPS);
    }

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
        if (!canSurvive(state, level, pos)) {
            return Blocks.AIR.defaultBlockState();
        }

        return super.updateShape(
                state,
                level,
                ticks,
                pos,
                direction,
                neighborPos,
                neighborState,
                random
        );
    }

    /* ======================================================= */
    /* BONEMEAL                                                */
    /* ======================================================= */

    @Override
    public boolean isValidBonemealTarget(
            LevelReader level,
            BlockPos pos,
            BlockState state,
            BonemealSource source
    ) {
        return canGrow(level, pos, state);
    }

    @Override
    public boolean isBonemealSuccess(
            Level level,
            RandomSource random,
            BlockPos pos,
            BlockState state,
            BonemealSource source
    ) {
        return true;
    }

    @Override
    public void performBonemeal(
            ServerLevel level,
            RandomSource random,
            BlockPos pos,
            BlockState state,
            BonemealSource source
    ) {
        grow(level, pos, state);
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
        return Block.box(
                2, 0, 2,
                14,
                Math.min(16, 3 + 2 * age(state)),
                14
        );
    }

    /* ======================================================= */
    /* ITEM DROPS                                              */
    /* ======================================================= */

    protected static void drop(
            ServerLevel level,
            BlockPos pos,
            Item item,
            int count
    ) {
        if (count > 0) {
            Block.popResource(
                    level,
                    pos,
                    new ItemStack(item, count)
            );
        }
    }
}

