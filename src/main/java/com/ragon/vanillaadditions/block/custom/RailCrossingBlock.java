package com.ragon.vanillaadditions.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.*;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.*;
import net.minecraft.world.level.block.state.properties.*;
public final class RailCrossingBlock extends BaseRailBlock {
    public static final EnumProperty<RailShape> SHAPE=EnumProperty.create("shape",RailShape.class,RailShape.NORTH_SOUTH,RailShape.EAST_WEST);
    public static final BooleanProperty POWERED=BlockStateProperties.POWERED;
    public RailCrossingBlock(Properties p){super(true,p);registerDefaultState(stateDefinition.any().setValue(SHAPE,RailShape.NORTH_SOUTH).setValue(POWERED,false).setValue(WATERLOGGED,false));}
    @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block,BlockState> b){b.add(SHAPE,POWERED,WATERLOGGED);}
    @Override public Property<RailShape> getShapeProperty(){return SHAPE;}
    public boolean canMakeSlopes(BlockState s,BlockGetter l,BlockPos p){return false;}
    private static RailShape flip(RailShape s){return s==RailShape.NORTH_SOUTH?RailShape.EAST_WEST:RailShape.NORTH_SOUTH;}
    @Override public BlockState getStateForPlacement(BlockPlaceContext c){var s=super.getStateForPlacement(c);if(s==null)return null;boolean powered=c.getLevel().hasNeighborSignal(c.getClickedPos());return s.setValue(POWERED,powered).setValue(SHAPE,powered?flip(s.getValue(SHAPE)):s.getValue(SHAPE));}
    @Override protected void updateState(BlockState s,Level l,BlockPos p,Block neighbor){boolean powered=l.hasNeighborSignal(p);if(powered!=s.getValue(POWERED))l.setBlock(p,s.setValue(POWERED,powered).setValue(SHAPE,flip(s.getValue(SHAPE))),Block.UPDATE_ALL);}
    @Override protected BlockState rotate(BlockState s,Rotation r){return r==Rotation.CLOCKWISE_90||r==Rotation.COUNTERCLOCKWISE_90?s.setValue(SHAPE,flip(s.getValue(SHAPE))):s;}
    @Override protected BlockState updateDir(Level l,BlockPos p,BlockState s,boolean first){return s;}
}
