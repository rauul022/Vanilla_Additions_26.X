package com.ragon.vanillaadditions.mixin;

import com.ragon.vanillaadditions.menu.MetalChestMenu;
import com.ragon.vanillaadditions.menu.ModMenus;
import net.minecraft.world.CompoundContainer;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ChestMenu.class)
public abstract class DoubleMetalChestMixin {
    // At this point ChestBlock has already checked both locks and unpacked loot.
    @Inject(method = "sixRows(ILnet/minecraft/world/entity/player/Inventory;Lnet/minecraft/world/Container;)Lnet/minecraft/world/inventory/ChestMenu;",
            at = @At("HEAD"), cancellable = true)
    private static void va$double(int id, Inventory player, Container storage, CallbackInfoReturnable<ChestMenu> cir) {
        if (!(storage instanceof CompoundContainer) || !(storage instanceof CompoundContainerAccess pair)) return;
        if (!(pair.vaFirst() instanceof ChestBlockEntity first)
                || !(pair.vaSecond() instanceof ChestBlockEntity second)) return;
        int size = MetalChestMenu.capacity(first.getBlockState().getBlock());
        if (size != 0 && size == MetalChestMenu.capacity(second.getBlockState().getBlock())) {
            cir.setReturnValue(ModMenus.openMetalChest(id, player, storage));
        }
    }
}
