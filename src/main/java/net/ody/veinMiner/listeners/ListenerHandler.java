package net.ody.veinMiner.listeners;

import org.bukkit.event.Listener;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.List;

public class ListenerHandler {
    private final JavaPlugin plugin;

    public ListenerHandler(JavaPlugin plugin) {
        this.plugin = plugin;
    }

    public void registerAll() {

        List<Listener> listeners = List.of(
                new AnvilListener(plugin),
                new SmithingListener(plugin),
                new BlockBreakListener(plugin)
        );

        for (Listener listener : listeners) {
            plugin.getServer().getPluginManager().registerEvents(listener, plugin);
        }

        plugin.getLogger().info("Registered " + listeners.size() + " listeners.");
    }
}
