package me.ftsos.staffmode.staffmode.commands;

import me.ftsos.staffmode.staffmode.utils.Colorizer;
import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class GamemodeAlias implements CommandExecutor {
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
                switch (args[0]) {
                    case "0":
                    case "survival":
                        toGamemode(GameMode.SURVIVAL, player);
                        break;
                    case "1":
                    case "creative":
                        toGamemode(GameMode.CREATIVE, player);
                        break;
                    case "2":
                    case "adventure":
                        toGamemode(GameMode.ADVENTURE, player);
                        break;
                    case "3":
                    case "spectator":
                        toGamemode(GameMode.SPECTATOR, player);
                        break;
                    default:
                        Colorizer.colorize("&cUsage: /gm <0|1|2|3|creative|survival|spectator|adventure> <Optional:PlayerName>", player);
                }
                return true;
            }

            if(args.length == 2) {
                Player playerToGamemode = Bukkit.getPlayer(args[1]);
                if(playerToGamemode == null) {
                    Colorizer.colorize("&cCannot find &6" + args[1] + "&c player", player);
                    return false;
                }
                switch (args[0]) {
                    case "0":
                    case "survival":
                        toGamemode(GameMode.SURVIVAL, playerToGamemode);
                        Colorizer.colorize("The game mode has been updated", player);
                        break;
                    case "1":
                    case "creative":
                        toGamemode(GameMode.CREATIVE, playerToGamemode);
                        Colorizer.colorize("The game mode has been updated", player);
                        break;
                    case "2":
                    case "adventure":
                        toGamemode(GameMode.ADVENTURE, playerToGamemode);
                        Colorizer.colorize("The game mode has been updated", player);
                        break;
                    case "3":
                    case "spectator":
                        toGamemode(GameMode.SPECTATOR, player);
                        Colorizer.colorize("The game mode has been updated", player);
                        break;
                    default:
                        Colorizer.colorize("&cUsage: /gm <0|1|2|3|creative|survival|spectator|adventure> <Optional:PlayerName>", player);
                }
                return true;

            }

        return true;
    }

    public void gamemodeCreative(Player player) {
        player.setGameMode(GameMode.CREATIVE);
        Colorizer.colorize("Your game mode has been updated", player);
    }

    public void toGamemode(GameMode gameMode, Player player) {
        player.setGameMode(gameMode);
        Colorizer.colorize("Your game mode has been updated", player);
    }

}
