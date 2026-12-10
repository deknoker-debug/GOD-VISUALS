package com.godvisuals;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

public class GodVisualsClient implements ClientModInitializer {

    private static final int PURPLE = 0xFFB56CFF;
    private static final int WHITE = 0xFFFFFFFF;
    private static final int MUTED = 0xFFB5AFC2;

    @Override
    public void onInitializeClient() {

        HudRenderCallback.EVENT.register((drawContext, tickCounter) -> {
            renderWatermark(drawContext);
        });
    }

    private void renderWatermark(DrawContext context) {

        MinecraftClient client = MinecraftClient.getInstance();

        if (client.player == null || client.options.hudHidden) {
            return;
        }

        int x = 8;
        int y = 8;

        // Main dark translucent panel
        context.fill(x, y, x + 116, y + 25, 0xB9101018);

        // Purple accent line
        context.fill(x, y, x + 2, y + 25, PURPLE);

        // Logo background
        context.fill(x + 7, y + 5, x + 22, y + 20, 0xFF21182D);

        // Logo
        context.drawTextWithShadow(
                client.textRenderer,
                "G",
                x + 11,
                y + 9,
                PURPLE
        );

        // Client name
        context.drawTextWithShadow(
                client.textRenderer,
                "GOD",
                x + 28,
                y + 5,
                WHITE
        );

        context.drawTextWithShadow(
                client.textRenderer,
                "VISUALS",
                x + 52,
                y + 5,
                PURPLE
        );

        // Version
        context.drawTextWithShadow(
                client.textRenderer,
                "2.0",
                x + 29,
                y + 15,
                MUTED
        );
    }
}
