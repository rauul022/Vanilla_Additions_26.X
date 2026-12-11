package com.ragon.vanillaadditions.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.Containers;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.core.HolderGetter;

public class PedestalBlockEntity extends BlockEntity {

    /* ======================================================= */
    /* INVENTORY                                               */
    /* ======================================================= */

    private ItemStack item = ItemStack.EMPTY;

    public PedestalBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.PEDESTAL_BE.get(), pos, state);
    }

    /* ======================================================= */
    /* GET ITEM                                                */
    /* ======================================================= */

    public ItemStack getItem() {
        return this.item;
    }

    public boolean isEmpty() {
        return this.item.isEmpty();
    }

    /* ======================================================= */
    /* INSERT ITEM                                             */
    /* ======================================================= */

    public void setItem(ItemStack stack) {

        if (!this.item.isEmpty() || stack.isEmpty()) {
            return;
        }

        this.item = stack.copyWithCount(1);

        updateBlock();
    }

    /* ======================================================= */
    /* REMOVE ITEM                                             */
    /* ======================================================= */

    public ItemStack removeItem() {

        ItemStack extractedItem = this.item;

        this.item = ItemStack.EMPTY;

        updateBlock();

        return extractedItem;
    }

    /* ======================================================= */
    /* SAVE DATA                                               */
    /* ======================================================= */

    @Override
    protected void saveAdditional(ValueOutput output) {

        super.saveAdditional(output);

        output.store(
                "item",
                ItemStack.OPTIONAL_CODEC,
                this.item
        );
    }

    /* ======================================================= */
    /* LOAD DATA                                               */
    /* ======================================================= */

    @Override
    protected void loadAdditional(ValueInput input) {

        super.loadAdditional(input);

        this.item = input.read(
                "item",
                ItemStack.OPTIONAL_CODEC
        ).orElse(ItemStack.EMPTY);
    }

    /* ======================================================= */
    /* CLIENT SYNCHRONIZATION                                  */
    /* ======================================================= */

    private void updateBlock() {

        setChanged();

        if (level instanceof ServerLevel serverLevel) {

            serverLevel.sendBlockUpdated(
                    getBlockPos(),
                    getBlockState(),
                    getBlockState(),
                    Block.UPDATE_CLIENTS
            );
        }
    }

    @Override
    public CompoundTag getUpdateTag(
            HolderGetter.Provider registries
    ) {
        return saveWithoutMetadata(registries);
    }

    @Override
    public Packet<ClientGamePacketListener> getUpdatePacket() {

        return ClientboundBlockEntityDataPacket.create(this);
    }

    /* ======================================================= */
    /* DROP INVENTORY ON BLOCK REMOVAL                          */
    /* ======================================================= */

    @Override
    public void preRemoveSideEffects(
            BlockPos pos,
            BlockState state) {

        super.preRemoveSideEffects(pos, state);

        if (level instanceof ServerLevel serverLevel
                && !this.item.isEmpty()) {

            Containers.dropItemStack(
                    serverLevel,
                    pos.getX() + 0.5,
                    pos.getY() + 0.5,
                    pos.getZ() + 0.5,
                    this.item
            );

            this.item = ItemStack.EMPTY;
        }
    }
}