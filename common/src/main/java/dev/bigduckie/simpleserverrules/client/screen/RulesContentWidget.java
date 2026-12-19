package dev.bigduckie.simpleserverrules.client.screen;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractScrollWidget;
import net.minecraft.client.gui.narration.NarratedElementType;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.network.chat.Component;
import net.minecraft.util.FormattedCharSequence;

import java.util.List;

/**
 * Shows wrapped, read-only text with a scrollbar.
 */
@Environment(EnvType.CLIENT)
public final class RulesContentWidget extends AbstractScrollWidget {
    private static final int BACKGROUND_COLOR = 0xFF8C8C8C;
    private static final int BORDER_COLOR = 0xFF373737;
    private static final int TEXT_COLOR = 0xFFFFFFFF;

    private final Font font;
    private final int textWidth;
    private final List<FormattedCharSequence> lines;

    public RulesContentWidget(Font font, int x, int y, int width, int height, Component content) {
        super(x, y, width, height, content);

        this.font = font;
        this.textWidth = Math.max(1, width - totalInnerPadding() - scrollbarWidth());
        this.lines = font.split(content, textWidth);
    }

    @Override
    protected int getInnerHeight() {
        return lines.size() * font.lineHeight + totalInnerPadding();
    }

    @Override
    protected double scrollRate() {
        return font.lineHeight * 2.0;
    }

    @Override
    protected void renderBackground(GuiGraphics guiGraphics) {
        guiGraphics.fill(getX(), getY(), getX() + width, getY() + height, BACKGROUND_COLOR);
        guiGraphics.renderOutline(getX(), getY(), width, height, BORDER_COLOR);
    }

    @Override
    protected void renderContents(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        int textX = getX() + innerPadding();
        int textY = getY() + innerPadding();

        for (int i = 0; i < lines.size(); i++) {
            guiGraphics.drawString(font, lines.get(i), textX, textY + i * font.lineHeight, TEXT_COLOR, true);
        }
    }

    @Override
    protected void updateWidgetNarration(NarrationElementOutput output) {
        output.add(NarratedElementType.TITLE, getMessage());
    }
}
