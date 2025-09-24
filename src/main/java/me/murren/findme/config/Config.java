package me.murren.findme.config;

import org.bukkit.configuration.file.FileConfiguration;

import java.util.List;

public class Config {

    public boolean FIND;
    public boolean HIDE;
    public boolean EFIND;

    public List<String> HIDDEN_PLAYERS;

    public Config(FileConfiguration config)
    {
        FIND = config.getBoolean("find");
        HIDE = config.getBoolean("hide");
        EFIND = config.getBoolean("entityfind");
        HIDDEN_PLAYERS = config.getStringList("hidden-players");
    }
}
