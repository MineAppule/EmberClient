package gg.ember.client.mixin;

import gg.ember.client.EmberClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.TitleScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(TitleScreen.class)
public class TitleScreenMixin {
    @Inject(method = "render", at = @At("TAIL"))
    private void ember$drawBrand(DrawContext context, int mouseX, int mouseY, float delta, CallbackInfo ci) {
        context.drawTextWithShadow(net.minecraft.client.MinecraftClient.getInstance().textRenderer,
                "EMBER CLIENT", 10, 10, 0xFFFF843D);
        context.drawTextWithShadow(net.minecraft.client.MinecraftClient.getInstance().textRenderer,
                "1.21.1  •  CLIENT EDITION", 10, 22, 0xFFE7D8CC);
    }
}
