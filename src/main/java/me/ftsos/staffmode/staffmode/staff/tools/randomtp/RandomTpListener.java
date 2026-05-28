package me.ftsos.staffmode.staffmode.staff.tools.randomtp;

import me.ftsos.staffmode.staffmode.Staffmode;
import me.ftsos.staffmode.staffmode.utils.Colorizer;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class RandomTpListener implements Listener {
    private Staffmode plugin;

    public RandomTpListener(Staffmode plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onRandomTpListener(PlayerInteractEvent event) {
        if(event.getAction() == Action.RIGHT_CLICK_AIR || event.getAction() == Action.RIGHT_CLICK_BLOCK) {
            if (event.getPlayer().getInventory().getItemInHand() == null) return;
            if (event.getPlayer().getInventory().getItemInHand().getType() != Material.RECORD_12) return;
            if (!event.getPlayer().getInventory().getItemInHand().hasItemMeta()) return;
            if (!event.getPlayer().getInventory().getItemInHand().getItemMeta().hasDisplayName()) return;

            ItemStack record = event.getPlayer().getItemInHand();

            if (!ChatColor.stripColor(record.getItemMeta().getDisplayName()).equals("RandomTp")) return;

            Player player = event.getPlayer();

            if(!plugin.getStaffManager().isStaff(player)) return;

           List<Player> onlineNormalPlayers = new ArrayList<Player>();

            for(Player playerLoop : Bukkit.getOnlinePlayers()) {
                if(plugin.getStaffManager().isStaff(playerLoop)) continue;
                onlineNormalPlayers.add(playerLoop);
            }

            if(onlineNormalPlayers.size() == 0) {
                Colorizer.colorize("&cThere's not enough players to teleport", player);
                return;
            }

            if(onlineNormalPlayers.size() == 1) {
                Player playerToTeleport = onlineNormalPlayers.get(0);
                Colorizer.colorize("&aTeleporting to &6" + playerToTeleport.getName(), player);
                player.teleport(playerToTeleport);
                return;
            }


            int randomNumber = randomNumber(0, onlineNormalPlayers.size() - 1);

            Player playerToTeleport = onlineNormalPlayers.get(randomNumber);

            Colorizer.colorize("&aTeleporting to &6" + playerToTeleport.getName(), player);

            player.teleport(playerToTeleport);

        }
    }

    public int randomNumber(int min, int max){
        Random rand = new Random();


        int randomNum = rand.nextInt((max - min) + 1) + min;

        return randomNum;
    }
}
