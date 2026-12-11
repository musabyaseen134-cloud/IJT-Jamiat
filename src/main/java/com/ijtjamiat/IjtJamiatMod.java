package com.ijtjamiat;

import com.mojang.brigadier.Command;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import static net.minecraft.server.command.CommandManager.literal;

public class IjtJamiatMod implements ModInitializer {
    private static final String MOD_ID = "ijt_jamiat";
    private static final Map<UUID, Integer> PROGRESS = new ConcurrentHashMap<>();
    private static final Map<UUID, String> RANKS = new ConcurrentHashMap<>();

    private static final String[] CHAPTERS = {
        "Raat Ka Aakhri Scroll", "Pehla Qadam", "Dosti, Mazaaq aur Pehla Imtihan",
        "Pehli Zimmedari", "Toota Hua Bharosa", "Jab Abbu Beemar Huay",
        "Nafs Ka Imtihan", "College Ka Pehla Din", "Rafiq Ka Safar",
        "Umeedwar-e-Rukniyat", "Goshwara Ka Safar", "Ahd-e-Rukniyat",
        "Pehli Nazamat", "Shehar Se Soobay Tak", "Sailaab Aur Khidmat",
        "Soobai Zimmedari Ka Aaghaz", "Shura Aur Faislay", "Sab Se Bari Nakaami",
        "Ego Ka Akhri Imtihan", "Graduation Aur Alvida College", "Nazim-e-Sooba",
        "Markazi Safar", "Woh Naam Jo Fiza Mein Goonjne Laga", "Intikhab Ki Raat",
        "Nazim-e-Aala"
    };

    private static final String[] GAME_ROLES = {
        "Student", "Rafiq", "Umeedwar-e-Rukniyat", "Rukn", "Unit Nazim",
        "Soobai Team Member", "Nazim-e-Sooba", "Markazi Team Member", "Nazim-e-Aala"
    };

    @Override
    public void onInitialize() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(literal("ijt")
                .then(literal("help").executes(ctx -> {
                    msg(ctx.getSource().getPlayerOrThrow(),
                        "IJT Jamiat commands: /ijt start, /ijt info, /ijt chapters, /ijt chapter, /ijt complete, /ijt progress, /ijt rank, /ijt diary, /ijt mission, /ijt service, /ijt shura");
                    return Command.SINGLE_SUCCESS;
                }))
                .then(literal("info").executes(ctx -> {
                    msg(ctx.getSource().getPlayerOrThrow(),
                        "IJT Jamiat - Hamza Ka Safar | A fan-made, story-driven Minecraft adventure. Unofficial project.");
                    return Command.SINGLE_SUCCESS;
                }))
                .then(literal("start").executes(ctx -> {
                    ServerPlayerEntity p = ctx.getSource().getPlayerOrThrow();
                    PROGRESS.putIfAbsent(p.getUuid(), 0);
                    RANKS.putIfAbsent(p.getUuid(), GAME_ROLES[0]);
                    msg(p, "Safar shuru! Chapter 1: " + CHAPTERS[0] + ". Use /ijt chapter.");
                    return Command.SINGLE_SUCCESS;
                }))
                .then(literal("chapters").executes(ctx -> {
                    ServerPlayerEntity p = ctx.getSource().getPlayerOrThrow();
                    for (int i = 0; i < CHAPTERS.length; i++) {
                        msg(p, (i + 1) + ". " + CHAPTERS[i]);
                    }
                    return Command.SINGLE_SUCCESS;
                }))
                .then(literal("chapter").executes(ctx -> {
                    ServerPlayerEntity p = ctx.getSource().getPlayerOrThrow();
                    int done = PROGRESS.getOrDefault(p.getUuid(), 0);
                    if (done >= CHAPTERS.length) msg(p, "All 25 story chapters completed!");
                    else msg(p, "Current chapter " + (done + 1) + "/25: " + CHAPTERS[done] + ". Complete it with /ijt complete.");
                    return Command.SINGLE_SUCCESS;
                }))
                .then(literal("complete").executes(ctx -> {
                    ServerPlayerEntity p = ctx.getSource().getPlayerOrThrow();
                    int done = PROGRESS.getOrDefault(p.getUuid(), 0);
                    if (done >= CHAPTERS.length) {
                        msg(p, "Your story is already complete. MashaAllah!");
                    } else {
                        done++;
                        PROGRESS.put(p.getUuid(), done);
                        int roleIndex = Math.min(GAME_ROLES.length - 1, done / 3);
                        RANKS.put(p.getUuid(), GAME_ROLES[roleIndex]);
                        msg(p, "Chapter completed: " + CHAPTERS[done - 1]);
                        if (done < CHAPTERS.length) msg(p, "Next: " + CHAPTERS[done] + ". Your game role: " + GAME_ROLES[roleIndex]);
                        else msg(p, "You completed Hamza Ka Safar!");
                    }
                    return Command.SINGLE_SUCCESS;
                }))
                .then(literal("progress").executes(ctx -> {
                    ServerPlayerEntity p = ctx.getSource().getPlayerOrThrow();
                    int done = PROGRESS.getOrDefault(p.getUuid(), 0);
                    msg(p, "Story progress: " + done + "/25 chapters. Game role: " + RANKS.getOrDefault(p.getUuid(), GAME_ROLES[0]));
                    return Command.SINGLE_SUCCESS;
                }))
                .then(literal("rank").executes(ctx -> {
                    ServerPlayerEntity p = ctx.getSource().getPlayerOrThrow();
                    msg(p, "Your current story-game role: " + RANKS.getOrDefault(p.getUuid(), GAME_ROLES[0]));
                    return Command.SINGLE_SUCCESS;
                }))
                .then(literal("diary").executes(ctx -> {
                    ServerPlayerEntity p = ctx.getSource().getPlayerOrThrow();
                    msg(p, "Diary prompt: Aaj tum ne kya seekha, kis ki madad ki, aur apni kis ghalti ko behtar kar sakte ho?");
                    return Command.SINGLE_SUCCESS;
                }))
                .then(literal("mission").executes(ctx -> {
                    ServerPlayerEntity p = ctx.getSource().getPlayerOrThrow();
                    msg(p, "Mission: Apne campus ya community mein ek student ko parhai samajhne mein madad do. Respect, honesty aur teamwork ka khayal rakho.");
                    return Command.SINGLE_SUCCESS;
                }))
                .then(literal("service").executes(ctx -> {
                    ServerPlayerEntity p = ctx.getSource().getPlayerOrThrow();
                    msg(p, "Service mission: Designated safe place par relief supplies ko sort aur pack karne mein madad karo. Floodwater ya unsafe areas mein kabhi enter na karo.");
                    return Command.SINGLE_SUCCESS;
                }))
                .then(literal("shura").executes(ctx -> {
                    ServerPlayerEntity p = ctx.getSource().getPlayerOrThrow();
                    msg(p, "Shura challenge: Team members ki rai suno, ikhtilaf ka ehtram karo, facts check karo, phir mashware se faisla karo.");
                    return Command.SINGLE_SUCCESS;
                }))
            );
        });
    }

    private static void msg(ServerPlayerEntity player, String message) {
        player.sendMessage(Text.literal("[IJT Jamiat] " + message), false);
    }
}
