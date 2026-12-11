package com.ijtjamiat;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.command.argument.EntityArgumentType;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;

import java.util.Collection;

import static net.minecraft.server.command.CommandManager.argument;
import static net.minecraft.server.command.CommandManager.literal;
import static net.minecraft.command.argument.EntityArgumentType.players;

public class IjtJamiatMod implements ModInitializer {
    private static final String PREFIX = "ijt_progress_";
    private static final String[] TITLES = {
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

    private static final String[] OBJECTIVES = {
        "Put distractions aside and complete your first study task.",
        "Meet the group, attend the first programme and take part in its quiz.",
        "Help organise the library and choose honesty when tested.",
        "Prepare camp registration, attendance and participant arrangements.",
        "Listen carefully, check facts and respond to a misunderstanding respectfully.",
        "Support your family and balance home responsibilities with study.",
        "Accept feedback, share credit and put teamwork before praise.",
        "Explore the college campus and reconnect with the study-circle group.",
        "Attend a study circle and help a fellow student with learning.",
        "Reflect on commitment, learning and the responsibilities you are considering.",
        "Organise records carefully and correct mistakes with honesty.",
        "Reflect on the meaning and responsibility of the pledge scene in the story.",
        "Plan a small team activity and make sure every member is heard.",
        "Learn about the needs of people beyond your own city.",
        "Sort and pack relief supplies at a safe, designated relief centre.",
        "Review a team report and prepare a practical, accountable plan.",
        "Listen to different views and make a fair decision after consultation.",
        "Review a setback, accept responsibility and prepare a better plan.",
        "Accept feedback and give credit to the people who helped you.",
        "Visit important campus places and write a final college reflection.",
        "Review regional needs and prepare a balanced service plan.",
        "Listen to people from different regions and compare their needs.",
        "Reflect on your journey with humility rather than seeking recognition.",
        "Think about accepting a selection outcome with patience and respect.",
        "Complete the final reflection and review the lessons of the whole journey."
    };

    private static final String[] GAME_STAGES = {
        "Student", "Rafiq", "Umeedwar-e-Rukniyat", "Rukn",
        "Unit-level story responsibility", "Soobai story team",
        "Nazim-e-Sooba (story role)", "Markazi story team", "Nazim-e-Aala (story role)"
    };

    @Override
    public void onInitialize() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) ->
            dispatcher.register(literal("ijt")
                .then(literal("help").executes(ctx -> {
                    tell(ctx.getSource(), "Commands: /ijt start, /ijt menu, /ijt chapter, /ijt chapters, /ijt objective, /ijt complete, /ijt progress, /ijt role, /ijt diary, /ijt mission, /ijt service, /ijt shura, /ijt reset");
                    tell(ctx.getSource(), "Each player's story progress is saved with their player data and works separately in multiplayer.");
                    return Command.SINGLE_SUCCESS;
                }))
                .then(literal("menu").executes(ctx -> {
                    tell(ctx.getSource(), "===== IJT JAMIAT | HAMZA KA SAFAR =====");
                    tell(ctx.getSource(), "Start or continue: /ijt start");
                    tell(ctx.getSource(), "Current chapter: /ijt chapter");
                    tell(ctx.getSource(), "Story task: /ijt objective");
                    tell(ctx.getSource(), "Finish a task: /ijt complete");
                    tell(ctx.getSource(), "Your journey: /ijt progress");
                    tell(ctx.getSource(), "Reflection: /ijt diary");
                    return Command.SINGLE_SUCCESS;
                }))
                .then(literal("info").executes(ctx -> {
                    tell(ctx.getSource(), "IJT Jamiat - Hamza Ka Safar. Unofficial fan-made Minecraft story adventure.");
                    tell(ctx.getSource(), "This is not an official IJT membership, authority or organisation system.");
                    return Command.SINGLE_SUCCESS;
                }))
                .then(literal("start").executes(ctx -> {
                    ServerPlayerEntity p = ctx.getSource().getPlayerOrThrow();
                    if (readProgress(p) < 0) writeProgress(p, 0);
                    tell(p, "Your journey has begun. Chapter 1: " + TITLES[readProgress(p)] + ". Use /ijt objective.");
                    return Command.SINGLE_SUCCESS;
                }))
                .then(literal("chapters").executes(ctx -> {
                    ServerPlayerEntity p = ctx.getSource().getPlayerOrThrow();
                    int done = readProgress(p);
                    for (int i = 0; i < TITLES.length; i++) {
                        tell(p, (i + 1) + ". " + (i < done ? "[DONE] " : (i == done ? "[NOW] " : "[LOCKED] ")) + TITLES[i]);
                    }
                    return Command.SINGLE_SUCCESS;
                }))
                .then(literal("chapter").executes(ctx -> {
                    ServerPlayerEntity p = ctx.getSource().getPlayerOrThrow();
                    int done = readProgress(p);
                    if (done < 0) tell(p, "Start your story first with /ijt start.");
                    else if (done >= TITLES.length) tell(p, "All 25 chapters are complete. You can review them with /ijt chapters.");
                    else tell(p, "Chapter " + (done + 1) + "/25: " + TITLES[done]);
                    return Command.SINGLE_SUCCESS;
                }))
                .then(literal("objective").executes(ctx -> {
                    ServerPlayerEntity p = ctx.getSource().getPlayerOrThrow();
                    int done = readProgress(p);
                    if (done < 0) tell(p, "Start your story first with /ijt start.");
                    else if (done >= TITLES.length) tell(p, "Campaign complete! Review your journey with /ijt progress.");
                    else {
                        tell(p, "Objective: " + OBJECTIVES[done]);
                        tell(p, "When you have completed this in-game story task, use /ijt complete.");
                    }
                    return Command.SINGLE_SUCCESS;
                }))
                .then(literal("complete").executes(ctx -> {
                    ServerPlayerEntity p = ctx.getSource().getPlayerOrThrow();
                    int done = readProgress(p);
                    if (done < 0) {
                        tell(p, "Start your story first with /ijt start.");
                    } else if (done >= TITLES.length) {
                        tell(p, "You have completed all 25 chapters. MashaAllah!");
                    } else {
                        tell(p, "Chapter completed: " + TITLES[done]);
                        done++;
                        writeProgress(p, done);
                        if (done < TITLES.length) {
                            tell(p, "Unlocked chapter " + (done + 1) + ": " + TITLES[done]);
                            tell(p, "New objective: " + OBJECTIVES[done]);
                        } else {
                            tell(p, "Hamza Ka Safar complete! Thank you for playing.");
                        }
                    }
                    return Command.SINGLE_SUCCESS;
                }))
                .then(literal("progress").executes(ctx -> {
                    ServerPlayerEntity p = ctx.getSource().getPlayerOrThrow();
                    int done = readProgress(p);
                    if (done < 0) tell(p, "No journey started. Use /ijt start.");
                    else {
                        tell(p, "Campaign progress: " + done + "/25 chapters.");
                        tell(p, "Story-game stage: " + stageFor(done));
                        tell(p, "Use /ijt chapters to review your campaign.");
                    }
                    return Command.SINGLE_SUCCESS;
                }))
                .then(literal("role").executes(ctx -> {
                    ServerPlayerEntity p = ctx.getSource().getPlayerOrThrow();
                    tell(p, "Story-game stage: " + stageFor(Math.max(0, readProgress(p))));
                    tell(p, "These are fictional game labels, not official IJT ranks or membership status.");
                    return Command.SINGLE_SUCCESS;
                }))
                .then(literal("diary").executes(ctx -> {
                    ServerPlayerEntity p = ctx.getSource().getPlayerOrThrow();
                    tell(p, "Diary reflection: What did you learn today? Whom did you help? What mistake can you improve?");
                    tell(p, "Write your reflection in your own notes or book.");
                    return Command.SINGLE_SUCCESS;
                }))
                .then(literal("mission").executes(ctx -> {
                    tell(ctx.getSource(), "Community mission: Help a classmate understand a topic. Be respectful, patient and honest.");
                    return Command.SINGLE_SUCCESS;
                }))
                .then(literal("service").executes(ctx -> {
                    tell(ctx.getSource(), "Service mission: Sort and pack relief supplies at a safe, designated centre. Never enter floodwater or unsafe areas.");
                    return Command.SINGLE_SUCCESS;
                }))
                .then(literal("shura").executes(ctx -> {
                    tell(ctx.getSource(), "Shura challenge: Hear each person's view, check the facts, discuss respectfully and record a fair decision.");
                    return Command.SINGLE_SUCCESS;
                }))
                .then(literal("reset").executes(ctx -> {
                    ServerPlayerEntity p = ctx.getSource().getPlayerOrThrow();
                    writeProgress(p, -1);
                    tell(p, "Your personal story progress has been reset. Use /ijt start to begin again.");
                    return Command.SINGLE_SUCCESS;
                }))
                .then(literal("admin")
                    .then(literal("setprogress")
                        .then(argument("targets", players())
                            .then(argument("completed", IntegerArgumentType.integer(0, 25))
                                .requires(source -> source.hasPermissionLevel(2))
                                .executes(ctx -> {
                                    Collection<ServerPlayerEntity> targets = EntityArgumentType.getPlayers(ctx, "targets");
                                    int completed = IntegerArgumentType.getInteger(ctx, "completed");
                                    for (ServerPlayerEntity target : targets) {
                                        writeProgress(target, completed);
                                        tell(target, "Your story progress was updated by a server operator: " + completed + "/25.");
                                    }
                                    tell(ctx.getSource(), "Updated story progress for " + targets.size() + " player(s).");
                                    return Command.SINGLE_SUCCESS;
                                })))))
            )
        );
    }

    private static int readProgress(ServerPlayerEntity player) {
        for (String tag : player.getCommandTags()) {
            if (tag.startsWith(PREFIX)) {
                try { return Integer.parseInt(tag.substring(PREFIX.length())); }
                catch (NumberFormatException ignored) { return -1; }
            }
        }
        return -1;
    }

    private static void writeProgress(ServerPlayerEntity player, int value) {
        for (String tag : player.getCommandTags()) {
            if (tag.startsWith(PREFIX)) player.removeCommandTag(tag);
        }
        if (value >= 0) player.addCommandTag(PREFIX + value);
    }

    private static String stageFor(int completed) {
        int index = Math.min(GAME_STAGES.length - 1, Math.max(0, completed / 3));
        return GAME_STAGES[index];
    }

    private static void tell(ServerCommandSource source, String message) {
        source.sendFeedback(() -> Text.literal("[IJT Jamiat] " + message), false);
    }

    private static void tell(ServerPlayerEntity player, String message) {
        player.sendMessage(Text.literal("[IJT Jamiat] " + message), false);
    }
}
