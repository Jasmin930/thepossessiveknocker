package com.example.examplemod.reputation;

import com.example.examplemod.ThePossessiveKnocker;
import com.example.examplemod.entity.ModEntities;
import com.example.examplemod.entity.PossessiveKnockerEntity;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.List;

@Mod.EventBusSubscriber(
        modid = ThePossessiveKnocker.MOD_ID,
        bus = Mod.EventBusSubscriber.Bus.FORGE
)
public class KnockerCallCommand {

    @SubscribeEvent
    public static void registerCommands(
            RegisterCommandsEvent event
    ) {

        event.getDispatcher().register(
                Commands.literal("knockercall")
                        .executes(context -> {

                            ServerPlayer player =
                                    context.getSource()
                                            .getPlayerOrException();

                            int reputation =
                                    KnockerReputationManager
                                            .getReputation(player);

                            /*
                             * =====================================
                             * НЕДОСТАТОЧНО РЕПУТАЦИИ
                             * =====================================
                             */

                            if (reputation < 40) {

                                player.sendSystemMessage(
                                        Component.literal(
                                                "You called for Knocker..."
                                        )
                                );

                                player.sendSystemMessage(
                                        Component.literal(
                                                "Nothing happened."
                                        )
                                );

                                return 1;
                            }

                            ServerLevel level =
                                    player.serverLevel();

                            /*
                             * =====================================
                             * ИЩЕМ KNocker РЯДОМ
                             * =====================================
                             */

                            List<PossessiveKnockerEntity> knockers =
                                    level.getEntitiesOfClass(
                                            PossessiveKnockerEntity.class,
                                            player.getBoundingBox()
                                                    .inflate(32.0D)
                                    );

                            PossessiveKnockerEntity knocker;

                            /*
                             * Если Knocker уже существует рядом —
                             * используем его.
                             */

                            if (!knockers.isEmpty()) {

                                knocker =
                                        knockers.get(0);

                            } else {

                                /*
                                 * =================================
                                 * СОЗДАЁМ KNocker
                                 * =================================
                                 */

                                knocker =
                                        ModEntities.POSSESSIVE_KNOCKER
                                                .get()
                                                .create(level);

                                if (knocker == null) {

                                    player.sendSystemMessage(
                                            Component.literal(
                                                    "Something went wrong."
                                            )
                                    );

                                    return 0;
                                }

                                /*
                                 * Появляется примерно
                                 * в 12 блоках от игрока.
                                 */

                                double angle =
                                        player.getRandom()
                                                .nextDouble()
                                                * Math.PI * 2.0D;

                                double x =
                                        player.getX()
                                                + Math.cos(angle)
                                                * 12.0D;

                                double z =
                                        player.getZ()
                                                + Math.sin(angle)
                                                * 12.0D;

                                knocker.moveTo(
                                        x,
                                        player.getY(),
                                        z,
                                        player.getYRot(),
                                        0.0F
                                );

                                level.addFreshEntity(
                                        knocker
                                );
                            }

                            /*
                             * =====================================
                             * ЗАПОМИНАЕМ ИГРОКА
                             * =====================================
                             */

                            knocker.setProtectedPlayer(
                                    player
                            );

                            /*
                             * =====================================
                             * АКТИВИРУЕМ ПОМОЩЬ
                             * =====================================
                             */

                            knocker.callForHelp(
                                    player
                            );

                            /*
                             * =====================================
                             * РЕПЛИКА KNocker
                             * =====================================
                             */

                            String message;

                            if (reputation >= 100) {

                                message =
                                        "...You called for me? " +
                                                "I'm here.";

                            } else if (reputation >= 80) {

                                message =
                                        "You needed me? " +
                                                "I'm coming.";

                            } else if (reputation >= 60) {

                                message =
                                        "I'm coming.";

                            } else {

                                message =
                                        "...You called?";
                            }

                            player.sendSystemMessage(
                                    Component.literal(
                                            "Knocker: \"" +
                                                    message +
                                                    "\""
                                    )
                            );

                            return 1;
                        })
        );
    }
} //lol