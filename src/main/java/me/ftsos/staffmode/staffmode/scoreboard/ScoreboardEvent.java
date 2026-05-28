package me.ftsos.staffmode.staffmode.scoreboard;

import me.ftsos.staffmode.staffmode.staff.Staff;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

public class ScoreboardEvent extends Event {
    private static final HandlerList handlers = new HandlerList();

    public HandlerList getHandlers() {
        return handlers;
    }

    public static HandlerList getHandlerList() {
        return handlers;
    }
        //TODO scoreboard
    private ScoreboardSettings scoreboardSettings;
    private Staff player;

    public ScoreboardEvent(ScoreboardSettings scoreboardSettings, Staff player) {
        this.scoreboardSettings = scoreboardSettings;
        this.player = player;
    }

    public ScoreboardSettings getScoreboardSettings() {
        return scoreboardSettings;
    }

    public Staff getPlayer() {
        return player;
    }
}
