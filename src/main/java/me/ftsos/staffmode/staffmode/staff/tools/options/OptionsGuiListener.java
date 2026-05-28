package me.ftsos.staffmode.staffmode.staff.tools.options;

import me.ftsos.staffmode.staffmode.Staffmode;
import me.ftsos.staffmode.staffmode.staff.Staff;
import me.ftsos.staffmode.staffmode.utils.Colorizer;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public class OptionsGuiListener implements Listener {

    private Staffmode plugin;

    public OptionsGuiListener(Staffmode plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onInvGuiClick(InventoryClickEvent event) {
        if(event.getClickedInventory() == null) return;
        if (event.getClickedInventory().getTitle() == null) return;
        if(!event.getClickedInventory().getTitle().equals("Options")) return;
        event.setCancelled(true);

        Player playerClicked = (Player) event.getWhoClicked();
        if(!plugin.getStaffManager().isStaff(playerClicked)) return;
        if(plugin.getStaffManager().getStaff(playerClicked) == null) return;
        Staff staff = plugin.getStaffManager().getStaff(playerClicked);

        if(event.getCurrentItem() == null) return;
        ItemStack clickedItem = event.getCurrentItem();


        if(!clickedItem.hasItemMeta()) return;
        if(!clickedItem.getItemMeta().hasDisplayName()) return;

        if(ChatColor.stripColor(clickedItem.getItemMeta().getDisplayName()).equals("Can Build")) {
            staff.getOptions().toogleBuild();
            //11
            ItemStack canBuild = new ItemStack(Material.WOOL, 1, (short) (staff.getOptions().canBuild() ? 5 : 14));
            ItemMeta canBuildMeta = canBuild.getItemMeta();
            canBuildMeta.setDisplayName(Colorizer.colorizerText("&7Can Build"));
            canBuild.setItemMeta(canBuildMeta);
            event.getClickedInventory().setItem(11, canBuild);
        }

        if(ChatColor.stripColor(clickedItem.getItemMeta().getDisplayName()).equals("Can Break")) {
            staff.getOptions().toogleBreak();
            ItemStack canBuild = new ItemStack(Material.WOOL, 1, (short) (staff.getOptions().canBreak() ? 5 : 14));
            ItemMeta canBuildMeta = canBuild.getItemMeta();
            canBuildMeta.setDisplayName(Colorizer.colorizerText("&7Can Break"));
            canBuild.setItemMeta(canBuildMeta);
            event.getClickedInventory().setItem(15, canBuild);
        }

        if(ChatColor.stripColor(clickedItem.getItemMeta().getDisplayName()).equals("Can Hit")) {
            staff.getOptions().toogleHit();
            ItemStack canBuild = new ItemStack(Material.WOOL, 1, (short) (staff.getOptions().canHit() ? 5 : 14));
            ItemMeta canBuildMeta = canBuild.getItemMeta();
            canBuildMeta.setDisplayName(Colorizer.colorizerText("&7Can Hit"));
            canBuild.setItemMeta(canBuildMeta);
            event.getClickedInventory().setItem(13, canBuild);
        }
    }

}
