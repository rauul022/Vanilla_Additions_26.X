package com.ragon.vanillaadditions.event;

import net.minecraft.core.*;
import net.minecraft.server.level.*;
import net.minecraft.world.effect.MobEffectInstance;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import java.util.*;

import com.ragon.vanillaadditions.fluid.ModFluids;
import com.ragon.vanillaadditions.effect.ModEffects;

public final class ChocolatePoolEvents {
    public static final int POOL_MIN=50, EFFECT_TICKS=1200;
    private static boolean source(ServerLevel l,BlockPos pos){return l.hasChunkAt(pos)&&l.getFluidState(pos).getType()==ModFluids.CHOCOLATE.get()&&l.getFluidState(pos).isSource();}
    static boolean pool(ServerLevel l,BlockPos origin){
        var pending=new ArrayDeque<BlockPos>();var visited=new HashSet<BlockPos>();if(source(l,origin)){pending.add(origin);visited.add(origin);}else if(l.getFluidState(origin).getType()==ModFluids.CHOCOLATE.get())for(Direction d:Direction.values()){BlockPos q=origin.relative(d);if(source(l,q)&&visited.add(q))pending.add(q);}
        while(!pending.isEmpty()){if(visited.size()>=POOL_MIN)return true;var p=pending.removeFirst();for(Direction d:Direction.values()){var q=p.relative(d);if(source(l,q)&&visited.add(q))pending.add(q);}}
        return false;
    }
    public static void playerTick(PlayerTickEvent.Post e){if(!(e.getEntity() instanceof ServerPlayer p)||p.tickCount%20!=0)return;ServerLevel l=(ServerLevel)p.level();
        boolean inside = pool(l, p.blockPosition());

        if (inside) {
            p.addEffect(new MobEffectInstance(
                    ModEffects.SATIATED,
                    EFFECT_TICKS,
                    0,
                    false,
                    true,
                    true
            ));

            p.getFoodData().setFoodLevel(20);
            p.getFoodData().setSaturation(20f);
        }
        if(p.hasEffect(ModEffects.SATIATED)){p.getFoodData().eat(1,.3f);if(p.tickCount%100==0&&p.getHealth()<p.getMaxHealth())p.heal(1f);}
    }

}
