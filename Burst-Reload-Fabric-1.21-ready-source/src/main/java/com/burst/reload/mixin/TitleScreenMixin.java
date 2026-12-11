package com.burst.reload.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(TitleScreen.class)
public abstract class TitleScreenMixin {
    @Inject(method = "render", at = @At("TAIL"))
    private void burstReload$drawBrand(DrawContext context, int mouseX, int mouseY,
                                       float delta, CallbackInfo ci) {
        MinecraftClient client = MinecraftClient.getInstance();
        String brand = "BURST RELOAD";
        int x = (context.getScaledWindowWidth() - client.textRenderer.getWidth(brand)) / 2;
        context.drawTextWithShadow(client.textRenderer, Text.literal(brand), x, 18, 0xFFFFFFFF);
    }
}
