package com.example.examplemod.reputation;

import com.example.examplemod.entity.PossessiveKnockerEntity;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.FORGE)
public class KnockerGiftManager {

    /*
     * Минимальный интервал между подарками
     * одному игроку.
     *
     * 20 тиков = 1 секунда.
     *
     * 20 * 60 * 5 = 5 минут.
     */
    private static final long MIN_GIFT_COOLDOWN =
            20L * 60L * 5L;

    /*
     * Чтобы подарки не появлялись у всех игроков
     * одновременно, храним отдельный cooldown
     * для каждого игрока.
     */
    private static final Map<UUID, Long> GIFT_COOLDOWNS =
            new HashMap<>();

    private KnockerGiftManager() {
    }

    @SubscribeEvent
    public static void onServerTick(
            TickEvent.ServerTickEvent event
    ) {

        if (event.phase != TickEvent.Phase.END) {
            return;
        }

        /*
         * Проверяем только раз в секунду.
         */
        if (event.getServer().getTickCount() % 20 != 0) {
            return;
        }

        for (ServerLevel level :
                event.getServer().getAllLevels()) {

            for (ServerPlayer player :
                    level.players()) {

                checkGiftForPlayer(
                        player,
                        level
                );
            }
        }
    }

    private static void checkGiftForPlayer(
            ServerPlayer player,
            ServerLevel level
    ) {

        /*
         * Подарки доступны только при репутации 100.
         */
        if (KnockerReputationManager
                .getReputation(player) < 100) {

            return;
        }

        UUID playerUUID =
                player.getUUID();

        long currentTime =
                level.getGameTime();

        long cooldown =
                GIFT_COOLDOWNS.getOrDefault(
                        playerUUID,
                        0L
                );

        if (currentTime < cooldown) {
            return;
        }

        /*
         * Ищем Кнокера рядом с игроком.
         *
         * Радиус 16 блоков.
         */
        PossessiveKnockerEntity knocker = null;

        double nearestDistance =
                Double.MAX_VALUE;

        for (PossessiveKnockerEntity candidate :
                level.getEntitiesOfClass(
                        PossessiveKnockerEntity.class,
                        player.getBoundingBox()
                                .inflate(16.0D)
                )) {

            if (!candidate.isAlive()) {
                continue;
            }

            double distance =
                    candidate.distanceToSqr(player);

            if (distance < nearestDistance) {

                nearestDistance = distance;
                knocker = candidate;
            }
        }

        /*
         * Если рядом нет Кнокера —
         * подарок не появляется.
         */
        if (knocker == null) {
            return;
        }

        /*
         * Подарок НЕ будет происходить постоянно.
         *
         * После окончания cooldown есть
         * 3% шанс сработать в эту секунду.
         *
         * В среднем это будет довольно редким событием.
         */
        if (level.getRandom().nextInt(100) >= 3) {
            return;
        }

        giveGift(
                player,
                level
        );
        KnockerReputationManager.recordGift(player, diamondGiftValue());

        /*
         * Новый cooldown:
         *
         * 5 минут + случайно до ещё 5 минут.
         *
         * Поэтому подарки не будут идти
         * по строгому таймеру.
         */
        long randomExtraTime =
                level.getRandom().nextInt(
                        20 * 60 * 5
                );

        GIFT_COOLDOWNS.put(
                playerUUID,
                currentTime
                        + MIN_GIFT_COOLDOWN
                        + randomExtraTime
        );
    }

    private static int diamondGiftValue() { return 6; }

    private static void giveGift(
            ServerPlayer player,
            ServerLevel level
    ) {

        /*
         * 20% — алмаз.
         * 80% — 5 железных слитков.
         */
        boolean diamond =
                level.getRandom().nextInt(100) < 20;

        ItemStack gift;

        String message;

        if (diamond) {

            gift = new ItemStack(
                    Items.DIAMOND,
                    1
            );

            message =
                    getRandomDiamondMessage();

        } else {

            gift = new ItemStack(
                    Items.IRON_INGOT,
                    5
            );

            message =
                    getRandomIronMessage();
        }

        /*
         * Сначала пытаемся положить подарок
         * непосредственно в инвентарь игрока.
         */
        boolean added =
                player.getInventory()
                        .add(gift.copy());

        /*
         * Если инвентарь заполнен,
         * предмет выпадает у ног игрока.
         */
        if (!added) {

            ItemEntity itemEntity =
                    new ItemEntity(
                            level,
                            player.getX(),
                            player.getY() + 0.5D,
                            player.getZ(),
                            gift
                    );

            itemEntity.setDefaultPickUpDelay();

            level.addFreshEntity(
                    itemEntity
            );
        }

        /*
         * Небольшой звуковой эффект.
         */
        level.playSound(
                null,
                player.blockPosition(),
                SoundEvents.ITEM_PICKUP,
                SoundSource.PLAYERS,
                0.8F,
                1.0F
        );

        /*
         * Реплика Кнокера.
         */
        player.sendSystemMessage(
                Component.literal(
                        "Knocker: \"" +
                                message +
                                "\""
                )
        );
    }

    private static String getRandomDiamondMessage() {

        String[] messages = {

                "I found something for you.",
                "You deserve something nice.",
                "I'd do anything to make you happy. I love you.",
                "I wanted to bring you something special.",
                "I hope you like it.",
                "I saw this and thought of you.",
                "You should have this.",
                "I'll do whatever I can for you.",
                "A little gift. Just for you.",
                "You deserve much better than what I can give."
        };

        return messages[
                (int) (Math.random() * messages.length)
                ];
    }

    private static String getRandomIronMessage() {

        String[] messages = {

                "I brought a present for you.",
                "I thought you could use these.",
                "Here. I wanted to help.",
                "I found some things for you.",
                "You can never have too much iron.",
                "I wanted to do something useful.",
                "Take these. They're yours.",
                "I hope these help you.",
                "I brought you something.",
                "I'm trying to be useful."
        };

        return messages[
                (int) (Math.random() * messages.length)
                ];
    }
}
