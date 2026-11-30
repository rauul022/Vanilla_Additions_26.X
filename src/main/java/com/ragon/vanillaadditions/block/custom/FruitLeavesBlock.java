package com.ragon.vanillaadditions.block.custom;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import com.ragon.vanillaadditions.item.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.util.StringRepresentable;

import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;

import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.TintedParticleLeavesBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;

import net.minecraft.world.phys.BlockHitResult;

import java.util.function.Supplier;

public class FruitLeavesBlock extends TintedParticleLeavesBlock {

    /* =================================================== */
    /* BLOCK PROPERTIES */
    /* =================================================== */

    public static final BooleanProperty FRUITING =
            BooleanProperty.create("fruiting");

    private static final float GOLDEN_CHANCE = 0.01f;
    private static final float ROTTEN_CHANCE = 0.10f;

    private static final float REGROW_CHANCE = 0.10f;
    private static final float FRUIT_FALL_CHANCE = 0.05f;


    /* =================================================== */
    /* FRUIT TYPES */
    /* =================================================== */

    public enum FruitType implements StringRepresentable {

        APPLE(
                "apple",
                () -> Items.APPLE,
                () -> Items.GOLDEN_APPLE,
                () -> ModItems.ROTTEN_APPLE.get()
        ),

        PEAR(
                "pear",
                () -> ModItems.PEAR.get(),
                () -> ModItems.GOLDEN_PEAR.get(),
                () -> ModItems.ROTTEN_PEAR.get()
        ),

        ORANGE(
                "orange",
                () -> ModItems.ORANGE.get(),
                () -> ModItems.GOLDEN_ORANGE.get(),
                () -> ModItems.ROTTEN_ORANGE.get()
        );

        public static final Codec<FruitType> CODEC =
                StringRepresentable.fromEnum(FruitType::values);

        private final String name;

        private final Supplier<Item> normalFruit;
        private final Supplier<Item> goldenFruit;
        private final Supplier<Item> rottenFruit;

        FruitType(
                String name,
                Supplier<Item> normalFruit,
                Supplier<Item> goldenFruit,
                Supplier<Item> rottenFruit
        ) {
            this.name = name;
            this.normalFruit = normalFruit;
            this.goldenFruit = goldenFruit;
            this.rottenFruit = rottenFruit;
        }

        @Override
        public String getSerializedName() {
            return name;
        }
    }


    /* =================================================== */
    /* CODEC */
    /* =================================================== */

    public static final MapCodec<FruitLeavesBlock> CODEC =
            RecordCodecBuilder.mapCodec(instance ->
                    instance.group(
                            FruitType.CODEC
                                    .fieldOf("fruit_type")
                                    .forGetter(block -> block.fruitType),

                            propertiesCodec()

                    ).apply(instance, FruitLeavesBlock::new)
            );

    @Override
    public MapCodec<FruitLeavesBlock> codec() {
        return CODEC;
    }


    /* =================================================== */
    /* CONSTRUCTOR */
    /* =================================================== */

    private final FruitType fruitType;

    public FruitLeavesBlock(
            FruitType fruitType,
            Properties properties
    ) {
        super(0.01f, properties);

        this.fruitType = fruitType;

        registerDefaultState(
                defaultBlockState()
                        .setValue(FRUITING, false)
        );
    }


    /* =================================================== */
    /* BLOCK STATE DEFINITION */
    /* =================================================== */

    @Override
    protected void createBlockStateDefinition(
            StateDefinition.Builder<Block, BlockState> builder
    ) {
        super.createBlockStateDefinition(builder);

        builder.add(FRUITING);
    }


    /* =================================================== */
    /* FRUIT HARVESTING */
    /* =================================================== */

    @Override
    protected InteractionResult useWithoutItem(
            BlockState state,
            Level level,
            BlockPos pos,
            Player player,
            BlockHitResult hitResult
    ) {

        // Only harvest with an empty main hand
        if (!player.getMainHandItem().isEmpty()) {
            return InteractionResult.PASS;
        }

        // Check if the leaves have fruit
        if (!state.getValue(FRUITING)) {
            return InteractionResult.PASS;
        }

        // Execute harvesting on the server
        if (level instanceof ServerLevel serverLevel) {

            Item harvestedFruit =
                    getRandomFruit(serverLevel.getRandom());

            boolean harvested = serverLevel.setBlock(
                    pos,
                    state.setValue(FRUITING, false),
                    Block.UPDATE_ALL
            );

            if (harvested) {

                ItemStack stack = new ItemStack(harvestedFruit);

                // Add the fruit to the player inventory
                if (!player.getInventory().add(stack)) {
                    player.drop(stack, false);
                }
            }
        }

        return InteractionResult.SUCCESS;
    }


    /* =================================================== */
    /* FRUIT SELECTION */
    /* =================================================== */

    private Item getRandomFruit(RandomSource random) {

        float value = random.nextFloat();

        // Golden fruit - 1%
        if (value < GOLDEN_CHANCE) {
            return fruitType.goldenFruit.get();
        }

        // Rotten fruit - 10%
        if (value < GOLDEN_CHANCE + ROTTEN_CHANCE) {
            return fruitType.rottenFruit.get();
        }

        // Normal fruit - 89%
        return fruitType.normalFruit.get();
    }


    /* =================================================== */
    /* RANDOM TICKS */
    /* =================================================== */

    @Override
    protected boolean isRandomlyTicking(BlockState state) {
        return true;
    }


    /* =================================================== */
    /* FRUIT GROWTH AND NATURAL FALL */
    /* =================================================== */

    @Override
    protected void randomTick(
            BlockState state,
            ServerLevel level,
            BlockPos pos,
            RandomSource random
    ) {

        // Vanilla leaves decay
        super.randomTick(state, level, pos, random);

        // Check if the leaves still exist
        BlockState currentState = level.getBlockState(pos);

        if (!currentState.is(this)) {
            return;
        }

        // Leaves must be connected to a log
        if (currentState.getValue(DISTANCE) >= 7) {

            if (currentState.getValue(FRUITING)) {
                level.setBlock(
                        pos,
                        currentState.setValue(FRUITING, false),
                        Block.UPDATE_ALL
                );
            }

            return;
        }

        // Fruit growth
        if (!currentState.getValue(FRUITING)) {

            if (random.nextFloat() < REGROW_CHANCE) {

                level.setBlock(
                        pos,
                        currentState.setValue(FRUITING, true),
                        Block.UPDATE_ALL
                );
            }

            // Natural fruit disappearance
        } else {

            if (random.nextFloat() < FRUIT_FALL_CHANCE) {

                level.setBlock(
                        pos,
                        currentState.setValue(FRUITING, false),
                        Block.UPDATE_ALL
                );
            }
        }
    }
}