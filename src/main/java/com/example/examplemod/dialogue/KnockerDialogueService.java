package com.example.examplemod.dialogue;

import com.example.examplemod.entity.PossessiveKnockerEntity;
import com.example.examplemod.network.NetworkHandler;
import com.example.examplemod.network.OpenKnockerDialoguePacket;
import com.example.examplemod.reputation.KnockerReputationManager;
import com.example.examplemod.reputation.KnockerReputation;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraftforge.network.PacketDistributor;

import java.util.UUID;

public class KnockerDialogueService {

    private static final String ACTIVE_KNOCKER =
            "KnockerActiveConversation";

    private KnockerDialogueService() {
    }

    /*
     * =========================================================
     * НАЧАЛО ДИАЛОГА
     * =========================================================
     */

    public static void startDialogue(
            ServerPlayer player,
            PossessiveKnockerEntity knocker
    ) {

        if (player == null || knocker == null) {
            return;
        }

        /*
         * Запоминаем конкретного Knocker,
         * с которым сейчас разговариваем.
         */

        player.getPersistentData().putUUID(
                ACTIVE_KNOCKER,
                knocker.getUUID()
        );

        int reputation =
                KnockerReputationManager.getReputation(player);

        KnockerReputation profile = KnockerReputationManager.getProfile(player);
        String greeting = KnockerDialogueManager.getPersonalizedGreeting(profile, reputation);

        NetworkHandler.CHANNEL.send(
                PacketDistributor.PLAYER.with(() -> player),
                new OpenKnockerDialoguePacket(greeting, reputation)
        );
    }

    /*
     * =========================================================
     * ВЫБОР ИГРОКА
     * =========================================================
     */

    public static void chooseOption(
            ServerPlayer player,
            int option
    ) {

        if (player == null) {
            return;
        }

        PossessiveKnockerEntity knocker =
                getActiveKnocker(player);

        if (knocker == null) {

            player.sendSystemMessage(
                    Component.literal(
                            "§8Knocker is no longer here."
                    )
            );

            return;
        }

        int reputation =
                KnockerReputationManager.getReputation(player);

        switch (option) {

            /*
             * =================================================
             * TALK
             * =================================================
             */

            case 0 -> {

                KnockerReputationManager.changeReputation(
                        player,
                        1
                );

                int newReputation =
                        KnockerReputationManager
                                .getReputation(player);

                sendKnockerMessage(
                        player,
                        KnockerDialogueManager
                                .getPersonalizedGreeting(KnockerReputationManager.getProfile(player), newReputation)
                );

                showReputation(player);
            }

            /*
             * =================================================
             * ASK ABOUT HIS PAST
             * =================================================
             */

            case 1 -> {

                /*
                 * Теперь здесь используется полноценная
                 * система воспоминаний из DialogueManager.
                 *
                 * Поэтому Knocker больше не отвечает
                 * одной короткой фразой.
                 */

                KnockerReputationManager.changeReputation(
                        player,
                        2
                );

                sendKnockerMessage(
                        player,
                        KnockerDialogueManager
                                .getPastResponse(reputation)
                );

                showReputation(player);
            }

            /*
             * =================================================
             * HELP
             * =================================================
             */

            case 2 -> {

                if (reputation < 40) {

                    sendKnockerMessage(
                            player,
                            "I don't think I'm ready to help you yet."
                    );

                    return;
                }

                KnockerReputationManager.changeReputation(
                        player,
                        2
                );

                knocker.callForHelp(player);

                sendKnockerMessage(
                        player,
                        KnockerDialogueManager
                                .getHelpResponse(reputation)
                );

                showReputation(player);
            }

            /*
             * =================================================
             * FOOD
             * =================================================
             */

            case 3 -> {

                if (reputation < 40) {

                    sendKnockerMessage(
                            player,
                            "Why would I take something from you?"
                    );

                    return;
                }

                ItemStack food =
                        findFood(player);

                if (food.isEmpty()) {

                    sendKnockerMessage(
                            player,
                            "You don't have any food."
                    );

                    return;
                }

                food.shrink(1);

                KnockerReputationManager.recordGift(player, 3);

                KnockerReputationManager.changeReputation(
                        player,
                        3
                );

                sendKnockerMessage(
                        player,
                        KnockerDialogueManager
                                .getFoodResponse(reputation)
                );

                showReputation(player);
            }

            /*
             * =================================================
             * WEAPON
             * =================================================
             */

            case 4 -> {

                if (reputation < 40) {

                    sendKnockerMessage(
                            player,
                            "You trust me that much?"
                    );

                    return;
                }

                ItemStack weapon =
                        findWeapon(player);

                if (weapon.isEmpty()) {

                    sendKnockerMessage(
                            player,
                            "You don't have anything I could use."
                    );

                    return;
                }

                weapon.shrink(1);

                KnockerReputationManager.recordGift(player, 5);

                KnockerReputationManager.changeReputation(
                        player,
                        4
                );

                sendKnockerMessage(
                        player,
                        KnockerDialogueManager
                                .getWeaponResponse(reputation)
                );

                showReputation(player);
            }

            /*
             * =================================================
             * STAY
             * =================================================
             */

            case 5 -> {

                if (reputation < 60) {
                    return;
                }

                KnockerReputationManager.changeReputation(
                        player,
                        2
                );

                sendKnockerMessage(
                        player,
                        getStayResponse(reputation)
                );

                showReputation(player);
            }

            /*
             * =================================================
             * DEEP MEMORY
             * =================================================
             */

            case 6 -> {

                if (reputation < 80) {
                    return;
                }

                KnockerReputationManager.changeReputation(
                        player,
                        2
                );

                /*
                 * Небольшая пауза словами,
                 * чтобы момент ощущался важнее.
                 */

                player.sendSystemMessage(
                        Component.literal(
                                "§8Knocker is quiet for a moment..."
                        )
                );

                sendKnockerMessage(
                        player,
                        KnockerDialogueManager
                                .getDeepMemoryResponse(reputation)
                );

                showReputation(player);
            }

            /*
             * =================================================
             * LEAVE
             * =================================================
             */

            case 7 -> {

                sendKnockerMessage(
                        player,
                        getLeaveResponse(reputation)
                );

                player.getPersistentData()
                        .remove(ACTIVE_KNOCKER);
            }
        }
    }

