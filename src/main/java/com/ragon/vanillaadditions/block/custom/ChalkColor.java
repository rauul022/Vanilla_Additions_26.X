package com.ragon.vanillaadditions.block.custom;

import net.minecraft.util.StringRepresentable;
import net.minecraft.world.item.DyeColor;

import java.util.Locale;

public enum ChalkColor implements StringRepresentable {

    BLEACHED,

    WHITE,
    ORANGE,
    MAGENTA,
    LIGHT_BLUE,
    YELLOW,
    LIME,
    PINK,
    GRAY,
    LIGHT_GRAY,
    CYAN,
    PURPLE,
    BLUE,
    BROWN,
    GREEN,
    RED,
    BLACK;

    @Override
    public String getSerializedName() {
        return name().toLowerCase(Locale.ROOT);
    }

    public static ChalkColor fromDyeColor(DyeColor color) {
        return valueOf(color.name());
    }

    public static ChalkColor fromName(String name) {

        for (ChalkColor color : values()) {

            if (color.getSerializedName().equals(name)) {
                return color;
            }
        }

        return BLEACHED;
    }
}
