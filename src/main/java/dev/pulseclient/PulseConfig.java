package dev.pulseclient;

import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public final class PulseConfig {
    private static final Path FILE = Path.of("config", "pulseclient.properties");

    public static boolean enabled = true;
    public static boolean showFps = true;
    public static boolean showCoords = true;
    public static boolean showKeystrokes = true;
    public static boolean showArmor = true;
    public static boolean showTarget = true;
    public static boolean showPotions = true;
    public static boolean showCps = true;
    public static int accent = 0xFFB56CFF;

    private PulseConfig() {}

    public static void load() {
        try {
            Files.createDirectories(FILE.getParent());
            if (!Files.exists(FILE)) return;
            Properties p = new Properties();
            try (InputStream in = Files.newInputStream(FILE)) { p.load(in); }
            enabled = Boolean.parseBoolean(p.getProperty("enabled", "true"));
            showFps = Boolean.parseBoolean(p.getProperty("fps", "true"));
            showCoords = Boolean.parseBoolean(p.getProperty("coords", "true"));
            showKeystrokes = Boolean.parseBoolean(p.getProperty("keystrokes", "true"));
            showArmor = Boolean.parseBoolean(p.getProperty("armor", "true"));
            showTarget = Boolean.parseBoolean(p.getProperty("target", "true"));
            showPotions = Boolean.parseBoolean(p.getProperty("potions", "true"));
            showCps = Boolean.parseBoolean(p.getProperty("cps", "true"));
            accent = Integer.parseUnsignedInt(p.getProperty("accent", "ffb56cff"), 16);
        } catch (Exception ignored) {}
    }

    public static void save() {
        try {
            Files.createDirectories(FILE.getParent());
            Properties p = new Properties();
            p.setProperty("enabled", Boolean.toString(enabled));
            p.setProperty("fps", Boolean.toString(showFps));
            p.setProperty("coords", Boolean.toString(showCoords));
            p.setProperty("keystrokes", Boolean.toString(showKeystrokes));
            p.setProperty("armor", Boolean.toString(showArmor));
            p.setProperty("target", Boolean.toString(showTarget));
            p.setProperty("potions", Boolean.toString(showPotions));
            p.setProperty("cps", Boolean.toString(showCps));
            p.setProperty("accent", String.format("%08x", accent));
            try (OutputStream out = Files.newOutputStream(FILE)) { p.store(out, "Pulse Client settings"); }
        } catch (Exception ignored) {}
    }
}
