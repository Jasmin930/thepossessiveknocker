package com.example.examplemod.reputation; //changing the structure ahhhhhh

import com.example.examplemod.ThePossessiveKnocker;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(
        modid = ThePossessiveKnocker.MOD_ID,
        bus = Mod.EventBusSubscriber.Bus.FORGE
)
public class KnockerReputationClone {

    @SubscribeEvent
    public static void onPlayerClone(PlayerEvent.Clone event) {

        event.getOriginal()
                .getCapability(KnockerReputationProvider.REPUTATION)
                .ifPresent(oldReputation -> {

                    event.getEntity()
                            .getCapability(KnockerReputationProvider.REPUTATION)
                            .ifPresent(newReputation -> {
// dobavka cego to ya xz
                                newReputation.setReputation(
                                        oldReputation.getReputation()
                                );
                            });
                });
    }
}