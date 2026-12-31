package com.example.examplemod.event;

import com.example.examplemod.ThePossessiveKnocker;
import com.example.examplemod.dialogue.KnockerDialogueService;
import com.example.examplemod.entity.PossessiveKnockerEntity;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(
        modid = ThePossessiveKnocker.MOD_ID,
        bus = Mod.EventBusSubscriber.Bus.FORGE
)
public class KnockerInteractionEvents {

    @SubscribeEvent
    public static void onKnockerInteract(
            PlayerInteractEvent.EntityInteract event
    ) {

        if (event.getLevel().isClientSide()) {
            return;
        }

        if (!(event.getTarget()
                instanceof PossessiveKnockerEntity knocker)) {
            return;
        }

        if (!(event.getEntity()
                instanceof ServerPlayer player)) {
            return;
        }

        /*
         * Запускаем настоящий диалог.
         */

        KnockerDialogueService.startDialogue(
                player,
                knocker
        );

        event.setCanceled(true);
    }
}