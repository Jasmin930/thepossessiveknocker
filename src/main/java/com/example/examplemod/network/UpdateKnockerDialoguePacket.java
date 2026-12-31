package com.example.examplemod.network;

import com.example.examplemod.client.KnockerDialogueScreen;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class UpdateKnockerDialoguePacket {
    private final String text;
    private final int reputation;

    public UpdateKnockerDialoguePacket(String text, int reputation) {
        this.text = text;
        this.reputation = reputation;
    }

    public UpdateKnockerDialoguePacket(FriendlyByteBuf buffer) {
        this.text = buffer.readUtf(2048);
        this.reputation = buffer.readVarInt();
    }

    public void encode(FriendlyByteBuf buffer) {
        buffer.writeUtf(text, 2048);
        buffer.writeVarInt(reputation);
    }

    public void handle(Supplier<NetworkEvent.Context> supplier) {
        NetworkEvent.Context context = supplier.get();
        context.enqueueWork(() -> DistExecutor.unsafeRunWhenOn(
                Dist.CLIENT,
                () -> () -> KnockerDialogueScreen.updateCurrent(text, reputation)
        ));
        context.setPacketHandled(true);
    }
}
