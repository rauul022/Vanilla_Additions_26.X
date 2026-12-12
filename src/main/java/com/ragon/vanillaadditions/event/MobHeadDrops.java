package com.ragon.vanillaadditions.event;

import com.ragon.vanillaadditions.block.head.ModMobHeads;
import com.ragon.vanillaadditions.block.head.ModSkullType;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.event.entity.living.LivingDropsEvent;
import java.util.Locale;
import java.util.Map;
import java.util.HashMap;

public final class MobHeadDrops {
    private MobHeadDrops() {}
    public static final float DROP_CHANCE = 0.025F;
    private static final Map<String, ModSkullType> BY_VARIANT = new HashMap<>();
    private static final Map<String, ModSkullType> DEFAULTS = new HashMap<>();

    static {
        for (ModSkullType type : ModSkullType.values()) {
            BY_VARIANT.put(type.entityId() + "/" + type.variant(), type);
            DEFAULTS.putIfAbsent(type.entityId(), type);
            if (type.variant().isEmpty() || type.path().equals(type.entityId().substring(10))) {
                DEFAULTS.put(type.entityId(), type);
            }
        }
        DEFAULTS.put("minecraft:axolotl", ModSkullType.AXOLOTL_LEUCISTIC);
        DEFAULTS.put("minecraft:frog", ModSkullType.FROG_TEMPERATE);
        DEFAULTS.put("minecraft:parrot", ModSkullType.PARROT_RED);
        DEFAULTS.put("minecraft:mooshroom", ModSkullType.MOOSHROOM_RED);
    }

    public static void onLivingDrops(LivingDropsEvent event) {
        LivingEntity entity = event.getEntity();
        if (!(entity.level() instanceof ServerLevel level)) return;
        if (!(event.getSource().getEntity() instanceof ServerPlayer)) return;
        if (entity.getRandom().nextFloat() >= DROP_CHANCE) return;
        ModSkullType type = resolve(entity);
        if (type == null) return;
        ItemStack stack = new ItemStack(ModMobHeads.ITEMS.get(type).get());
        ItemEntity item = new ItemEntity(level, entity.getX(), entity.getY(), entity.getZ(), stack);
        item.setDefaultPickUpDelay();
        event.getDrops().add(item);
    }

    public static ModSkullType resolve(LivingEntity entity) {
        String id = entity.getType().builtInRegistryHolder().key().identifier().toString();
        ModSkullType fallback = DEFAULTS.get(id);
        if (fallback == null) return null;
        String variant = switch (id) {
            case "minecraft:cow" -> name(entity.get(DataComponents.COW_VARIANT));
            case "minecraft:pig" -> name(entity.get(DataComponents.PIG_VARIANT));
            case "minecraft:chicken" -> name(entity.get(DataComponents.CHICKEN_VARIANT));
            case "minecraft:cat" -> name(entity.get(DataComponents.CAT_VARIANT));
            case "minecraft:wolf" -> name(entity.get(DataComponents.WOLF_VARIANT));
            case "minecraft:frog" -> name(entity.get(DataComponents.FROG_VARIANT));
            case "minecraft:fox" -> name(entity.get(DataComponents.FOX_VARIANT));
            case "minecraft:axolotl" -> name(entity.get(DataComponents.AXOLOTL_VARIANT));
            case "minecraft:mooshroom" -> name(entity.get(DataComponents.MOOSHROOM_VARIANT));
            case "minecraft:parrot" -> name(entity.get(DataComponents.PARROT_VARIANT));
            case "minecraft:horse" -> name(entity.get(DataComponents.HORSE_VARIANT));
            case "minecraft:llama" -> name(entity.get(DataComponents.LLAMA_VARIANT));
            case "minecraft:rabbit" -> name(entity.get(DataComponents.RABBIT_VARIANT));
            case "minecraft:shulker" -> name(entity.get(DataComponents.SHULKER_COLOR));
            default -> "";
        };
        variant = switch (variant) {
            case "grey" -> "gray";
            case "dark_brown" -> "darkbrown";
            case "leucistic" -> "lucy";
            case "arctic" -> "snow";
            case "evil", "killer_bunny" -> "caerbannog";
            default -> variant;
        };
        return BY_VARIANT.getOrDefault(id + "/" + variant, fallback);
    }

    private static String name(Object value) {
        if (value instanceof Holder<?> holder) {
            return holder.unwrapKey().filter(key -> key.identifier().getNamespace().equals("minecraft"))
                    .map(key -> key.identifier().getPath()).orElse("");
        }
        if (value instanceof StringRepresentable named) return named.getSerializedName();
        if (value instanceof Enum<?> e) return e.name().toLowerCase(Locale.ROOT);
        return "";
    }
}
