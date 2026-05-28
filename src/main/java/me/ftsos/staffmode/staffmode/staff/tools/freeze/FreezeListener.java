package me.ftsos.staffmode.staffmode.staff.tools.freeze;

import me.ftsos.staffmode.staffmode.Staffmode;
import me.ftsos.staffmode.staffmode.staff.tools.invsee.PlayerInvEditor;
import me.ftsos.staffmode.staffmode.utils.Colorizer;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractAtEntityEvent;
import org.bukkit.inventory.ItemStack;

public class FreezeListener implements Listener {
    private Staffmode plugin;

    public FreezeListener(Staffmode plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onFreezePlayer(PlayerInteractAtEntityEvent event) {
        if (event.getRightClicked().getType() != EntityType.PLAYER) return;
        Player toFreezePlayer = (Player) event.getRightClicked();
        if(event.getPlayer().getInventory().getItemInHand() == null) return;
        if(event.getPlayer().getInventory().getItemInHand().getType() != Material.ICE) return;
        if(!event.getPlayer().getInventory().getItemInHand().hasItemMeta()) return;
        if(!event.getPlayer().getInventory().getItemInHand().getItemMeta().hasDisplayName()) return;

        ItemStack ice = event.getPlayer().getItemInHand();

        if(!ChatColor.stripColor(ice.getItemMeta().getDisplayName()).equals("Freeze")) return;

        if(!plugin.getStaffManager().isStaff(event.getPlayer())) return;



        Player player = event.getPlayer();

        if(!plugin.getConfig().contains("freeze-command")) {
            Colorizer.colorize("&c&lError, &8Please add to your config the freeze command, under the \"freeze-command\" name, in the main section", player);
            return;
        }


        String commandToFreeze = plugin.getConfig().getString("freeze-command");
        String replacedCommandToFreeze = commandToFreeze.replace("%player%", toFreezePlayer.getName());

        player.performCommand(replacedCommandToFreeze);

    }
}
