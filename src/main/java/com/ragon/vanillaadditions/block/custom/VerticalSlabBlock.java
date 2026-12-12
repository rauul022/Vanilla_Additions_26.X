package com.ragon.vanillaadditions.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.SlabType;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

/** FACING is the occupied half, not the direction of its exposed inner face. */
public class VerticalSlabBlock extends SlabBlock {
    public static final EnumProperty<Direction> FACING = BlockStateProperties.HORIZONTAL_FACING;

    private static final VoxelShape NORTH_SHAPE = Block.box(0, 0, 0, 16, 16, 8);
    private static final VoxelShape SOUTH_SHAPE = Block.box(0, 0, 8, 16, 16, 16);
    private static final VoxelShape WEST_SHAPE = Block.box(0, 0, 0, 8, 16, 16);
    private static final VoxelShape EAST_SHAPE = Block.box(8, 0, 0, 16, 16, 16);

    private final SlabBlock source;

    public VerticalSlabBlock(SlabBlock source, Properties properties) {
        super(properties);
        this.source = source;
        registerDefaultState(defaultBlockState()
                .setValue(TYPE, SlabType.BOTTOM)
                .setValue(FACING, Direction.NORTH)
                .setValue(WATERLOGGED, false));
    }

    public SlabBlock source() {
        return source;
    }

    @Override
    public MutableComponent getName() {
        return Component.translatable(
                "block.vanillaadditions.vertical_slab_format",
                source.getName()
        );
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(FACING);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        if (state.getValue(TYPE) == SlabType.DOUBLE) return Shapes.block();
        return switch (state.getValue(FACING)) {
            case NORTH -> NORTH_SHAPE;
            case SOUTH -> SOUTH_SHAPE;
            case WEST -> WEST_SHAPE;
            case EAST -> EAST_SHAPE;
            default -> NORTH_SHAPE;
        };
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockPos pos = context.getClickedPos();
        BlockState existing = context.getLevel().getBlockState(pos);

        if (existing.is(this)) {
            if (existing.getValue(TYPE) == SlabType.DOUBLE) return null;
            return existing.setValue(TYPE, SlabType.DOUBLE)
                    .setValue(FACING, Direction.NORTH)
                    .setValue(WATERLOGGED, false);
        }

        return defaultBlockState()
                .setValue(FACING, getPlacementHalf(context))
                .setValue(WATERLOGGED, context.getLevel().getFluidState(pos).getType() == Fluids.WATER);
    }

    private Direction getPlacementHalf(BlockPlaceContext context) {
        Direction face = context.getClickedFace();
        if (face.getAxis().isHorizontal()) return face.getOpposite();

        Vec3 hit = context.getClickLocation();
        BlockPos pos = context.getClickedPos();
        double x = hit.x - pos.getX() - 0.5;
        double z = hit.z - pos.getZ() - 0.5;

        if (Math.abs(x) < 1e-6 && Math.abs(z) < 1e-6) {
            return context.getHorizontalDirection().getOpposite();
        }
        if (Math.abs(x) > Math.abs(z)) return x < 0 ? Direction.WEST : Direction.EAST;
        return z < 0 ? Direction.NORTH : Direction.SOUTH;
    }

    @Override
    protected boolean canBeReplaced(BlockState state, BlockPlaceContext context) {
        if (state.getValue(TYPE) == SlabType.DOUBLE || !context.getItemInHand().is(asItem())) return false;
        if (!context.replacingClickedOnBlock()) return true;
        // Only the inward, exposed face can be clicked to merge the two halves.
        return context.getClickedFace() == state.getValue(FACING).getOpposite();
    }

    @Override
    protected BlockState rotate(BlockState state, Rotation rotation) {
        if (state.getValue(TYPE) == SlabType.DOUBLE) return state;
        return state.setValue(FACING, rotation.rotate(state.getValue(FACING)));
    }

    @Override
    protected BlockState mirror(BlockState state, Mirror mirror) {
        if (state.getValue(TYPE) == SlabType.DOUBLE) return state;
        return state.rotate(mirror.getRotation(state.getValue(FACING)));
    }

    // SlabBlock already implements waterlogging, fluid ticks and rejection of
    // water on double slabs. TYPE=TOP is retained for inherited state/loot
    // compatibility but is never produced by normal placement.
}
