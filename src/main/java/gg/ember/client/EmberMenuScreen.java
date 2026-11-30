package gg.ember.client;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public final class EmberMenuScreen extends Screen {
    private static final int ORANGE = 0xFFFF7138;
    private static final int PANEL = 0xF0111116;
    private static final int MUTED = 0xFFB8B8C2;

    public EmberMenuScreen() {
        super(Text.literal("Ember Client"));
    }

    @Override
    protected void init() {
        int left = this.width / 2 - 110;
        int top = this.height / 2 - 92;
        int w = 220;

        addDrawableChild(ButtonWidget.builder(Text.literal("Toggle HUD"),
                b -> EmberClient.hudEnabled = !EmberClient.hudEnabled)
                .dimensions(left, top + 28, w, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Toggle FPS counter"),
                b -> EmberClient.fpsEnabled = !EmberClient.fpsEnabled)
                .dimensions(left, top + 52, w, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Toggle coordinates"),
                b -> EmberClient.coordinatesEnabled = !EmberClient.coordinatesEnabled)
                .dimensions(left, top + 76, w, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Toggle keystrokes"),
                b -> EmberClient.keystrokesEnabled = !EmberClient.keystrokesEnabled)
                .dimensions(left, top + 100, w, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Spotify: setup required"),
                b -> {}).dimensions(left, top + 128, w, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Done"),
                b -> close()).dimensions(left, top + 156, w, 20).build());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context, mouseX, mouseY, delta);
        int left = this.width / 2 - 122;
        int top = this.height / 2 - 108;
        context.fill(left, top, left + 244, top + 222, PANEL);
        context.fill(left, top, left + 244, top + 3, ORANGE);
        context.drawTextWithShadow(textRenderer, "EMBER CLIENT", left + 12, top + 10, ORANGE);
        context.drawTextWithShadow(textRenderer, "1.21.1  •  CLIENT SETTINGS", left + 12, top + 22, MUTED);
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
