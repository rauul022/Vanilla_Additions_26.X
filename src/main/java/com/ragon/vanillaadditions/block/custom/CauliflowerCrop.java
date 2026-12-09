package com.ragon.vanillaadditions.block.custom;

import com.mojang.serialization.MapCodec;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;

public class CauliflowerCrop extends CropBase {

    public static final MapCodec<CauliflowerCrop> CODEC =
            simpleCodec(CauliflowerCrop::new);

    public static final int MAX_AGE = 6;

    public static final IntegerProperty AGE =
            IntegerProperty.create("age", 0, MAX_AGE);

    public CauliflowerCrop(Properties properties) {
        super(properties);

        registerDefaultState(
                stateDefinition.any()
                        .setValue(AGE, 0)
        );
    }

    @Override
    public MapCodec<CauliflowerCrop> codec() {
        return CODEC;
    }

    @Override
    protected void createBlockStateDefinition(
            StateDefinition.Builder<Block, BlockState> builder
    ) {
        builder.add(AGE);
    }

    @Override
    protected IntegerProperty ageProperty() {
        return AGE;
    }

    @Override
    protected int maxAge() {
        return MAX_AGE;
    }
}