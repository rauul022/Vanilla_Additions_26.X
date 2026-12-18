package com.ragon.vanillaadditions.item.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.ProblemReporter;
import net.minecraft.world.entity.*;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.level.storage.TagValueInput;
import net.minecraft.world.level.storage.TagValueOutput;
public final class CapturedMobBucketItem extends MobBucketItem {
    private final EntityType<? extends Mob> type;
    public CapturedMobBucketItem(EntityType<? extends Mob> type,Properties p){super(type,Fluids.WATER,SoundEvents.BUCKET_EMPTY_FISH,p.stacksTo(1));this.type=type;}
    public ItemStack capture(Mob mob){
        TagValueOutput out=TagValueOutput.createWithContext(ProblemReporter.DISCARDING,mob.level().registryAccess());mob.saveWithoutId(out);CompoundTag data=out.buildResult();
        for(String key:new String[]{"UUID","Pos","Motion","Rotation","Passengers","Leash","leash","PortalCooldown","FallDistance"})data.remove(key);
        ItemStack result=new ItemStack(this);result.set(DataComponents.BUCKET_ENTITY_DATA,CustomData.of(data));if(mob.hasCustomName())result.set(DataComponents.CUSTOM_NAME,mob.getCustomName());return result;
    }
    @Override public void checkExtraContent(LivingEntity user,Level level,ItemStack stack,BlockPos pos){
        if(!(level instanceof ServerLevel server))return;
        Mob mob=type.create(server,EntitySpawnReason.BUCKET);if(mob==null)return;
        CustomData data=stack.get(DataComponents.BUCKET_ENTITY_DATA);if(data!=null)mob.load(TagValueInput.create(ProblemReporter.DISCARDING,server.registryAccess(),data.copyTag()));
        mob.setPos(pos.getX()+.5,pos.getY(),pos.getZ()+.5);mob.setPersistenceRequired();server.addFreshEntity(mob);
    }
}
