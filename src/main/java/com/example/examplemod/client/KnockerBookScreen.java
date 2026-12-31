
package com.example.examplemod.client;

import com.example.examplemod.book.KnockerBook;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.util.FormattedCharSequence;

import java.util.ArrayList;
import java.util.List;

public class KnockerBookScreen extends Screen {

    private static final int BACKGROUND = 0xFF17120F;
    private static final int PANEL = 0xFF29201A;
    private static final int TEXT_COLOR = 0xFFE5D6B8;
    private static final int MUTED_COLOR = 0xFFB3A187;
    private static final int ACCENT_COLOR = 0xFFC6A66B;
    private static final int LINE_COLOR = 0xFF594532;

    private int selectedChapter = 0;
    private int scrollOffset = 0;

    private int bookLeft;
    private int bookTop;
    private int bookWidth;
    private int bookHeight;
    private int leftPanelWidth;
    private int contentX;
    private int contentWidth;
    private int contentTop;
    private int contentBottom;

    public KnockerBookScreen() {
        super(Component.literal(KnockerBook.TITLE));
    }

    @Override
    protected void init() {
        bookWidth = Math.min(460, this.width - 20);
        bookHeight = Math.min(270, this.height - 20);

        bookLeft = (this.width - bookWidth) / 2;
        bookTop = (this.height - bookHeight) / 2;

        leftPanelWidth = Math.min(116, Math.max(82, bookWidth / 3));

        contentX = bookLeft + leftPanelWidth + 12;
        contentWidth = bookLeft + bookWidth - 12 - contentX;

        contentTop = bookTop + 64;
        contentBottom = bookTop + bookHeight - 29;

        int buttonTop = bookTop + 32;
        int buttonHeight = 13;
        int buttonGap = 2;

        for (int i = 0; i < KnockerBook.CHAPTERS.size(); i++) {
            final int chapterIndex = i;

            addRenderableWidget(
                    Button.builder(
                            Component.literal("Chapter " + (i + 1)),
                            button -> {
                                selectedChapter = chapterIndex;
                                scrollOffset = 0;
                            }
                    ).bounds(
                            bookLeft + 6,
                            buttonTop + i * (buttonHeight + buttonGap),
                            leftPanelWidth - 12,
                            buttonHeight
                    ).build()
            );
        }
    }

