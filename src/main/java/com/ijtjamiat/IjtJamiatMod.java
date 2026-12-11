package com.ijtjamiat;

import com.mojang.brigadier.Command;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import java.util.UUID;

public final class IjtJamiatMod implements ModInitializer {
    private static final Path SAVE_FILE = Path.of("config", "ijt_jamiat_progress.properties");
    private static final Map<UUID, Integer> PROGRESS = new HashMap<>();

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
        loadProgress();
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) ->
            dispatcher.register(Commands.literal("ijt")
                .then(Commands.literal("help").executes(ctx -> {
                    tell(ctx.getSource(), "Commands: /ijt menu, start, chapters, chapter, objective, complete, progress, role, diary, mission, service, shura, reset.");
                    return Command.SINGLE_SUCCESS;
                }))
                .then(Commands.literal("menu").executes(ctx -> {
                    tell(ctx.getSource(), "===== IJT JAMIAT | HAMZA KA SAFAR =====");
                    tell(ctx.getSource(), "/ijt start - begin or continue");
                    tell(ctx.getSource(), "/ijt chapter - current chapter");
                    tell(ctx.getSource(), "/ijt objective - current task");
                    tell(ctx.getSource(), "/ijt complete - complete the task");
                    tell(ctx.getSource(), "/ijt chapters - campaign list");
                    tell(ctx.getSource(), "/ijt progress - saved progress");
                    tell(ctx.getSource(), "/ijt diary - reflection");
                    return Command.SINGLE_SUCCESS;
                }))
                .then(Commands.literal("info").executes(ctx -> {
                    tell(ctx.getSource(), "IJT Jamiat - Hamza Ka Safar. Unofficial fan-made story campaign.");
                    tell(ctx.getSource(), "Game-stage labels are fictional and are not official IJT ranks or membership.");
                    return Command.SINGLE_SUCCESS;
                }))
                .then(Commands.literal("start").executes(ctx -> {
                    UUID id = playerId(ctx.getSource());
                    if (id == null) return 0;
                    PROGRESS.putIfAbsent(id, 0);
                    saveProgress();
                    tell(ctx.getSource(), "Your journey begins! Chapter 1: " + TITLES[PROGRESS.get(id)] + ". Use /ijt objective.");
                    return Command.SINGLE_SUCCESS;
                }))
                .then(Commands.literal("chapters").executes(ctx -> {
                    UUID id = playerId(ctx.getSource());
                    if (id == null) return 0;
                    int done = PROGRESS.getOrDefault(id, -1);
                    for (int i = 0; i < TITLES.length; i++) {
                        String state = i < done ? "[DONE] " : i == done ? "[NOW] " : "[LOCKED] ";
                        tell(ctx.getSource(), (i + 1) + ". " + state + TITLES[i]);
                    }
                    return Command.SINGLE_SUCCESS;
                }))
                .then(Commands.literal("chapter").executes(ctx -> {
                    UUID id = playerId(ctx.getSource());
                    if (id == null) return 0;
                    int done = PROGRESS.getOrDefault(id, -1);
                    if (done < 0) tell(ctx.getSource(), "Start your story with /ijt start.");
                    else if (done >= TITLES.length) tell(ctx.getSource(), "All 25 chapters completed!");
                    else tell(ctx.getSource(), "Chapter " + (done + 1) + "/25: " + TITLES[done]);
                    return Command.SINGLE_SUCCESS;
                }))
                .then(Commands.literal("objective").executes(ctx -> {
                    UUID id = playerId(ctx.getSource());
                    if (id == null) return 0;
                    int done = PROGRESS.getOrDefault(id, -1);
                    if (done < 0) tell(ctx.getSource(), "Start your story with /ijt start.");
                    else if (done >= TITLES.length) tell(ctx.getSource(), "Campaign complete!");
                    else tell(ctx.getSource(), "Objective: " + OBJECTIVES[done]);
                    return Command.SINGLE_SUCCESS;
                }))
                .then(Commands.literal("complete").executes(ctx -> {
                    UUID id = playerId(ctx.getSource());
                    if (id == null) return 0;
                    int done = PROGRESS.getOrDefault(id, -1);
                    if (done < 0) {
                        tell(ctx.getSource(), "Start your story with /ijt start.");
                    } else if (done >= TITLES.length) {
                        tell(ctx.getSource(), "You completed all 25 chapters. MashaAllah!");
                    } else {
                        tell(ctx.getSource(), "Completed: " + TITLES[done]);
                        done++;
                        PROGRESS.put(id, done);
                        saveProgress();
                        if (done < TITLES.length) {
                            tell(ctx.getSource(), "Unlocked: " + TITLES[done]);
                            tell(ctx.getSource(), "Next objective: " + OBJECTIVES[done]);
                        } else {
                            tell(ctx.getSource(), "Hamza Ka Safar complete! Thank you for playing.");
                        }
                    }
                    return Command.SINGLE_SUCCESS;
                }))
                .then(Commands.literal("progress").executes(ctx -> {
                    UUID id = playerId(ctx.getSource());
                    if (id == null) return 0;
                    int done = PROGRESS.getOrDefault(id, -1);
                    if (done < 0) tell(ctx.getSource(), "No journey started. Use /ijt start.");
                    else {
                        tell(ctx.getSource(), "Progress: " + done + "/25 chapters.");
                        tell(ctx.getSource(), "Story-game stage: " + stageFor(done));
                    }
                    return Command.SINGLE_SUCCESS;
                }))
                .then(Commands.literal("role").executes(ctx -> {
                    UUID id = playerId(ctx.getSource());
                    if (id == null) return 0;
                    tell(ctx.getSource(), "Story-game stage: " + stageFor(Math.max(0, PROGRESS.getOrDefault(id, 0))));
                    tell(ctx.getSource(), "Fictional game progression only; not official IJT rank or membership.");
                    return Command.SINGLE_SUCCESS;
                }))
                .then(Commands.literal("diary").executes(ctx -> {
                    tell(ctx.getSource(), "Diary: What did you learn today? Whom did you help? What can you improve?");
                    return Command.SINGLE_SUCCESS;
                }))
                .then(Commands.literal("mission").executes(ctx -> {
                    tell(ctx.getSource(), "Mission: Help a classmate understand a lesson. Be patient, respectful and honest.");
                    return Command.SINGLE_SUCCESS;
                }))
                .then(Commands.literal("service").executes(ctx -> {
                    tell(ctx.getSource(), "Service: Sort and pack relief supplies at a safe, designated centre. Do not enter floodwater or unsafe areas.");
                    return Command.SINGLE_SUCCESS;
                }))
                .then(Commands.literal("shura").executes(ctx -> {
                    tell(ctx.getSource(), "Shura: Hear every view, check facts, discuss respectfully and agree on a fair decision.");
                    return Command.SINGLE_SUCCESS;
                }))
                .then(Commands.literal("reset").executes(ctx -> {
                    UUID id = playerId(ctx.getSource());
                    if (id == null) return 0;
                    PROGRESS.remove(id);
                    saveProgress();
                    tell(ctx.getSource(), "Your campaign progress has been reset. Use /ijt start to begin again.");
                    return Command.SINGLE_SUCCESS;
                }))
            )
        );
    }

    private static UUID playerId(CommandSourceStack source) {
        Entity entity = source.getEntity();
        if (entity == null) {
            tell(source, "This command must be used by a player in-game.");
            return null;
        }
        return entity.getUUID();
    }

    private static void tell(CommandSourceStack source, String message) {
        source.sendSuccess(() -> Component.literal("[IJT Jamiat] " + message), false);
    }

    private static String stageFor(int completed) {
        int index = Math.min(GAME_STAGES.length - 1, Math.max(0, completed / 3));
        return GAME_STAGES[index];
    }

    private static void loadProgress() {
        if (!Files.exists(SAVE_FILE)) return;
        Properties properties = new Properties();
        try (InputStream input = Files.newInputStream(SAVE_FILE)) {
            properties.load(input);
            for (String key : properties.stringPropertyNames()) {
                try {
                    int value = Integer.parseInt(properties.getProperty(key));
                    if (value >= 0 && value <= TITLES.length) PROGRESS.put(UUID.fromString(key), value);
                } catch (IllegalArgumentException ignored) {
                    // Ignore malformed entries and continue loading valid player records.
                }
            }
        } catch (IOException exception) {
            System.err.println("[IJT Jamiat] Could not load saved progress: " + exception.getMessage());
        }
    }

    private static void saveProgress() {
        Properties properties = new Properties();
        PROGRESS.forEach((uuid, value) -> properties.setProperty(uuid.toString(), Integer.toString(value)));
        try {
            Files.createDirectories(SAVE_FILE.getParent());
            try (OutputStream output = Files.newOutputStream(SAVE_FILE)) {
                properties.store(output, "IJT Jamiat player campaign progress");
            }
        } catch (IOException exception) {
            System.err.println("[IJT Jamiat] Could not save progress: " + exception.getMessage());
        }
    }
}
