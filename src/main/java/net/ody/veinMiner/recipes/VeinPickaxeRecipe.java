package net.ody.veinMiner.recipes;

import net.ody.veinMiner.items.VeinMinerPickaxe;
import net.ody.veinMiner.recipes.handler.CustomRecipe;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.ShapedRecipe;
import org.bukkit.plugin.java.JavaPlugin;


public class VeinPickaxeRecipe implements CustomRecipe {

    @Override
    public void register(JavaPlugin plugin) {
        ItemStack result = new VeinMinerPickaxe(plugin).create();

        NamespacedKey key = new NamespacedKey(plugin, "veinminer_pickaxe");

        ShapedRecipe recipe = new ShapedRecipe(key, result);

        recipe.shape(
                "SGS",
                "GPG",
                "DGD"
        );

        recipe.setIngredient('D', Material.DIAMOND);
        recipe.setIngredient('S', Material.DEEPSLATE);
        recipe.setIngredient('G', Material.GOLD_INGOT);
        recipe.setIngredient('P', Material.DIAMOND_PICKAXE);

        Bukkit.addRecipe(recipe);
    }
}
