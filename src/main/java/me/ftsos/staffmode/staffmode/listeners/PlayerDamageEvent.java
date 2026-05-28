package me.ftsos.staffmode.staffmode.listeners;

import me.ftsos.staffmode.staffmode.Staffmode;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageEvent;

public class PlayerDamageEvent implements Listener {

    private Staffmode plugin;

    public PlayerDamageEvent(Staffmode plugin) {
        this.plugin = plugin;
    }
    @EventHandler
    public void onPlayerDamage(EntityDamageEvent event) {
        if(!(event.getEntity() instanceof Player)) return;
        Player player = (Player) event.getEntity();
        if(!plugin.getStaffManager().isStaff(player)) return;

        event.setCancelled(true);
    }
}
