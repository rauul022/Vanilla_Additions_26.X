package com.ragon.vanillaadditions.event;

import com.ragon.vanillaadditions.block.ModBlocks;
import com.ragon.vanillaadditions.block.custom.CopperRailBlock;
import net.minecraft.core.BlockPos;
import com.ragon.vanillaadditions.block.custom.IronChestBlock;
import net.minecraft.world.level.block.state.properties.ChestType;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import java.util.IdentityHashMap;
import java.util.Map;

public final class MetalWeathering {
    private MetalWeathering() {}
    private record Stage(Block[] family, boolean iron, int age, boolean waxed) {}
    private static volatile Map<Block, Stage> stages = Map.of();

    public static void initialize() {
        Map<Block, Stage> entries = new IdentityHashMap<>();
        ModBlocks.METAL_SERIES.forEach((name, suppliers) -> {
            Block[] family = suppliers.stream().map(s -> s.get()).toArray(Block[]::new);
            for (int i = 0; i < family.length; i++) {
                entries.put(family[i], new Stage(family, !name.startsWith("copper"), i % 4, i >= 4));
            }
        });
        stages = entries;
    }

    public static boolean ticks(BlockState state) {
        Stage s = stages.get(state.getBlock());
        return s != null && !s.waxed && s.age < 3 && !upper(state);
    }

    private static boolean upper(BlockState state) {
        return state.getBlock() instanceof DoorBlock && state.getValue(DoorBlock.HALF) == DoubleBlockHalf.UPPER;
    }

    /* ======================================================= */
    /* IRON MOISTURE                                           */
    /* ======================================================= */
    private static float moisture(ServerLevel level, BlockPos p) {

        // Water above the block
        if (level.isWaterAt(p.above())) {
            return 2.0F;
        }

        // Waterlogged
        if (level.isWaterAt(p)) {
            return 1.5F;
        }

        // Direct water contact
        for (Direction d : Direction.values()) {

            BlockPos q = p.relative(d);

            if (level.hasChunkAt(q) && level.isWaterAt(q)) {
                return 1.0F;
            }
        }

        // Rain
        if (level.isRainingAt(p.above())) {
            return 0.5F;
        }

        // Dry
        return 0.0F;
    }

    /* ======================================================= */
    /* IRON RUST PROPAGATION                                   */
    /* ======================================================= */
    private static float spread(
            ServerLevel level,
            BlockPos p,
            int age,
            int depth
    ) {

        float best = 0.0F;

        for (Direction d : Direction.values()) {

            BlockPos q = p.relative(d);

            if (!level.hasChunkAt(q)) {
                continue;
            }

            Stage n = stages.get(
                    level.getBlockState(q).getBlock()
            );

            // Only more oxidized, unwaxed iron
            if (n == null
                    || !n.iron
                    || n.waxed
                    || n.age <= age) {
                continue;
            }

            // Found iron in direct contact with water
            if (moisture(level, q) >= 1.0F) {

                return depth == 1
                        ? 0.35F
                        : 0.12F;
            }

            // Allow one additional propagation step
            if (depth == 1) {

                best = Math.max(
                        best,
                        spread(level, q, age, 2)
                );
            }
        }

        return best;
    }

    /* ======================================================= */
    /* TOTAL IRON EXPOSURE                                     */
    /* ======================================================= */
    private static float exposure(
            ServerLevel level,
            BlockPos p,
            int age
    ) {

        float direct = moisture(level, p);

        return direct > 0.0F
                ? direct
                : spread(level, p, age, 1);
    }

