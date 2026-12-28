package dev.neuroscale.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public final class NeuroScaleClient implements ClientModInitializer {
    private KeyBinding cycleScaleKey;

    @Override
    public void onInitializeClient() {
        NeuroScaleConfig.load();
        NeuroScaleRenderer.register();

        cycleScaleKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.neuroscale.cycle_scale",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_O,
                "category.neuroscale"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (cycleScaleKey.wasPressed()) {
                float next = NeuroScaleConfig.nextScale();
                NeuroScaleConfig.save();
                if (client.player != null) {
                    client.player.sendMessage(Text.literal(
                            "NeuroScale render scale: " + Math.round(next * 100.0f) + "%"), true);
                }
            }
        });

        HudRenderCallback.EVENT.register((drawContext, tickDelta) -> {
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.world == null || client.options.hudHidden) return;

            String line = "NeuroScale  |  " + client.getCurrentFps() + " FPS  |  "
                    + Math.round(NeuroScaleConfig.getRenderScale() * 100.0f) + "%";
            drawContext.drawTextWithShadow(client.textRenderer, line, 6, 6, 0xFF75E6FF);
        });
    }
}
