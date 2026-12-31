package com.example.examplemod.entity;

import com.example.examplemod.ThePossessiveKnocker;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(
        modid = ThePossessiveKnocker.MOD_ID,
        bus = Mod.EventBusSubscriber.Bus.FORGE
)
public class KnockerFirstEncounter {

    private static final String ENCOUNTER_STARTED =
            "KnockerEncounterStarted";

    private static final String KNOCKS_DONE =
            "KnockerKnocksDone";

    private static final String APPEARED_DAY_TWO =
            "KnockerAppearedDayTwo";

    private static final String KNOCK_START_TIME =
            "KnockerKnockStartTime";

    private static final String PLAYER_HOME =
            "KnockerFirstHome";

    private static final int KNOCK_DELAY = 60;
    private static final int SECOND_KNOCK_DELAY = 70;
    private static final int THIRD_KNOCK_DELAY = 70;

    @SubscribeEvent
    public static void onServerTick(TickEvent.ServerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) {
            return;
        }

        if (event.getServer().getTickCount() % 10 != 0) {
            return;
        }

        for (ServerPlayer player :
                event.getServer().getPlayerList().getPlayers()) {

            if (!(player.level() instanceof ServerLevel level)) {
                continue;
            }

            handlePlayer(player, level);
        }
    }

    private static void handlePlayer(
            ServerPlayer player,
            ServerLevel level
    ) {
        if (player.getPersistentData()
                .getBoolean(ENCOUNTER_STARTED)) {

            if (!player.getPersistentData()
                    .getBoolean(APPEARED_DAY_TWO)) {

                checkSecondDay(player, level);
            }

            return;
        }

        long dayTime = level.getDayTime() % 24000L;

        if (dayTime >= 13000L && dayTime <= 23000L) {
            startKnocking(player, level);
        }
    }

    private static void startKnocking(
            ServerPlayer player,
            ServerLevel level
    ) {
        long gameTime = level.getGameTime();

        if (!player.getPersistentData()
                .contains(KNOCK_START_TIME)) {

            player.getPersistentData()
                    .putLong(
                            KNOCK_START_TIME,
                            gameTime + KNOCK_DELAY
                    );

            player.getPersistentData()
                    .putInt(
                            KNOCKS_DONE,
                            0
                    );

            player.getPersistentData()
                    .putBoolean(
                            ENCOUNTER_STARTED,
                            true
                    );

            player.getPersistentData()
                    .putLong(
                            PLAYER_HOME,
                            player.blockPosition().asLong()
                    );

            return;
        }

        long startTime =
                player.getPersistentData()
                        .getLong(KNOCK_START_TIME);

        if (gameTime < startTime) {
            return;
        }

        int knocks =
                player.getPersistentData()
                        .getInt(KNOCKS_DONE);

        if (knocks == 0) {

            knock(player, "Hello?");

            player.getPersistentData()
                    .putInt(
                            KNOCKS_DONE,
                            1
                    );

            player.getPersistentData()
                    .putLong(
                            KNOCK_START_TIME,
                            gameTime + SECOND_KNOCK_DELAY
                    );

            return;
        }

        if (knocks == 1) {

            knock(player, "Are you there?");

            player.getPersistentData()
                    .putInt(
                            KNOCKS_DONE,
                            2
                    );

            player.getPersistentData()
                    .putLong(
                            KNOCK_START_TIME,
                            gameTime + THIRD_KNOCK_DELAY
                    );

            return;
        }

        if (knocks == 2) {

            knock(player, "Open the door.");

            player.getPersistentData()
                    .putInt(
                            KNOCKS_DONE,
                            3
                    );

            player.getPersistentData()
                    .remove(KNOCK_START_TIME);
        }
    }

    private static void knock(
            ServerPlayer player,
            String message
    ) {
        player.level().playSound(
                null,
                player.blockPosition(),
                SoundEvents.ZOMBIE_ATTACK_WOODEN_DOOR,
                SoundSource.BLOCKS,
                0.75F,
                0.9F
        );

        player.sendSystemMessage(
                net.minecraft.network.chat.Component.literal(
                        "Knocker: \"" + message + "\""
                )
        );
    }

    private static void checkSecondDay(
            ServerPlayer player,
            ServerLevel level
    ) {
        long dayTime = level.getDayTime() % 24000L;

        if (dayTime < 1000L) {

            /*
             * Защита от повторного спавна.
             * Если Knocker уже есть рядом с домом игрока,
             * второго не создаём.
             */
            BlockPos home;

            if (player.getPersistentData()
                    .contains(PLAYER_HOME)) {

                home = BlockPos.of(
                        player.getPersistentData()
                                .getLong(PLAYER_HOME)
                );

            } else {
                home = player.blockPosition();
            }

            if (hasNearbyKnocker(level, home)) {
                player.getPersistentData()
                        .putBoolean(
                                APPEARED_DAY_TWO,
                                true
                        );
                return;
            }

            spawnInsideHouse(player, level);

            player.getPersistentData()
                    .putBoolean(
                            APPEARED_DAY_TWO,
                            true
                    );
        }
    }

    private static void spawnInsideHouse(
            ServerPlayer player,
            ServerLevel level
    ) {
        BlockPos home;

        if (player.getPersistentData()
                .contains(PLAYER_HOME)) {

            home = BlockPos.of(
                    player.getPersistentData()
                            .getLong(PLAYER_HOME)
            );

        } else {
            home = player.blockPosition();
        }

        BlockPos spawnPos =
                findSafePosition(level, home);

        if (spawnPos == null) {
            spawnPos = player.blockPosition();
        }

        /*
         * Ещё одна защита непосредственно перед созданием.
         * Это важно, если другой код успел создать Knocker
         * между проверками.
         */
        if (hasNearbyKnocker(level, spawnPos)) {
            return;
        }

        PossessiveKnockerEntity knocker =
                ModEntities.POSSESSIVE_KNOCKER
                        .get()
                        .create(level);

        if (knocker == null) {
            return;
        }

        knocker.moveTo(
                spawnPos.getX() + 0.5D,
                spawnPos.getY(),
                spawnPos.getZ() + 0.05D,
                level.random.nextFloat() * 360.0F,
                0.0F
        );

        knocker.setFirstEncounterEscape(true);

        level.addFreshEntity(knocker);

        player.sendSystemMessage(
                net.minecraft.network.chat.Component.literal(
                        "Knocker: \"Oh.\""
                )
        );
    }

    private static BlockPos findSafePosition(
            ServerLevel level,
            BlockPos center
    ) {
        for (int radius = 0; radius <= 5; radius++) {

            for (int x = -radius; x <= radius; x++) {

                for (int z = -radius; z <= radius; z++) {

                    for (int y = -1; y <= 2; y++) {

                        BlockPos pos =
                                center.offset(x, y, z);

                        if (isSafe(level, pos)) {
                            return pos;
                        }
                    }
                }
            }
        }

        return null;
    }

    private static boolean isSafe(
            ServerLevel level,
            BlockPos pos
    ) {
        return level.getBlockState(pos).isAir()
                && level.getBlockState(pos.above()).isAir()
                && level.getBlockState(pos.below()).isSolid();
    }

    private static boolean hasNearbyKnocker(
            ServerLevel level,
            BlockPos center
    ) {
        return !level.getEntitiesOfClass(
                PossessiveKnockerEntity.class,
                new net.minecraft.world.phys.AABB(center)
                        .inflate(16.0D)
        ).isEmpty();
    }
}
