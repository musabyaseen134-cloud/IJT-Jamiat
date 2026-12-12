# IJT Jamiat – Hamza Ka Safar

A fan-made Minecraft Fabric 26.3 story campaign inspired by the user's *Hamza Ka Safar* PDF.

## Current playable prototype
The mod currently provides a server-side command campaign with 25 chapters, chapter objectives, personal progress, story-stage labels, reflection prompts, community missions, a safe relief-sorting mission, and a consultation challenge.

### In-game features
- Two-storey headquarters generated near the player with study hall, library wall, reception desk and meeting space: `/ijt headquarters`.
- Three named story-guide NPC villagers (Hamza, Rafiq and Ameen) with right-click dialogue.
- Green-dyed leather story uniform: `/ijt uniform`.
- Graphical campaign menu opened with **J** (configurable in Options → Controls). The menu provides buttons for the campaign, headquarters and uniform.

### Commands
- `/ijt headquarters` – build the two-storey story headquarters and spawn guides
- `/ijt uniform` – receive the green-dyed story uniform
- `/ijt help` – command guide
- `/ijt menu` – text-based in-game command menu
- `/ijt info` – project information
- `/ijt start` – begin the campaign
- `/ijt chapters` – list all chapters and locked/completed status
- `/ijt chapter` – show current chapter
- `/ijt objective` – show current chapter task
- `/ijt complete` – complete the current story task and unlock the next
- `/ijt progress` – show campaign progress
- `/ijt role` – show fictional story-game stage
- `/ijt diary` – reflection prompt
- `/ijt mission` – community learning mission
- `/ijt service` – safe relief-supply mission
- `/ijt shura` – respectful consultation challenge
- `/ijt reset` – reset your own campaign progress
- `/ijt admin setprogress <players> <0-25>` – operator-only progress adjustment

## Multiplayer and saved progress
Progress is stored as a persistent player command tag, so each player has an independent campaign and progress is retained with their player data. Server operators can adjust a player's progress using the admin command.

## Build
- JDK 25
- Gradle 9.x
- Fabric Loom and versions configured in `gradle.properties`

Run `gradle build`. The JAR should be generated in `build/libs/` and uploaded as a GitHub Actions artifact after a successful workflow.

## Scope and honesty
This is an unofficial fan-made project. It is not an official IJT product, membership system, constitution, or statement of organisational rules. Story-stage labels are fictional game progression, not official IJT ranks or membership status.

This version is a playable command-driven campaign prototype. The headquarters and NPCs use vanilla Minecraft blocks and villager models with mod-specific layout, names and dialogue; the uniform uses dyed vanilla leather armour. This is not a bespoke animated NPC model or a fully custom armour model, and cinematic cutscenes are not included. Those require additional client-side assets and implementation. Flood-relief gameplay focuses on sorting supplies at a safe designated centre and never instructs players to enter floodwater or hazardous areas.
