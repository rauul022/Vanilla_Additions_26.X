package com.ragon.vanillaadditions.block.custom;

import com.ragon.vanillaadditions.item.ModItems;
import com.ragon.vanillaadditions.food.ModFoods;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.Prediction;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.*;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.*;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.*;

public final class TurkeyBlock extends HorizontalDirectionalBlock {
    public static final IntegerProperty BITES=IntegerProperty.create("bites",0,4);
    private final boolean cooked;
    public TurkeyBlock(boolean cooked,Properties p){super(p);this.cooked=cooked;registerDefaultState(stateDefinition.any().setValue(FACING,Direction.NORTH).setValue(BITES,0));}
    @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block,BlockState> b){b.add(FACING,BITES);}
    @Override public BlockState getStateForPlacement(BlockPlaceContext c){return defaultBlockState().setValue(FACING,c.getHorizontalDirection().getOpposite());}
    @Override protected BlockState rotate(BlockState s,Rotation r){return s.setValue(FACING,r.rotate(s.getValue(FACING)));}
    @Override protected BlockState mirror(BlockState s,Mirror m){return s.rotate(m.getRotation(s.getValue(FACING)));}
    @Override protected VoxelShape getShape(BlockState s,BlockGetter l,BlockPos p,CollisionContext c){return Block.box(2,0,2,14,Math.max(3,10-s.getValue(BITES)),14);}
    @Override protected InteractionResult useWithoutItem(BlockState s,Level l,BlockPos p,Player player,BlockHitResult h){
        boolean extract=player.isShiftKeyDown();if(!extract&&!player.canEat(false))return InteractionResult.PASS;
        if(!l.isClientSide()){
            if (extract) {
                ItemStack piece = new ItemStack(
                        cooked
                                ? ModItems.COOKED_TURKEY_PIECE.get()
                                : ModItems.RAW_TURKEY_PIECE.get()
                );

                if (!player.addItem(piece)) {
                    player.drop(piece, false, Prediction.SERVER_ONLY);
                }
            }
            else {
                player.getFoodData().eat(
                        cooked ? 6 : 2,
                        cooked ? 0.6f : 0.3f
                );

                if (!cooked && l.getRandom().nextFloat() < ModFoods.RAW_TURKEY_HUNGER_CHANCE) {
                    player.addEffect(
                            new MobEffectInstance(MobEffects.HUNGER, 600)
                    );
                }
            }
            int b=s.getValue(BITES);if(b==4)l.removeBlock(p,false);else l.setBlock(p,s.setValue(BITES,b+1),Block.UPDATE_ALL);
        }return InteractionResult.SUCCESS;
    }
}
