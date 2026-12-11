# IJT Jamiat – Hamza Ka Safar

A fan-made Minecraft Fabric 26.3 story campaign inspired by the user's *Hamza Ka Safar* PDF.

## Current playable prototype
The mod currently provides a server-side command campaign with 25 chapters, chapter objectives, personal progress, story-stage labels, reflection prompts, community missions, a safe relief-sorting mission, and a consultation challenge.

### Commands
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

This version is a playable command-driven campaign prototype. It does **not** yet contain custom 3D headquarters/buildings, NPC models and dialogue, custom uniforms, a graphical quest menu, custom items, or a cinematic cutscene system. Those require additional client-side assets and implementation. Flood-relief gameplay focuses on sorting supplies at a safe designated centre and never instructs players to enter floodwater or hazardous areas.
