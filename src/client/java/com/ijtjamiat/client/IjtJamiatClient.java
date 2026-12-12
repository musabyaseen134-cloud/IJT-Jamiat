package com.ijtjamiat.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.fabric.api.event.player.UseEntityCallback;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import net.minecraft.world.InteractionResult;

public final class IjtJamiatClient implements ClientModInitializer {
    private static final KeyMapping.Category CATEGORY =
        KeyMapping.Category.register(Identifier.fromNamespaceAndPath("ijt_jamiat", "main"));
    private static final KeyMapping OPEN_MENU = KeyMappingHelper.registerKeyMapping(
        new KeyMapping("key.ijt_jamiat.open_menu", InputConstants.Type.KEYSYM, InputConstants.KEY_J, CATEGORY)
    );
    private boolean openedForWorld = false;

    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player == null || client.level == null) {
                openedForWorld = false;
                return;
            }
            if (!openedForWorld) {
                openedForWorld = true;
                client.setScreen(new IjtMenuScreen());
            }
            while (OPEN_MENU.consumeClick()) {
                if (client.player != null) client.setScreen(new IjtMenuScreen());
            }
        });

        UseEntityCallback.EVENT.register((player, world, hand, entity, hitResult) -> {
            if (!world.isClientSide() || entity.getCustomName() == null) return InteractionResult.PASS;
            String name = entity.getCustomName().getString();
            if (!name.startsWith("[IJT]")) return InteractionResult.PASS;
            Minecraft.getInstance().setScreen(new IjtMenuScreen(name.substring(5).trim()));
            return InteractionResult.SUCCESS;
        });
    }
}
