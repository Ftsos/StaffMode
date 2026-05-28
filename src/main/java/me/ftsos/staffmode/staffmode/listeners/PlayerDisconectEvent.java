package me.ftsos.staffmode.staffmode.listeners;

import me.ftsos.staffmode.staffmode.Staffmode;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerQuitEvent;

public class PlayerDisconectEvent implements Listener {
    private Staffmode plugin;

    public PlayerDisconectEvent(Staffmode plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onPlayerQuit(PlayerQuitEvent event) {
        if(!plugin.getStaffManager().isStaff(event.getPlayer())) return;
        plugin.getStaffManager().removeStaffWithoutMessage(event.getPlayer());
    }

    @EventHandler
    public void onPlayerDisconnect(PlayerQuitEvent event) {
        if(!plugin.getStaffManager().getStaffChatManager().isStaffChat(event.getPlayer())) return;
        plugin.getStaffManager().getStaffChatManager().removeStaffChatWithoutMessage(event.getPlayer());
    }

}
