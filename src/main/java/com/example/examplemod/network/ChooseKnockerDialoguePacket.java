package com.example.examplemod.network;

import com.example.examplemod.dialogue.KnockerDialogueService;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class ChooseKnockerDialoguePacket {

    private final int option;

    public ChooseKnockerDialoguePacket(int option) {
        this.option = option;
    }

    public ChooseKnockerDialoguePacket(FriendlyByteBuf buffer) {
        this.option = buffer.readVarInt();
    }

    public void encode(FriendlyByteBuf buffer) {
        buffer.writeVarInt(option);
    }

    public void handle(Supplier<NetworkEvent.Context> supplier) {
        NetworkEvent.Context context = supplier.get();

        context.enqueueWork(() -> {
            ServerPlayer player = context.getSender();

            if (player != null && option >= 0 && option <= 7) {
                KnockerDialogueService.chooseOption(player, option);
            }
        });

        context.setPacketHandled(true);
    }
}
