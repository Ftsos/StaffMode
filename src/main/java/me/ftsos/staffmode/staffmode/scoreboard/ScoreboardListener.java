package me.ftsos.staffmode.staffmode.scoreboard;

import me.clip.placeholderapi.PlaceholderAPI;
import me.ftsos.staffmode.staffmode.tasks.Lag;
import me.ftsos.staffmode.staffmode.utils.Colorizer;
import org.bukkit.Bukkit;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.scoreboard.*;

public class ScoreboardListener implements Listener {
    @EventHandler
    public void onScoreboardChange(ScoreboardEvent event) {
        ScoreboardManager manager = Bukkit.getScoreboardManager();
        Scoreboard scoreboard = manager.getNewScoreboard();
        Objective objective = scoreboard.registerNewObjective("mod", "dummy");
        objective.setDisplaySlot(DisplaySlot.SIDEBAR);
        objective.setDisplayName(Colorizer.colorizerText("&6&lStaff &f&lMode"));
        //Bukkit.broadcastMessage("Scoreboard Staff");
        Score firstLine = objective.getScore(Colorizer.colorizerText("&m&l-                            "));
        firstLine.setScore(15);

        Score secondLine = objective.getScore("    ");
        secondLine.setScore(14);

        Score vanishLine = objective.getScore(Colorizer.colorizerText("&9Vanish: "));
        vanishLine.setScore(13);

        /*double tps = Lag.getTPS();
        double lag = Math.round((1.0D - tps / 20.0D) * 100.0D);
        double finalTps = Math.round(tps * 100.0D) / 100.0D;*/


        String isVanish = event.getScoreboardSettings().isVanish() ? Colorizer.colorizerText(" &aTrue") : Colorizer.colorizerText(" &8False");

        Score isVanishLine = objective.getScore(isVanish);
        isVanishLine.setScore(12);

        Score forthLine = objective.getScore("   ");
        forthLine.setScore(11);

        Score tpsTextLine = objective.getScore(Colorizer.colorizerText("&aTps: "));
        tpsTextLine.setScore(11);

        Score tpsLine = objective.getScore(Colorizer.colorizerText("&6" + PlaceholderAPI.setPlaceholders(event.getPlayer().getPlayer(), "%server_tps_1%")));


        tpsLine.setScore(10);

        Score space = objective.getScore("     ");
        space.setScore(9);

        Score finalLine = objective.getScore(Colorizer.colorizerText("&m&l                              "));
        finalLine.setScore(8);


        event.getPlayer().getPlayer().setScoreboard(scoreboard);
    }
}
