package de.noviamc.noviadiscordverify.services;

import de.noviamc.noviabungeeapi.json.Json;
import de.noviamc.noviadiscordverify.NoviaDiscordVerify;
import de.noviamc.noviadiscordverify.file.File;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SettingService {

    private NoviaDiscordVerify plugin;

    private Map<String, Object> settings;

    public SettingService(NoviaDiscordVerify plugin) {
        this.plugin = plugin;
        this.settings = new HashMap<>();
        this.load();
    }

    private void load() {
        this.settings.clear();

        File.Setting[] settings = new Json().fromJson(this.plugin.getSettingFile(), File.Setting[].class);
        if(settings != null) {
            List<File.Setting> settingList = List.of(settings);
            for(File.Setting setting : settingList) {
                this.settings.put(setting.identifier, setting);
            }
        }

        this.loadDefaults();
    }

    private void loadDefaults() {
        if(!this.settings.containsKey("token")) {
            this.settings.put("token", "token")
        }
    }
}
