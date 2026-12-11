package com.ragon.vanillaadditions.item.custom;

import com.ragon.vanillaadditions.block.ModBlocks;
import com.ragon.vanillaadditions.block.custom.ButterLayerBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.MultifaceBlock;
import net.minecraft.world.level.block.state.BlockState;

public class ButterItem extends Item {
    public ButterItem(Properties properties) { super(properties); }
    @Override public InteractionResult useOn(UseOnContext c) {
        Level l=c.getLevel(); Player player=c.getPlayer();
        if (player==null || !player.mayBuild()) return InteractionResult.PASS;
        BlockPos clicked=c.getClickedPos(); Direction outward=c.getClickedFace();
        // A click on a coating itself is not a request to add a second layer over it.
        if (l.getBlockState(clicked).is(ModBlocks.BUTTER_LAYER.get())) return InteractionResult.PASS;
        BlockPos p=clicked.relative(outward); Direction support=outward.getOpposite();
        if (!l.isInWorldBounds(p) || !l.mayInteract(player,clicked) || !l.mayInteract(player,p)
                || !player.mayUseItemAt(p,outward,c.getItemInHand()) || !MultifaceBlock.canAttachTo(l,p,support)) return InteractionResult.FAIL;
        BlockState old=l.getBlockState(p);
        if (!old.isAir() && !old.is(ModBlocks.BUTTER_LAYER.get())) return InteractionResult.FAIL;
        BlockState next=old.isAir() ? ModBlocks.BUTTER_LAYER.get().defaultBlockState() : old;
        if (ButterLayerBlock.hasFace(next,support)) return InteractionResult.FAIL;
        next=next.setValue(MultifaceBlock.getFaceProperty(support),true);
        if (!next.canSurvive(l,p)) return InteractionResult.FAIL;
        if (!l.isClientSide()) {
            if (!l.setBlock(p,next,Block.UPDATE_ALL)) return InteractionResult.FAIL;
            if (!player.isCreative()) c.getItemInHand().shrink(1);
            next.getSounds(l, p, player)
                    .placeSound()
                    .ifPresent(sound -> l.playSound(
                            null,
                            p,
                            sound,
                            SoundSource.BLOCKS,
                            0.65f,
                            1.3f
                    ));
        }
        return InteractionResult.SUCCESS;
    }
}
