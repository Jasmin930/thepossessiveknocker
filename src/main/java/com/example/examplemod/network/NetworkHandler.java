package com.example.examplemod.network;
// delete the network handler
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.simple.SimpleChannel;

public class NetworkHandler {

    private static final String PROTOCOL_VERSION = "1";

    public static final SimpleChannel CHANNEL =
            NetworkRegistry.newSimpleChannel(
                    ResourceLocation.fromNamespaceAndPath(
                            "thepossessiveknocker",
                            "main"
                    ),
                    () -> PROTOCOL_VERSION,
                    PROTOCOL_VERSION::equals,
                    PROTOCOL_VERSION::equals
            );

    private static int packetId = 0;

    public static int nextId() {
        return packetId++;
    }

    public static void register() {
        CHANNEL.registerMessage(
                nextId(),
                OpenKnockerDialoguePacket.class,
                OpenKnockerDialoguePacket::encode,
                OpenKnockerDialoguePacket::new,
                OpenKnockerDialoguePacket::handle
        );
        CHANNEL.registerMessage(
                nextId(),
                ChooseKnockerDialoguePacket.class,
                ChooseKnockerDialoguePacket::encode,
                ChooseKnockerDialoguePacket::new,
                ChooseKnockerDialoguePacket::handle
        );
        CHANNEL.registerMessage(
                nextId(),
                UpdateKnockerDialoguePacket.class,
                UpdateKnockerDialoguePacket::encode,
                UpdateKnockerDialoguePacket::new,
                UpdateKnockerDialoguePacket::handle
        );
    }
}
