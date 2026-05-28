package me.ftsos.staffmode.staffmode.listeners;

import me.ftsos.staffmode.staffmode.Staffmode;
import me.ftsos.staffmode.staffmode.staff.Staff;
import me.ftsos.staffmode.staffmode.utils.Colorizer;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.inventory.ItemStack;

public class PlayerInteractBlockEvent implements Listener {
    private Staffmode plugin;

    public PlayerInteractBlockEvent(Staffmode plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onBlockBreak(BlockBreakEvent event) {
        Player player = event.getPlayer();

        if(!plugin.getStaffManager().isStaff(event.getPlayer())) return;

        if(plugin.getStaffManager().getStaff(player) == null) return;

        Staff staff = plugin.getStaffManager().getStaff(player);

        if(!staff.getOptions().canBreak()) {
            //Colorizer.colorize("&cYou can't break blocks while you are in staff mode. You can change this in your options", staff.getPlayer());
            event.setCancelled(true);
        }


        if(player.getInventory().getItemInHand() == null) return;
        if(!player.getInventory().getItemInHand().hasItemMeta()) return;
        if(!player.getInventory().getItemInHand().getItemMeta().hasDisplayName()) return;

        ItemStack itemInHand = player.getInventory().getItemInHand();

        if(ChatColor.stripColor(itemInHand.getItemMeta().getDisplayName()).equals("InvSee") && itemInHand.getType() == Material.BOOK) {
            event.setCancelled(true);
        }

        if(ChatColor.stripColor(itemInHand.getItemMeta().getDisplayName()).equals("Vanish") && itemInHand.getType() == Material.INK_SACK) {
            event.setCancelled(true);
        }

        if(ChatColor.stripColor(itemInHand.getItemMeta().getDisplayName()).equals("Freeze") && itemInHand.getType() == Material.ICE) {
            event.setCancelled(true);
        }

        if(ChatColor.stripColor(itemInHand.getItemMeta().getDisplayName()).equals("RandomTp") && itemInHand.getType() == Material.RECORD_12) {
            event.setCancelled(true);
        }

        if(ChatColor.stripColor(itemInHand.getItemMeta().getDisplayName()).equals("Options") && itemInHand.getType() == Material.SKULL_ITEM) {
            event.setCancelled(true);
        }
    }

    @EventHandler
    public void onBlockPlace(BlockPlaceEvent event) {
        if(!plugin.getStaffManager().isStaff(event.getPlayer())) return;

        Player player = event.getPlayer();

        if(plugin.getStaffManager().getStaff(player) == null) return;

        Staff staff = plugin.getStaffManager().getStaff(player);

        if(!staff.getOptions().canBuild()) {
           // Colorizer.colorize("&cYou can't place blocks while you are in staff mode. You can change this in your options", staff.getPlayer());
            event.setCancelled(true);
        }

        if(player.getInventory().getItemInHand() == null) return;
        if(!player.getInventory().getItemInHand().hasItemMeta()) return;
        if(!player.getInventory().getItemInHand().getItemMeta().hasDisplayName()) return;

        ItemStack itemInHand = player.getInventory().getItemInHand();

        if(ChatColor.stripColor(itemInHand.getItemMeta().getDisplayName()).equals("Freeze") && itemInHand.getType() == Material.ICE) {
            event.setCancelled(true);
        }

        if(ChatColor.stripColor(itemInHand.getItemMeta().getDisplayName()).equals("Options") && itemInHand.getType() == Material.SKULL_ITEM) {
            event.setCancelled(true);
        }
    }
}
