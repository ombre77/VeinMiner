package net.ody.veinMiner.listeners;

import net.kyori.adventure.text.Component;
import org.bukkit.NamespacedKey;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.PrepareAnvilEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.java.JavaPlugin;

public record AnvilListener(JavaPlugin plugin) implements Listener {

    @EventHandler
    public void onAnvil(PrepareAnvilEvent event) {
        ItemStack left = event.getInventory().getItem(0);
        ItemStack result = event.getResult();

        if (left == null || result == null) return;

        ItemMeta leftMeta = left.getItemMeta();
        ItemMeta resultMeta = result.getItemMeta();

        NamespacedKey key = new NamespacedKey(plugin, "vein_pickaxe_id");

        if (leftMeta == null || resultMeta == null) return;

        if (!leftMeta.getPersistentDataContainer().has(key, PersistentDataType.STRING)) {
            return;
        }

        Component leftName = leftMeta.hasDisplayName()
                ? leftMeta.displayName()
                : Component.empty();

        Component resultName = resultMeta.hasDisplayName()
                ? resultMeta.displayName()
                : Component.empty();

        assert leftName != null;
        boolean renamed = !leftName.equals(resultName);

        if (renamed) {
            if (leftMeta.hasDisplayName()) {
                resultMeta.displayName(leftMeta.displayName());
            } else {
                resultMeta.displayName(null);
            }
            result.setItemMeta(resultMeta);
            event.setResult(result);
        }

    }
}