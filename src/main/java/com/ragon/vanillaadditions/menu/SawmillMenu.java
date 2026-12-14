package com.ragon.vanillaadditions.menu;

import com.ragon.vanillaadditions.block.ModBlocks;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.*;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.server.level.ServerPlayer;
import java.util.List;

public final class SawmillMenu extends AbstractContainerMenu {
    private final SimpleContainer input = new SimpleContainer(1) {
        @Override
        public void setChanged() {
            super.setChanged();
            SawmillMenu.this.slotsChanged(this);
        }
    };
    private final SimpleContainer result = new SimpleContainer(1);
    private final DataSlot selected = DataSlot.standalone();
    private final ContainerLevelAccess access;
    private final boolean serverSide;
    private Item previous = Items.AIR;

    public SawmillMenu(int id, Inventory inventory) {
        this(id, inventory, ContainerLevelAccess.NULL);
    }

    public SawmillMenu(
            int id,
            Inventory inventory,
            ContainerLevelAccess access
    ) {
        super(ModMenus.SAWMILL.get(), id);

        this.access = access;
        this.serverSide = inventory.player instanceof ServerPlayer;

        selected.set(-1);
        addDataSlot(selected);

        /* =================================================== */
        /* INPUT SLOT - INDEX 0                                */
        /* =================================================== */

        addSlot(new Slot(
                input,
                0,
                20,
                33,
                Slot.Section.CONTAINER
        ) {

            @Override
            public boolean mayPlace(ItemStack stack) {
                return !SawmillRecipes.forInput(stack).isEmpty();
            }
        });

        /* =================================================== */
        /* RESULT SLOT - INDEX 1                               */
        /* =================================================== */

        addSlot(new Slot(
                result,
                0,
                143,
                33,
                Slot.Section.CONTAINER
        ) {

            @Override
            public boolean mayPlace(ItemStack stack) {
                return false;
            }

            @Override
            public boolean mayPickup(Player player) {

                if (!serverSide) {
                    return hasItem();
                }

                return validSelection() && hasItem();
            }

            @Override
            public void onTake(Player player, ItemStack stack) {

                if (serverSide && validSelection()) {

                    input.removeItem(0, 1);

                    refresh();
                    broadcastChanges();
                }

                super.onTake(player, stack);
            }
        });

        /* =================================================== */
        /* PLAYER INVENTORY - INDEX 2 TO 28                    */
        /* =================================================== */

        for (int row = 0; row < 3; row++) {

            for (int col = 0; col < 9; col++) {

                addSlot(new Slot(
                        inventory,
                        col + row * 9 + 9,
                        8 + col * 18,
                        84 + row * 18,
                        Slot.Section.INVENTORY
                ));
            }
        }

        /* =================================================== */
        /* HOTBAR - INDEX 29 TO 37                             */
        /* =================================================== */

        for (int col = 0; col < 9; col++) {

            addSlot(new Slot(
                    inventory,
                    col,
                    8 + col * 18,
                    142,
                    Slot.Section.HOTBAR
            ));
        }
    }
    public List<SawmillRecipes.Cut> recipes() {
        return SawmillRecipes.forInput(input.getItem(0));
    }

    public int selectedIndex() {
        return selected.get();
    }

    private boolean validSelection() {

        int index = selected.get();

        return !input.getItem(0).isEmpty()
                && index >= 0
                && index < recipes().size();
    }

    private void refresh() {

        if (!serverSide) {
            return;
        }

        var availableRecipes = recipes();

        int index = selected.get();

        if (input.getItem(0).isEmpty()
                || index < 0
                || index >= availableRecipes.size()) {

            result.setItem(0, ItemStack.EMPTY);

            return;
        }

        result.setItem(
                0,
                availableRecipes.get(index).stack()
        );
    }

    @Override
    public void slotsChanged(Container container) {

        if (serverSide && container == input) {

            Item current = input.getItem(0).getItem();

            if (current != previous) {

                previous = current;

                selected.set(-1);
            }

            refresh();
        }

        super.slotsChanged(container);

        if (serverSide && container == input) {
            broadcastChanges();
        }
    }

    @Override
    public boolean clickMenuButton(Player player, int index) {

        if (!serverSide) {

            System.out.println(
                    "[SAWMILL MENU] Rejected: client side"
            );

            return false;
        }

        if (!(player instanceof ServerPlayer)
                || player.isSpectator()
                || !stillValid(player)) {

            System.out.println(
                    "[SAWMILL MENU] Rejected: invalid player/menu"
            );

            return false;
        }

        var availableRecipes = recipes();

        if (input.getItem(0).isEmpty()
                || index < 0
                || index >= availableRecipes.size()) {

            System.out.println(
                    "[SAWMILL MENU] Rejected: invalid recipe"
            );

            return false;
        }

        // Synchronize the current input before selecting.
        previous = input.getItem(0).getItem();

        selected.set(index);

        refresh();

        broadcastFullState();

        System.out.println(
                "[SAWMILL MENU] Selected: "
                        + selected.get()
                        + " | Result: "
                        + result.getItem(0)
        );

        return true;
    }

    @Override public boolean stillValid(Player player) { return stillValid(access, player, ModBlocks.SAWMILL.get()); }
    @Override public boolean canTakeItemForPickAll(ItemStack stack, Slot slot) { return slot.container != result && super.canTakeItemForPickAll(stack, slot); }
    @Override public void removed(Player player) {
        super.removed(player);
        access.execute((level,pos) -> { result.clearContent(); clearContainer(player, input); });
    }
    private boolean fits(ItemStack stack) {
        int remaining = stack.getCount();
        for (int i=2;i<slots.size();i++) {
            Slot slot=slots.get(i); ItemStack current=slot.getItem();
            if (!slot.mayPlace(stack)) continue;
            if (current.isEmpty()) remaining -= slot.getMaxStackSize(stack);
            else if (ItemStack.isSameItemSameComponents(current,stack)) remaining -= Math.max(0,slot.getMaxStackSize(stack)-current.getCount());
            if (remaining <= 0) return true;
        }
        return false;
    }
    @Override public ItemStack quickMoveStack(Player player, int index) {
        if (index < 0 || index >= slots.size()) return ItemStack.EMPTY;
        Slot slot = slots.get(index);
        if (!slot.hasItem()) return ItemStack.EMPTY;
        ItemStack stack = slot.getItem(), original = stack.copy();
        if (index == 1) {
            if (!validSelection() || !fits(original)) return ItemStack.EMPTY;
            ItemStack moving = original.copy();
            if (!moveItemStackTo(moving, 2, slots.size(), true) || !moving.isEmpty()) return ItemStack.EMPTY;
            result.setItem(0, ItemStack.EMPTY);
            slot.onTake(player, original);
            return original;
        }
        if (index == 0) {
            if (!moveItemStackTo(stack, 2, slots.size(), true)) return ItemStack.EMPTY;
        } else if (!recipesFor(stack).isEmpty()) {
            if (!moveItemStackTo(stack, 0, 1, false)) return ItemStack.EMPTY;
        } else if (index < 29) {
            if (!moveItemStackTo(stack, 29, 38, false)) return ItemStack.EMPTY;
        } else if (!moveItemStackTo(stack, 2, 29, false)) return ItemStack.EMPTY;
        if (stack.isEmpty()) slot.setByPlayer(ItemStack.EMPTY); else slot.setChanged();
        if (stack.getCount() == original.getCount()) return ItemStack.EMPTY;
        slot.onTake(player, stack);
        return original;
    }
    private static List<SawmillRecipes.Cut> recipesFor(ItemStack stack) { return SawmillRecipes.forInput(stack); }
}
