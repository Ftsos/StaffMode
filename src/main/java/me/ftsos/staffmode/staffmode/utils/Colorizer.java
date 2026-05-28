package me.ftsos.staffmode.staffmode.utils;

import org.bukkit.ChatColor;
import org.bukkit.entity.Player;

public class Colorizer {
    public static String colorizerText(String string) {
        return ChatColor.translateAlternateColorCodes('&', string);
    }

    public static void colorize(String text, Player player) {
        player.sendMessage(colorizerText(text));
    }
}
