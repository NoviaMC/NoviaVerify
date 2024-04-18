package de.noviamc.noviaverify.discord.services;

import de.noviamc.noviaverify.NoviaVerify;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.UUID;

public class DiscordVerifyService {

    private final NoviaVerify plugin;

    public DiscordVerifyService(NoviaVerify plugin) {
        this.plugin = plugin;
    }

    public boolean isVerified(UUID uuid) {
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        try {
            preparedStatement = this.plugin.getDiscordService().getDiscordDatabaseService().getDatabaseProvider().getConnection().prepareStatement("");
            resultSet = preparedStatement.executeQuery();
            return resultSet.next();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            if(preparedStatement != null && resultSet != null) {
                try {
                    preparedStatement.close();
                    resultSet.close();
                } catch (SQLException ignored) {
                }
            }
        }
    }


}
