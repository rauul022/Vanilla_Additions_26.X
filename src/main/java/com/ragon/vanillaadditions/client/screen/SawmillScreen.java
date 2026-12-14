package com.ragon.vanillaadditions.client.screen;

import com.ragon.vanillaadditions.VanillaAdditions;
import com.ragon.vanillaadditions.menu.ModMenus;
import com.ragon.vanillaadditions.menu.SawmillMenu;
import com.ragon.vanillaadditions.network.SawmillSelectionPayload;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.network.ClientPacketDistributor;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;

public final class SawmillScreen
        extends AbstractContainerScreen<SawmillMenu> {

    /* =================================================== */
    /* TEXTURES                                            */
    /* =================================================== */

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

    /* =================================================== */
    /* CONSTANTS                                           */
    /* =================================================== */

    private static final int RECIPE_X = 52;
    private static final int RECIPE_Y = 14;

    private static final int COLUMNS = 4;
    private static final int VISIBLE_ROWS = 3;

    private static final int CELL_WIDTH = 16;
    private static final int CELL_HEIGHT = 18;

    private static final int VISIBLE_RECIPES =
            COLUMNS * VISIBLE_ROWS;

    private final Button[] recipeButtons =
            new Button[VISIBLE_RECIPES];

    private int row;
    private boolean dragging;

    /* =================================================== */
    /* REGISTRATION                                        */
    /* =================================================== */

    private static final DependentDeferredRegister.MenuScreen
            SCREENS =
            DependentDeferredRegister.createMenuScreens(
                    VanillaAdditions.MOD_ID
            );

    static {
        SCREENS.registerScreen(
                ModMenus.SAWMILL,
                SawmillScreen::new
        );
    }

    public static void register(IEventBus bus) {
        SCREENS.register(bus);
    }

    private static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(
                VanillaAdditions.MOD_ID,
                path
        );
    }

    /* =================================================== */
    /* CONSTRUCTOR                                         */
    /* =================================================== */

    public SawmillScreen(
            SawmillMenu menu,
            Inventory inventory,
            Component title
    ) {
        super(menu, inventory, title);
    }

    /* =================================================== */
    /* INITIALIZE RECIPE BUTTONS                           */
    /* =================================================== */

    @Override
    protected void init() {

        super.init();

        for (int i = 0; i < VISIBLE_RECIPES; i++) {

            final int cell = i;

            int x = leftPos + RECIPE_X
                    + (i % COLUMNS) * CELL_WIDTH;

            int y = topPos + RECIPE_Y
                    + (i / COLUMNS) * CELL_HEIGHT;

            Button button = Button.builder(
                            Component.empty(),
                            pressed -> selectRecipe(cell)
                    )
                    .bounds(
                            x,
                            y,
                            CELL_WIDTH,
                            CELL_HEIGHT
                    )
                    .build();

            recipeButtons[i] = button;

            // Register interaction without drawing
            // the default Minecraft button texture.
            addWidget(button);
        }

        updateRecipeButtons();
    }

    /* =================================================== */
    /* UPDATE BUTTONS                                      */
    /* =================================================== */

    private void updateRecipeButtons() {

        clampRow();

        var recipes = menu.recipes();

        for (int i = 0; i < VISIBLE_RECIPES; i++) {

            Button button = recipeButtons[i];

            if (button == null) {
                continue;
            }

            int index = row * COLUMNS + i;

            boolean available = index < recipes.size();

            button.active = available;

            if (available) {
                button.setMessage(
                        recipes.get(index)
                                .stack()
                                .getHoverName()
                );
            }
        }
    }

    /* =================================================== */
    /* SELECT RECIPE                                       */
    /* =================================================== */

    private void selectRecipe(int cell) {

        int index = row * COLUMNS + cell;

        VanillaAdditions.LOGGER.info(
                "[SAWMILL CLIENT] Button pressed: {}",
                index
        );

        if (index < 0 || index >= menu.recipes().size()) {
            return;
        }

        if (minecraft.player == null
                || minecraft.getConnection() == null) {
            return;
        }

        ClientPacketDistributor.sendToServer(
                new SawmillSelectionPayload(
                        menu.containerId,
                        index
                )
        );

        VanillaAdditions.LOGGER.info(
                "[SAWMILL CLIENT] Payload sent: {}",
                index
        );
    }

    /* =================================================== */
    /* SCROLL                                              */
    /* =================================================== */

    private int maxRow() {

        return Math.max(
                0,
                (menu.recipes().size() + COLUMNS - 1)
                        / COLUMNS - VISIBLE_ROWS
        );
    }

    private void clampRow() {
        row = Math.clamp(row, 0, maxRow());
    }

    private void scrollAt(double mouseY) {

        row = Math.clamp(
                (int) Math.round(
                        (mouseY - topPos - 22.5)
                                * maxRow() / 39.0
                ),
                0,
                maxRow()
        );

        updateRecipeButtons();
    }

    /* =================================================== */
    /* RENDER                                              */
    /* =================================================== */

    @Override
    public void extractBackground(
            GuiGraphicsExtractor graphics
    ) {

        super.extractBackground(graphics);

        updateRecipeButtons();

        graphics.blit(
                GuiPipeline.TEXTURED,
                BG,
                leftPos,
                topPos,
                0,
                0,
                imageWidth,
                imageHeight,
                256,
                256
        );

        int mouseX = graphics.mouseX();
        int mouseY = graphics.mouseY();

        var recipes = menu.recipes();

        for (int i = 0; i < VISIBLE_RECIPES; i++) {

            int index = row * COLUMNS + i;

            if (index >= recipes.size()) {
                break;
            }

            int x = leftPos + RECIPE_X
                    + (i % COLUMNS) * CELL_WIDTH;

            int y = topPos + RECIPE_Y
                    + (i / COLUMNS) * CELL_HEIGHT;

            boolean hovered =
                    mouseX >= x
                            && mouseX < x + CELL_WIDTH
                            && mouseY >= y
                            && mouseY < y + CELL_HEIGHT;

            Identifier sprite;

            if (index == menu.selectedIndex()) {

                sprite = SELECTED;

            } else if (hovered) {

                sprite = HIGHLIGHT;

            } else {

                sprite = RECIPE;
            }

            graphics.blitSprite(
                    GuiPipeline.TEXTURED,
                    sprite,
                    x,
                    y,
                    CELL_WIDTH,
                    CELL_HEIGHT
            );

            graphics.fakeItem(
                    recipes.get(index).stack(),
                    x,
                    y + 1
            );
        }

        int offset = maxRow() == 0
                ? 0
                : Math.round(39f * row / maxRow());

        graphics.blitSprite(
                GuiPipeline.TEXTURED,
                maxRow() == 0 ? DISABLED : SCROLLER,
                leftPos + 119,
                topPos + 15 + offset,
                12,
                15
        );
    }

    /* =================================================== */
    /* MOUSE CLICK                                         */
    /* =================================================== */

    @Override
    public boolean mouseClicked(
            MouseButtonEvent event,
            boolean doubleClick
    ) {

        updateRecipeButtons();

        double x = event.x() - leftPos;
        double y = event.y() - topPos;

        if (event.button() == 1) {

            /* =================================================== */
            /* SCROLLER                                            */
            /* =================================================== */

            if (x >= 119 && x < 131
                    && y >= 15 && y < 69
                    && maxRow() > 0) {

                dragging = true;

                scrollAt(event.y());

                return true;
            }

            /* =================================================== */
            /* RECIPE SELECTION                                    */
            /* =================================================== */

            double recipeX = x - RECIPE_X;
            double recipeY = y - RECIPE_Y;

            if (recipeX >= 0
                    && recipeX < COLUMNS * CELL_WIDTH
                    && recipeY >= 0
                    && recipeY < VISIBLE_ROWS * CELL_HEIGHT) {

                int column = (int) recipeX / CELL_WIDTH;
                int localRow = (int) recipeY / CELL_HEIGHT;

                int cell = localRow * COLUMNS + column;

                int index = row * COLUMNS + cell;

                if (index >= 0
                        && index < menu.recipes().size()) {

                    VanillaAdditions.LOGGER.info(
                            "[SAWMILL CLICK] Row: {} | Column: {} | Recipe: {}",
                            localRow,
                            column,
                            index
                    );

                    selectRecipe(cell);

                    return true;
                }
            }
        }

        return super.mouseClicked(event, doubleClick);
    }

    /* =================================================== */
    /* MOUSE DRAGGED                                       */
    /* =================================================== */

    @Override
    public boolean mouseDragged(
            MouseButtonEvent event,
            double dx,
            double dy
    ) {

        if (dragging && event.button() == 1) {

            scrollAt(event.y());

            return true;
        }

        return super.mouseDragged(event, dx, dy);
    }

    /* =================================================== */
    /* MOUSE RELEASED                                      */
    /* =================================================== */

    @Override
    public boolean mouseReleased(MouseButtonEvent event) {

        dragging = false;

        return super.mouseReleased(event);
    }

    /* =================================================== */
    /* MOUSE SCROLLED                                      */
    /* =================================================== */

    @Override
    public boolean mouseScrolled(
            double x,
            double y,
            double dx,
            double dy
    ) {

        if (maxRow() > 0
                && x >= leftPos + 52
                && x < leftPos + 131
                && y >= topPos + 14
                && y < topPos + 69) {

            row = Math.clamp(
                    row - (int) Math.signum(dy),
                    0,
                    maxRow()
            );

            updateRecipeButtons();

            return true;
        }

        return super.mouseScrolled(x, y, dx, dy);
    }
}