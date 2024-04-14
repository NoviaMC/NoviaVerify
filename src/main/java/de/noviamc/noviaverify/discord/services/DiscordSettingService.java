package de.noviamc.noviaverify.discord.services;

import de.noviamc.noviabungeeapi.json.Json;
import de.noviamc.noviaverify.NoviaVerify;
import de.noviamc.noviaverify.discord.file.File;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DiscordSettingService {

    private final NoviaVerify plugin;

    private final Map<String, Object> settings;

    public DiscordSettingService(NoviaVerify plugin) {
        this.plugin = plugin;
        this.settings = new HashMap<>();
        this.load();
    }

    private void load() {
        this.settings.clear();

        File.Setting[] settings = new Json().fromJson(this.plugin.getDiscordSettingFile(), File.Setting[].class);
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
            this.settings.put("token", "value");
        }
    }

    public void setSettingValue(String identifier, Object value) {
        this.settings.remove(identifier);
        this.settings.put(identifier, value);
    }

    public Object getSettingValue(String identifier) {
        return this.settings.get(identifier);
    }
}
