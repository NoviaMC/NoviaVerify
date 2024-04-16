package de.noviamc.noviaverify.discord.services;

import de.noviamc.noviabungeeapi.json.Json;
import de.noviamc.noviabungeeapi.provider.DatabaseProvider;
import de.noviamc.noviabungeeapi.utils.DatabaseEnum;
import de.noviamc.noviaverify.NoviaVerify;
import de.noviamc.noviaverify.discord.file.File;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DiscordDatabaseService {

    private final NoviaVerify plugin;

    private final Map<DatabaseEnum, String> mySQL;

    private DatabaseProvider databaseProvider;

    public DiscordDatabaseService(NoviaVerify plugin) {
        this.plugin = plugin;
        this.mySQL = new HashMap<>();
        this.load();
    }

    private void load() {
        this.mySQL.clear();

        File.MySQL[] mySQLs = new Json().fromJson(this.plugin.getFile(), File.MySQL[].class);
        if(mySQLs != null) {
            for(File.MySQL mySQL : List.of(mySQLs)) {
                for(DatabaseEnum database : DatabaseEnum.values()) {
                    switch (database) {
                        case HOST -> {
                            if (!mySQL.getHost().isEmpty()) {
                                this.mySQL.put(database, mySQL.getHost());
                            }
                        }
                        case USER -> {
                            if(!mySQL.getUser().isEmpty()) {
                                this.mySQL.put(database, mySQL.getUser());
                            }
                        }
                        case PASSWORD -> {
                            if(!mySQL.getPassword().isEmpty()) {
                                this.mySQL.put(database, mySQL.getPassword());
                            }
                        }
                        case DATABASE -> {
                            if(!mySQL.getDatabase().isEmpty()) {
                                this.mySQL.put(database, mySQL.getDatabase());
                            }
                        }
                    }
                }
            }
        }

        this.loadDefaults();

        this.databaseProvider = new DatabaseProvider(this.mySQL.get(DatabaseEnum.HOST), this.mySQL.get(DatabaseEnum.USER), this.mySQL.get(DatabaseEnum.PASSWORD), this.mySQL.get(DatabaseEnum.DATABASE));
    }

    private void loadDefaults() {
        for(DatabaseEnum database : DatabaseEnum.values()) {
            if(!this.mySQL.containsKey(database)) {
                this.mySQL.put(database, "");
            }
        }
    }

    public DatabaseProvider getDatabaseProvider() {
        return databaseProvider;
    }
}
