package dev.bigduckie.simpleserverrules.client.screen;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Checkbox;
import net.minecraft.client.gui.components.StringWidget;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.util.Objects;
import java.util.function.Consumer;

/**
 * Shows server rules and sends the player's answer.
 */
@Environment(EnvType.CLIENT)
public final class RulesScreen extends Screen {
    private static final int PANEL_WIDTH = 288;
    private static final int PADDING = 8;
    private static final int TITLE_HEIGHT = 18;
    private static final int TITLE_GAP = 4;
    private static final int CONTENT_MAX_HEIGHT = 128;
    private static final int CHECKBOX_GAP = 6;
    private static final int BUTTON_GAP = 6;
    private static final int BUTTON_HEIGHT = 20;
    private static final int BUTTON_SPACING = 8;
    private static final int SCREEN_MARGIN = 20;

    private final Screen parent;
    private final Component content;
    private final Component acceptLabel;
    private final Component declineLabel;
    private final Component checkboxLabel;
    private final Consumer<Boolean> onResponse;

    private boolean responded;
    private int panelX;
    private int panelY;
    private int panelWidth;
    private int panelHeight;

    public RulesScreen(Screen parent, String title, String content, String acceptLabel,
                       String declineLabel, String checkboxLabel, Consumer<Boolean> onResponse) {
        super(Component.literal(title));
        this.parent = parent;
        this.content = Component.literal(content);
        this.acceptLabel = Component.literal(acceptLabel);
        this.declineLabel = Component.literal(declineLabel);
        this.checkboxLabel = Component.literal(checkboxLabel);
        this.onResponse = Objects.requireNonNull(onResponse, "onResponse");
    }

    @Override
    protected void init() {
        panelWidth = Math.min(PANEL_WIDTH, Math.max(40, width - SCREEN_MARGIN));
        int innerWidth = Math.max(1, panelWidth - PADDING * 2);

        Button acceptButton = Button.builder(acceptLabel, button -> respond(true))
                .bounds(0, 0, 1, BUTTON_HEIGHT)
                .build();
        acceptButton.active = false;

        Button declineButton = Button.builder(declineLabel, button -> respond(false))
                .bounds(0, 0, 1, BUTTON_HEIGHT)
                .build();

        Checkbox checkbox = Checkbox.builder(checkboxLabel, font)
                .maxWidth(innerWidth)
                .selected(false)
                .onValueChange((widget, selected) -> acceptButton.active = selected)
                .build();

        int fixedHeight = PADDING * 2 + TITLE_HEIGHT + TITLE_GAP + checkbox.getHeight()
                + CHECKBOX_GAP + BUTTON_GAP + BUTTON_HEIGHT;
        int panelMaxHeight = Math.max(1, height - SCREEN_MARGIN);
        int contentHeight = Math.max(1, Math.min(CONTENT_MAX_HEIGHT, panelMaxHeight - fixedHeight));
        panelHeight = fixedHeight + contentHeight;
        panelX = (width - panelWidth) / 2;
        panelY = Math.max(0, (height - panelHeight) / 2);

        int innerX = panelX + PADDING;
        int cursorY = panelY + PADDING;

        StringWidget titleWidget = new StringWidget(innerX, cursorY, innerWidth, TITLE_HEIGHT, getTitle(), font);
        titleWidget.alignCenter();
        addRenderableOnly(titleWidget);
        cursorY += TITLE_HEIGHT + TITLE_GAP;

        RulesContentWidget contentWidget = new RulesContentWidget(font, innerX, cursorY, innerWidth, contentHeight, content);
        addRenderableWidget(contentWidget);
        cursorY += contentHeight + CHECKBOX_GAP;

        checkbox.setX(innerX);
        checkbox.setY(cursorY);
        addRenderableWidget(checkbox);
        cursorY += checkbox.getHeight() + BUTTON_GAP;

        int buttonWidth = Math.max(1, (innerWidth - BUTTON_SPACING) / 2);
        acceptButton.setX(innerX);
        acceptButton.setY(cursorY);
        acceptButton.setWidth(buttonWidth);
        declineButton.setX(innerX + buttonWidth + BUTTON_SPACING);
        declineButton.setY(cursorY);
        declineButton.setWidth(buttonWidth);
        addRenderableWidget(acceptButton);
        addRenderableWidget(declineButton);
    }

    @Override
    public void renderBackground(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        super.renderBackground(guiGraphics, mouseX, mouseY, partialTick);

        if (panelWidth > 0 && panelHeight > 0) {
            guiGraphics.fill(panelX, panelY, panelX + panelWidth, panelY + panelHeight, 0xC0101010);
            guiGraphics.renderOutline(panelX, panelY, panelWidth, panelHeight, 0xFF000000);
        }
    }

    @Override
    public boolean shouldCloseOnEsc() {
        return false;
    }

    @Override
    public void onClose() {
        // The player must choose a button so the server gets an answer.
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    private void respond(boolean agreed) {
        if (responded) {
            return;
        }

        responded = true;
        onResponse.accept(agreed);

        if (minecraft != null) {
            minecraft.setScreen(parent);
        }
    }
}
