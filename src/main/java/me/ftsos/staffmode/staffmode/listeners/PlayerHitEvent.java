package me.ftsos.staffmode.staffmode.listeners;

import me.ftsos.staffmode.staffmode.Staffmode;
import me.ftsos.staffmode.staffmode.staff.Staff;
import me.ftsos.staffmode.staffmode.utils.Colorizer;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class PlayerHitEvent implements Listener {
    private Staffmode plugin;

    public PlayerHitEvent(Staffmode plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onHitEvent(EntityDamageByEntityEvent event) {
        if(event.getDamager().getType() != EntityType.PLAYER) return;
        Player damager = (Player) event.getDamager();
        if(!plugin.getStaffManager().isStaff(damager)) return;
        if(plugin.getStaffManager().getStaff(damager) == null) return;
        Staff staffDamager = plugin.getStaffManager().getStaff(damager);

        if(!staffDamager.getOptions().canHit()) {
            event.setCancelled(true);
            Colorizer.colorize("&cYou can't hit players while you are in staff mode. If you wanna hit active in your settings", staffDamager.getPlayer());
        }
    }
}
