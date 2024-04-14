package de.noviamc.noviaverify.commands;

import de.noviamc.noviaverify.NoviaVerify;
import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.chat.ComponentBuilder;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.plugin.Command;
import net.md_5.bungee.api.plugin.TabExecutor;

import java.util.ArrayList;
import java.util.List;

public class DiscordVerifyCommand extends Command implements TabExecutor {

    private final NoviaVerify plugin;

    public DiscordVerifyCommand(NoviaVerify plugin) {
        super("discordverify", null);
        this.plugin = plugin;
    }

    @Override
    public void execute(CommandSender sender, String[] args) {
        if(!(sender instanceof ProxiedPlayer player)) return;

        if(!player.hasPermission("noviamc.command.discord.verify")) {
            player.sendMessage(new ComponentBuilder(this.plugin.getBungeeAPI().getMessage().getNoPermission()).create());
        }
    }

    @Override
    public Iterable<String> onTabComplete(CommandSender sender, String[] args) {
        List<String> list = new ArrayList<>();

        if(!sender.hasPermission("noviamc.command.discordverify")) {
            return list;
        }

        //things

        List<String> tabList = new ArrayList<>();
        String currentArg = args[args.length - 1].toLowerCase();
        for(String s1 : list) {
            String s2 = s1.toLowerCase();
            if(s2.startsWith(currentArg)) {
                tabList.add(s1);
            }
        }
        return tabList;
    }
}
