package net.ody.veinMiner.recipes.handler;

import net.ody.veinMiner.recipes.*;
import net.ody.veinMiner.recipes.VeinPickaxeRecipe;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.List;
import java.util.logging.Logger;

public class Register {

    private final JavaPlugin plugin;
    private final Logger logger;

    public Register(JavaPlugin plugin) {
        this.plugin = plugin;
        this.logger = plugin.getLogger();
    }

    public void registerAll() {

        List<CustomRecipe> recipes = List.of(
                new VeinPickaxeRecipe()
        );

        for (CustomRecipe recipe : recipes) {
            recipe.register(plugin);
        }

        logger.info("Recipes registered !");
    }
}