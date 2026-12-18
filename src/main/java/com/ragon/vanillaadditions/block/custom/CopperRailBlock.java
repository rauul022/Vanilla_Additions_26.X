package com.ragon.vanillaadditions.block.custom;

import com.ragon.vanillaadditions.block.ModBlocks;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.PoweredRailBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
public final class CopperRailBlock extends PoweredRailBlock {
    public final int oxidation; public final boolean waxed;
    public CopperRailBlock(int age, boolean waxed, Properties p) {
        super(p, true);
        this.oxidation = age;
        this.waxed = waxed;
    }
    public double speedPerTick(){return (40-5*oxidation)/20.0;}
    public BlockState variant(BlockState old,int age,boolean wax){return ModBlocks.COPPER_RAILS.get(age+(wax?4:0)).get().withPropertiesOf(old);}
    @Override protected boolean isRandomlyTicking(BlockState s){return !waxed&&oxidation<3;}
    @Override
    protected void randomTick(BlockState s, ServerLevel l, BlockPos p, RandomSource random) {

        if (waxed || oxidation == 3 || random.nextFloat() >= 0.05688889f) {
            return;
        }

        int older = 0;
        int same = 0;

        for (BlockPos q : BlockPos.withinManhattan(p, 4)) {

            if (q.equals(p)) {
                continue;
            }

            var b = l.getBlockState(q).getBlock();

            if (b instanceof CopperRailBlock rail && !rail.waxed) {

                if (rail.oxidation < oxidation) {
                    return;
                }

                if (rail.oxidation > oxidation) {
                    older++;
                } else {
                    same++;
                }
            }
        }

        float chance = (older + 1f) / (older + same + 1f);
        float modifier = oxidation == 0 ? 0.75f : 1f;

        if (random.nextFloat() < chance * chance * modifier) {
            l.setBlock(
                    p,
                    variant(s, oxidation + 1, false),
                    Block.UPDATE_ALL
            );
        }
    }
}
