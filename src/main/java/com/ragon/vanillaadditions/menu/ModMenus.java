package com.ragon.vanillaadditions.menu;

import com.ragon.vanillaadditions.VanillaAdditions;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

public final class ModMenus {
    public static final DeferredRegister<MenuType<?>> MENUS = DeferredRegister.create(Registries.MENU, VanillaAdditions.MOD_ID);
    public static final DeferredHolder<MenuType<?>, MenuType<SawmillMenu>> SAWMILL = MENUS.register("sawmill", () -> new MenuType<>(SawmillMenu::new, FeatureFlags.DEFAULT_FLAGS));
    public static void register(IEventBus bus) { MENUS.register(bus); }
}
