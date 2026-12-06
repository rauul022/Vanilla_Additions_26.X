package com.ragon.vanillaadditions.block.custom;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.VegetationBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class WildPlant extends VegetationBlock {

    public static final MapCodec<WildPlant> CODEC =
            simpleCodec(WildPlant::new);

    private static final VoxelShape SHAPE =
            Block.box(2, 0, 2, 14, 14, 14);

    public WildPlant(Properties properties) {
        super(properties);
    }

    @Override
    public MapCodec<WildPlant> codec() {
        return CODEC;
    }

    @Override
    protected VoxelShape getShape(
            BlockState state,
            BlockGetter level,
            BlockPos pos,
            CollisionContext context
    ) {
        return SHAPE;
    }
}