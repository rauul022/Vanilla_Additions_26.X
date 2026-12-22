package com.ragon.vanillaadditions.mixin;

import com.ragon.vanillaadditions.block.entity.SignDisplay;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.SignBlockEntity;
import net.minecraft.world.level.block.entity.SignTextSlot;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SignBlockEntity.class)
public abstract class SignBlockEntityMixin extends BlockEntity implements SignDisplay {
    @Unique private ItemStack vanillaadditions$front = ItemStack.EMPTY;
    @Unique private ItemStack vanillaadditions$back = ItemStack.EMPTY;

    protected SignBlockEntityMixin(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    @Override
    public ItemStack vanillaadditions$getDisplay(SignTextSlot side) {
        return side == SignTextSlot.FRONT ? vanillaadditions$front : vanillaadditions$back;
    }

    @Override
    public void vanillaadditions$setDisplay(SignTextSlot side, ItemStack stack) {
        if (side == SignTextSlot.FRONT) vanillaadditions$front = stack;
        else vanillaadditions$back = stack;
    }

    // getUpdateTag de SignBlockEntity también llama a saveAdditional.
    @Inject(method = "saveAdditional", at = @At("TAIL"))
    private void vanillaadditions$save(ValueOutput out, CallbackInfo ci) {
        if (!vanillaadditions$front.isEmpty())
            out.store("vanillaadditions:sign_front", ItemStack.CODEC, vanillaadditions$front);
        if (!vanillaadditions$back.isEmpty())
            out.store("vanillaadditions:sign_back", ItemStack.CODEC, vanillaadditions$back);
    }

    @Inject(method = "loadAdditional", at = @At("TAIL"))
    private void vanillaadditions$load(ValueInput in, CallbackInfo ci) {
        vanillaadditions$front = in.read("vanillaadditions:sign_front", ItemStack.CODEC)
                .orElse(ItemStack.EMPTY).copyWithCount(1);
        vanillaadditions$back = in.read("vanillaadditions:sign_back", ItemStack.CODEC)
                .orElse(ItemStack.EMPTY).copyWithCount(1);
    }

    // Se llama al retirar el bloque, no al descargar su chunk.
    @Override
    public void preRemoveSideEffects(BlockPos pos, BlockState state) {
        super.preRemoveSideEffects(pos, state);
        if (!(getLevel() instanceof ServerLevel server)) return;
        for (SignTextSlot side : SignTextSlot.values()) {
            ItemStack stack = vanillaadditions$getDisplay(side);
            if (stack.isEmpty()) continue;
            vanillaadditions$setDisplay(side, ItemStack.EMPTY);
            Block.popResource(server, pos, stack);
        }
    }
}
