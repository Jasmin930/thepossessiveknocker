
package com.example.examplemod.client;

import com.example.examplemod.network.ChooseKnockerDialoguePacket;
import com.example.examplemod.network.NetworkHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.util.FormattedCharSequence;

import java.util.ArrayList;
import java.util.List;

public class KnockerDialogueScreen extends Screen {

    private String greeting;
    private int reputation;

    private static final int BUTTON_WIDTH = 210;
    private static final int BUTTON_HEIGHT = 20;

    private KnockerDialogueScreen(
            String greeting,
            int reputation
    ) {
        super(Component.literal("Knocker"));
        this.greeting = greeting;
        this.reputation = reputation;
    }

    public static void open(
            String greeting,
            int reputation
    ) {
        Minecraft.getInstance().setScreen(
                new KnockerDialogueScreen(
                        greeting,
                        reputation
                )
        );
    }

    public static void updateCurrent(String text, int reputation) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.screen instanceof KnockerDialogueScreen screen) {
            screen.greeting = text;
            screen.reputation = reputation;
            screen.clearWidgets();
            screen.init();
        }
    }

    @Override
    protected void init() {

        int buttonWidth = Math.min(
                BUTTON_WIDTH,
                this.width - 20
        );

        int x = (this.width - buttonWidth) / 2;

        /*
         * Собираем доступные варианты.
         */
        List<String> labels = new ArrayList<>();
        List<Integer> options = new ArrayList<>();

        labels.add("Talk");
        options.add(0);

        labels.add("Ask about his past");
        options.add(1);

        if (reputation >= 40) {

            labels.add("Ask him to help");
            options.add(2);

            labels.add("Give him food");
            options.add(3);

            labels.add("Give him a weapon");
            options.add(4);
        }

        if (reputation >= 60) {

            labels.add("Stay with him");
            options.add(5);
        }

        if (reputation >= 80) {

            labels.add("Ask what he remembers");
            options.add(6);
        }

        labels.add("Leave");
        options.add(7);

        /*
         * Получаем тот же greeting,
         * который реально будет отображаться.
         */
        int textWidth = Math.min(
                320,
                this.width - 40
        );

        List<FormattedCharSequence> lines =
                this.font.split(
                        Component.literal(greeting),
                        textWidth
                );

        /*
         * Заголовок и репутация занимают
         * верхнюю часть экрана.
         */
        int titleY = 20;
        int reputationY = 38;

        /*
         * Greeting начинается после репутации.
         */
        int textY = 58;

        /*
         * Каждый ряд текста занимает примерно 10 px.
         */
        int textHeight = Math.max(
                10,
                lines.size() * 10
        );

        /*
         * Небольшой отступ после greeting.
         */
        int buttonsTop = textY + textHeight + 12;

        /*
         * Сколько места осталось под кнопки.
         */
        int bottomMargin = 8;

        int availableHeight =
                this.height
                        - buttonsTop
                        - bottomMargin;

        /*
         * Если места достаточно —
         * используем нормальный промежуток.
         *
         * Если места мало —
         * уменьшаем промежуток.
         */
        int spacing = 4;

        int normalButtonBlockHeight =
                labels.size() * BUTTON_HEIGHT
                        + (labels.size() - 1) * spacing;

        if (normalButtonBlockHeight > availableHeight) {

            spacing = 2;

            int compactButtonBlockHeight =
                    labels.size() * BUTTON_HEIGHT
                            + (labels.size() - 1) * spacing;

            /*
             * Если даже компактный вариант
             * не помещается, поднимаем кнопки.
             */
            if (compactButtonBlockHeight > availableHeight) {

                int requiredHeight =
                        compactButtonBlockHeight;

                buttonsTop =
                        Math.max(
                                58,
                                this.height
                                        - requiredHeight
                                        - bottomMargin
                        );
            }
        }

        /*
         * Дополнительная защита:
         * кнопки никогда не должны начинаться
         * слишком высоко и залезать на заголовок.
         */
        buttonsTop = Math.max(
                buttonsTop,
                58 + textHeight + 4
        );

        /*
         * Проверяем нижнюю границу ещё раз.
         */
        int totalButtonHeight =
                labels.size() * BUTTON_HEIGHT
                        + (labels.size() - 1) * spacing;

        int maximumButtonTop =
                this.height
                        - totalButtonHeight
                        - bottomMargin;

        if (buttonsTop > maximumButtonTop) {

            buttonsTop = Math.max(
                    58 + textHeight + 4,
                    maximumButtonTop
            );
        }

        /*
         * Создаём кнопки.
         */
        for (int i = 0; i < labels.size(); i++) {

            int y =
                    buttonsTop
                            + i * (BUTTON_HEIGHT + spacing);

            addChoice(
                    x,
                    y,
                    buttonWidth,
                    labels.get(i),
                    options.get(i)
            );
        }
    }

    private void addChoice(
            int x,
            int y,
            int width,
            String label,
            int option
    ) {
        this.addRenderableWidget(
                Button.builder(
                                Component.literal(label),
                                button -> choose(option)
                        )
                        .bounds(
                                x,
                                y,
                                width,
                                BUTTON_HEIGHT
                        )
                        .build()
        );
    }

    private void choose(int option) {

        this.greeting = "Knocker is thinking...";
        this.clearWidgets();
        this.init();
        this.setFocused(null);

        NetworkHandler.CHANNEL.sendToServer(
                new ChooseKnockerDialoguePacket(option)
        );
    }

    @Override
    public void render(
            GuiGraphics graphics,
            int mouseX,
            int mouseY,
            float partialTick
    ) {
        this.renderBackground(graphics);

        /*
         * Заголовок.
         */
        graphics.drawCenteredString(
                this.font,
                this.title,
                this.width / 2,
                20,
                0xD9C6E8
        );

        /*
         * Репутация.
         */
        graphics.drawCenteredString(
                this.font,
                Component.literal(
                        "Reputation: "
                                + reputation
                                + "/100"
                ),
                this.width / 2,
                38,
                0x9E9E9E
        );

        /*
         * Перенос длинной реплики.
         */
        int textWidth = Math.min(
                320,
                this.width - 40
        );

        List<FormattedCharSequence> lines =
                this.font.split(
                        Component.literal(greeting),
                        textWidth
                );

        int textY = 58;

        for (FormattedCharSequence line : lines) {

            graphics.drawCenteredString(
                    this.font,
                    line,
                    this.width / 2,
                    textY,
                    0xF0EDF4
            );

            textY += 10;
        }

        /*
         * Кнопки.
         */
        super.render(
                graphics,
                mouseX,
                mouseY,
                partialTick
        );
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}

