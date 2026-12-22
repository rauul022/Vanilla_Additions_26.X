package com.ragon.vanillaadditions.event;

import com.ragon.vanillaadditions.block.entity.SignDisplay;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Prediction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SignApplicator;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.WallSignBlock;
import net.minecraft.world.level.block.entity.SignBlockEntity;
import net.minecraft.world.level.block.entity.SignTextSlot;
import net.minecraft.world.level.gameevent.GameEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

public final class SignDisplayEvents {
    private SignDisplayEvents() {}

    public static void interactBlock(PlayerInteractEvent.RightClickBlock event) {
        if (event.getHand() != InteractionHand.MAIN_HAND) return;
        Level level = event.getLevel();
        Player player = event.getEntity();
        if (player.isSpectator() || !player.mayBuild()) return;
        var pos = event.getPos();
        if (!(level.getBlockEntity(pos) instanceof SignBlockEntity sign)
                || !(sign instanceof SignDisplay display) || sign.isWaxed()) return;
        var state = sign.getBlockState();
        SignTextSlot side = sign.getSlotPlayerIsFacing(player);
        if (state.getBlock() instanceof WallSignBlock && side == SignTextSlot.BACK) return;

        ItemStack held = player.getMainHandItem();
        ItemStack old = display.vanillaadditions$getDisplay(side);
        boolean applicator = held.getItem() instanceof SignApplicator;
        if (held.isEmpty() && old.isEmpty()) return;
        if (player.isShiftKeyDown()) {
            if (!applicator) return; // Permite construir y encadenar carteles.
        } else if (old.isEmpty() && applicator) {
            return; // Tintes, tinta y panal conservan el uso vanilla.
        }

        event.setCanceled(true);
        event.setCancellationResult(InteractionResult.SUCCESS);
        if (!(level instanceof ServerLevel server) || !server.mayInteract(player, pos)
                || sign.getPlayerWhoMayEdit() != null) return;

        ItemStack next = held.isEmpty() ? ItemStack.EMPTY : held.copyWithCount(1);
        if (!held.isEmpty()) held.consume(1, player);
        display.vanillaadditions$setDisplay(side, next);
        sign.setChanged();
        server.sendBlockUpdated(pos, state, state, Block.UPDATE_CLIENTS);
        if (!old.isEmpty()) {
            // Si el consumo ha liberado la mano, ese hueco ya está disponible.
            player.getInventory().placeItemBackInInventory(old, Prediction.SERVER_ONLY);
        }
        server.gameEvent(player, GameEvent.BLOCK_CHANGE, pos);
    }
}
