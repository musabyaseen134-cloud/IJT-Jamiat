package com.ijtjamiat;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.npc.villager.Villager;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.DyedItemColor;

public final class IjtJamiatMod implements ModInitializer {
    @Override
    public void onInitialize() {
        // This is a single-player story campaign. Dedicated servers are deliberately unsupported.
        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> {
            if (server.isDedicatedServer()) return;
            ServerPlayer player = handler.player;
            if (player.getTags().contains("ijt_jamiat_world_ready")) return;
            if (!(player.level() instanceof ServerLevel level)) return;

            BlockPos origin = player.blockPosition().offset(16, 0, 16);
            buildHeadquarters(level, origin);
            spawnGuide(level, origin.offset(10, 1, 4), "Hamza - Story Guide");
            spawnGuide(level, origin.offset(7, 1, 4), "Rafiq - Study Circle");
            spawnGuide(level, origin.offset(13, 1, 4), "Ameen - Service Desk");
            giveUniform(player, Items.LEATHER_HELMET, "IJT Jamiat Green Cap");
            giveUniform(player, Items.LEATHER_CHESTPLATE, "IJT Jamiat Green Jacket");
            giveUniform(player, Items.LEATHER_LEGGINGS, "IJT Jamiat Green Trousers");
            giveUniform(player, Items.LEATHER_BOOTS, "IJT Jamiat Green Boots");
            player.addTag("ijt_jamiat_world_ready");
            player.sendSystemMessage(net.minecraft.network.chat.Component.literal(
                "§2IJT Jamiat: Hamza Ka Safar §7- Your story headquarters is ready. Meet Hamza, Rafiq or Ameen, or press J to open the story journal."
            ));
        });
    }

    private static void buildHeadquarters(ServerLevel level, BlockPos origin) {
        // A two-storey story headquarters made from vanilla blocks.
        for (int x = 0; x < 21; x++) {
            for (int z = 0; z < 15; z++) {
                set(level, origin.offset(x, 0, z), Blocks.STONE_BRICKS);
                set(level, origin.offset(x, 1, z), Blocks.SPRUCE_PLANKS);
                boolean edge = x == 0 || x == 20 || z == 0 || z == 14;
                if (edge) {
                    for (int y = 2; y <= 8; y++) {
                        set(level, origin.offset(x, y, z), (y == 2 || y == 8) ? Blocks.SPRUCE_PLANKS : Blocks.SPRUCE_LOG);
                    }
                }
            }
        }
        // Entrance opening, window bands, upper floor and roof.
        for (int y = 2; y <= 3; y++) {
            set(level, origin.offset(9, y, 0), Blocks.AIR);
            set(level, origin.offset(10, y, 0), Blocks.AIR);
        }
        for (int x = 2; x <= 18; x++) {
            if (x != 9 && x != 10) {
                set(level, origin.offset(x, 4, 0), Blocks.GLASS);
                set(level, origin.offset(x, 6, 0), Blocks.GLASS);
            }
        }
        for (int x = 1; x < 20; x++) {
            for (int z = 1; z < 14; z++) {
                set(level, origin.offset(x, 5, z), Blocks.SPRUCE_PLANKS);
                set(level, origin.offset(x, 9, z), Blocks.DARK_OAK_PLANKS);
            }
        }
        // Library, reading desks, meeting table and lighting.
        for (int x = 3; x <= 7; x++) set(level, origin.offset(x, 2, 3), Blocks.BOOKSHELF);
        for (int x = 13; x <= 17; x++) set(level, origin.offset(x, 2, 3), Blocks.BOOKSHELF);
        set(level, origin.offset(4, 2, 5), Blocks.LECTERN);
        set(level, origin.offset(16, 2, 5), Blocks.CRAFTING_TABLE);
        set(level, origin.offset(10, 2, 10), Blocks.LANTERN);
        set(level, origin.offset(10, 6, 7), Blocks.LANTERN);
        set(level, origin.offset(10, 9, 7), Blocks.LANTERN);
        for (int x = 0; x < 21; x++) {
            set(level, origin.offset(x, 10, 0), Blocks.DARK_OAK_PLANKS);
            set(level, origin.offset(x, 10, 14), Blocks.DARK_OAK_PLANKS);
        }
        for (int z = 0; z < 15; z++) {
            set(level, origin.offset(0, 10, z), Blocks.DARK_OAK_PLANKS);
            set(level, origin.offset(20, 10, z), Blocks.DARK_OAK_PLANKS);
        }
    }

    private static void set(ServerLevel level, BlockPos pos, Block block) {
        level.setBlock(pos, block.defaultBlockState(), 3);
    }

    private static void giveUniform(ServerPlayer player, net.minecraft.world.item.Item item, String name) {
        ItemStack stack = new ItemStack(item);
        stack.set(DataComponents.CUSTOM_NAME, net.minecraft.network.chat.Component.literal(name));
        stack.set(DataComponents.DYED_COLOR, new DyedItemColor(0x174B3B));
        player.addItem(stack);
    }

    private static void spawnGuide(ServerLevel level, BlockPos pos, String name) {
        Villager guide = EntityTypes.VILLAGER.create(level, EntitySpawnReason.COMMAND);
        if (guide == null) return;
        guide.setPos(pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5);
        guide.setCustomName(net.minecraft.network.chat.Component.literal("[IJT] " + name));
        guide.setCustomNameVisible(true);
        guide.setNoAi(true);
        guide.setPersistenceRequired();
        level.addFreshEntity(guide);
    }
}
