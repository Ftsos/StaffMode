package me.ftsos.staffmode.staffmode.staff.tools.invsee;


import me.ftsos.staffmode.staffmode.Staffmode;
import me.ftsos.staffmode.staffmode.utils.Colorizer;
import me.ftsos.staffmode.staffmode.utils.ItemBuilder;
import net.minecraft.server.v1_8_R3.ContainerPlayer;
import net.minecraft.server.v1_8_R3.EntityHuman;
import net.minecraft.server.v1_8_R3.ItemStack;
import net.minecraft.server.v1_8_R3.PlayerInventory;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftHumanEntity;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftPlayer;
import org.bukkit.craftbukkit.v1_8_R3.inventory.CraftInventory;
import org.bukkit.craftbukkit.v1_8_R3.inventory.CraftItemStack;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.scheduler.BukkitTask;

public class PlayerInvEditor extends PlayerInventory {

    /*
     *
     * Code from SeePlayerInventory1.9, and some of inspiration on InvSee and https://github.com/Jikoo/OpenInv/blob/historic/jikoo-multiversion/OpenInvCraftbukkit1_8_R3/src/main/java/com/lishid/openinv/internal/v1_8_R3/SpecialPlayerInventory.java
     *
     *  */
    private CraftInventory craftInventory = new CraftInventory(this);
    private ItemStack[] craftingItems;
    private ItemStack[] resultCraftingItem;
    private ItemStack[] infoItems;
    private Player bukkitPlayer;
    private EntityHuman entityHuman;
    private Staffmode plugin;

    public PlayerInvEditor(Player bukkitPlayer, Staffmode plugin) {
        //Passes an Entity Player
        super(((CraftPlayer)bukkitPlayer).getHandle());
        this.plugin = plugin;
        this.entityHuman = player;
        this.bukkitPlayer = bukkitPlayer;
        this.items = this.entityHuman.inventory.items;
        this.armor = this.entityHuman.inventory.armor;
        this.craftingItems = ((CraftInventory) this.entityHuman.defaultContainer.getBukkitView().getTopInventory()).getInventory().getContents();
        this.resultCraftingItem = ((ContainerPlayer) this.entityHuman.defaultContainer).resultInventory.getContents();

        setInfoItems();
    }

    public void setInfoItems() {
        this.infoItems = new ItemStack[9];
        //XP item
        this.infoItems[3] = CraftItemStack.asNMSCopy(new ItemBuilder(
                Material.EXP_BOTTLE
        ).setName(Colorizer.colorizerText(
                "&bXP: " + this.bukkitPlayer.getLevel()
                )).toItemStack());

        //Health Item
        this.infoItems[4] = CraftItemStack.asNMSCopy(new ItemBuilder(
                Material.BREWING_STAND_ITEM
        ).setName(Colorizer.colorizerText(
                "&cHealth: " + Math.round(this.bukkitPlayer.getHealth()
                ))).toItemStack());

        //Hunger Item
        this.infoItems[5] = CraftItemStack.asNMSCopy(new ItemBuilder(
                Material.COOKED_BEEF
        ).setName(Colorizer.colorizerText("&6Hunger: " + Math.round(this.bukkitPlayer.getFoodLevel()))).toItemStack());

    }

    @Override
    public ItemStack[] getContents() {
        ItemStack[] contents = new ItemStack[getSize()];
        //Making a Array That has all the items
        System.arraycopy(this.armor, 0, contents, 0, armor.length);
        System.arraycopy(this.craftingItems, 0, contents, armor.length, craftingItems.length);
        System.arraycopy(this.resultCraftingItem, 0, contents, armor.length + craftingItems.length, resultCraftingItem.length);
        System.arraycopy(this.items, 0, contents, armor.length + craftingItems.length + resultCraftingItem.length, items.length);
        System.arraycopy(this.infoItems, 0, contents, items.length + armor.length + craftingItems.length + resultCraftingItem.length, infoItems.length);
        return contents;
    }

