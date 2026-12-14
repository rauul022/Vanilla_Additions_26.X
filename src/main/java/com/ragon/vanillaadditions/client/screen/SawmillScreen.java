package com.ragon.vanillaadditions.client.screen;

import com.ragon.vanillaadditions.VanillaAdditions;
import com.ragon.vanillaadditions.menu.ModMenus;
import com.ragon.vanillaadditions.menu.SawmillMenu;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ServerboundContainerButtonClickPacket;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;

public final class SawmillScreen extends AbstractContainerScreen<SawmillMenu> {
    private static final Identifier BG =
            id("textures/gui/container/sawmill.png");

    private static final Identifier RECIPE =
            id("container/recipe");

    private static final Identifier SELECTED =
            id("container/recipe_selected");

    private static final Identifier HIGHLIGHT =
            id("container/recipe_highlighted");

    private static final Identifier SCROLLER =
            id("container/scroller");

    private static final Identifier DISABLED =
            id("container/scroller_disabled");

    private static final DependentDeferredRegister.MenuScreen SCREENS = DependentDeferredRegister.createMenuScreens(VanillaAdditions.MOD_ID);
    static { SCREENS.registerScreen(ModMenus.SAWMILL, SawmillScreen::new); }
    public static void register(IEventBus bus) { SCREENS.register(bus); }
    private int row;
    private boolean dragging;
    private static Identifier id(String path) { return Identifier.fromNamespaceAndPath(VanillaAdditions.MOD_ID,path); }
    public SawmillScreen(SawmillMenu menu, Inventory inventory, Component title) { super(menu,inventory,title); }
    private int maxRow() { return Math.max(0, (menu.recipes().size()+3)/4-3); }
    private void clampRow() { row=Math.clamp(row,0,maxRow()); }
    @Override public void extractBackground(GuiGraphicsExtractor graphics) {
        super.extractBackground(graphics);
        clampRow();
        graphics.blit(GuiPipeline.TEXTURED, BG, leftPos, topPos, 0, 0, imageWidth, imageHeight, 256, 256);
        int x = leftPos+52, y=topPos+14;
        int mx=graphics.mouseX(), my=graphics.mouseY();
        var recipes=menu.recipes();
        for (int i=0;i<12;i++) {
            int index=4*row+i;
            if (index>=recipes.size()) break;
            int rx=x+(i%4)*16, ry=y+(i/4)*18;
            boolean hovered=mx>=rx && mx<rx+16 && my>=ry && my<ry+18;
            graphics.blitSprite(GuiPipeline.TEXTURED, index==menu.selectedIndex()?SELECTED:hovered?HIGHLIGHT:RECIPE, rx,ry,16,18);
            var stack=recipes.get(index).stack();
            graphics.fakeItem(stack,rx,ry+1);
        }
        int dy=maxRow()==0?0:Math.round(39f*row/maxRow());
        graphics.blitSprite(GuiPipeline.TEXTURED,maxRow()==0?DISABLED:SCROLLER,leftPos+119,topPos+15+dy,12,15);
    }
    private void scrollAt(double y) { row=Math.clamp((int)Math.round((y-topPos-22.5)*maxRow()/39.0),0,maxRow()); }
    @Override
    public boolean mouseClicked(
            MouseButtonEvent event,
            boolean doubleClick
    ) {

        clampRow();

        double x = event.x() - leftPos;
        double y = event.y() - topPos;

        if (event.button() == 0) {

            /* SCROLLER */

            if (x >= 119 && x < 131
                    && y >= 15 && y < 69
                    && maxRow() > 0) {

                dragging = true;
                scrollAt(event.y());

                return true;
            }

            /* RECIPE SELECTION */

            for (int i = 0; i < 12; i++) {

                int index = row * 4 + i;

                if (index >= menu.recipes().size()) {
                    break;
                }

                int recipeX = 52 + (i % 4) * 16;
                int recipeY = 14 + (i / 4) * 18;

                if (x >= recipeX && x < recipeX + 16
                        && y >= recipeY && y < recipeY + 18) {

                    System.out.println(
                            "[SAWMILL CLIENT] Selected recipe: "
                                    + index
                    );

                    if (minecraft.getConnection() != null) {

                        minecraft.getConnection().send(
                                new ServerboundContainerButtonClickPacket(
                                        menu.containerId,
                                        index
                                )
                        );

                        return true;
                    }
                }
            }
        }

        return super.mouseClicked(event, doubleClick);
    }
    @Override public boolean mouseDragged(MouseButtonEvent event,double dx,double dy) {
        if(dragging && event.button()==0) { scrollAt(event.y()); return true; }
        return super.mouseDragged(event,dx,dy);
    }
    @Override public boolean mouseReleased(MouseButtonEvent event) {
        dragging=false; return super.mouseReleased(event);
    }
    @Override public boolean mouseScrolled(double x,double y,double dx,double dy) {
        if(maxRow()>0 && x>=leftPos+52 && x<leftPos+131 && y>=topPos+14 && y<topPos+69) {
            row=Math.clamp(row-(int)Math.signum(dy),0,maxRow()); return true;
        }
        return super.mouseScrolled(x,y,dx,dy);
    }
}
