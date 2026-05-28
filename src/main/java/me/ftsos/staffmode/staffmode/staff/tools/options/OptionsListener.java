package me.ftsos.staffmode.staffmode.staff.tools.options;

import me.ftsos.staffmode.staffmode.Staffmode;
import me.ftsos.staffmode.staffmode.staff.Staff;
import me.ftsos.staffmode.staffmode.utils.Colorizer;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public class OptionsListener implements Listener {
    private Staffmode plugin;

    public OptionsListener(Staffmode plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onOptionsListener(PlayerInteractEvent event) {
        if(event.getAction() == Action.RIGHT_CLICK_AIR || event.getAction() == Action.RIGHT_CLICK_BLOCK) {
            if (event.getPlayer().getInventory().getItemInHand() == null) return;
            if (event.getPlayer().getInventory().getItemInHand().getType() != Material.SKULL_ITEM) return;
            if (!event.getPlayer().getInventory().getItemInHand().hasItemMeta()) return;
            if (!event.getPlayer().getInventory().getItemInHand().getItemMeta().hasDisplayName()) return;

            ItemStack record = event.getPlayer().getItemInHand();

            if (!ChatColor.stripColor(record.getItemMeta().getDisplayName()).equals("Options")) return;

            Player player = event.getPlayer();


            if (!plugin.getStaffManager().isStaff(player)) return;
            Staff staff = plugin.getStaffManager().getStaff(player);

            if(staff == null) return;

            Inventory invGui = Bukkit.createInventory(null, 27, "Options");
            //13, 11, 15

            ItemStack canBuild = new ItemStack(Material.WOOL, 1, (short) (staff.getOptions().canBuild() ? 5 : 14));
            ItemMeta canBuildMeta = canBuild.getItemMeta();
            canBuildMeta.setDisplayName(Colorizer.colorizerText("&7Can Build"));
            canBuild.setItemMeta(canBuildMeta);
            invGui.setItem(11, canBuild);

            ItemStack canBreak = new ItemStack(Material.WOOL, 1, (short) (staff.getOptions().canBreak() ? 5 : 14));
            ItemMeta canBreakMeta = canBreak.getItemMeta();
            canBreakMeta.setDisplayName(Colorizer.colorizerText("&7Can Break"));
            canBreak.setItemMeta(canBreakMeta);
            invGui.setItem(15, canBreak);

            ItemStack canHit = new ItemStack(Material.WOOL, 1, (short) (staff.getOptions().canHit() ? 5 : 14));
            ItemMeta canHitMeta = canHit.getItemMeta();
            canHitMeta.setDisplayName(Colorizer.colorizerText("&7Can Hit"));
            canHit.setItemMeta(canHitMeta);

            invGui.setItem(13, canHit);

            player.openInventory(invGui);
        }
    }
}
