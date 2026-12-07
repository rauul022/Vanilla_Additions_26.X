package com.ragon.vanillaadditions.block.custom;

import net.minecraft.util.StringRepresentable;

import java.util.Locale;

public enum ChalkPattern implements StringRepresentable {

    DOT,

    VERTICAL_LINE_MIDDLE,
    ROTATED_LINE_MIDDLE,

    CORNER_0,
    CORNER_1,
    CORNER_2,
    CORNER_3,

    T_CROSS_0,
    T_CROSS_1,
    T_CROSS_2,
    T_CROSS_3,

    PLUS,

    DIAGONAL_LINE_LEFT,
    DIAGONAL_LINE_RIGHT,

    X,

    LINE_EDGE_0,
    LINE_EDGE_1,
    LINE_EDGE_2,
    LINE_EDGE_3,

    TRIANGLE_0,
    TRIANGLE_1,
    TRIANGLE_2,
    TRIANGLE_3,

    CIRCLE,
    SQUARE,

    BLOCK_CORNER_0,
    BLOCK_CORNER_1,
    BLOCK_CORNER_2,
    BLOCK_CORNER_3,

    ARCH_0,
    ARCH_1,
    ARCH_2,
    ARCH_3;

    private static final ChalkPattern[] PATTERNS = values();

    @Override
    public String getSerializedName() {
        return name().toLowerCase(Locale.ROOT);
    }

    public ChalkPattern next() {
        return PATTERNS[(ordinal() + 1) % PATTERNS.length];
    }

    public ChalkPattern previous() {
        return PATTERNS[
                (ordinal() + PATTERNS.length - 1)
                        % PATTERNS.length
                ];
    }
}
