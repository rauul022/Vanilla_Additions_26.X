package com.ragon.vanillaadditions.client.renderer;

import com.mojang.serialization.MapCodec;
import com.ragon.vanillaadditions.VanillaAdditions;
import com.ragon.vanillaadditions.block.ModBlocks;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.blockentity.DecoratedPotRenderer;
import net.minecraft.client.renderer.blockentity.state.DecoratedPotRenderState;
import net.minecraft.client.renderer.special.DecoratedPotSpecialRenderer;
import net.minecraft.client.renderer.special.SpecialModelRenderer;
import net.minecraft.client.renderer.texture.MissingTextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.sprite.SpriteGetter;
import net.minecraft.client.resources.model.sprite.SpriteId;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.PotDecorations;

public final class ColoredDecoratedPotRenderer extends DecoratedPotRenderer {
    private static final String PREFIX = "entity/decorated_pot/";

    public ColoredDecoratedPotRenderer(EntityModelSet models, SpriteGetter sprites, DyeColor color) {
        super(models, coloredSprites(sprites, color));
    }

    public static DyeColor getColor(Block block) {
        for (var entry : ModBlocks.DECORATED_POTS.entrySet()) {
            if (entry.getValue().get() == block) return entry.getKey();
        }
        return null;
    }

    private static SpriteGetter coloredSprites(SpriteGetter original, DyeColor color) {
        return sprite -> {
            if (!sprite.atlasLocation().equals(Sheets.DECORATED_POT_BASE.atlasLocation())) {
                return original.get(sprite);
            }
            Identifier texture = sprite.texture();
            Identifier replacement;
            if (sprite.equals(Sheets.DECORATED_POT_BASE)) {
                replacement = Identifier.fromNamespaceAndPath(VanillaAdditions.MOD_ID,
                        PREFIX + color.getName() + "_decorated_pot_base");
            } else if (sprite.equals(Sheets.DECORATED_POT_SIDE)) {
                replacement = Identifier.fromNamespaceAndPath(VanillaAdditions.MOD_ID,
                        PREFIX + color.getName() + "_decorated_pot_side");
            } else if (texture.getPath().startsWith(PREFIX)
                    && ((texture.getNamespace().equals("minecraft")
                         && texture.getPath().endsWith("_pottery_pattern"))
                        || (texture.getNamespace().equals(VanillaAdditions.MOD_ID)
                            && texture.getPath().startsWith(PREFIX + "gilded/")))) {
                replacement = texture.withSuffix("_" + color.getName());
            } else {
                return original.get(sprite);
            }
            TextureAtlasSprite result = original.get(new SpriteId(sprite.atlasLocation(), replacement));
            // Preserve original appearance for missing/third-party permutations.
            if (result == null || result.contents().name().equals(MissingTextureAtlasSprite.getLocation())) {
                return original.get(sprite);
            }
            return result;
        };
    }

    public static final class State extends DecoratedPotRenderState {
        public DyeColor color;
    }

    public record Unbaked(DyeColor color) implements SpecialModelRenderer.Unbaked<PotDecorations> {
        public static final MapCodec<Unbaked> CODEC = DyeColor.CODEC.fieldOf("color")
                .xmap(Unbaked::new, Unbaked::color);

        @Override
        public MapCodec<Unbaked> type() { return CODEC; }

        @Override
        public DecoratedPotSpecialRenderer bake(SpecialModelRenderer.BakingContext context) {
            return new DecoratedPotSpecialRenderer(new ColoredDecoratedPotRenderer(
                    context.entityModelSet(), context.sprites(), color));
        }
    }
}
