package dev.neuroscale.client;

import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.SimpleFramebuffer;
import org.lwjgl.opengl.GL11;

/**
 * Basic spatial render-scale path. The world is drawn into a smaller color/depth
 * target, then linearly upscaled to the normal window framebuffer. HUD rendering
 * remains at native resolution.
 */
public final class NeuroScaleRenderer {
    private static SimpleFramebuffer scaledTarget;
    private static int targetWidth = -1;
    private static int targetHeight = -1;
    private static boolean renderingScaledWorld;

    private NeuroScaleRenderer() {}

    public static void register() {
        WorldRenderEvents.START.register(context -> beginScaledWorld());
        WorldRenderEvents.END.register(context -> finishScaledWorld());
    }

    private static void beginScaledWorld() {
        MinecraftClient client = MinecraftClient.getInstance();
        float scale = NeuroScaleConfig.getRenderScale();

        renderingScaledWorld = false;
        if (client.world == null || scale >= 0.999f) return;

        int screenWidth = client.getWindow().getFramebufferWidth();
        int screenHeight = client.getWindow().getFramebufferHeight();
        if (screenWidth <= 0 || screenHeight <= 0) return;

        int wantedWidth = Math.max(320, Math.round(screenWidth * scale));
        int wantedHeight = Math.max(180, Math.round(screenHeight * scale));

        try {
            if (scaledTarget == null) {
                scaledTarget = new SimpleFramebuffer(wantedWidth, wantedHeight, true, false);
                scaledTarget.setTexFilter(GL11.GL_LINEAR);
                targetWidth = wantedWidth;
                targetHeight = wantedHeight;
            } else if (wantedWidth != targetWidth || wantedHeight != targetHeight) {
                scaledTarget.resize(wantedWidth, wantedHeight, false);
                scaledTarget.setTexFilter(GL11.GL_LINEAR);
                targetWidth = wantedWidth;
                targetHeight = wantedHeight;
            }

            scaledTarget.clear(false);
            scaledTarget.beginWrite(true);
            renderingScaledWorld = true;
        } catch (Throwable error) {
            renderingScaledWorld = false;
            System.err.println("[NeuroScale] Could not activate scaled framebuffer; using native rendering: "
                    + error.getMessage());
            if (scaledTarget != null) {
                try {
                    client.getFramebuffer().beginWrite(true);
                } catch (Throwable ignored) {
                    // Keep the game running if the graphics backend is already recovering.
                }
            }
        }
    }

    private static void finishScaledWorld() {
        if (!renderingScaledWorld || scaledTarget == null) return;

        MinecraftClient client = MinecraftClient.getInstance();
        Framebuffer main = client.getFramebuffer();
        int width = client.getWindow().getFramebufferWidth();
        int height = client.getWindow().getFramebufferHeight();

        try {
            scaledTarget.endWrite();
            main.beginWrite(true);
            scaledTarget.draw(width, height, true);
            main.beginWrite(true);
        } catch (Throwable error) {
            System.err.println("[NeuroScale] Upscale pass failed; restoring main framebuffer: "
                    + error.getMessage());
            main.beginWrite(true);
        } finally {
            renderingScaledWorld = false;
        }
    }
}
