package com.ragon.vanillaadditions.block.custom;

import com.mojang.serialization.MapCodec;
import com.ragon.vanillaadditions.item.custom.ChalkStickItem;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public class ChalkMarkBlock extends Block {

    public static final MapCodec<ChalkMarkBlock> CODEC =
            simpleCodec(ChalkMarkBlock::new);

    public static final EnumProperty<ChalkPattern> PATTERN =
            EnumProperty.create(
                    "pattern",
                    ChalkPattern.class
            );

    public static final EnumProperty<Direction> FACING =
            EnumProperty.create(
                    "facing",
                    Direction.class
            );

    /* ======================================================= */
    /* SHAPES                                                  */
    /* ======================================================= */

    private static final double THICKNESS = 1.0 / 16.0;

    private static final VoxelShape FLOOR_SHAPE =
            Shapes.box(0, 0, 0, 1, THICKNESS, 1);

    private static final VoxelShape NORTH_SHAPE =
            Shapes.box(0, 0, 1 - THICKNESS, 1, 1, 1);

    private static final VoxelShape SOUTH_SHAPE =
            Shapes.box(0, 0, 0, 1, 1, THICKNESS);

    private static final VoxelShape EAST_SHAPE =
            Shapes.box(0, 0, 0, THICKNESS, 1, 1);

    private static final VoxelShape WEST_SHAPE =
            Shapes.box(1 - THICKNESS, 0, 0, 1, 1, 1);

    private static final VoxelShape CEILING_SHAPE =
            Shapes.box(0, 1 - THICKNESS, 0,1, 1, 1);

    public ChalkMarkBlock(Properties properties) {
        super(properties);

        registerDefaultState(
                stateDefinition.any()
                        .setValue(PATTERN, ChalkPattern.DOT)
                        .setValue(FACING, Direction.UP)
        );
    }

    @Override
    protected MapCodec<ChalkMarkBlock> codec() {
        return CODEC;
    }

    @Override
    protected void createBlockStateDefinition(
            StateDefinition.Builder<Block, BlockState> builder
    ) {
        builder.add(PATTERN, FACING);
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
        return switch (state.getValue(FACING)) {
            case DOWN -> CEILING_SHAPE;
            case NORTH -> NORTH_SHAPE;
            case SOUTH -> SOUTH_SHAPE;
            case EAST -> EAST_SHAPE;
            case WEST -> WEST_SHAPE;
            case UP -> FLOOR_SHAPE;
        };
    }

    /* ======================================================= */
    /* SUPPORT                                                 */
    /* ======================================================= */

    @Override
    protected boolean canSurvive(
            BlockState state,
            LevelReader level,
            BlockPos pos
    ) {
        Direction facing = state.getValue(FACING);

        BlockPos supportPos =
                pos.relative(facing.getOpposite());

        return level.getBlockState(supportPos)
                .isFaceSturdy(level, supportPos, facing);
    }

    @Override
    protected BlockState updateShape(
            BlockState state,
            LevelReader level,
            ScheduledTickAccess ticks,
            BlockPos pos,
            Direction directionToNeighbour,
            BlockPos neighbourPos,
            BlockState neighbourState,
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
                directionToNeighbour,
                neighbourPos,
                neighbourState,
                random
        );
    }

    /* ======================================================= */
    /* PATTERN CYCLING                                         */
    /* ======================================================= */

    public InteractionResult cyclePattern(
            BlockState state,
            Level level,
            BlockPos pos,
            Player player,
            boolean backwards
    ) {
        if (!player.mayBuild()
                || !level.mayInteract(player, pos)) {
            return InteractionResult.FAIL;
        }

        if (!level.isClientSide()) {

            ChalkPattern current = state.getValue(PATTERN);

            ChalkPattern next = backwards
                    ? current.previous()
                    : current.next();

            level.setBlock(
                    pos,
                    state.setValue(PATTERN, next),
                    Block.UPDATE_ALL
            );
        }

        return InteractionResult.SUCCESS;
    }

    /* ======================================================= */
    /* RIGHT CLICK WITH ITEM                                   */
    /* ======================================================= */

    @Override
    protected InteractionResult useItemOn(
            ItemStack stack,
            BlockState state,
            Level level,
            BlockPos pos,
            Player player,
            InteractionHand hand,
            BlockHitResult hitResult
    ) {

        // Check if the player is holding a chalk stick
        if (stack.getItem() instanceof ChalkStickItem chalk) {

            // Check if the chalk stick has the same color
            if (chalk.getChalkMarkBlock() == this) {

                return cyclePattern(
                        state,
                        level,
                        pos,
                        player,
                        player.isShiftKeyDown()
                );
            }

            // Different chalk color
            return InteractionResult.FAIL;
        }

        // Any other item cannot modify the pattern
        return InteractionResult.PASS;
    }

    /* ======================================================= */
    /* RIGHT CLICK WITHOUT ITEM                                */
    /* ======================================================= */

    @Override
    protected InteractionResult useWithoutItem(
            BlockState state,
            Level level,
            BlockPos pos,
            Player player,
            BlockHitResult hitResult
    ) {
        return InteractionResult.PASS;
    }
}