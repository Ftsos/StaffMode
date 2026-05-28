package me.ftsos.staffmode.staffmode.staff.tools.invsee;

import me.ftsos.staffmode.staffmode.Staffmode;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractAtEntityEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

public class InvSeeListener implements Listener {
    private Staffmode plugin;

    public InvSeeListener(Staffmode plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onClickInvSee(PlayerInteractAtEntityEvent event) {
        if (event.getRightClicked().getType() != EntityType.PLAYER) return;
        Player toSeeInv = (Player) event.getRightClicked();
        if(event.getPlayer().getInventory().getItemInHand() == null) return;
        if(event.getPlayer().getInventory().getItemInHand().getType() != Material.BOOK) return;
        if(!event.getPlayer().getInventory().getItemInHand().hasItemMeta()) return;
        if(!event.getPlayer().getInventory().getItemInHand().getItemMeta().hasDisplayName()) return;

        ItemStack book = event.getPlayer().getItemInHand();

        if(!ChatColor.stripColor(book.getItemMeta().getDisplayName()).equals("InvSee")) return;

        if(!plugin.getStaffManager().isStaff(event.getPlayer())) return;

       // Bukkit.broadcastMessage("Interacted");


        Player player = event.getPlayer();

       player.openInventory(new PlayerInvEditor(toSeeInv, plugin).getInventory());

    }
}
