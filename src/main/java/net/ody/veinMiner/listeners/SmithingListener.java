package net.ody.veinMiner.listeners;

import org.bukkit.NamespacedKey;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.SmithingInventory;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.plugin.java.JavaPlugin;

public class SmithingListener implements Listener {

    private final JavaPlugin plugin;

    public SmithingListener(JavaPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onClick(InventoryClickEvent event) {
        if (!(event.getView().getTopInventory() instanceof SmithingInventory)) {
            return;
        }

        if (event.getRawSlot()==3) {

            ItemStack tool= event.getView().getTopInventory().getItem(1);
            if (tool==null) return;

            NamespacedKey key= new NamespacedKey(plugin,"vein_pickaxe_id");
            if (! tool.getPersistentDataContainer().has(key)) return;

            event.setCancelled(true);

        }

    }
}