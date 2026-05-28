package me.ftsos.staffmode.staffmode.staff;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;

import java.util.HashMap;
import java.util.Map;

public class InventoriesManager {
    private Map<Staff, Inventory> inventoryMap;
    //TODO: Make it so it stays in config
    public InventoriesManager() {
        this.inventoryMap = new HashMap<>();
    }

    public void addInventory(Staff staff, PlayerInventory inventory) {
        ItemStack[] arrayInventory = inventory.getContents();
        ItemStack[] saveInventory = new ItemStack[arrayInventory.length];
        for(int i = 0; i < arrayInventory.length; i++)
        {
            if(arrayInventory[i] != null)
            {
                saveInventory[i] = arrayInventory[i].clone();
            }
        }

        ItemStack[] armor = inventory.getArmorContents();
        ItemStack[] saveArmor = new ItemStack[armor.length];

        for(int i = 0; i < armor.length; i++) {
            if(armor[i] != null) {
                saveArmor[i] = armor[i].clone();
            }
        }

        this.inventoryMap.put(staff, new Inventory(saveInventory, saveArmor));
    }

    public void restoreInventory(Staff staff) {
        Inventory playerInventory = inventoryMap.get(staff);
        if(playerInventory == null) return;
        giveInventoryToPlayer(playerInventory.getInventory(), staff.getPlayer());
        giveArmorToPlayer(playerInventory.getArmor(), staff.getPlayer());
    }

    public void restoreInventory(Player player) {
       if(!containsStaff(player)) return;
       Staff staff = getStaff(player);
       restoreInventory(staff);
    }

    private Staff getStaff(Player player) {
        for(Map.Entry<Staff, Inventory> entry : this.inventoryMap.entrySet()) {
            if(entry.getKey().getPlayer().getUniqueId() == player.getUniqueId()) return entry.getKey();
        }
        return null;
    }

    private boolean containsStaff(Player player){
        if(getStaff(player) == null) return false;
        return true;
    }

    public void removeInventory(Staff staff) {
        this.inventoryMap.remove(staff);
    }

    public static void giveInventoryToPlayer(ItemStack[] inventory, Player player) {
        player.getInventory().setContents(inventory);
    }

    public static void giveArmorToPlayer(ItemStack[] armor, Player player) {
        player.getInventory().setArmorContents(armor);
    }

}

class Inventory {
    private ItemStack[] inventory;
    private ItemStack[] armor;

    public Inventory(ItemStack[] inventory, ItemStack[] armor) {
        this.inventory = inventory;
        this.armor = armor;
    }

    public ItemStack[] getInventory() {
        return inventory;
    }

    public ItemStack[] getArmor() {
        return armor;
    }
}