package me.ftsos.staffmode.staffmode.staff.tools.staffchat;

import me.ftsos.staffmode.staffmode.Staffmode;
import me.ftsos.staffmode.staffmode.staff.Staff;
import me.ftsos.staffmode.staffmode.utils.Colorizer;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.List;

public class StaffChatManager {
    private List<Player> chatStaffs;
    private Staffmode plugin;

    public StaffChatManager(Staffmode plugin) {
        this.plugin = plugin;
        this.chatStaffs = new ArrayList<Player>();
    }

    public boolean isStaffChat(Player staff) {
        if(chatStaffs.contains(staff)) return true;

        return false;
    }



    public void sendMessage(String message, Player sender) {
        for(Player player : Bukkit.getOnlinePlayers()) {
            if (!player.hasPermission("staffmode.chat")) continue;
            Colorizer.colorize("&8[&3StaffChat&8] &6" + sender.getName() + "&8> &7" + message, player);
        }


    }

    public void addStaffChat(Player staff) {
        this.chatStaffs.add(staff);
        Colorizer.colorize("&3StaffChat Activated", staff);
    }

    public void toogleStaffChat(Player player) {
        if(isStaffChat(player)) {
            removeStaffChat(player);
        } else {
            addStaffChat(player);
        }
    }

    public void removeStaffChat(Player player) {
        this.chatStaffs.remove(player);
        Colorizer.colorize("&cStaffChat Desactivated", player);

    }

    public void removeStaffChatWithoutMessage(Player player) {
        this.chatStaffs.remove(player);

    }

    public void onDisable() {
        for(Player player : this.chatStaffs) {
            removeStaffChatWithoutMessage(player);
        }
    }

}
