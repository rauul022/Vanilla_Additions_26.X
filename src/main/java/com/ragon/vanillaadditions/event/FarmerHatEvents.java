package com.ragon.vanillaadditions.event;

import com.ragon.vanillaadditions.item.ModItems;
import com.ragon.vanillaadditions.block.custom.*;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.neoforge.event.tick.EntityTickEvent;

public final class FarmerHatEvents {
    private static final int RADIUS = 20;
    private static final int INTERVAL = 5;
    private static final int SAMPLES_PER_PULSE = 512;
    private FarmerHatEvents() {}

    public static void onPlayerTick(PlayerTickEvent.Post event) { grow(event.getEntity()); }
    public static void onEntityTick(EntityTickEvent.Post event) {
        if (event.getEntity() instanceof LivingEntity entity && !(entity instanceof Player)) grow(entity);
    }
    private static void grow(LivingEntity entity) {
        if (!(entity.level() instanceof ServerLevel level) || !entity.isAlive() || entity.isSpectator()
                || !entity.getItemBySlot(EquipmentSlot.HEAD).is(ModItems.FARMER_HAT.get())) return;
        if (Math.floorMod(level.getGameTime() + entity.getId(), INTERVAL) != 0) return;
        var random = level.getRandom();
        var center = entity.blockPosition();
        var pos = new BlockPos.MutableBlockPos();
        for (int i = 0; i < SAMPLES_PER_PULSE; i++) {
            int x = random.nextInt(2 * RADIUS + 1) - RADIUS;
            int y = random.nextInt(2 * RADIUS + 1) - RADIUS;
            int z = random.nextInt(2 * RADIUS + 1) - RADIUS;
            if (x*x + y*y + z*z > RADIUS*RADIUS) continue;
            pos.set(center.getX()+x, center.getY()+y, center.getZ()+z);
            if (level.isOutsideBuildHeight(pos) || !level.hasChunkAt(pos)) continue;
            BlockState state = level.getBlockState(pos);
            Block block = state.getBlock();
            if (state.isRandomlyTicking() && (block instanceof CropBlock || block instanceof CropBase
                    || block instanceof CoffeePlantBlock || block instanceof SweetBerryBushBlock
                    || block instanceof BlueBerryBushBlock || block instanceof FoulBerryBushBlock
                    || block instanceof StemBlock || block instanceof CocoaBlock || block instanceof NetherWartBlock)) {
                state.randomTick(level, pos, random);
            }
        }
    }
}
