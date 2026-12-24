package com.ragon.vanillaadditions.block.custom;

import com.ragon.vanillaadditions.block.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.entity.BlockEntityTypes;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.ChestType;
import net.neoforged.neoforge.event.BlockEntityTypeAddBlocksEvent;

public final class IronChestBlock extends ChestBlock {
    private final int age;
    private final boolean waxed;
    public final String texture;

    public IronChestBlock(Properties properties, int age, boolean waxed, String texture) {
        super(() -> BlockEntityTypes.CHEST, SoundEvents.CHEST_OPEN, SoundEvents.CHEST_CLOSE, properties);
        this.age = age;
        this.waxed = waxed;
        this.texture = texture;
    }

    public static void addValidBlocks(BlockEntityTypeAddBlocksEvent event) {
        ModBlocks.IRON_CHESTS.forEach(chest -> event.modify(BlockEntityTypes.CHEST, chest.get()));
    }

    @Override
    public boolean chestCanConnectTo(BlockState other) {
        return other.getBlock() instanceof IronChestBlock;
    }

    @Override
    public boolean shouldChangedStateKeepBlockEntity(BlockState previous) {
        return previous.getBlock() instanceof IronChestBlock;
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockState state = super.getStateForPlacement(context);
        if (state.getValue(TYPE) == ChestType.SINGLE) return state;
        var pos = context.getClickedPos().relative(getConnectedDirection(state));
        if (!(context.getLevel().getBlockState(pos).getBlock() instanceof IronChestBlock partner)) return state;
        // Match copper placement: least oxidation, wax only if both were waxed.
        int index = Math.min(age, partner.age) + (waxed && partner.waxed ? 4 : 0);
        return ModBlocks.IRON_CHESTS.get(index).get().withPropertiesOf(state);
    }

    @Override
    protected BlockState updateShape(BlockState state, LevelReader level, ScheduledTickAccess ticks,
            BlockPos pos, Direction dir, BlockPos otherPos, BlockState other, RandomSource random) {
        BlockState result = super.updateShape(state, level, ticks, pos, dir, otherPos, other, random);
        if (result.getValue(TYPE) != ChestType.SINGLE && dir == getConnectedDirection(result)
                && chestCanConnectTo(other) && other.getValue(TYPE) == result.getValue(TYPE).getOpposite()
                && other.getValue(FACING) == result.getValue(FACING)) {
            return other.getBlock().withPropertiesOf(result);
        }
        return result;
    }
}
