package de.noviamc.noviaverify.discord.file;

public class File {

    public static class Setting {

        public String identifier;

        public Object value;

        public Setting(String identifier, Object value) {
            this.identifier = identifier;
            this.value = value;
        }
    }

    public static class MySQL {

        private final String host;
        private final String user;
        private final String password;
        private final String database;

        public MySQL(String host, String user, String password, String database) {
            this.host = host;
            this.user = user;
            this.password = password;
            this.database = database;
        }

        public String getHost() {
            return host;
        }

        public String getUser() {
            return user;
        }

        public String getPassword() {
            return password;
        }

        public String getDatabase() {
            return database;
        }
    }
}
