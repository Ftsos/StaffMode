package me.ftsos.staffmode.staffmode.tasks;

import me.ftsos.staffmode.staffmode.Staffmode;
import me.ftsos.staffmode.staffmode.scoreboard.ScoreboardEvent;
import me.ftsos.staffmode.staffmode.scoreboard.ScoreboardSettings;
import me.ftsos.staffmode.staffmode.staff.Staff;
import org.bukkit.Bukkit;
import org.bukkit.scheduler.BukkitRunnable;

public class LagScoreboardUpdater extends BukkitRunnable {
    private Staff player;
    private Staffmode plugin;

    public LagScoreboardUpdater(Staff player, Staffmode plugin) {
        this.player = player;
        this.plugin = plugin;
    }

    @Override
    public void run() {
        ScoreboardEvent scoreboardEvent = new ScoreboardEvent(new ScoreboardSettings(plugin.getStaffManager().getVanishManager().hasVanish(player)), player);
        Bukkit.getPluginManager().callEvent(scoreboardEvent);
    }
}
