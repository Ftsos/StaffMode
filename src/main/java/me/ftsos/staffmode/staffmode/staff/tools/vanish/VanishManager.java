package me.ftsos.staffmode.staffmode.staff.tools.vanish;

import me.ftsos.staffmode.staffmode.Staffmode;
import me.ftsos.staffmode.staffmode.scoreboard.ScoreboardEvent;
import me.ftsos.staffmode.staffmode.scoreboard.ScoreboardSettings;
import me.ftsos.staffmode.staffmode.staff.Staff;
import me.ftsos.staffmode.staffmode.utils.Colorizer;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.GameMode;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.ArrayList;
import java.util.List;

public class VanishManager {
    private List<VanishUser> vanishedPlayers;

    public VanishManager() {
        this.vanishedPlayers = new ArrayList<VanishUser>();
    }

    public boolean hasVanish(Staff staff) {
        for(VanishUser vanishUser : this.vanishedPlayers) {
            if(vanishUser.getStaffPlayer().getPlayer().getUniqueId() == staff.getPlayer().getUniqueId()) {
                return true;
            }
        }
        return false;
    }

    public void removeVanish(Staff removeVanish) {
        VanishUser toRemoveVanish = null;
        for (VanishUser vanishUser : this.vanishedPlayers) {
            if(removeVanish.getPlayer().getUniqueId() == vanishUser.getStaffPlayer().getPlayer().getUniqueId()) {
                toRemoveVanish = vanishUser;
                break;
            }
        }

        Bukkit.getServer().getPluginManager().callEvent(new ScoreboardEvent(new ScoreboardSettings(false), removeVanish));

        if (toRemoveVanish != null) {
            this.vanishedPlayers.remove(toRemoveVanish);
            Colorizer.colorize("&cVanish Desactivated", removeVanish.getPlayer());

        }



        for (Player player : Bukkit.getOnlinePlayers()) {
            player.showPlayer(removeVanish.getPlayer());
        }

        for(int i = 0; i < removeVanish.getPlayer().getInventory().getSize() - 1; i++) {
            ItemStack itemStack = removeVanish.getPlayer().getInventory().getItem(i);
            if(itemStack == null) continue;
            if(!itemStack.hasItemMeta()) continue;
            if(!itemStack.getItemMeta().hasDisplayName()) continue;
            if(itemStack.getType() != Material.INK_SACK) continue;
            if(!ChatColor.stripColor(itemStack.getItemMeta().getDisplayName()).equals("Vanish")) continue;

            ItemStack newDye = new ItemStack(Material.INK_SACK, 1, (short) 8);
            ItemMeta newDyeMeta = newDye.getItemMeta();
            newDyeMeta.setDisplayName(Colorizer.colorizerText("&9Vanish"));
            newDye.setItemMeta(newDyeMeta);

            removeVanish.getPlayer().getInventory().setItem(i, newDye);

        }



    }

    public void addVanishedUser(Staff staff) {
        for(Player player : Bukkit.getOnlinePlayers()) {
            player.hidePlayer(staff.getPlayer());
        }

        Colorizer.colorize("&bVanish Activated", staff.getPlayer());
        Bukkit.getServer().getPluginManager().callEvent(new ScoreboardEvent(new ScoreboardSettings(true), staff));

        this.vanishedPlayers.add(new VanishUser(staff));


        for(int i = 0; i < staff.getPlayer().getInventory().getSize() - 1; i++) {
            ItemStack itemStack = staff.getPlayer().getInventory().getItem(i);
            if(itemStack == null) continue;
            if(!itemStack.hasItemMeta()) continue;
            if(!itemStack.getItemMeta().hasDisplayName()) continue;
            if(itemStack.getType() != Material.INK_SACK) continue;
            if(!ChatColor.stripColor(itemStack.getItemMeta().getDisplayName()).equals("Vanish")) continue;
            ItemStack newDye = new ItemStack(Material.INK_SACK, 1, (short) 10);
            ItemMeta newDyeMeta = newDye.getItemMeta();
            newDyeMeta.setDisplayName(Colorizer.colorizerText("&9Vanish"));
            newDye.setItemMeta(newDyeMeta);
            staff.getPlayer().getInventory().setItem(i, newDye);

        }
    }

    public void toogleVanish(Staff staff) {
        if(hasVanish(staff)) {
            removeVanish(staff);
        } else {
            addVanishedUser(staff);
        }
    }
}
