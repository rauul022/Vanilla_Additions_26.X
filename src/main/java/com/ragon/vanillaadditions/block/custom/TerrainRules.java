package com.ragon.vanillaadditions.block.custom;

import com.ragon.vanillaadditions.block.ModTerrain.Soil;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

public final class TerrainRules {
    private TerrainRules() {}
    public static Soil soil(BlockState state) {
        if (state.getBlock() instanceof TerrainSlabBlock slab) return slab.soil;
        if (state.getBlock() instanceof TerrainStairBlock stairs) return stairs.soil;
        return null;
    }

    static void revert(BlockState state, ServerLevel level, BlockPos pos) {
        level.setBlockAndUpdate(pos, Block.pushEntitiesUp(state, Soil.DIRT.matching(state), level, pos));
    }

    // Las formas de tierra también reciben césped y micelio desde bloques completos.
    static void spread(Soil kind, BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        var above = level.getBlockState(pos.above());
        if (above.isSolidRender() || !above.getFluidState().isEmpty()) {
            if (kind == Soil.GRASS || kind == Soil.MYCELIUM) revert(state, level, pos);
            return;
        }
        if (level.getRawBrightness(pos.above(), 0) < 9) return;
        for (int i = 0; i < 4; i++) {
            BlockPos other = pos.offset(random.nextInt(3)-1, random.nextInt(5)-3, random.nextInt(3)-1);
            if (!level.hasChunkAt(other)) continue;
            BlockState target = level.getBlockState(other);
            if (kind == Soil.DIRT) {
                Soil source = target.is(Blocks.GRASS_BLOCK) ? Soil.GRASS :
                        target.is(Blocks.MYCELIUM) ? Soil.MYCELIUM : soil(target);
                if ((source == Soil.GRASS || source == Soil.MYCELIUM)
                        && level.getRawBrightness(other.above(), 0) >= 9) {
                    level.setBlockAndUpdate(pos, source.matching(state));
                    return;
                }
            } else if (kind == Soil.GRASS || kind == Soil.MYCELIUM) {
                BlockState cover = level.getBlockState(other.above());
                if (cover.isSolidRender() || !cover.getFluidState().isEmpty()) continue;
                if (soil(target) == Soil.DIRT) level.setBlockAndUpdate(other, kind.matching(target));
                else if (target.is(Blocks.DIRT)) level.setBlockAndUpdate(other, kind.base.defaultBlockState());
            }
        }
    }
}
