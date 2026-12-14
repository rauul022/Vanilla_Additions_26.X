package com.ragon.vanillaadditions.block.custom;

import com.ragon.vanillaadditions.menu.SawmillMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.StonecutterBlock;
import net.minecraft.world.level.block.state.BlockState;

public final class SawmillBlock extends StonecutterBlock {
    public SawmillBlock(Properties properties) { super(properties); }
    @Override
    protected MenuProvider getMenuProvider(BlockState state, Level level, BlockPos pos) {
        return new SimpleMenuProvider((id, inventory, player) ->
                new SawmillMenu(id, inventory, ContainerLevelAccess.create(level, pos)),
                Component.translatable("container.vanillaadditions.sawmill"));
    }
}
