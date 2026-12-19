package se.wilmer.joinmessage.hooks;
import me.clip.placeholderapi.PlaceholderAPI;
import org.bukkit.entity.Player;
public final class Placeholders {
    public String replacePlaceholders(Player player, String text) {
        return PlaceholderAPI.setPlaceholders(player, text);
    }
}
