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
}
