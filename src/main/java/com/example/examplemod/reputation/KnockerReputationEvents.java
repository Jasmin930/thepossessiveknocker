package com.example.examplemod.reputation;

import com.example.examplemod.ThePossessiveKnocker;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(
        modid = ThePossessiveKnocker.MOD_ID,
        bus = Mod.EventBusSubscriber.Bus.FORGE
)
public class KnockerReputationEvents {

    private static final ResourceLocation REPUTATION_ID =
            ResourceLocation.fromNamespaceAndPath(
                    ThePossessiveKnocker.MOD_ID,
                    "reputation"
            );

    @SubscribeEvent
    public static void attachCapabilities(
            AttachCapabilitiesEvent<Player> event
    ) {
        event.addCapability(
                REPUTATION_ID,
                new KnockerReputationProvider()
        );
    }
}