package se.wilmer.joinmessage.events;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerQuitEvent;
import se.wilmer.joinmessage.Messages;
public final class Quit implements Listener {
    private final Messages messages;
    public Quit(Messages messages) { this.messages = messages; }
    @EventHandler(priority = EventPriority.HIGH)
    public void onPlayerQuit(PlayerQuitEvent event) {
        event.setQuitMessage(messages.sendQuitMessage(event.getPlayer()));
    }
}
