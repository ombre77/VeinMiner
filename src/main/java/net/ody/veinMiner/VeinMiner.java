package net.ody.veinMiner;

import net.ody.veinMiner.listeners.ListenerHandler;
import net.ody.veinMiner.recipes.handler.Register;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.logging.Logger;

public final class VeinMiner extends JavaPlugin {

    public Logger Logger = getLogger();

    @Override
    public void onEnable() {
        new Register(this).registerAll();

        new ListenerHandler(this).registerAll();

        Logger.info("VeinMiner plugin enabled!");
    }

    @Override
    public void onDisable() {
        Logger.info("VeinMiner plugin disabled!");
    }
}
