package com.ragon.vanillaadditions.event;

import com.ragon.vanillaadditions.item.ModItems;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

import static com.ragon.vanillaadditions.event.ItemInteractionHelper.exchange;

public final class MobBucketEvents {

    private MobBucketEvents() {}

    public static void interactMob(
            PlayerInteractEvent.EntityInteract event
    ) {

        if (!event.getItemStack().is(Items.WATER_BUCKET)
                || !(event.getTarget() instanceof Mob mob)
                || !mob.isAlive()
                || mob.isPassenger()
                || mob.isVehicle()) {
            return;
        }

        // Supported entities
        var bucket = mob.getType() == EntityTypes.SQUID
                ? ModItems.SQUID_BUCKET.get()
                : mob.getType() == EntityTypes.GLOW_SQUID
                ? ModItems.GLOW_SQUID_BUCKET.get()
                : mob.getType() == EntityTypes.NAUTILUS
                ? ModItems.NAUTILUS_BUCKET.get()
                : null;

        if (bucket == null) {
            return;
        }

        Player player = event.getEntity();

        // Check ownership
        if (mob instanceof TamableAnimal tame
                && tame.isTame()
                && !tame.isOwnedBy(player)) {
            return;
        }

        // Capture entity
        if (!event.getLevel().isClientSide()) {

            exchange(
                    player,
                    event.getHand(),
                    event.getItemStack(),
                    bucket.capture(mob)
            );

            mob.discard();

            event.getLevel().playSound(
                    null,
                    player.blockPosition(),
                    SoundEvents.BUCKET_FILL_FISH,
                    SoundSource.PLAYERS,
                    1.0f,
                    1.0f
            );
        }

        event.setCancellationResult(InteractionResult.SUCCESS);
        event.setCanceled(true);
    }
}