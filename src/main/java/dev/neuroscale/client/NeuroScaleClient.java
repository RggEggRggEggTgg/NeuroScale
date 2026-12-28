package dev.neuroscale.client;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public final class NeuroScaleClient implements ClientModInitializer {
 private KeyBinding toggleKey;
 @Override public void onInitializeClient() {
  NeuroScaleConfig.load();
  toggleKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
   "key.neuroscale.toggle", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_O, "category.neuroscale"));
  ClientTickEvents.END_CLIENT_TICK.register(client -> {
   while (toggleKey.wasPressed()) {
    NeuroScaleConfig.setEnabled(!NeuroScaleConfig.isEnabled());
    NeuroScaleConfig.save();
    if (client.player != null) client.player.sendMessage(
     net.minecraft.text.Text.literal("NeuroScale experimental toggle: " +
      (NeuroScaleConfig.isEnabled() ? "ON" : "OFF")), true);
   }
  });
 }
}
