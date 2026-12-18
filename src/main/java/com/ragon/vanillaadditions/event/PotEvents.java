package com.ragon.vanillaadditions.event;

import net.minecraft.core.*;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.level.*;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

import com.ragon.vanillaadditions.recipe.PotDyeRecipe;

import static com.ragon.vanillaadditions.event.ItemInteractionHelper.*;

public final class PotEvents {
    public static void interactBlock(PlayerInteractEvent.RightClickBlock e){
        Player p=e.getEntity();Level l=e.getLevel();BlockPos pos=e.getPos();BlockState state=l.getBlockState(pos);ItemStack stack=e.getItemStack();
        if(state.is(Blocks.WATER_CAULDRON)){
            Item target=PotDyeRecipe.flower(stack.getItem())&&stack.getItem()!=Items.FLOWER_POT?Items.FLOWER_POT:PotDyeRecipe.decorated(stack.getItem())&&stack.getItem()!=Items.DECORATED_POT?Items.DECORATED_POT:null;
            if(target!=null){if(!l.isClientSide()){exchange(p,e.getHand(),stack,stack.transmuteCopy(target,1));LayeredCauldronBlock.lowerFillLevel(state,l,pos);}accept(e);return;}
        }
    }
}
