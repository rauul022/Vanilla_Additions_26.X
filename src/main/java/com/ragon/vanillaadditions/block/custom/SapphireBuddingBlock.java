package com.ragon.vanillaadditions.block.custom;

import com.mojang.serialization.MapCodec;

import com.ragon.vanillaadditions.block.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.AmethystBlock;
import net.minecraft.world.level.block.AmethystClusterBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;

public class SapphireBuddingBlock extends AmethystBlock {

    public static final MapCodec<SapphireBuddingBlock> CODEC =
            simpleCodec(SapphireBuddingBlock::new);

    public SapphireBuddingBlock(BlockBehaviour.Properties properties) {
        super(properties);
    }

    @Override
    public MapCodec<? extends SapphireBuddingBlock> codec() {
        return CODEC;
    }

    @Override
    protected void randomTick(BlockState state, ServerLevel level,
                              BlockPos pos, RandomSource random) {

        // 20% de probabilidad de intentar crecer
        if (random.nextInt(5) != 0) {
            return;
        }

        // Elegir una de las seis direcciones
        Direction direction = Direction.getRandom(random);
        BlockPos targetPos = pos.relative(direction);
        BlockState targetState = level.getBlockState(targetPos);

        Block nextBlock = null;

        // Primera etapa
        if (targetState.isAir() ||
                (targetState.is(Blocks.WATER) &&
                        targetState.getFluidState().isSource())) {

            nextBlock = ModBlocks.SMALL_SAPPHIRE_BUD.get();

            // Segunda etapa
        } else if (targetState.is(ModBlocks.SMALL_SAPPHIRE_BUD.get())
                && targetState.getValue(AmethystClusterBlock.FACING) == direction) {

            nextBlock = ModBlocks.MEDIUM_SAPPHIRE_BUD.get();

            // Tercera etapa
        } else if (targetState.is(ModBlocks.MEDIUM_SAPPHIRE_BUD.get())
                && targetState.getValue(AmethystClusterBlock.FACING) == direction) {

            nextBlock = ModBlocks.LARGE_SAPPHIRE_BUD.get();

            // Cuarta etapa
        } else if (targetState.is(ModBlocks.LARGE_SAPPHIRE_BUD.get())
                && targetState.getValue(AmethystClusterBlock.FACING) == direction) {

            nextBlock = ModBlocks.SAPPHIRE_CLUSTER.get();
        }

        // No puede crecer en esa posición
        if (nextBlock == null) {
            return;
        }

        // Mantener orientación y presencia de agua
        boolean waterlogged =
                targetState.getFluidState().is(FluidTags.WATER)
                        && targetState.getFluidState().isSource();

        BlockState newState = nextBlock.defaultBlockState()
                .setValue(AmethystClusterBlock.FACING, direction)
                .setValue(AmethystClusterBlock.WATERLOGGED, waterlogged);

        level.setBlock(targetPos, newState, Block.UPDATE_ALL);
    }
}