    @Override
    public void render(
            GuiGraphics guiGraphics,
            int mouseX,
            int mouseY,
            float partialTick
    ) {
        renderBackground(guiGraphics);

        // Main book background
        guiGraphics.fill(
                bookLeft,
                bookTop,
                bookLeft + bookWidth,
                bookTop + bookHeight,
                BACKGROUND
        );

        // Outline
        guiGraphics.fill(
                bookLeft,
                bookTop,
                bookLeft + bookWidth,
                bookTop + 1,
                LINE_COLOR
        );
        guiGraphics.fill(
                bookLeft,
                bookTop + bookHeight - 1,
                bookLeft + bookWidth,
                bookTop + bookHeight,
                LINE_COLOR
        );
        guiGraphics.fill(
                bookLeft,
                bookTop,
                bookLeft + 1,
                bookTop + bookHeight,
                LINE_COLOR
        );
        guiGraphics.fill(
                bookLeft + bookWidth - 1,
                bookTop,
                bookLeft + bookWidth,
                bookTop + bookHeight,
                LINE_COLOR
        );

        // Chapter list panel
        guiGraphics.fill(
                bookLeft + 4,
                bookTop + 25,
                bookLeft + leftPanelWidth,
                bookTop + bookHeight - 5,
                PANEL
        );

        // Reading panel
        guiGraphics.fill(
                bookLeft + leftPanelWidth + 4,
                bookTop + 25,
                bookLeft + bookWidth - 4,
                bookTop + bookHeight - 5,
                PANEL
        );

        // Book title
        guiGraphics.drawString(
                this.font,
                KnockerBook.TITLE,
                bookLeft + 8,
                bookTop + 9,
                ACCENT_COLOR,
                false
        );

        // Author
        guiGraphics.drawString(
                this.font,
                KnockerBook.AUTHOR,
                bookLeft + bookWidth - 8
                        - this.font.width(KnockerBook.AUTHOR),
                bookTop + 9,
                MUTED_COLOR,
                false
        );

        // Header separator
        guiGraphics.fill(
                bookLeft + 5,
                bookTop + 23,
                bookLeft + bookWidth - 5,
                bookTop + 24,
                LINE_COLOR
        );

        if (KnockerBook.CHAPTERS.isEmpty()) {
            guiGraphics.drawString(
                    this.font,
                    "No chapters have been added yet.",
                    contentX,
                    contentTop,
                    TEXT_COLOR,
                    false
            );

            super.render(guiGraphics, mouseX, mouseY, partialTick);
            return;
        }

        selectedChapter = Math.max(
                0,
                Math.min(
                        selectedChapter,
                        KnockerBook.CHAPTERS.size() - 1
                )
        );

        KnockerBook.Chapter chapter =
                KnockerBook.CHAPTERS.get(selectedChapter);

        // Chapter title
        guiGraphics.drawString(
                this.font,
                chapter.title(),
                contentX,
                bookTop + 31,
                ACCENT_COLOR,
                false
        );

        // Chapter subtitle
        guiGraphics.drawString(
                this.font,
                chapter.subtitle(),
                contentX,
                bookTop + 43,
                MUTED_COLOR,
                false
        );

        // Divider beneath the chapter heading
        guiGraphics.fill(
                contentX,
                bookTop + 56,
                bookLeft + bookWidth - 10,
                bookTop + 57,
                LINE_COLOR
        );

        List<FormattedCharSequence> lines = getWrappedLines();

        int visibleLines = Math.max(
                1,
                (contentBottom - contentTop) / this.font.lineHeight
        );

        int maxScroll = Math.max(0, lines.size() - visibleLines);
        scrollOffset = Math.max(0, Math.min(scrollOffset, maxScroll));

        // Chapter text
        for (int i = 0; i < visibleLines; i++) {
            int lineIndex = scrollOffset + i;

            if (lineIndex >= lines.size()) {
                break;
            }

            guiGraphics.drawString(
                    this.font,
                    lines.get(lineIndex),
                    contentX,
                    contentTop + i * this.font.lineHeight,
                    TEXT_COLOR,
                    false
            );
        }

        // Scrolling hint in its own reserved area
        if (maxScroll > 0) {
            guiGraphics.fill(
                    contentX,
                    bookTop + bookHeight - 23,
                    bookLeft + bookWidth - 9,
                    bookTop + bookHeight - 22,
                    LINE_COLOR
            );

            guiGraphics.drawString(
                    this.font,
                    "Scroll to read",
                    contentX,
                    bookTop + bookHeight - 17,
                    MUTED_COLOR,
                    false
            );
        }

        super.render(guiGraphics, mouseX, mouseY, partialTick);
    }

    private List<FormattedCharSequence> getWrappedLines() {
        List<FormattedCharSequence> lines = new ArrayList<>();

        if (KnockerBook.CHAPTERS.isEmpty()) {
            return lines;
        }

        KnockerBook.Chapter chapter =
                KnockerBook.CHAPTERS.get(selectedChapter);

        int wrapWidth = Math.max(20, contentWidth - 8);

        for (String paragraph : chapter.paragraphs()) {
            List<FormattedCharSequence> paragraphLines =
                    this.font.split(
                            Component.literal(paragraph),
                            wrapWidth
                    );

            if (paragraphLines.isEmpty()) {
                lines.add(
                        Component.literal("").getVisualOrderText()
                );
            } else {
                lines.addAll(paragraphLines);
            }

            // Spacing between paragraphs
            lines.add(
                    Component.literal("").getVisualOrderText()
            );
        }

        return lines;
    }

    @Override
    public boolean mouseScrolled(
            double mouseX,
            double mouseY,
            double delta
    ) {
        int contentRight = bookLeft + bookWidth - 4;

        if (mouseX >= contentX
                && mouseX <= contentRight
                && mouseY >= contentTop
                && mouseY <= contentBottom) {

            scrollOffset -= (int) (delta * 3);

            int visibleLines = Math.max(
                    1,
                    (contentBottom - contentTop) / this.font.lineHeight
            );

            int maxScroll = Math.max(
                    0,
                    getWrappedLines().size() - visibleLines
            );

            scrollOffset = Math.max(
                    0,
                    Math.min(scrollOffset, maxScroll)
            );

            return true;
        }

        return super.mouseScrolled(mouseX, mouseY, delta);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
