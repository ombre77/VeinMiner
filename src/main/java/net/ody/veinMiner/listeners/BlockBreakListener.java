package net.ody.veinMiner.listeners;

import net.ody.veinMiner.customs.OreList;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.Sound;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.*;

public class BlockBreakListener implements Listener {

    private final JavaPlugin plugin;

    public BlockBreakListener(JavaPlugin plugin) {
        this.plugin = plugin;
    }

    public static List<Block> getAdjacentBlocks(Block block) {
        return List.of(
                block.getRelative(BlockFace.NORTH),
                block.getRelative(BlockFace.SOUTH),
                block.getRelative(BlockFace.EAST),
                block.getRelative(BlockFace.WEST),
                block.getRelative(BlockFace.UP),
                block.getRelative(BlockFace.DOWN)
        );
    }

    public static Set<Block> findVein(Block start, int maxBlocks) {
        Material material= start.getType();

        Set<Block> visited = new HashSet<>();
        visited.add(start);
        Queue<Block> queue = new ArrayDeque<>();
        queue.add(start);

        while (!queue.isEmpty() && !(visited.size() >=maxBlocks)) {
            Block current = queue.poll();
            List<Block> neighbours = getAdjacentBlocks(current);
            for (Block neighbour: neighbours) {
                if (!(neighbour.getType() == material)) continue;
                if (visited.contains(neighbour)) continue;
                visited.add(neighbour);
                queue.add(neighbour);
            }
        }

        return visited;
    }

    @EventHandler
    public void onBreak(BlockBreakEvent event) {

        var player = event.getPlayer();
        var block = event.getBlock();
        var item = player.getInventory().getItemInMainHand();

        NamespacedKey key = new NamespacedKey(plugin,"vein_pickaxe_id");
        if (!item.getPersistentDataContainer().has(key)) return;

        if (!OreList.ORES.contains(block.getType())) return;

        Set<Block> vein = findVein(block, 64);
        Location dropLoc = block.getLocation();

        for (Block b : vein) {
            if (b.equals(block)) continue;
            Collection<ItemStack> drops = b.getDrops(item);
            b.setType(Material.AIR);

            for (ItemStack drop : drops) {
                b.getWorld().dropItemNaturally(dropLoc, drop);
            }
            player.playSound( player.getLocation(),Sound.BLOCK_STONE_BREAK,1f,1f);
            player.giveExp(5);
        }

    }
}