package com.example.examplemod.network;

import com.example.examplemod.client.KnockerDialogueScreen;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class OpenKnockerDialoguePacket {

    private final String greeting;
    private final int reputation;

    public OpenKnockerDialoguePacket(String greeting, int reputation) {
        this.greeting = greeting;
        this.reputation = reputation;
    }

    public OpenKnockerDialoguePacket(FriendlyByteBuf buffer) {
        this.greeting = buffer.readUtf(2048);
        this.reputation = buffer.readVarInt();
    }

    public void encode(FriendlyByteBuf buffer) {
        buffer.writeUtf(greeting, 2048);
        buffer.writeVarInt(reputation);
    }

    public void handle(Supplier<NetworkEvent.Context> supplier) {
        NetworkEvent.Context context = supplier.get();

        context.enqueueWork(() -> DistExecutor.unsafeRunWhenOn(
                Dist.CLIENT,
                () -> () -> KnockerDialogueScreen.open(greeting, reputation)
        ));

        context.setPacketHandled(true);
    }
}
