package com.ragon.vanillaadditions.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.*;
import net.minecraft.world.level.block.state.properties.*;

public final class RailCrossingBlock extends BaseRailBlock {

    public static final EnumProperty<RailShape> SHAPE =
            EnumProperty.create(
                    "shape",
                    RailShape.class,
                    RailShape.NORTH_SOUTH,
                    RailShape.EAST_WEST
            );

    public static final BooleanProperty POWERED =
            BlockStateProperties.POWERED;

    public RailCrossingBlock(Properties p) {

        super(true, p);

        registerDefaultState(
                stateDefinition.any()
                        .setValue(SHAPE, RailShape.NORTH_SOUTH)
                        .setValue(POWERED, false)
                        .setValue(WATERLOGGED, false)
        );
    }

    @Override
    protected void createBlockStateDefinition(
            StateDefinition.Builder<Block, BlockState> builder
    ) {
        builder.add(SHAPE, POWERED, WATERLOGGED);
    }

    @Override
    public Property<RailShape> getShapeProperty() {
        return SHAPE;
    }

    @Override
    public boolean canMakeSlopes(
            BlockState state,
            BlockGetter level,
            BlockPos pos
    ) {
        return false;
    }

    @Override
    public boolean isValidRailShape(RailShape shape) {
        return shape == RailShape.NORTH_SOUTH
                || shape == RailShape.EAST_WEST;
    }

    private static RailShape flip(RailShape shape) {

        return shape == RailShape.NORTH_SOUTH
                ? RailShape.EAST_WEST
                : RailShape.NORTH_SOUTH;
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {

        BlockState state = super.getStateForPlacement(context);

        if (state == null) {
            return null;
        }

        boolean powered = context.getLevel()
                .hasNeighborSignal(context.getClickedPos());

        RailShape initial =
                context.getHorizontalDirection().getAxis()
                        == Direction.Axis.X
                        ? RailShape.EAST_WEST
                        : RailShape.NORTH_SOUTH;

        return state
                .setValue(POWERED, powered)
                .setValue(
                        SHAPE,
                        powered ? flip(initial) : initial
                );
    }

    @Override
    protected void updateState(
            BlockState state,
            Level level,
            BlockPos pos,
            Block neighbor
    ) {

        if (level.isClientSide()) {
            return;
        }

        boolean powered = level.hasNeighborSignal(pos);

        if (powered != state.getValue(POWERED)) {

            level.setBlock(
                    pos,
                    state.setValue(POWERED, powered)
                            .setValue(
                                    SHAPE,
                                    flip(state.getValue(SHAPE))
                            ),
                    Block.UPDATE_ALL
            );
        }
    }

    @Override
    protected BlockState rotate(
            BlockState state,
            Rotation rotation
    ) {

        return rotation == Rotation.CLOCKWISE_90
                || rotation == Rotation.COUNTERCLOCKWISE_90
                ? state.setValue(SHAPE, flip(state.getValue(SHAPE)))
                : state;
    }

    @Override
    protected BlockState mirror(
            BlockState state,
            Mirror mirror
    ) {
        return state;
    }

    @Override
    protected BlockState updateDir(
            Level level,
            BlockPos pos,
            BlockState state,
            boolean first
    ) {

        // Neighboring rails must not change the selected axis.
        return state;
    }
}