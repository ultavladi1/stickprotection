package com.opcraft.protectionsticks;

import org.bukkit.Color;
import org.bukkit.Location;
import org.bukkit.Particle;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.List;

/**
 * Periodically draws a particle grid outline of every nearby protected region,
 * but only to players who currently have the Protection Stick or Unprotection
 * Stick in either hand. The particles are player-specific (spawnParticle on the
 * Player object), so nobody else sees them.
 */
public class RegionVisualizer extends BukkitRunnable {

    private static final double RADIUS = 48.0;      // only show regions within this many blocks
    private static final int VERTICAL_RANGE = 8;      // how far up/down from the player to draw corner pillars
    private static final double STEP = 1.0;            // spacing between particles along each line

    private final ProtectionSticksPlugin plugin;

    public RegionVisualizer(ProtectionSticksPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public void run() {
        StickUtil stickUtil = plugin.getStickUtil();
        RegionManager regionManager = plugin.getRegionManager();

        for (Player player : plugin.getServer().getOnlinePlayers()) {
            String mainHand = stickUtil.getStickType(player.getInventory().getItemInMainHand());
            String offHand = stickUtil.getStickType(player.getInventory().getItemInOffHand());
            if (mainHand == null && offHand == null) {
                continue;
            }

            Location loc = player.getLocation();
            List<Region> nearby = regionManager.getRegionsNear(loc, RADIUS);
            for (Region region : nearby) {
                drawRegion(player, region, loc.getBlockY());
            }
        }
    }

    private void drawRegion(Player player, Region region, int playerY) {
        Particle.DustOptions dust = new Particle.DustOptions(Color.LIME, 1.0f);

        int minX = region.getMinX();
        int maxX = region.getMaxX();
        int minZ = region.getMinZ();
        int maxZ = region.getMaxZ();
        int minY = region.getMinY();
        int maxY = region.getMaxY();

        // Horizontal perimeter at (roughly) the player's current height.
        int y = Math.max(minY, Math.min(maxY, playerY));
        for (double x = minX; x <= maxX; x += STEP) {
            spawn(player, x, y, minZ, dust);
            spawn(player, x, y, maxZ, dust);
        }
        for (double z = minZ; z <= maxZ; z += STEP) {
            spawn(player, minX, y, z, dust);
            spawn(player, maxX, y, z, dust);
        }

        // Vertical corner pillars, limited to a range around the player so it isn't overwhelming
        // even though the region itself spans the whole world height.
        int lowY = Math.max(minY, playerY - VERTICAL_RANGE);
        int highY = Math.min(maxY, playerY + VERTICAL_RANGE);
        for (double cy = lowY; cy <= highY; cy += STEP) {
            spawn(player, minX, cy, minZ, dust);
            spawn(player, minX, cy, maxZ, dust);
            spawn(player, maxX, cy, minZ, dust);
            spawn(player, maxX, cy, maxZ, dust);
        }
    }

    private void spawn(Player player, double x, double y, double z, Particle.DustOptions dust) {
        player.spawnParticle(Particle.REDSTONE, x + 0.5, y + 0.5, z + 0.5, 1, 0, 0, 0, 0, dust);
    }
}
