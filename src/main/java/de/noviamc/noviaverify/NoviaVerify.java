package de.noviamc.noviaverify;

import de.noviamc.noviabungeeapi.NoviaBungeeAPI;
import de.noviamc.noviaverify.commands.DiscordVerifyCommand;
import de.noviamc.noviaverify.discord.services.DiscordService;
import de.noviamc.noviaverify.discord.services.DiscordSettingService;
import de.noviamc.noviaverify.discord.services.DiscordVerifyService;
import net.md_5.bungee.api.plugin.Plugin;

import java.io.File;
import java.io.IOException;

public final class NoviaVerify extends Plugin {

    private final File discordVerifyDirectory = new File("/verify/discord");
    private final File discordSettingFile = new File("/verify/discord/settings.json");

    private final File mysqlFile = new File("/verify/discord/mysql.json");

    private static NoviaVerify instance;

    private DiscordSettingService discordSettingService;
    private DiscordService discordService;
    private DiscordVerifyService discordVerifyService;

    @Override
    public void onEnable() {
        instance = this;

        try {
            this.createFiles();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        this.discordSettingService = new DiscordSettingService(this);
        this.discordService = new DiscordService(this);
        this.discordVerifyService = new DiscordVerifyService(this);

        this.init();
    }

    private void init() {
        this.getProxy().getPluginManager().registerCommand(this, new DiscordVerifyCommand(this));
    }

    private void createFiles() throws IOException {
        File discordVerifyEndDirectory = new File(this.getBungeeAPI().getDataFolder().getPath() + this.discordVerifyDirectory.getPath());
        if(!discordVerifyEndDirectory.exists()) {
            boolean ignored = discordVerifyEndDirectory.mkdirs();
        }

        File mysqlEndFile = new File(this.getBungeeAPI().getDataFolder().getPath() + this.mysqlFile.getPath());
        if(!mysqlEndFile.exists()) {
            boolean ignored = mysqlEndFile.createNewFile();
        }

        File endSettingFile = new File(this.getBungeeAPI().getDataFolder().getPath() + this.discordSettingFile.getPath());
        if(!endSettingFile.exists()) {
            boolean ignored = endSettingFile.createNewFile();
        }
    }

    @Override
    public void onDisable() {
        this.discordService.disconnect();
    }

    public DiscordVerifyService getDiscordVerifyService() {
        return discordVerifyService;
    }

    public DiscordService getDiscordService() {
        return discordService;
    }

    public DiscordSettingService getSettingService() {
        return discordSettingService;
    }

    public File getDiscordSettingFile() {
        return discordSettingFile;
    }

    public NoviaBungeeAPI getBungeeAPI() {
        return NoviaBungeeAPI.getInstance();
    }

    public static NoviaVerify getInstance() {
        return instance;
    }
}
