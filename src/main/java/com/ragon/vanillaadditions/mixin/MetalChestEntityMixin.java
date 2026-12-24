package com.ragon.vanillaadditions.mixin;

import com.ragon.vanillaadditions.menu.MetalChestMenu;
import com.ragon.vanillaadditions.menu.ModMenus;
import net.minecraft.core.BlockPos;
import net.minecraft.core.NonNullList;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ChestBlockEntity.class)
public abstract class MetalChestEntityMixin {
    @Shadow private NonNullList<ItemStack> items;

    @Inject(method = "<init>(Lnet/minecraft/world/level/block/entity/BlockEntityType;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;)V",
            at = @At("RETURN"))
    private void va$allocate(BlockEntityType<?> type, BlockPos pos, BlockState state, CallbackInfo ci) {
        int size = MetalChestMenu.capacity(state.getBlock());
        if (size != 0) items = NonNullList.withSize(size, ItemStack.EMPTY);
    }

    // Vanilla loadAdditional uses this value to allocate the list before reading old slot indices.
    @Inject(method = "getContainerSize", at = @At("HEAD"), cancellable = true)
    private void va$capacity(CallbackInfoReturnable<Integer> cir) {
        var chest = (ChestBlockEntity)(Object)this;
        int size = MetalChestMenu.capacity(chest.getBlockState().getBlock());
        if (size != 0) cir.setReturnValue(size);
    }

    @Inject(method = "createMenu(ILnet/minecraft/world/entity/player/Inventory;)Lnet/minecraft/world/inventory/AbstractContainerMenu;",
            at = @At("HEAD"), cancellable = true)
    private void va$single(int id, Inventory player, CallbackInfoReturnable<AbstractContainerMenu> cir) {
        var chest = (ChestBlockEntity)(Object)this;
        if (MetalChestMenu.capacity(chest.getBlockState().getBlock()) != 0) {
            cir.setReturnValue(ModMenus.openMetalChest(id, player, chest));
        }
    }
}
