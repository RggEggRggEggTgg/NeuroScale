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
    private static final float[] SCALES = {1.0f, 0.85f, 0.70f, 0.55f};
    private static Settings settings = new Settings();

    private NeuroScaleConfig() {}

    public static float getRenderScale() {
        return Math.max(0.50f, Math.min(1.0f, settings.renderScale));
    }

    public static float nextScale() {
        float current = getRenderScale();
        int selected = 0;
        for (int i = 0; i < SCALES.length; i++) {
            if (Math.abs(SCALES[i] - current) < 0.025f) {
                selected = i;
                break;
            }
        }
        settings.renderScale = SCALES[(selected + 1) % SCALES.length];
        return settings.renderScale;
    }

    public static void load() {
        if (!Files.exists(FILE)) {
            save();
            return;
        }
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
        } catch (IOException e) {
            System.err.println("[NeuroScale] Config save failed: " + e.getMessage());
        }
    }

    private static final class Settings {
        float renderScale = 0.70f;
    }
}
