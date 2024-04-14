package de.noviamc.noviaverify;

import de.noviamc.noviabungeeapi.NoviaBungeeAPI;
import de.noviamc.noviaverify.discord.services.DiscordService;
import de.noviamc.noviaverify.discord.services.SettingService;
import net.md_5.bungee.api.plugin.Plugin;

import java.io.File;
import java.io.IOException;

public final class NoviaVerify extends Plugin {

    private final File discordVerifyDirectory = new File("/verify/discord");
    private final File settingFile = new File("/verify/discord/settings.json");

    private SettingService settingService;
    private DiscordService discordService;

    @Override
    public void onEnable() {
        try {
            this.createFiles();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        this.settingService = new SettingService(this);
        this.discordService = new DiscordService(this);
    }

    private void createFiles() throws IOException {
        File discordVerifyEndDirectory = new File(this.getBungeeAPI().getDataFolder().getPath() + this.discordVerifyDirectory.getPath());
        if(!discordVerifyEndDirectory.exists()) {
            boolean ignored = discordVerifyEndDirectory.mkdirs();
        }

        File endSettingFile = new File(this.getBungeeAPI().getDataFolder().getPath() + this.settingFile.getPath());
        if(!endSettingFile.exists()) {
            boolean ignored = endSettingFile.createNewFile();
        }
    }

    @Override
    public void onDisable() {
        this.discordService.disconnect();
    }

    public SettingService getSettingService() {
        return settingService;
    }

    public File getSettingFile() {
        return settingFile;
    }

    public NoviaBungeeAPI getBungeeAPI() {
        return NoviaBungeeAPI.getInstance();
    }
}
