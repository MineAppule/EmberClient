package gg.ember.client;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class EmberMenuScreen extends Screen {
    private final Screen parent;
    private int panelX, panelY, panelW, panelH;

    public EmberMenuScreen(Screen parent) {
        super(Text.literal("Ember Client"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        panelW = Math.min(440, this.width - 32);
        panelH = Math.min(330, this.height - 32);
        panelX = (this.width - panelW) / 2;
        panelY = (this.height - panelH) / 2;
        int buttonX = panelX + panelW - 112;
        int y = panelY + 65;

        for (EmberModules.Module module : EmberModules.ALL) {
            addDrawableChild(ButtonWidget.builder(label(module), button -> {
                module.enabled = !module.enabled;
                button.setMessage(label(module));
            }).dimensions(buttonX, y, 100, 22).build());
            y += 39;
        }

        addDrawableChild(ButtonWidget.builder(Text.literal("Done"), button -> close())
                .dimensions(panelX + panelW - 112, panelY + panelH - 34, 100, 22).build());
    }

    private Text label(EmberModules.Module module) {
        return Text.literal((module.enabled ? "§6ON  " : "§7OFF ") + module.name);
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context, mouseX, mouseY, delta);
        context.fill(0, 0, width, height, 0xB9000000);
        context.fill(panelX, panelY, panelX + panelW, panelY + panelH, 0xFF171717);
        context.fill(panelX, panelY, panelX + panelW, panelY + 3, 0xFFFF762E);
        context.fill(panelX + 14, panelY + 48, panelX + panelW - 14, panelY + 49, 0xFF39302A);

        context.drawTextWithShadow(textRenderer, "EMBER CLIENT", panelX + 20, panelY + 17, 0xFFFF8A3D);
        context.drawTextWithShadow(textRenderer, "LEGIT CLIENT  /  MODULES", panelX + 20, panelY + 34, 0xFFB8AAA0);
        context.drawTextWithShadow(textRenderer, "HUD MODULES", panelX + 20, panelY + 68, 0xFFFFC08A);

        int y = panelY + 95;
        for (EmberModules.Module module : EmberModules.ALL) {
            context.drawTextWithShadow(textRenderer, module.description, panelX + 20, y + 7, 0xFFB9B1AC);
            y += 39;
        }
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public void close() {
        if (client != null) client.setScreen(parent);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
