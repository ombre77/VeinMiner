package net.ody.veinMiner.items;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.List;

public class VeinMinerPickaxe {
    private final JavaPlugin plugin;

    public VeinMinerPickaxe(JavaPlugin plugin) {
        this.plugin = plugin;
    }

    public ItemStack create() {
        ItemStack item = new ItemStack(Material.DIAMOND_PICKAXE);
        ItemMeta meta = item.getItemMeta();

        // Name (Adventure Component API)
        meta.displayName(Component.text("Vein Pickaxe", NamedTextColor.RED));

        // Lore (Component list)
        meta.lore(List.of(
                Component.text("Can't be netherite upgraded",NamedTextColor.RED),
                Component.text("Can't be renamed",NamedTextColor.RED),
                Component.text("Can be enchanted",NamedTextColor.GREEN)
        ));

        // PDC
        meta.getPersistentDataContainer().set(
                new NamespacedKey(plugin, "veinminer"),
                PersistentDataType.BYTE,
                (byte) 1
        );

        item.setItemMeta(meta);
        return item;
    }
}
