package se.wilmer.joinmessage.events;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import se.wilmer.joinmessage.Messages;
public final class Join implements Listener {
    private final Messages messages;
    public Join(Messages messages) { this.messages = messages; }
    @EventHandler(priority = EventPriority.HIGH)
    public void onPlayerJoin(PlayerJoinEvent event) {
        if (event.getPlayer().hasPlayedBefore())
            event.setJoinMessage(messages.sendJoinMessage(event.getPlayer()));
        else
            event.setJoinMessage(messages.sendFirstJoinMessage(event.getPlayer()));
    }
}
