package com.phantom.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;

public class PhantomClient implements ClientModInitializer {

    public static final String NAME = "Phantom Client";
    public static final String VERSION = "1.0.0";

    @Override
    public void onInitializeClient() {

        System.out.println("================================");
        System.out.println("       PHANTOM CLIENT");
        System.out.println("       Version: " + VERSION);
        System.out.println("       Minecraft: 1.21.1");
        System.out.println("================================");

        ClientLifecycleEvents.CLIENT_STARTED.register(client -> {
            System.out.println("Phantom Client iniciado correctamente!");
        });
    }
}
