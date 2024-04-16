package de.noviamc.noviaverify.discord.services;

import de.noviamc.noviaverify.NoviaVerify;
import net.dv8tion.jda.api.JDA;
import net.dv8tion.jda.api.JDABuilder;
import net.dv8tion.jda.api.OnlineStatus;
import net.dv8tion.jda.api.entities.Activity;
import net.dv8tion.jda.api.requests.GatewayIntent;

import java.util.Arrays;

public class DiscordService {

    private final NoviaVerify plugin;

    private final DiscordDatabaseService discordDatabaseService;

    private JDA jda;

    private JDABuilder jdaBuilder;

    public DiscordService(NoviaVerify plugin) {
        this.plugin = plugin;
        this.discordDatabaseService = new DiscordDatabaseService(this.plugin);
        this.connect();
    }

    private void connect() {
        String token = this.plugin.getSettingService().getSettingValue("token").toString();
        if(token == null || token.isEmpty()) {
            throw new RuntimeException("\"token\" in settings.json is null.");
        }

        this.jdaBuilder = JDABuilder.createDefault(token, Arrays.asList(GatewayIntent.values()));

        this.jdaBuilder.setActivity(Activity.playing("NoviaMC.de"));
        this.jdaBuilder.setStatus(OnlineStatus.ONLINE);

        this.registerCommands();
        this.registerListeners();

        try {
            this.jda = this.jdaBuilder.build().awaitReady();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        this.init();
    }

    public void disconnect() {
        this.jdaBuilder.setStatus(OnlineStatus.OFFLINE);
        this.jda.shutdown();
    }



    private void registerCommands() {

    }

    private void registerListeners() {

    }

    private void init() {

    }

    public JDA getJda() {
        return this.jda;
    }

    public JDABuilder getJdaBuilder() {
        return this.jdaBuilder;
    }

    public DiscordDatabaseService getDiscordDatabaseService() {
        return discordDatabaseService;
    }
}
