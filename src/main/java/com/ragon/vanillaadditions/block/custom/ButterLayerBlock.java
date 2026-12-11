package com.ragon.vanillaadditions.block.custom;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.MultifaceBlock;
import net.minecraft.world.level.block.state.BlockState;

// MultifaceBlock already handles support, neighbour updates, rotation and mirroring.
public class ButterLayerBlock extends MultifaceBlock {

    // CODEC
    public static final MapCodec<ButterLayerBlock> CODEC = simpleCodec(ButterLayerBlock::new);

    @Override protected MapCodec<ButterLayerBlock> codec() { return CODEC; }
    public static boolean hasFace(BlockState s, Direction d) {
        return s.getBlock() instanceof ButterLayerBlock && s.getValue(getFaceProperty(d));
    }

    // CONSTRUCTOR
    public ButterLayerBlock(Properties properties) { super(properties); }

    // A normal block placement must not silently replace the coating.
    @Override protected boolean canBeReplaced(BlockState s, BlockPlaceContext c) { return false; }
}
