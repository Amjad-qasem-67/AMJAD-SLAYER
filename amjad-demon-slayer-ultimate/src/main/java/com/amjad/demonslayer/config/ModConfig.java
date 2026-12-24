package com.amjad.demonslayer.config;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Properties;

public class ModConfig {
    private static final File FILE = new File("config/amjad_ds.properties");

    public boolean hudVisible = true;
    public int hudOffsetX = 12;
    public int hudOffsetY = 12;
    public float hudScale = 1.0f;
    public boolean enableSounds = true;
    public boolean enableVfx = true;
    public GraphicsPreset graphicsPreset = GraphicsPreset.HIGH;

    private static final ModConfig INSTANCE = new ModConfig();

    public static ModConfig get() {
        return INSTANCE;
    }

    public void load() {
        if (!FILE.exists()) {
            save();
            return;
        }
        Properties props = new Properties();
        try (FileInputStream in = new FileInputStream(FILE)) {
            props.load(in);
            hudVisible = Boolean.parseBoolean(props.getProperty("hudVisible", "true"));
            hudOffsetX = Integer.parseInt(props.getProperty("hudOffsetX", "12"));
            hudOffsetY = Integer.parseInt(props.getProperty("hudOffsetY", "12"));
            hudScale = Float.parseFloat(props.getProperty("hudScale", "1.0"));
            enableSounds = Boolean.parseBoolean(props.getProperty("enableSounds", "true"));
            enableVfx = Boolean.parseBoolean(props.getProperty("enableVfx", "true"));
            graphicsPreset = GraphicsPreset.valueOf(props.getProperty("graphicsPreset", "HIGH"));
        } catch (Exception ignored) {
            save();
        }
    }

    public void save() {
        try {
            File parent = FILE.getParentFile();
            if (parent != null && !parent.exists()) {
                parent.mkdirs();
            }
            Properties props = new Properties();
            props.setProperty("hudVisible", Boolean.toString(hudVisible));
            props.setProperty("hudOffsetX", Integer.toString(hudOffsetX));
            props.setProperty("hudOffsetY", Integer.toString(hudOffsetY));
            props.setProperty("hudScale", Float.toString(hudScale));
            props.setProperty("enableSounds", Boolean.toString(enableSounds));
            props.setProperty("enableVfx", Boolean.toString(enableVfx));
            props.setProperty("graphicsPreset", graphicsPreset.name());
            try (FileOutputStream out = new FileOutputStream(FILE)) {
                props.store(out, "Amjad Demon Slayer Ultimate Configuration");
            }
        } catch (Exception ignored) {
        }
    }
}
