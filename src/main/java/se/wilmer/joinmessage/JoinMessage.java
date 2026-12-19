package se.wilmer.joinmessage;

import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;
import se.wilmer.joinmessage.events.Join;
import se.wilmer.joinmessage.events.Quit;
import se.wilmer.joinmessage.hooks.Placeholders;

public final class JoinMessage extends JavaPlugin {
    private Messages messages;
    private Placeholders placeholders;
    private boolean placeholderAPI;

    @Override public void onEnable() {
        if (Bukkit.getPluginManager().isPluginEnabled("PlaceholderAPI")) {
            placeholders = new Placeholders();
            placeholderAPI = true;
        }
        messages = new Messages(this, placeholders);
        Bukkit.getPluginManager().registerEvents(new Join(messages), this);
        Bukkit.getPluginManager().registerEvents(new Quit(messages), this);
        getLogger().info("JoinMessage 1.1 enabled (Diamora nick support).");
    }
    public boolean isPlaceholderAPI() { return placeholderAPI; }
}
