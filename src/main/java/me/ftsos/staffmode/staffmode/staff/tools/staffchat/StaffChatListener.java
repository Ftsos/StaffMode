package me.ftsos.staffmode.staffmode.staff.tools.staffchat;

import me.ftsos.staffmode.staffmode.Staffmode;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;

public class StaffChatListener implements Listener {
    private Staffmode plugin;

    public StaffChatListener(Staffmode plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onStaffChat(AsyncPlayerChatEvent event) {
        if(plugin.getStaffManager().getStaffChatManager().isStaffChat(event.getPlayer())) {
            event.setCancelled(true);
            plugin.getStaffManager().getStaffChatManager().sendMessage(event.getMessage(), event.getPlayer());
        }
    }
}
