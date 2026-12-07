package com.ragon.vanillaadditions.block.custom;

public record ChalkFace(
        ChalkColor color,
        ChalkPattern pattern
) {

    public ChalkFace next() {

        return new ChalkFace(
                color,
                pattern.next()
        );
    }

    public ChalkFace previous() {

        return new ChalkFace(
                color,
                pattern.previous()
        );
    }
}
