package me.murren.findme;

import me.murren.findme.config.Config;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.ArrayList;
import java.util.UUID;

public final class FindMe extends JavaPlugin {

    private static Config config;
    public static Config config() {
        return config;
    }

    public static ArrayList<Player> hiddenPlayers = new ArrayList<>();

    @Override
    public void onEnable() {
        saveDefaultConfig();
        config = new Config(getConfig());
        this.getCommand("find").setExecutor(new FindMeCommand());
        this.getCommand("hideme").setExecutor(new HideMeCommand());
        this.getCommand("findentity").setExecutor(new EntityFindMeCommand());
        this.getCommand("findentity").setTabCompleter(new EntityFindMeTabCompleter());
        getServer().getPluginManager().registerEvents(new JoinEvent(), this);
        getLogger().info("[FINDME] Plugin successfully enabled!");
    }

    public void saveConfigRemove(Player p)
    {
        hiddenPlayers.remove(p);
        config.HIDDEN_PLAYERS.remove(p.getUniqueId().toString());
        getConfig().set("hidden-players", config.HIDDEN_PLAYERS);
        super.saveConfig();
    }

    public void saveConfigAdd()
    {
        var hiddenP = hiddenPlayers.stream().map(Player::getUniqueId).toList();
        for(UUID u : hiddenP)
        {
            String s = u.toString();
            if(!config.HIDDEN_PLAYERS.contains(s))
            {
                config.HIDDEN_PLAYERS.add(s);
            }
        }
        getConfig().set("hidden-players", config.HIDDEN_PLAYERS);
        super.saveConfig();
    }

    @Override
    public void onDisable() {
        getLogger().info("[FINDME] Plugin successfully disabled!");
    }
}
