package com.ragon.vanillaadditions.menu;

import com.ragon.vanillaadditions.block.custom.IronChestBlock;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CopperChestBlock;

public final class MetalChestMenu extends ChestMenu {
    public static int capacity(Block block) {
        return block instanceof CopperChestBlock ? 36 : block instanceof IronChestBlock ? 45 : 0;
    }

    public MetalChestMenu(MenuType<?> type, int id, Inventory player, Container storage, int rows) {
        super(type, id, player, storage, rows);
    }

    @Override
    protected void addStandardInventorySlots(Container player, int x, int y) {
        // The first player slot in all four textures starts one pixel above vanilla.
        super.addStandardInventorySlots(player, x, y - 1);
    }
}
