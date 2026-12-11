package com.ragon.vanillaadditions.block.custom;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;

public class CabbageCrop extends CropBase {

    public static final IntegerProperty AGE =
            IntegerProperty.create("age", 0, 6);

    public CabbageCrop(Properties properties) {
        super(properties);

        registerDefaultState(
                stateDefinition.any()
                        .setValue(AGE, 0)
        );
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
        return 6;
    }
}