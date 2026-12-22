package com.ragon.vanillaadditions.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.EmptyBlockGetter;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.block.state.properties.SlabType;

public final class SlabCrops {
    private SlabCrops() {}

    public static boolean canPlant(BlockState soil) {
        if (!(soil.getBlock() instanceof FarmlandSlabBlock)) return false;
        return switch (soil.getValue(SlabBlock.TYPE)) {
            case TOP, DOUBLE -> true;
            case BOTTOM -> !soil.getValue(SlabBlock.WATERLOGGED);
        };
    }

    public static boolean isCrop(BlockState state) {
        var b = state.getBlock();
        return b instanceof CropBase || b instanceof CropBlock || b instanceof StemBlock
                || b instanceof AttachedStemBlock || b instanceof PitcherCropBlock
                || state.is(BlockTags.CROPS);
    }

    public static boolean maintains(BlockState state) {
        return isCrop(state) || state.is(BlockTags.MAINTAINS_FARMLAND);
    }

    public static boolean low(BlockState state) {
        return state.getBlock() instanceof FarmlandSlabBlock
                && state.getValue(SlabBlock.TYPE) == SlabType.BOTTOM
                && !state.getValue(SlabBlock.WATERLOGGED);
    }

    public static boolean lowered(BlockGetter world, BlockPos pos, BlockState plant) {
        if (world == EmptyBlockGetter.INSTANCE || plant.isAir()) return false;
        if (!isCrop(plant) && !(plant.getBlock() instanceof VegetationBlock)) return false;
        BlockPos support = pos.below();
        if (plant.getValueOrElse(BlockStateProperties.DOUBLE_BLOCK_HALF, DoubleBlockHalf.LOWER)
                == DoubleBlockHalf.UPPER) {
            BlockState root = world.getBlockState(support);
            if (!root.is(plant.getBlock()) && !isCrop(root)) return false;
            support = support.below();
        }
        return low(world.getBlockState(support));
    }
}