    @Override
    public int getSize() {
        return super.getSize() + this.armor.length + craftingItems.length + resultCraftingItem.length + infoItems.length;
    }

    public Inventory getInventory() {
        return craftInventory;
    }

    @Override
    public ItemStack getItem(int i) {
        if(i > this.getContents().length) {
            return null;
        }

        //Item Must be within the range of extra items.
        if(i < this.armor.length) {
            return getArmorItem(i);
        }

        //Item Now Must be from a crafting menu

        int craftingIndex = i - this.armor.length;
        if(craftingIndex < this.craftingItems.length) {
            return getCraftingItem(craftingIndex);
        }

        int resultCraftingItemsIndex = i - this.armor.length - this.craftingItems.length;
        if(resultCraftingItemsIndex < this.resultCraftingItem.length) {
            //There's just one item there
            return this.resultCraftingItem[0];
        }

        int itemsIndex = i - this.armor.length - this.craftingItems.length - this.resultCraftingItem.length;
        if(itemsIndex < this.items.length) {
            return getInventoryItem(itemsIndex);
        }


        int infoItemsIndex = i - this.items.length - this.armor.length - this.craftingItems.length - this.resultCraftingItem.length;
        if(infoItemsIndex < this.infoItems.length) {
            return getInfoItem(infoItemsIndex);
        }

        return null;
    }

    @Override
    public void setItem(int i, ItemStack itemStack) {
        if(i > this.getContents().length) {
            this.player.drop(itemStack, true);
            return;
        }

        //Item Must be within the range of extra items.
        if(i < this.armor.length) {
            setArmorItem(i, itemStack);
            return;
        }

        //Item Now Must be from a crafting menu

        int craftingIndex = i - this.armor.length;
        if(craftingIndex < this.craftingItems.length) {
            //Ignore, we can't set an item in the crafting menu
            return;
        }

        int resultCraftingItemsIndex = i - this.armor.length - this.craftingItems.length;
        if(resultCraftingItemsIndex < this.resultCraftingItem.length) {
            //Ignore, we can't change the item
            return;
        }

        int itemsIndex = i - this.armor.length - this.craftingItems.length - this.resultCraftingItem.length;
        if(itemsIndex < this.items.length) {
            setInventoryItem(itemsIndex, itemStack);
            return;
        }

        int infoItemsIndex = i - this.items.length - this.armor.length - this.craftingItems.length - this.resultCraftingItem.length;
        if(infoItemsIndex < this.infoItems.length) {
            //Ignore, we can't set an item in the info
            return;
        }
    }

    public ItemStack getArmorItem(int i) {
        return this.armor[getReversedArmorSlotNum(i)];
    }

    public ItemStack getInventoryItem(int i) {
        return this.items[getReversedItemSlotNum(i)];
    }

    public ItemStack splitArmorItem(int k, int j) {
        int i = getReversedArmorSlotNum(k);
        ItemStack itemStack = this.armor[i];
        if(itemStack == null) return null;
        if ((this.armor[i]).count <= j) {
            ItemStack itemStackSave = this.armor[i];
            this.armor[i] = null;
            return itemStackSave;
        }
        ItemStack itemStackCloned = this.armor[i].cloneAndSubtract(j);
        if ((this.armor[i]).count == 0) this.armor[i] = null;
        return itemStackCloned;
    }

    public ItemStack splitInventoryItem(int k, int j) {
        int i = getReversedItemSlotNum(k);
        ItemStack itemStack = this.items[i];
        if(itemStack == null) return null;
        if ((this.items[i]).count <= j) {
            ItemStack itemStackSave = this.items[i];
            this.items[i] = null;
            return itemStackSave;
        }
        ItemStack itemStackCloned = this.items[i].cloneAndSubtract(j);
        if ((this.items[i]).count == 0) this.items[i] = null;
        return itemStackCloned;
    }

    public ItemStack splitInventoryItemWithoutUpdate(int k) {
        int i = getReversedItemSlotNum(k);
        ItemStack itemStack = this.items[i];
        if (itemStack != null) {
            ItemStack itemStackSaved = this.items[i];
            this.items[i] = null;
            return itemStackSaved;
        }
        return null;
    }

