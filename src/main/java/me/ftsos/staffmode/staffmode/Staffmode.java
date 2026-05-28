package me.ftsos.staffmode.staffmode;

import me.ftsos.staffmode.staffmode.commands.*;
import me.ftsos.staffmode.staffmode.listeners.PlayerDisconectEvent;
import me.ftsos.staffmode.staffmode.listeners.PlayerHitEvent;
import me.ftsos.staffmode.staffmode.listeners.PlayerInteractBlockEvent;
import me.ftsos.staffmode.staffmode.listeners.PlayerDamageEvent;
import me.ftsos.staffmode.staffmode.scoreboard.ScoreboardListener;
import me.ftsos.staffmode.staffmode.staff.StaffManager;
import me.ftsos.staffmode.staffmode.staff.listeners.VanishListener;
import me.ftsos.staffmode.staffmode.staff.tools.freeze.FreezeListener;
import me.ftsos.staffmode.staffmode.staff.tools.invsee.AvoidMisclickListener;
import me.ftsos.staffmode.staffmode.staff.tools.invsee.InvSeeListener;
import me.ftsos.staffmode.staffmode.staff.tools.options.OptionsGuiListener;
import me.ftsos.staffmode.staffmode.staff.tools.options.OptionsListener;
import me.ftsos.staffmode.staffmode.staff.tools.randomtp.RandomTpListener;
import me.ftsos.staffmode.staffmode.staff.tools.staffchat.StaffChatListener;
import me.ftsos.staffmode.staffmode.utils.Colorizer;
import org.bukkit.Bukkit;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;

public final class Staffmode extends JavaPlugin {
    private StaffManager staffManager;
    @Override
    public void onEnable() {
        // Plugin startup logic

        if(!Bukkit.getPluginManager().isPluginEnabled("PlaceholderAPI")) {
            this.getServer().getLogger().severe(Colorizer.colorizerText("&cStaffmode Pluign will not work correctly if Placeholder api is not installed"));
        }

        saveDefaultConfig();
        registerCommands();
        registerEvents();

        this.staffManager = new StaffManager(this);


    }

    public void registerCommands() {
        this.getCommand("mod").setExecutor(new ModCommand(this));
        this.getCommand("gm").setExecutor(new GamemodeAlias());
        this.getCommand("gmc").setExecutor(new GamemodeCreativeCommand());
        this.getCommand("gms").setExecutor(new GamemodeSurvivalCommand());
        this.getCommand("staffchat").setExecutor(new StaffChatActiveCommand(this));
        this.getCommand("s").setExecutor(new TeleportToHimCommand(this));
        this.getCommand("staffmode").setExecutor(new StaffModePluginCommand(this));
    }

    public void registerEvents() {
        PluginManager pm = this.getServer().getPluginManager();
        pm.registerEvents(new VanishListener(this), this);
        pm.registerEvents(new ScoreboardListener(), this);
        pm.registerEvents(new PlayerDamageEvent(this), this);
        pm.registerEvents(new InvSeeListener(this), this);
        pm.registerEvents(new PlayerInteractBlockEvent(this), this);
        pm.registerEvents(new PlayerHitEvent(this), this);
        pm.registerEvents(new PlayerDisconectEvent(this), this);
        pm.registerEvents(new FreezeListener(this), this);
        pm.registerEvents(new OptionsListener(this), this);
        pm.registerEvents(new OptionsGuiListener(this), this);
        pm.registerEvents(new RandomTpListener(this), this);
        pm.registerEvents(new AvoidMisclickListener(this), this);
        pm.registerEvents(new StaffChatListener(this), this);
    }

    public void onDisable() {
        // Plugin shutdown logic
        staffManager.disable();
    }


    public StaffManager getStaffManager() {
        return staffManager;
    }



}
