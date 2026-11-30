package gg.ember.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public class EmberClient implements ClientModInitializer {
    public static final String BRAND = "EMBER";
    public static KeyBinding openMenuKey;

    @Override
    public void onInitializeClient() {
        openMenuKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.ember.clickgui", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_RIGHT_SHIFT, "category.ember"));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openMenuKey.wasPressed()) {
                if (client.currentScreen == null) {
                    client.setScreen(new EmberMenuScreen(null));
                }
            }
        });

        HudRenderCallback.EVENT.register((drawContext, tickCounter) -> {
            if (clientHudEnabled() && net.minecraft.client.MinecraftClient.getInstance().player != null) {
                var client = net.minecraft.client.MinecraftClient.getInstance();
                int fps = client.getCurrentFps();
                String coords = String.format("XYZ  %.1f  %.1f  %.1f",
                        client.player.getX(), client.player.getY(), client.player.getZ());
                drawContext.drawTextWithShadow(client.textRenderer, "EMBER  §6" + fps + " FPS",
                        8, 8, 0xFFFFF1E6);
                drawContext.drawTextWithShadow(client.textRenderer, coords,
                        8, 20, 0xFFFFA45B);
            }
        });
    }

    private static boolean clientHudEnabled() {
        return EmberModules.HUD.enabled;
    }
}
