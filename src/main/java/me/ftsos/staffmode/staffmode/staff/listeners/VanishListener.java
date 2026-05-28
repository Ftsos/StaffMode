package me.ftsos.staffmode.staffmode.staff.listeners;

import me.ftsos.staffmode.staffmode.Staffmode;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;

public class VanishListener implements Listener {
    private Staffmode plugin;

    public VanishListener(Staffmode plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onVanishToggle(PlayerInteractEvent event) {
        if(event.getAction() == Action.RIGHT_CLICK_AIR || event.getAction() == Action.RIGHT_CLICK_BLOCK) {
            if(event.getItem() == null) return;
            if(!event.getItem().hasItemMeta()) return;
            if(event.getItem().getType() != Material.INK_SACK) return;
            if(!event.getItem().getItemMeta().hasDisplayName()) return;
            if(!event.getPlayer().hasPermission("staffmode.vanish")) return;
            if(!ChatColor.stripColor(event.getItem().getItemMeta().getDisplayName()).equals("Vanish")) return;

            //Bukkit.broadcastMessage(event.getItem().getItemMeta().getDisplayName());
            //Vanish

            if(!plugin.getStaffManager().isStaff(event.getPlayer())) return;
            if(plugin.getStaffManager().getStaff(event.getPlayer()) != null) {
                plugin.getStaffManager().getVanishManager().toogleVanish(plugin.getStaffManager().getStaff(event.getPlayer()));

            }

        }
    }
}
