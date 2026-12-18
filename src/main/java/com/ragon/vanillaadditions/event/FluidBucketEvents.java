package com.ragon.vanillaadditions.event;

import net.minecraft.core.*;
import net.minecraft.sounds.*;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.level.*;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

import com.ragon.vanillaadditions.block.ModBlocks;
import com.ragon.vanillaadditions.item.ModItems;
import com.ragon.vanillaadditions.fluid.ModFluids;
import static com.ragon.vanillaadditions.event.ItemInteractionHelper.*;

public final class FluidBucketEvents {
    public static void interactBlock(PlayerInteractEvent.RightClickBlock e){
        Player p=e.getEntity();Level l=e.getLevel();BlockPos pos=e.getPos();BlockState state=l.getBlockState(pos);ItemStack stack=e.getItemStack();
        if(p.isShiftKeyDown()&&(stack.is(Items.MILK_BUCKET)||stack.is(ModItems.CHOCOLATE_BUCKET.get()))){
            BlockPos target=state.canBeReplaced()?pos:pos.relative(e.getFace());
            if(!l.getBlockState(target).canBeReplaced()||!p.mayUseItemAt(target,e.getFace(),stack)||!l.mayInteract(p,target))return;
            if(!l.isClientSide()){Block fluid=(stack.is(Items.MILK_BUCKET) ? ModBlocks.MILK.get() : ModBlocks.CHOCOLATE.get());if(l.setBlock(target,fluid.defaultBlockState(),Block.UPDATE_ALL)){
                if(!p.getAbilities().instabuild)p.setItemInHand(e.getHand(),new ItemStack(Items.BUCKET));l.playSound(null,target,SoundEvents.BUCKET_EMPTY,SoundSource.BLOCKS,1,1);
            }}accept(e);
        }
    }

}