    public ItemStack splitArmorItemWithoutUpdate(int k) {
        int i = getReversedArmorSlotNum(k);
        ItemStack itemStack = this.items[i];
        if (itemStack != null) {
            ItemStack itemStackSaved = this.items[i];
            this.items[i] = null;
            return itemStackSaved;
        }
        return null;
    }

    public ItemStack getCraftingItem(int i) {
        return this.craftingItems[i];
    }

    public ItemStack getInfoItem(int i) {
        return this.infoItems[i];
    }

    public void setArmorItem(int i, ItemStack itemStack) {
        this.armor[getReversedArmorSlotNum(i)] = itemStack;
        player.defaultContainer.b();
    }

    public void setInventoryItem(int i, ItemStack itemStack) {
        this.items[getReversedItemSlotNum(i)] = itemStack;
        player.defaultContainer.b();
    }

    public ItemStack splitStack(int i, int j) {
        if(i > this.getContents().length) {
            return null;
        }

        //Item Must be within the range of extra items.
        if(i < this.armor.length) {
            return splitArmorItem(i, j);
        }

        //Item Now Must be from a crafting menu
        int craftingIndex = i - this.armor.length;
        if(craftingIndex < this.craftingItems.length) {
            //Ignore, we can't split an item in the crafting menu
            return getCraftingItem(craftingIndex);
        }

        int resultCraftingItemsIndex = i - this.armor.length - this.craftingItems.length;
        if(resultCraftingItemsIndex < this.resultCraftingItem.length) {
            //There's just one item there
            return this.resultCraftingItem[0];
        }

        int itemsIndex = i - this.armor.length - this.craftingItems.length - this.resultCraftingItem.length;
        if(itemsIndex < this.items.length) {
            return splitInventoryItem(itemsIndex, j);
        }

        int infoItemsIndex = i - this.items.length - this.armor.length - this.craftingItems.length - this.resultCraftingItem.length;
        if(infoItemsIndex < this.infoItems.length) {
            //Ignore, we can't split an item in the info
            return getInfoItem(infoItemsIndex);
        }

        return null;
    }

    public ItemStack splitWithoutUpdate(int i) {
        if(i > this.getContents().length) {
            return null;
        }

        //Item Must be within the range of extra items.
        if(i < this.armor.length) {
            return splitArmorItemWithoutUpdate(i);
        }

        //Item Now Must be from a crafting menu
        int craftingIndex = i - this.armor.length;
        if(craftingIndex < this.craftingItems.length) {
            //Ignore, we can't split an item in the crafting menu
            return getCraftingItem(craftingIndex);
        }

        int resultCraftingItemsIndex = i - this.armor.length - this.craftingItems.length;
        if(resultCraftingItemsIndex < this.resultCraftingItem.length) {
            //There's just one item there
            return this.resultCraftingItem[0];
        }

        int itemsIndex = i - this.armor.length - this.craftingItems.length - this.resultCraftingItem.length;
        if(itemsIndex < this.items.length) {
            return splitInventoryItemWithoutUpdate(itemsIndex);
        }

        int infoItemsIndex = i - this.items.length - this.armor.length - this.craftingItems.length - this.resultCraftingItem.length;
        if(infoItemsIndex < this.infoItems.length) {
            //Ignore, we can't split an item in the info
            return getInfoItem(infoItemsIndex);
        }
        return null;
    }

    private int getReversedItemSlotNum(int i) {
        if (i >= 27)
            return i - 27;
        return i + 9;
    }

    private int getReversedArmorSlotNum(int i) {
        if (i == 0)
            return 3;
        if (i == 1)
            return 2;
        if (i == 2)
            return 1;
        if (i == 3)
            return 0;
        return i;
    }

    @Override
    public boolean hasCustomName() {
        return true;
    }

    @Override
    public String getName() {
        return "Inventory of: " + bukkitPlayer.getName();
    }

    @Override
    public void update() {
        super.update();
        this.player.inventory.update();
    }



}
