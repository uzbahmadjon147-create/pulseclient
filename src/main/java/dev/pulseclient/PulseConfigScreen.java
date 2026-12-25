package dev.pulseclient;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public final class PulseConfigScreen extends Screen {
    private final Screen parent;

    public PulseConfigScreen(Screen parent) {
        super(Component.literal("PULSE CLIENT"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        int left = this.width / 2 - 105;
        int y = this.height / 2 - 88;
        int gap = 25;
        addToggle("HUD", () -> PulseConfig.enabled, v -> PulseConfig.enabled = v, left, y); y += gap;
        addToggle("FPS Counter", () -> PulseConfig.showFps, v -> PulseConfig.showFps = v, left, y); y += gap;
        addToggle("Coordinates", () -> PulseConfig.showCoords, v -> PulseConfig.showCoords = v, left, y); y += gap;
        addToggle("Keystrokes", () -> PulseConfig.showKeystrokes, v -> PulseConfig.showKeystrokes = v, left, y); y += gap;
        addToggle("Armor HUD", () -> PulseConfig.showArmor, v -> PulseConfig.showArmor = v, left, y); y += gap;
        addToggle("Target HUD", () -> PulseConfig.showTarget, v -> PulseConfig.showTarget = v, left, y); y += gap;
        addToggle("Potion count", () -> PulseConfig.showPotions, v -> PulseConfig.showPotions = v, left, y); y += gap;
        addToggle("CPS Counter", () -> PulseConfig.showCps, v -> PulseConfig.showCps = v, left, y);
        addRenderableWidget(Button.builder(Component.literal("Save & Close"), b -> {
            PulseConfig.save();
            this.minecraft.setScreen(parent);
        }).bounds(left, y + 34, 210, 20).build());
    }

    private void addToggle(String name, java.util.function.Supplier<Boolean> getter,
                           java.util.function.Consumer<Boolean> setter, int x, int y) {
        addRenderableWidget(Button.builder(label(name, getter.get()), b -> {
            setter.accept(!getter.get());
            b.setMessage(label(name, getter.get()));
            PulseConfig.save();
        }).bounds(x, y, 210, 20).build());
    }

    private Component label(String name, boolean value) {
        return Component.literal(name + ": " + (value ? "ON" : "OFF"));
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
        renderBackground(graphics, mouseX, mouseY, delta);
        graphics.drawCenteredString(this.font, "P U L S E   C L I E N T", this.width / 2, this.height / 2 - 112, PulseConfig.accent);
        super.render(graphics, mouseX, mouseY, delta);
    }

    @Override
    public void onClose() {
        PulseConfig.save();
        this.minecraft.setScreen(parent);
    }
}
