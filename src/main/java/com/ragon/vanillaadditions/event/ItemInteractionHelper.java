package com.ragon.vanillaadditions.event;

import net.minecraft.util.Prediction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

final class ItemInteractionHelper {
    private ItemInteractionHelper() {}

    static void exchange(Player player, InteractionHand hand, ItemStack previous, ItemStack result) {
        if (!player.getAbilities().instabuild) {
            previous.shrink(1);
            if (previous.isEmpty()) {
                player.setItemInHand(hand, result);
                return;
            }
        }
        if (!player.addItem(result)) {
            player.drop(result, false, Prediction.SERVER_ONLY);
        }
    }

    static void accept(PlayerInteractEvent.RightClickBlock event) {
        event.setCancellationResult(InteractionResult.SUCCESS);
        event.setCanceled(true);
    }
}
