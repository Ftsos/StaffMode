package me.ftsos.staffmode.staffmode.staff;

import me.ftsos.staffmode.staffmode.Staffmode;
import me.ftsos.staffmode.staffmode.staff.tools.staffchat.StaffChatManager;
import me.ftsos.staffmode.staffmode.staff.tools.vanish.VanishManager;
import me.ftsos.staffmode.staffmode.tasks.LagScoreboardUpdater;
import me.ftsos.staffmode.staffmode.utils.Colorizer;
import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitTask;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class StaffManager {
    private List<Staff> activeStaffs;
    private Map<Staff, BukkitTask> lagScoreboardUpdaterMap;
    private Staffmode plugin;
    private VanishManager vanishManager;
    private StaffChatManager staffChatManager;
    private InventoriesManager inventoriesManager;
    public StaffManager(Staffmode plugin) {
        this.plugin = plugin;
        this.activeStaffs = new ArrayList<Staff>();
        this.vanishManager = new VanishManager();
        this.staffChatManager = new StaffChatManager(plugin);
        this.lagScoreboardUpdaterMap = new HashMap<>();
        this.inventoriesManager = new InventoriesManager();
    }

    public void addStaff(Player toStaff) {
        Staff staff = new Staff(toStaff);
        this.inventoriesManager.addInventory(staff, toStaff.getInventory());
        staff.addInventory();
        this.activeStaffs.add(staff);
        this.lagScoreboardUpdaterMap.put(staff, new LagScoreboardUpdater(staff, plugin).runTaskTimer(plugin, 0, 20L));

    }

    public void removeStaff(Player removeStaff) {
        Staff toRemoveStaff = null;
        for (Staff staff : activeStaffs) {
            if(removeStaff.getUniqueId() == staff.getPlayer().getUniqueId()) {
                toRemoveStaff = staff;
                break;
            }
        }

        if (toRemoveStaff != null) {
            this.activeStaffs.remove(toRemoveStaff);
            this.lagScoreboardUpdaterMap.get(toRemoveStaff).cancel();
        }

        removeStaff.setGameMode(GameMode.SURVIVAL);
        removeStaff.setHealth(removeStaff.getMaxHealth());
        removeStaff.getInventory().clear();
        removeStaff.getInventory().setArmorContents(null);
        this.inventoriesManager.restoreInventory(toRemoveStaff);
        this.inventoriesManager.removeInventory(toRemoveStaff);
        removeStaff.setAllowFlight(false);
        vanishManager.removeVanish(toRemoveStaff);
        removeStaff.setScoreboard(Bukkit.getScoreboardManager().getNewScoreboard());
        Colorizer.colorize("&cRemoving Staff Mode", removeStaff);
    }

    public void removeStaffWithoutMessage(Player removeStaff) {
        Staff toRemoveStaff = null;
        for (Staff staff : activeStaffs) {
            if(removeStaff.getUniqueId() == staff.getPlayer().getUniqueId()) {
                toRemoveStaff = staff;
                break;
            }
        }

        if (toRemoveStaff != null) {
            this.activeStaffs.remove(toRemoveStaff);
            this.lagScoreboardUpdaterMap.get(toRemoveStaff).cancel();
        }

        removeStaff.setGameMode(GameMode.SURVIVAL);
        removeStaff.setHealth(removeStaff.getMaxHealth());
        removeStaff.getInventory().clear();
        this.inventoriesManager.restoreInventory(toRemoveStaff);
        this.inventoriesManager.removeInventory(toRemoveStaff);
        removeStaff.setAllowFlight(false);
        removeStaff.setScoreboard(Bukkit.getScoreboardManager().getNewScoreboard());

        vanishManager.removeVanish(toRemoveStaff);
    }

    public boolean isStaff(Player hasStaffPlayer) {
        for (Staff staff : activeStaffs) {
            if(hasStaffPlayer.getUniqueId() == staff.getPlayer().getUniqueId()) {
                return true;

            }
        }
        return false;
    }

    public void toogleStaff(Player toToggle) {
        if(isStaff(toToggle)) {
            removeStaff(toToggle);
        } else {
            addStaff(toToggle);
        }
    }

    public VanishManager getVanishManager() {
        return vanishManager;
    }

    public Staff getStaff(Player player) {
        for (Staff staff : activeStaffs) {
            if(player.getUniqueId() == staff.getPlayer().getUniqueId()) {
                return staff;

            }
        }
        return null;
    }

    public void disable() {
        for(int i = 0; i < activeStaffs.size(); i++) {
            Staff staff = activeStaffs.get(i);
            this.removeStaffWithoutMessage(staff.getPlayer());
        }
        staffChatManager.onDisable();
    }

    public StaffChatManager getStaffChatManager() {
        return staffChatManager;
    }
}
