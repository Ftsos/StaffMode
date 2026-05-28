package me.ftsos.staffmode.staffmode.commands;

import me.ftsos.staffmode.staffmode.utils.Colorizer;
import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class GamemodeCreativeCommand implements CommandExecutor {
    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if(!(sender instanceof Player)) {
            sender.sendMessage(Colorizer.colorizerText("&6Don Comedia"));
            return false;
        }


        Player player = (Player) sender;

        if(!player.hasPermission("minecraft.command.gamemode")) {
            Colorizer.colorize("&cNo tienes permisos para ocupar este comando", player);
            return false;
        }

        if(args.length == 0) {
            gamemodeCreative(player);
            return true;
        }

        if(args.length == 1) {
            Player playerToGamemode = Bukkit.getPlayer(args[0]);
            if(playerToGamemode == null) {
                Colorizer.colorize("&cCannot find &6" + args[0] + " player", player);
                return false;
            }

            gamemodeCreative(playerToGamemode);
            Colorizer.colorize("The game mode has been updated", player);
            return true;
        }

        return true;
    }

    public void gamemodeCreative(Player player) {
        player.setGameMode(GameMode.CREATIVE);
        Colorizer.colorize("Your game mode has been updated", player);
    }
}