    public static void tick(ServerLevel level, BlockPos pos, BlockState state, RandomSource random) {

            if (!ticks(state)) {
                return;
            }

            Stage s = stages.get(state.getBlock());

            // Initial random tick probability
            if (random.nextFloat() >=
                    (s.iron ? 0.11377778F : 0.05688889F)) {
                return;
            }

            /* ======================================================= */
            /* IRON OXIDATION                                          */
            /* ======================================================= */

            if (s.iron) {

                float rate = exposure(level, pos, s.age);
                if (state.getBlock() instanceof IronChestBlock) {
                    // One roll per pair. Moisture on either side counts.
                    ChestType side = state.getValue(ChestBlock.TYPE);
                    if (side == ChestType.RIGHT || ChestBlockEntity.getOpenCount(level, pos) > 0) return;
                    if (side == ChestType.LEFT) {
                        BlockPos partner = pos.relative(ChestBlock.getConnectedDirection(state));
                        if (!level.hasChunkAt(partner) || !level.getBlockState(partner).is(state.getBlock())
                                || ChestBlockEntity.getOpenCount(level, partner) > 0) return;
                        rate = Math.max(rate, exposure(level, partner, s.age));
                    }
                }

                // Check both halves of iron doors
                if (state.getBlock() instanceof DoorBlock) {

                    rate = Math.max(
                            rate,
                            exposure(level, pos.above(), s.age)
                    );
                }

                // No moisture or rust propagation
                if (rate == 0.0F) {
                    return;
                }

                int peers = 0;

                /* NEIGHBOURING IRON BLOCKS */

                for (BlockPos q : BlockPos.withinManhattan(pos, 4)) {

                    if (q.equals(pos) || !level.hasChunkAt(q)) {
                        continue;
                    }

                    BlockState other = level.getBlockState(q);

                    Stage n = stages.get(other.getBlock());

                    if (n == null
                            || !n.iron
                            || n.waxed
                            || upper(other)
                            || n.age != s.age) {
                        continue;
                    }

                    // Only wet neighbours slow down oxidation
                    if (moisture(level, q) > 0.0F && ++peers >= 8) {
                        break;
                    }
                }

                /* OXIDATION PROBABILITY */

                float chance = 0.5F * rate
                        * Math.max(0.25F, 1.0F - 0.10F * peers);

                if (random.nextFloat()
                        < chance * (s.age == 0 ? 0.75F : 1.0F)) {

                    change(
                            level,
                            pos,
                            s.family[s.age + 1]
                    );
                }

                return;
            }

            /* ======================================================= */
            /* COPPER OXIDATION                                        */
            /* ======================================================= */

            int same = 0, older = 0;
        for (BlockPos q : BlockPos.withinManhattan(pos, 4)) {
            if (q.equals(pos) || !level.hasChunkAt(q)) continue;
            BlockState other = level.getBlockState(q);
            Block b = other.getBlock();
            Stage neighbour = stages.get(b);
            int age;
            if (neighbour != null && neighbour.iron == s.iron && !neighbour.waxed && !upper(other)) {
                age = neighbour.age;
            } else if (!s.iron && b instanceof WeatheringCopper copper) {
                age = copper.getAge().ordinal();
            } else if (!s.iron && b instanceof CopperRailBlock rail && !rail.waxed) {
                age = rail.oxidation;
            } else continue;
            if (age < s.age) return;
            if (age == s.age) same++;
            else older++;
        }
        float fraction = (older + 1F) / (older + same + 1F);
        if (random.nextFloat() < fraction * fraction * (s.age == 0 ? 0.75F : 1F))
            change(level, pos, s.family[s.age + 1]);
    }

    private static boolean change(ServerLevel level, BlockPos pos, Block next) {
        BlockState old = level.getBlockState(pos);
        if (upper(old)) {
            pos = pos.below();
            if (!level.getBlockState(pos).is(old.getBlock())) return false;
            old = level.getBlockState(pos);
        }
        if (old.getBlock() instanceof DoorBlock) {
            BlockState top = level.getBlockState(pos.above());
            if (!top.is(old.getBlock()) || !upper(top) || upper(old)) return false;
            // Keep both halves intact while their registry ids temporarily differ.
            int flags = Block.UPDATE_CLIENTS | Block.UPDATE_KNOWN_SHAPE;
            if (!level.setBlock(pos, next.withPropertiesOf(old), flags)) return false;
            if (!level.setBlock(pos.above(), next.withPropertiesOf(top), flags)) {
                level.setBlock(pos, old, flags);
                return false;
            }
            level.updateNeighborsAt(pos, next);
            level.updateNeighborsAt(pos.above(), next);
            return true;
        }
        if (!level.setBlock(pos, next.withPropertiesOf(old), Block.UPDATE_ALL)) return false;
        // Pending release ticks belong to the previous pressure plate.
        if (next instanceof BasePressurePlateBlock) level.scheduleTick(pos, next, 1);
        return true;
    }

    public static void interactBlock(PlayerInteractEvent.RightClickBlock event) {
        var level = event.getLevel();
        var player = event.getEntity();
        var pos = event.getPos();
        Stage s = stages.get(level.getBlockState(pos).getBlock());
        if (s == null || !player.mayBuild() || player.isSpectator()) return;
        var stack = event.getItemStack();
        boolean wax = stack.is(Items.HONEYCOMB) && !s.waxed;
        boolean scrape = stack.is(ItemTags.AXES) && (s.waxed || s.age > 0);
        if (!wax && !scrape) return;
        if (level instanceof ServerLevel server) {
            int target = wax ? s.age + 4 : s.waxed ? s.age : s.age - 1;
            if (!change(server, pos, s.family[target])) return;
            if (!player.getAbilities().instabuild) {
                if (wax) stack.shrink(1);
                else stack.hurtAndBreak(1, player, event.getHand() == InteractionHand.MAIN_HAND
                        ? EquipmentSlot.MAINHAND : EquipmentSlot.OFFHAND);
            }
        }
        ItemInteractionHelper.accept(event);
    }
}
