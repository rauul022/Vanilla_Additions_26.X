package com.ragon.vanillaadditions.client.screen;

import com.ragon.vanillaadditions.VanillaAdditions;
import com.ragon.vanillaadditions.menu.MetalChestMenu;
import com.ragon.vanillaadditions.menu.ModMenus;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;

public final class MetalChestScreen extends AbstractContainerScreen<MetalChestMenu> {
    private final Identifier texture;

    public static void register(IEventBus bus) {
        var screens = DependentDeferredRegister.createMenuScreens(VanillaAdditions.MOD_ID);
        for (var menu : ModMenus.METAL_CHESTS.values()) {
            // The registry requires a distinct factory object for every menu type.
            screens.registerScreen(menu, new MenuScreens.ScreenConstructor<MetalChestMenu, MetalChestScreen>() {
                @Override
                public MetalChestScreen create(MetalChestMenu container, Inventory inventory, Component title) {
                    return new MetalChestScreen(container, inventory, title);
                }
            });
        }
        screens.register(bus);
    }

    public MetalChestScreen(MetalChestMenu menu, Inventory player, Component title) {
        super(menu, player, title, 176, 112 + 18 * menu.getRowCount());
        texture = Identifier.fromNamespaceAndPath(VanillaAdditions.MOD_ID,
                "textures/gui/container/chest_" + menu.getRowCount() * 9 + ".png");
        inventoryLabelY = imageHeight - 93;
    }

    @Override
    public boolean mouseScrolled(double x, double y, double dx, double dy) {
        if (super.mouseScrolled(x, y, dx, dy)) return true;
        if (height >= imageHeight || dy == 0) return false;
        int offset = Math.clamp(topPos + (int)Math.copySign(18, dy), height - imageHeight, 0);
        if (offset != topPos) {
            topPos = offset;
            updateSlotWidgets();
        }
        return true;
    }

    @Override
    public void extractBackground(GuiGraphicsExtractor graphics) {
        super.extractBackground(graphics);
        graphics.blit(GuiPipeline.TEXTURED, texture, leftPos, topPos, 0F, 0F,
                imageWidth, imageHeight, 256, imageHeight > 256 ? 512 : 256);
    }
}
