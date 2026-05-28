package me.ftsos.staffmode.staffmode.commands;

import me.ftsos.staffmode.staffmode.Staffmode;
import me.ftsos.staffmode.staffmode.utils.Colorizer;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class ModCommand implements CommandExecutor {
    private Staffmode plugin;

    public ModCommand(Staffmode plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if(!(sender instanceof Player)) {
            sender.sendMessage(Colorizer.colorizerText("&cYou can't use this command from console"));
            return false;
        }

        Player player = (Player) sender;

        if(!player.hasPermission("staffmode.mod")){
            Colorizer.colorize(plugin.getConfig().contains("modCommand.noPermission") ? plugin.getConfig().getString("modCommand.noPermission") :  "&cYou must be a mod to execute this command.", player);
            return false;
        }

        plugin.getStaffManager().toogleStaff(player);

        return true;
    }
}
