package com.ragon.vanillaadditions.menu;

import com.ragon.vanillaadditions.VanillaAdditions;
import net.minecraft.core.registries.Registries;
import java.util.Map;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

public final class ModMenus {
    public static final DeferredRegister<MenuType<?>> MENUS = DeferredRegister.create(Registries.MENU, VanillaAdditions.MOD_ID);
    public static final DeferredHolder<MenuType<?>, MenuType<SawmillMenu>> SAWMILL = MENUS.register("sawmill", () -> new MenuType<>(SawmillMenu::new, FeatureFlags.DEFAULT_FLAGS));
    public static final Map<Integer, DeferredHolder<MenuType<?>, MenuType<MetalChestMenu>>> METAL_CHESTS =
            Map.of(36, chest(36), 45, chest(45), 72, chest(72), 90, chest(90));

    private static DeferredHolder<MenuType<?>, MenuType<MetalChestMenu>> chest(int size) {
        return MENUS.register("chest_" + size, () -> new MenuType<>(
                (id, player) -> openMetalChest(id, player, new SimpleContainer(size)), FeatureFlags.DEFAULT_FLAGS));
    }

    public static MetalChestMenu openMetalChest(int id, Inventory player, Container storage) {
        int size = storage.getContainerSize();
        return new MetalChestMenu(METAL_CHESTS.get(size).get(), id, player, storage, size / 9);
    }

    public static void register(IEventBus bus) { MENUS.register(bus); }
}
