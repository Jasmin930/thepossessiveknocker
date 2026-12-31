
package com.example.examplemod.client;

import net.minecraft.client.Minecraft;

public final class ClientBookOpener {

    public static void open() {
        Minecraft.getInstance().setScreen(
                new KnockerBookScreen()
        );
    }

    private ClientBookOpener() {
    }
}
