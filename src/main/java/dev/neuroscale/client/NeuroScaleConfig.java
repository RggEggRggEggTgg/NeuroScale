package dev.neuroscale.client;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public final class NeuroScaleConfig {
 private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
 private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("neuroscale.json");
 private static Settings settings = new Settings();
 private NeuroScaleConfig() {}
 public static boolean isEnabled() { return settings.enabled; }
 public static void setEnabled(boolean value) { settings.enabled = value; }
 public static void load() {
  if (!Files.exists(FILE)) { save(); return; }
  try {
   Settings loaded = GSON.fromJson(Files.readString(FILE), Settings.class);
   if (loaded != null) settings = loaded;
  } catch (Exception e) {
   System.err.println("[NeuroScale] Config read failed; defaults used: " + e.getMessage());
   settings = new Settings();
  }
 }
 public static void save() {
  try {
   Files.createDirectories(FILE.getParent());
   Files.writeString(FILE, GSON.toJson(settings));
  } catch (IOException e) { System.err.println("[NeuroScale] Config save failed: " + e.getMessage()); }
 }
 private static final class Settings { boolean enabled = false; }
}
