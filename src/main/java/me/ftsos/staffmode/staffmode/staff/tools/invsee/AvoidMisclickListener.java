package me.ftsos.staffmode.staffmode.staff.tools.invsee;

import me.ftsos.staffmode.staffmode.Staffmode;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;

public class AvoidMisclickListener implements Listener {
    private Staffmode plugin;

    public AvoidMisclickListener(Staffmode plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onAvoidMisclickForInfoItems(InventoryClickEvent event) {
        Player player = (Player) event.getWhoClicked();

        if(!plugin.getStaffManager().isStaff(player)) return;

        ItemStack clickedItem = event.getCurrentItem();

        if(clickedItem == null) return;
        if(event.getInventory().getTitle() == null) return;
        if(!ChatColor.stripColor(event.getInventory().getTitle()).startsWith("Inventory of:")) return;
        if(!clickedItem.hasItemMeta()) return;
        if(!clickedItem.getItemMeta().hasDisplayName()) return;
        if(!(ChatColor.stripColor(clickedItem.getItemMeta().getDisplayName()).startsWith(
                "Health:"
        ) ||
                ChatColor.stripColor(clickedItem.getItemMeta().getDisplayName()).startsWith(
                        "Hunger:"
                ) ||  ChatColor.stripColor(clickedItem.getItemMeta().getDisplayName()).startsWith(
                "XP:"
        ))) return;


        event.setCancelled(true);
    }

    @EventHandler
    public void onAvoidMisclickForCraftingItems(InventoryClickEvent event) {
        Player player = (Player) event.getWhoClicked();

        if(!plugin.getStaffManager().isStaff(player)) return;

        if(event.getInventory().getTitle() == null) return;
        if(!ChatColor.stripColor(event.getInventory().getTitle()).startsWith("Inventory of:")) return;

        if(!(event.getRawSlot() == 4 || event.getRawSlot() == 5 || event.getRawSlot() == 6 || event.getRawSlot() == 7 || event.getRawSlot() == 8)) return;

        event.setCancelled(true);
    }
}
