package de.noviamc.noviadiscordverify;

import net.md_5.bungee.api.plugin.Plugin;

import java.io.File;

public final class NoviaDiscordVerify extends Plugin {

    private final File settingFile = new File("settings.json");

    @Override
    public void onEnable() {
        // Plugin startup logic
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }

    public File getSettingFile() {
        return settingFile;
    }
}
