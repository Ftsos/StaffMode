package me.ftsos.staffmode.staffmode.staff;

import me.ftsos.staffmode.staffmode.scoreboard.ScoreboardEvent;
import me.ftsos.staffmode.staffmode.scoreboard.ScoreboardSettings;
import me.ftsos.staffmode.staffmode.utils.Colorizer;
import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public class Staff {
    private Player player;
    private Options options;
    public Staff(Player player) {
        this.player = player;
        this.options = new Options(false, false, false);
    }

    public Player getPlayer() {
        return player;
    }

    public void addInventory() {
        player.getInventory().clear();
        player.getInventory().setArmorContents(null);
        ItemStack teleportCompass = new ItemStack(Material.COMPASS);
        ItemMeta teleportCompassMeta = teleportCompass.getItemMeta();
        teleportCompassMeta.setDisplayName(Colorizer.colorizerText("&bTeleport"));
        teleportCompass.setItemMeta(teleportCompassMeta);
        player.getInventory().setItem(0, teleportCompass);
        Colorizer.colorize("&aStaff Mode Activated", player);
        player.setAllowFlight(true);
        player.setGameMode(GameMode.CREATIVE);

        ItemStack worldEditAxe = new ItemStack(Material.WOOD_AXE);
        ItemMeta worldEditAxeMeta = worldEditAxe.getItemMeta();
        worldEditAxeMeta.setDisplayName(Colorizer.colorizerText("&eWorldEdit Axe"));
        worldEditAxe.setItemMeta(worldEditAxeMeta);
        player.getInventory().setItem(1, worldEditAxe);

        //Dye 8: Gray
        //Dye 10: Green
        ItemStack vanishDye = new ItemStack(Material.INK_SACK, 1, (short) 8);
        ItemMeta vanishDyeMeta = vanishDye.getItemMeta();
        vanishDyeMeta.setDisplayName(Colorizer.colorizerText("&9Vanish"));
        vanishDye.setItemMeta(vanishDyeMeta);
        player.getInventory().setItem(2, vanishDye);

        //Freeze
        ItemStack freezeIce = new ItemStack(Material.ICE);
        ItemMeta freezeItemMeta = freezeIce.getItemMeta();
        freezeItemMeta.setDisplayName(Colorizer.colorizerText("&3Freeze"));
        freezeIce.setItemMeta(freezeItemMeta);
        player.getInventory().setItem(4, freezeIce);


        //InvSee
        ItemStack invSee = new ItemStack(Material.BOOK);
        ItemMeta invSeeMeta = invSee.getItemMeta();
        invSeeMeta.setDisplayName(Colorizer.colorizerText("&6InvSee"));
        invSee.setItemMeta(invSeeMeta);
        player.getInventory().setItem(6, invSee);

        ItemStack randomTp = new ItemStack(Material.RECORD_12);
        ItemMeta randomTpMeta = randomTp.getItemMeta();
        randomTpMeta.setDisplayName(Colorizer.colorizerText("&aRandomTp"));
        randomTp.setItemMeta(randomTpMeta);
        player.getInventory().setItem(7, randomTp);

        ItemStack options = new ItemStack(Material.SKULL_ITEM, 1, (short) 3);
        ItemMeta optionsMeta = options.getItemMeta();
        optionsMeta.setDisplayName(Colorizer.colorizerText("&5Options"));
        options.setItemMeta(optionsMeta);
        player.getInventory().setItem(8, options);

        //Scoreboard
        Bukkit.getServer().getPluginManager().callEvent(new ScoreboardEvent(new ScoreboardSettings(false), this));

    }

    public Options getOptions() {
        return options;
    }
}
