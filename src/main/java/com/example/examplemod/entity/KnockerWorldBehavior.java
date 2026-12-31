
        package com.example.examplemod.entity;

import com.example.examplemod.reputation.KnockerReputationManager;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.ChestBlockEntity;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class KnockerWorldBehavior {

    private static final Random RANDOM =
            new Random();

    /*
     * =========================================================
     * ОСНОВНОЙ TICK
     * =========================================================
     */

    public static void tick(
            PossessiveKnockerEntity knocker
    ) {

        if (knocker == null) {
            return;
        }

        if (!(knocker.level()
                instanceof ServerLevel level)) {

            return;
        }

        /*
         * Всё происходит примерно раз в 5 секунд.
         */

        if (knocker.tickCount % 100 != 0) {
            return;
        }

        /*
         * Воровство.
         */

        if (RANDOM.nextInt(100) < 45) {

            tryStealFromNearbyChest(
                    knocker,
                    level
            );
        }

        /*
         * Записка.
         */

        if (RANDOM.nextInt(100) < 12) {

            tryLeaveLoreBook(
                    knocker,
                    level
            );
        }

        /*
         * Ломание блоков.
         */

        if (RANDOM.nextInt(100) < 8) {

            tryBreakNearbyBlock(
                    knocker,
                    level
            );
        }
    }

    /*
     * =========================================================
     * ВОРОВСТВО ИЗ СУНДУКА
     * =========================================================
     */

    private static void tryStealFromNearbyChest(
            PossessiveKnockerEntity knocker,
            ServerLevel level
    ) {

        BlockPos center =
                knocker.blockPosition();

        List<BlockPos> chests =
                new ArrayList<>();

        for (BlockPos pos :
                BlockPos.betweenClosed(
                        center.offset(-10, -4, -10),
                        center.offset(10, 4, 10)
                )) {

            BlockEntity blockEntity =
                    level.getBlockEntity(pos);

            if (blockEntity
                    instanceof ChestBlockEntity) {

                chests.add(
                        pos.immutable()
                );
            }
        }

        if (chests.isEmpty()) {
            return;
        }

        /*
         * Если Knocker уже что-то украл,
         * больше ничего не берём.
         */

        if (!knocker.getStolenItem().isEmpty()) {
            return;
        }

        BlockPos chestPos =
                chests.get(
                        RANDOM.nextInt(
                                chests.size()
                        )
                );

        BlockEntity blockEntity =
                level.getBlockEntity(
                        chestPos
                );

        if (!(blockEntity
                instanceof ChestBlockEntity chest)) {

            return;
        }

        List<Integer> possibleSlots =
                new ArrayList<>();

        for (int slot = 0;
             slot < chest.getContainerSize();
             slot++) {

            ItemStack stack =
                    chest.getItem(slot);

            if (stack.isEmpty()) {
                continue;
            }

            if (isInterestingItem(stack)) {

                possibleSlots.add(slot);
            }
        }

        if (possibleSlots.isEmpty()) {
            return;
        }

        int slot =
                possibleSlots.get(
                        RANDOM.nextInt(
                                possibleSlots.size()
                        )
                );

        ItemStack original =
                chest.getItem(slot);

        if (original.isEmpty()) {
            return;
        }

        /*
         * Берём только один предмет.
         */

        ItemStack stolen =
                original.copy();

        stolen.setCount(1);

        original.shrink(1);

        chest.setItem(
                slot,
                original
        );

        chest.setChanged();

        knocker.setStolenItem(
                stolen
        );

        /*
         * Если игрок рядом —
         * можно дать маленький намёк.
         */

        ServerPlayer player =
                knocker.getProtectedPlayer();

        if (player != null
                && knocker.distanceToSqr(player)
                <= 16.0D) {

            String[] messages = {

                    "I found something interesting.",

                    "This looked useful.",

                    "I borrowed something.",

                    "Don't worry. I'll give it back.",

                    "I saw something in that chest."

            };

            player.sendSystemMessage(
                    Component.literal(
                            "Knocker: \"" +
                                    messages[
                                            RANDOM.nextInt(
                                                    messages.length
                                            )
                                            ] +
                                    "\""
                    )
            );
        }
    }

    /*
     * =========================================================
     * ЧТО КРАДЁМ
     * =========================================================
     */

    private static boolean isInterestingItem(
            ItemStack stack
    ) {

        /*
         * ЕДА
         */

        if (stack.isEdible()) {
            return true;
        }

        /*
         * МЕЧИ
         */

        if (stack.is(Items.WOODEN_SWORD)
                || stack.is(Items.STONE_SWORD)
                || stack.is(Items.IRON_SWORD)
                || stack.is(Items.GOLDEN_SWORD)
                || stack.is(Items.DIAMOND_SWORD)
                || stack.is(Items.NETHERITE_SWORD)) {

            return true;
        }

        /*
         * ЛУК / АРБАЛЕТ
         */

        if (stack.is(Items.BOW)
                || stack.is(Items.CROSSBOW)) {

            return true;
        }

        /*
         * КИРКИ
         */

        if (stack.is(Items.WOODEN_PICKAXE)
                || stack.is(Items.STONE_PICKAXE)
                || stack.is(Items.IRON_PICKAXE)
                || stack.is(Items.GOLDEN_PICKAXE)
                || stack.is(Items.DIAMOND_PICKAXE)
                || stack.is(Items.NETHERITE_PICKAXE)) {

            return true;
        }

        /*
         * ТОПОРЫ
         */

        if (stack.is(Items.WOODEN_AXE)
                || stack.is(Items.STONE_AXE)
                || stack.is(Items.IRON_AXE)
                || stack.is(Items.GOLDEN_AXE)
                || stack.is(Items.DIAMOND_AXE)
                || stack.is(Items.NETHERITE_AXE)) {

            return true;
        }

        /*
         * ЩИТ
         */

        if (stack.is(Items.SHIELD)) {
            return true;
        }

        return false;
    }

    /*
     * =========================================================
     * ОТДАТЬ УКРАДЕННОЕ
     * =========================================================
     */

    public static void tryGiveStolenItem(
            PossessiveKnockerEntity knocker
    ) {

        if (knocker == null) {
            return;
        }

        if (knocker.level().isClientSide) {
            return;
        }

        ItemStack stolen =
                knocker.getStolenItem();

        if (stolen.isEmpty()) {
            return;
        }

        ServerPlayer player =
                knocker.getProtectedPlayer();

        if (player == null) {
            return;
        }

        /*
         * Игрок должен быть рядом.
         */

        if (knocker.distanceToSqr(player)
                > 16.0D) {

            return;
        }

        int reputation =
                KnockerReputationManager
                        .getReputation(player);

        /*
         * До 40 репутации Knocker
         * не отдаёт украденное.
         */

        if (reputation < 40) {
            return;
        }

        /*
         * Шанс отдачи.
         */

        if (RANDOM.nextInt(100) >= 35) {
            return;
        }

        ItemStack give =
                stolen.copy();

        boolean added =
                player.getInventory()
                        .add(give);

        if (!added) {

            player.drop(
                    give,
                    false
            );
        }

        knocker.setStolenItem(
                ItemStack.EMPTY
        );

        String message;

        if (reputation >= 100) {

            String[] messages = {

                    "I found this. I thought you might want it.",

                    "I kept this safe for you.",

                    "This belongs with you.",

                    "I thought you'd need this.",

                    "Here. I brought you something."

            };

            message =
                    messages[
                            RANDOM.nextInt(
                                    messages.length
                            )
                            ];

        } else if (reputation >= 80) {

            String[] messages = {

                    "Here. I kept this for you.",

                    "You can have this.",

                    "I think this belongs to you.",

                    "I brought this back.",

                    "Take it. I don't need it."

            };

            message =
                    messages[
                            RANDOM.nextInt(
                                    messages.length
                            )
                            ];

        } else if (reputation >= 60) {

            String[] messages = {

                    "I took this earlier. You can have it.",

                    "I don't need this anymore.",

                    "Here. Take it.",

                    "I found this somewhere.",

                    "I thought you might use this."

            };

            message =
                    messages[
                            RANDOM.nextInt(
                                    messages.length
                            )
                            ];

        } else {

            String[] messages = {

                    "I found something. Take it.",

                    "Here.",

                    "You can have this.",

                    "I don't want it anymore.",

                    "Take it before I change my mind."

            };

            message =
                    messages[
                            RANDOM.nextInt(
                                    messages.length
                            )
                            ];
        }

        player.sendSystemMessage(
                Component.literal(
                        "Knocker: \"" +
                                message +
                                "\""
                )
        );
    }

    /*
     * =========================================================
     * ОСТАВИТЬ КНИГУ
     * =========================================================
     */

    private static void tryLeaveLoreBook(
            PossessiveKnockerEntity knocker,
            ServerLevel level
    ) {

        /*
         * Всего есть 6 уникальных книг.
         *
         * 0, 1, 2, 3, 4, 5
         *
         * После шестой книги ничего больше
         * никогда не создаётся.
         */

        if (knocker.getNextLoreNote() >= 6) {
            return;
        }

        BlockPos center =
                knocker.blockPosition();

        for (BlockPos pos :
                BlockPos.betweenClosed(
                        center.offset(-8, -3, -8),
                        center.offset(8, 3, 8)
                )) {

            BlockEntity blockEntity =
                    level.getBlockEntity(pos);

            if (!(blockEntity
                    instanceof ChestBlockEntity chest)) {

                continue;
            }

            int freeSlot = -1;

            for (int slot = 0;
                 slot < chest.getContainerSize();
                 slot++) {

                if (chest.getItem(slot).isEmpty()) {

                    freeSlot = slot;
                    break;
                }
            }

            if (freeSlot == -1) {
                continue;
            }

            /*
             * Создаём текущую уникальную книгу.
             */

            ItemStack book =
                    createLoreBook(knocker);

            chest.setItem(
                    freeSlot,
                    book
            );

            chest.setChanged();

            /*
             * Только после успешного помещения
             * переходим к следующей книге.
             */

            knocker.setNextLoreNote(
                    knocker.getNextLoreNote() + 1
            );

            return;
        }
    }

    /*
     * =========================================================
     * СОЗДАНИЕ КНИГИ
     * =========================================================
     */

    private static ItemStack createLoreBook(
            PossessiveKnockerEntity knocker
    ) {

        ItemStack book =
                new ItemStack(
                        Items.WRITTEN_BOOK
                );

        CompoundTag tag =
                book.getOrCreateTag();

        tag.putString(
                "title",
                "Things I Remember"
        );

        tag.putString(
                "author",
                "Knocker"
        );

        int note =
                knocker.getNextLoreNote();

        String text;

        /*
         * ВАЖНО:
         * Здесь больше НЕТ note % 6.
         *
         * Поэтому после книги 5 система
         * никогда не возвращается к книге 0.
         */

        switch (note) {

            case 0:

                text =
                        "I don't remember " +
                                "when I first woke up here.\n\n" +
                                "There was only the dark.\n\n" +
                                "And the sound of footsteps.";

                break;

            case 1:

                text =
                        "I remember a house.\n\n" +
                                "Someone used to live there.\n\n" +
                                "I remember waiting by the door.\n\n" +
                                "They never came back.";

                break;

            case 2:

                text =
                        "I used to know " +
                                "what the world looked like.\n\n" +
                                "Then everything became quiet.";

                break;

            case 3:

                text =
                        "Sometimes I think " +
                                "I remember my name.\n\n" +
                                "But when I try to say it, " +
                                "there is nothing there.";

                break;

            case 4:

                text =
                        "I don't like empty houses.\n\n" +
                                "They remind me of waiting.\n\n" +
                                "Waiting is worse than being alone.";

                break;

            case 5:

                text =
                        "If you found this,\n\n" +
                                "then I probably wanted " +
                                "you to find it.\n\n" +
                                "I don't know why.";

                break;

            default:

                /*
                 * Теоретически сюда не попадём,
                 * потому что tryLeaveLoreBook()
                 * останавливается после шестой книги.
                 */

                text =
                        "I don't remember writing this.";

                break;
        }

        /*
         * Страница записывается как JSON-компонент.
         * Это предотвращает пустые страницы.
         */

        ListTag pages =
                new ListTag();

        String jsonPage =
                Component.Serializer
                        .toJson(
                                Component.literal(text)
                        );

        pages.add(
                StringTag.valueOf(
                        jsonPage
                )
        );

        tag.put(
                "pages",
                pages
        );

        book.setTag(tag);

        return book;
    }

    /*
     * =========================================================
     * ЛОМАНИЕ БЛОКОВ
     * =========================================================
     */

    private static void tryBreakNearbyBlock(
            PossessiveKnockerEntity knocker,
            ServerLevel level
    ) {

        BlockPos center =
                knocker.blockPosition();

        List<BlockPos> candidates =
                new ArrayList<>();

        for (BlockPos pos :
                BlockPos.betweenClosed(
                        center.offset(-3, -1, -3),
                        center.offset(3, 2, 3)
                )) {

            Block block =
                    level.getBlockState(pos)
                            .getBlock();

            if (isBreakableByKnocker(block)) {

                candidates.add(
                        pos.immutable()
                );
            }
        }

        if (candidates.isEmpty()) {
            return;
        }

        BlockPos target =
                candidates.get(
                        RANDOM.nextInt(
                                candidates.size()
                        )
                );

        /*
         * Не ломаем блок под собой.
         */

        if (target.equals(
                knocker.blockPosition()
        )) {

            return;
        }

        /*
         * Не ломаем с дропом,
         * чтобы Knocker не превращался
         * в бесплатную ферму ресурсов.
         */

        level.destroyBlock(
                target,
                false
        );
    }

    /*
     * =========================================================
     * РАЗРЕШЁННЫЕ БЛОКИ
     * =========================================================
     */

    private static boolean isBreakableByKnocker(
            Block block
    ) {

        /*
         * ЛИСТВА
         */

        if (block == Blocks.OAK_LEAVES
                || block == Blocks.SPRUCE_LEAVES
                || block == Blocks.BIRCH_LEAVES
                || block == Blocks.JUNGLE_LEAVES
                || block == Blocks.ACACIA_LEAVES
                || block == Blocks.DARK_OAK_LEAVES
                || block == Blocks.MANGROVE_LEAVES
                || block == Blocks.CHERRY_LEAVES) {

            return true;
        }

        /*
         * РАСТЕНИЯ
         */

        if (block == Blocks.GRASS
                || block == Blocks.TALL_GRASS
                || block == Blocks.FERN
                || block == Blocks.LARGE_FERN
                || block == Blocks.DANDELION
                || block == Blocks.POPPY
                || block == Blocks.BLUE_ORCHID
                || block == Blocks.ALLIUM
                || block == Blocks.AZURE_BLUET
                || block == Blocks.OXEYE_DAISY
                || block == Blocks.CORNFLOWER
                || block == Blocks.LILY_OF_THE_VALLEY) {

            return true;
        }

        /*
         * ФАКЕЛЫ
         */

        if (block == Blocks.TORCH
                || block == Blocks.WALL_TORCH) {

            return true;
        }

        /*
         * РАСТУЩИЕ КУЛЬТУРЫ
         */

        if (block == Blocks.WHEAT
                || block == Blocks.CARROTS
                || block == Blocks.POTATOES) {

            return true;
        }

        return false;
    }
}
