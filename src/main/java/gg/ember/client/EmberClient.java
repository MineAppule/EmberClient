package gg.ember.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public final class EmberClient implements ClientModInitializer {
    public static final String MOD_ID = "ember";
    public static boolean hudEnabled = true;
    public static boolean coordinatesEnabled = true;
    public static boolean fpsEnabled = true;
    public static boolean keystrokesEnabled = true;

    private static KeyBinding openMenuKey;

    @Override
    public void onInitializeClient() {
        openMenuKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.ember.open_menu",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                "category.ember.main"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openMenuKey.wasPressed()) {
                if (client.currentScreen == null) {
                    client.setScreen(new EmberMenuScreen());
                }
            }
        });

        HudRenderCallback.EVENT.register((drawContext, tickCounter) -> {
            MinecraftClient client = MinecraftClient.getInstance();
            if (!hudEnabled || client.player == null || client.options.hudHidden) return;

            int y = 8;
            drawContext.fill(7, 7, 116, 12 + 12 * 4, 0x990D0D10);
            drawContext.fill(7, 7, 9, 12 + 12 * 4, 0xFFFF7138);
            drawContext.drawTextWithShadow(client.textRenderer, "EMBER CLIENT", 14, y, 0xFFFF8A50);
            y += 13;

            if (fpsEnabled) {
                drawContext.drawTextWithShadow(client.textRenderer,
                        "FPS: " + client.getCurrentFps(), 14, y, 0xFFF2F2F2);
                y += 12;
            }
            if (coordinatesEnabled) {
                var pos = client.player.getBlockPos();
                drawContext.drawTextWithShadow(client.textRenderer,
                        "XYZ: " + pos.getX() + " " + pos.getY() + " " + pos.getZ(),
                        14, y, 0xFFF2F2F2);
                y += 12;
            }
            if (keystrokesEnabled) {
                String keys = (client.options.forwardKey.isPressed() ? "W" : "w") + " "
                        + (client.options.leftKey.isPressed() ? "A" : "a") + " "
                        + (client.options.backKey.isPressed() ? "S" : "s") + " "
                        + (client.options.rightKey.isPressed() ? "D" : "d");
                drawContext.drawTextWithShadow(client.textRenderer, keys, 14, y, 0xFFFFB18A);
            }
        });
    }
}
