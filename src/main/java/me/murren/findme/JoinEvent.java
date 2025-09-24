package me.murren.findme;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

public class JoinEvent implements Listener {

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        if(FindMe.config().HIDDEN_PLAYERS.contains(event.getPlayer().getUniqueId().toString())) {
            event.getPlayer().sendMessage("§eYou are currently hidden. Use /hideme to toggle your visibility.");
            FindMe.hiddenPlayers.add(event.getPlayer());
            FindMe.getPlugin(FindMe.class).saveConfigAdd();
        }
        event.getPlayer().sendMessage("§eYou are currently §cNOT hidden. Use /hideme to toggle your visibility.");
    }
}
