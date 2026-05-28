package me.ftsos.staffmode.staffmode.commands;

import me.ftsos.staffmode.staffmode.Staffmode;
import me.ftsos.staffmode.staffmode.utils.Colorizer;
import org.bukkit.Color;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;

public class StaffModePluginCommand implements CommandExecutor {
    private Staffmode plugin;
    private String permission;
    private boolean isCommandBlocked;
    private String blockedMessage;
    private String text;
    private String noPermission;
    private String DEFAULT_TEXT_HELP = "\n&a" +
            " ----------------------------------------------------\n" +
            "            &2&l&oStaffmode                        \n" +
            "                                    &8by &6Ftsos\n" +
            " \n" +
            " &6Staffmode &9is a Staff moderation helper plugin\n" +
            " \n" +
            " &9Features:\n" +
            "    &cCommands:\n" +
            "      &a- &8Gamemode Aliases Commands (/gm, /gmc, /gms)\n" +
            "      &a- &8Teleport Alias Command (/s)\n" +
            "    &cFeatures:\n" +
            "      &a- &8Moderation or Staff mode (/mod or /staff)\n" +
            "      &a- &8Staff Chat (/staffchat)\n" +
            "      &a- &8Vanish (Staff menu)\n" +
            "      &a- &8Inventory Spy (Staff menu)\n" +
            "      &a- &8Break block / Place block / Drop item toggleable on gui (Staff menu)\n" +
            "      &a- &8Random Teleport (Staff menu)\n" +
            "      &a- &8Scoreboard (Lag and Vanish States)\n" +
            "      \n" +
            " &9Contact:\n" +
            "  &1Discord: &fF_tsos#4081\n" +
            "  &0Github: &fhttps://github.com/Ftsos\n" +
            " &a----------------------------------------------------";
    public StaffModePluginCommand(Staffmode plugin) {
        this.plugin = plugin;
        this.permission = plugin.getConfig().contains("staffmodeCommand.permission") ? plugin.getConfig().getString("staffmodeCommand.permission") : "staffmode.staffmodeCommand";
        this.isCommandBlocked = plugin.getConfig().contains("staffmodeCommand.block") ? plugin.getConfig().getBoolean("staffmodeCommand.block") : false;
        this.text = plugin.getConfig().contains("staffmodeCommand.text") ? plugin.getConfig().getString("staffmodeCommand.text") : DEFAULT_TEXT_HELP;
        this.blockedMessage = plugin.getConfig().contains("staffmodeCommand.blockedMessage") ? plugin.getConfig().getString("staffmodeCommand.blockedMessage") : "Unknown Command";
        this.noPermission = plugin.getConfig().contains("staffmodeCommand.noPermission") ? plugin.getConfig().getString("staffmodeCommand.noPermission") : "&cYou must be a staff member to execute this command.";


    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if(!sender.hasPermission(this.permission)) {
            sender.sendMessage(Colorizer.colorizerText(noPermission));
            return true;
        }

        if(this.isCommandBlocked) {
            sender.sendMessage(Colorizer.colorizerText(blockedMessage));
            return true;
        }

        sender.sendMessage(Colorizer.colorizerText(text));
        return true;
    }
}
