package se.wilmer.joinmessage;

import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import se.wilmer.joinmessage.hooks.Placeholders;

public final class Messages {
    private final JoinMessage plugin;
    private final Placeholders placeholders;
    private final FileConfiguration config;

    public Messages(JoinMessage plugin, Placeholders placeholders) {
        this.plugin = plugin;
        this.placeholders = placeholders;
        File file = new File(plugin.getDataFolder(), "messages.yml");
        if (!file.exists()) {
            file.getParentFile().mkdirs();
            plugin.saveResource("messages.yml", false);
        }
        config = YamlConfiguration.loadConfiguration(file);
    }

    public String sendFirstJoinMessage(Player player) { return format(player, "messages.first-join"); }
    public String sendJoinMessage(Player player) { return format(player, "messages.join-message"); }
    public String sendQuitMessage(Player player) { return format(player, "messages.quit-message"); }

    private String format(Player player, String path) {
        String message = config.getString(path, "");
        if (plugin.isPlaceholderAPI() && placeholders != null)
            message = placeholders.replacePlaceholders(player, message);
        String nick = getDiamoraNick(player);
        String shownName = nick == null || nick.isBlank() ? player.getName() : nick;
        return ChatColor.translateAlternateColorCodes('&', message)
                .replace("%player%", shownName)
                .replace("%name%", shownName);
    }

    // Uses reflection so JoinMessage does not need DiamoraCore on its compile classpath.
    // DiamoraCore exposes public field `data`; Data exposes public nick(UUID).
    private String getDiamoraNick(Player player) {
        Plugin diamora = Bukkit.getPluginManager().getPlugin("DiamoraCore");
        if (diamora == null || !diamora.isEnabled()) return null;
        try {
            Field dataField = diamora.getClass().getField("data");
            Object data = dataField.get(diamora);
            Method nickMethod = data.getClass().getMethod("nick", UUID.class);
            Object result = nickMethod.invoke(data, player.getUniqueId());
            return result instanceof String ? (String) result : null;
        } catch (ReflectiveOperationException | RuntimeException ex) {
            plugin.getLogger().warning("Could not read nickname from DiamoraCore: " + ex.getMessage());
            return null;
        }
    }
}
