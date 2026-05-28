package me.ftsos.staffmode.staffmode.commands;

import me.ftsos.staffmode.staffmode.Staffmode;
import me.ftsos.staffmode.staffmode.utils.Colorizer;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class StaffChatActiveCommand implements CommandExecutor {
    private Staffmode plugin;

    public StaffChatActiveCommand(Staffmode plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
            if(!(sender instanceof Player)) {
                sender.sendMessage(Colorizer.colorizerText("&cSos re troll"));
                return false;
            }

            Player player = (Player) sender;

            if(!player.hasPermission("staffmode.chat")) {
                Colorizer.colorize(plugin.getConfig().contains("staffChat.noPermission") ? plugin.getConfig().getString("staffChat.noPermission") :  "&cYou must be a mod to execute this command.", player);
                return false;
            }

            plugin.getStaffManager().getStaffChatManager().toogleStaffChat(player);

            return true;

    }
}
