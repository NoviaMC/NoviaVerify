package de.noviamc.noviaverify.commands;

import de.noviamc.noviaverify.NoviaVerify;
import de.noviamc.noviaverify.discord.utils.TokenUtil;
import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.chat.*;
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

        if(!player.hasPermission("noviamc.command.discordverify")) {
            player.sendMessage(new ComponentBuilder(this.plugin.getBungeeAPI().getMessage().getNoPermission()).create());
            return;
        }

        if(args.length == 0) {
            String token = new TokenUtil().createToken();
            if(token == null) {
                player.sendMessage(new ComponentBuilder(this.plugin.getBungeeAPI().getMessage().getPrefix() + "§7Ein unerwarteter Fehler ist aufgetreten. Bitte versuche es erneut!").create());
                return;
            }
            if(this.plugin.getDiscordVerifyService().isVerified(player.getUniqueId())) {
                player.sendMessage(new ComponentBuilder(this.plugin.getBungeeAPI().getMessage().getPrefix() + "§7Du bist bereits verifiziert. Nutze §b/discordunverify").create());
                return;
            }

            TextComponent click = new TextComponent("§b" + token);
            click.setClickEvent(new ClickEvent(ClickEvent.Action.COPY_TO_CLIPBOARD, token));
            click.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, TextComponent.fromLegacyText("§7Kopieren dein Verifizierungscode!")));

            player.sendMessage(new TextComponent("§7Dein Verifizierungscode lautet: "), click, new TextComponent("§7. Nutze /verify auf unserem Discord."));
            return;
        }
        if(args.length == 2) {
            if(args[0].equalsIgnoreCase("check")) {
                String token = args[1];
                if(new TokenUtil().exits(token)) {
                    player.sendMessage(new ComponentBuilder(this.plugin.getBungeeAPI().getMessage().getPrefix() + "§7Dieser Verifizierungscode ist gültig.").create());
                } else {
                    player.sendMessage(new ComponentBuilder(this.plugin.getBungeeAPI().getMessage().getPrefix() + "§7Dieser Verifizierungscode ist ungültig.").create());
                }
                return;
            }
        }
        player.sendMessage(new ComponentBuilder(this.getHelp()).create());
    }

    private String getHelp() {
        String prefix = this.plugin.getBungeeAPI().getMessage().getPrefix();
        String help = prefix + "§7§l⚊⚊⚊⚊⚊⚊⚊⚊⚊⚊⚊⚊⚊⚊⚊⚊\n"
                + prefix + "§b/discordverify\n"
                + prefix + "§b/discordverify check §7[§bcode§7]\n"
                + prefix + "§7§l⚊⚊⚊⚊⚊⚊⚊⚊⚊⚊⚊⚊⚊⚊⚊⚊";

        return help;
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