    /*
     * =========================================================
     * STAY RESPONSE
     * =========================================================
     */

    private static String getStayResponse(
            int reputation
    ) {

        if (reputation >= 100) {

            return "Stay as long as you want. " +
                    "I like the silence when you're here.";

        } else if (reputation >= 80) {

            return "You can stay. " +
                    "I don't mind.";

        } else {

            return "Alright. " +
                    "We can stay here for a while.";
        }
    }

    /*
     * =========================================================
     * LEAVE RESPONSE
     * =========================================================
     */

    private static String getLeaveResponse(
            int reputation
    ) {

        if (reputation >= 100) {

            return "Come back soon. " +
                    "I'll know when you do.";

        } else if (reputation >= 80) {

            return "See you later.";

        } else if (reputation >= 60) {

            return "Alright. Stay safe.";

        } else {

            return "Fine. See you.";
        }
    }

    /*
     * =========================================================
     * ПОИСК ЕДЫ
     * =========================================================
     */

    private static ItemStack findFood(
            ServerPlayer player
    ) {

        for (
                int slot = 0;
                slot < player.getInventory().getContainerSize();
                slot++
        ) {

            ItemStack stack =
                    player.getInventory()
                            .getItem(slot);

            if (!stack.isEmpty()
                    && stack.isEdible()) {

                return stack;
            }
        }

        return ItemStack.EMPTY;
    }

    /*
     * =========================================================
     * ПОИСК ОРУЖИЯ
     * =========================================================
     */

    private static ItemStack findWeapon(
            ServerPlayer player
    ) {

        for (
                int slot = 0;
                slot < player.getInventory().getContainerSize();
                slot++
        ) {

            ItemStack stack =
                    player.getInventory()
                            .getItem(slot);

            if (isWeapon(stack)) {
                return stack;
            }
        }

        return ItemStack.EMPTY;
    }

    private static boolean isWeapon(
            ItemStack stack
    ) {

        return stack.is(Items.WOODEN_SWORD)
                || stack.is(Items.STONE_SWORD)
                || stack.is(Items.IRON_SWORD)
                || stack.is(Items.GOLDEN_SWORD)
                || stack.is(Items.DIAMOND_SWORD)
                || stack.is(Items.NETHERITE_SWORD)
                || stack.is(Items.BOW)
                || stack.is(Items.CROSSBOW);
    }

    /*
     * =========================================================
     * ПОИСК АКТИВНОГО KNОCKER
     * =========================================================
     */

    private static PossessiveKnockerEntity getActiveKnocker(
            ServerPlayer player
    ) {

        if (!(player.level() instanceof ServerLevel level)) {
            return null;
        }

        if (!player.getPersistentData()
                .hasUUID(ACTIVE_KNOCKER)) {

            return null;
        }

        UUID uuid =
                player.getPersistentData()
                        .getUUID(ACTIVE_KNOCKER);

        /*
         * Диалог доступен только рядом с тем Knocker, с которым
         * игрок только что начал разговор.
         */

        for (PossessiveKnockerEntity knocker :
                level.getEntitiesOfClass(
                        PossessiveKnockerEntity.class,
                        player.getBoundingBox()
                                .inflate(8.0D)
                )) {

            if (knocker.getUUID().equals(uuid)
                    && knocker.distanceToSqr(player) <= 64.0D) {
                return knocker;
            }
        }

        return null;
    }

    /*
     * =========================================================
     * СООБЩЕНИЕ KNОCKER
     * =========================================================
     */

    private static void sendKnockerMessage(
            ServerPlayer player,
            String message
    ) {
        var profile = KnockerReputationManager.getProfile(player);
        KnockerAi.respond(player, message, profile.getReputation(), profile.getTrust(),
                profile.getAttachment(), profile.getFear());
    }

    /*
     * =========================================================
     * РЕПУТАЦИЯ
     * =========================================================
     */

    private static void showReputation(
            ServerPlayer player
    ) {

        int reputation =
                KnockerReputationManager
                        .getReputation(player);

        player.sendSystemMessage(
                Component.literal(
                        "§8[Knocker reputation: " +
                                reputation +
                                "/100]"
                )
        );
    }
}
