package com.ijtjamiat.client;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public final class IjtMenuScreen extends Screen {
    public IjtMenuScreen() {
        super(Component.literal("IJT Jamiat - Hamza Ka Safar"));
    }

    @Override
    protected void init() {
        int x = this.width / 2 - 105;
        int y = this.height / 2 - 72;
        addButton(x, y, "Begin / Continue Journey", "ijt start");
        addButton(x, y + 25, "Current Chapter", "ijt chapter");
        addButton(x, y + 50, "Show Chapter Objective", "ijt objective");
        addButton(x, y + 75, "Complete Story Task", "ijt complete");
        addButton(x, y + 100, "Show Progress", "ijt progress");
        addButton(x, y + 125, "Build Headquarters", "ijt headquarters");
        addButton(x, y + 150, "Get Green Uniform", "ijt uniform");
        addRenderableWidget(Button.builder(Component.literal("Close"), button -> onClose())
            .bounds(x, y + 175, 210, 20).build());
    }

    private void addButton(int x, int y, String label, String command) {
        addRenderableWidget(Button.builder(Component.literal(label), button -> runCommand(command))
            .bounds(x, y, 210, 20).build());
    }

    private void runCommand(String command) {
        if (this.minecraft != null && this.minecraft.player != null) {
            this.minecraft.player.connection.sendCommand(command);
            this.minecraft.gui.setScreen(null);
        }
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float delta) {
        super.extractRenderState(graphics, mouseX, mouseY, delta);
        graphics.text(this.font, "HAMZA KA SAFAR", this.width / 2 - 58, this.height / 2 - 105, 0xFFFFFFFF, true);
        graphics.text(this.font, "Press J anytime to open this menu", this.width / 2 - 93, this.height / 2 + 205, 0xFFB9D6C7, true);
    }
}
