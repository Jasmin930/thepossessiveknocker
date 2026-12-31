package com.example.examplemod.reputation;

import com.example.examplemod.ThePossessiveKnocker;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(
        modid = ThePossessiveKnocker.MOD_ID,
        bus = Mod.EventBusSubscriber.Bus.FORGE
)
public class KnockerReputationCommand {

    @SubscribeEvent
    public static void registerCommands(
            RegisterCommandsEvent event
    ) {

        /*
         * /knockerrep
         */

        event.getDispatcher().register(
                Commands.literal("knockerrep")
                        .executes(context -> {

                            ServerPlayer player =
                                    context.getSource()
                                            .getPlayerOrException();

                            int reputation =
                                    KnockerReputationManager
                                            .getReputation(player);
                            KnockerReputation profile = KnockerReputationManager.getProfile(player);

                            player.sendSystemMessage(
                                    Component.literal(
                                            "§8Knocker relationship: §f" + profile.getRelationshipStage()
                                                    + "\n§8Bond: §f" + reputation + "/100"
                                                    + "\n§8Trust: §f" + profile.getTrust() + "/100"
                                                    + "\n§8Attachment: §f" + profile.getAttachment() + "/100"
                                                    + "\n§8Fear: §f" + profile.getFear() + "/100"
                                                    + "\n§8Recent kindness: §f" + profile.getRecentKindness()
                                                    + " §8| Recent harm: §f" + profile.getRecentHarm()
                                    )
                            );

                            return 1;
                        })
        );

    }
}
