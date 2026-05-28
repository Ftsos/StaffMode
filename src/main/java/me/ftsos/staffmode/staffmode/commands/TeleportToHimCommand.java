package me.ftsos.staffmode.staffmode.commands;

import me.ftsos.staffmode.staffmode.Staffmode;
import me.ftsos.staffmode.staffmode.utils.Colorizer;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class TeleportToHimCommand implements CommandExecutor {
    private Staffmode plugin;

    public TeleportToHimCommand(Staffmode plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if(!(sender instanceof Player)) {
            sender.sendMessage(Colorizer.colorizerText("&c?, q te pasa"));
            return false;
        }

        Player player = (Player) sender;

        if(!player.hasPermission("minecraft.command.teleport")) {
            Colorizer.colorize(plugin.getConfig().contains("bringCommand.noPermission") ? plugin.getConfig().getString("bringCommand.noPermission") :  "&cYou must be a mod to execute this command.", player);
            return false;
        }

        if(args.length < 1) {
            Colorizer.colorize("&cUsage: /s <playerName>", player);
            return false;
        }

        Player toTeleport = Bukkit.getPlayer(args[0]);

        if(toTeleport == null) {
            Colorizer.colorize("&6" + args[0] + " &cis not in this server right now", player);
            return false;
        }

        toTeleport.teleport(player);

        Colorizer.colorize("&6" + toTeleport.getName() + " &8has been teleported to you", player);
        Colorizer.colorize("&8You Have been teleported to &6" + player.getName(), toTeleport);


        return true;
    }
}
