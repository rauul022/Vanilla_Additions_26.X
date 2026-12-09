package com.ragon.vanillaadditions.block.custom;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.CakeBlock;
import net.minecraft.world.level.block.CandleBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

public class ChocolateCakeBlock extends CakeBlock {
    public static final MapCodec<CakeBlock> CHOCOLATE_CODEC = simpleCodec(ChocolateCakeBlock::new);
    public ChocolateCakeBlock(Properties properties) { super(properties); }
    @Override public MapCodec<CakeBlock> codec() { return CHOCOLATE_CODEC; }
    @Override protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level,
            BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        // Do not turn chocolate cake into vanilla candle cake.
        if (stack.getItem() instanceof BlockItem item && item.getBlock() instanceof CandleBlock) return InteractionResult.FAIL;
        return super.useItemOn(stack,state,level,pos,player,hand,hit);
    }
}
