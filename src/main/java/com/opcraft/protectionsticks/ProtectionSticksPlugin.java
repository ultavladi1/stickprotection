package com.opcraft.protectionsticks;

import org.bukkit.plugin.java.JavaPlugin;

public class ProtectionSticksPlugin extends JavaPlugin {

    private StickUtil stickUtil;
    private RegionManager regionManager;

    @Override
    public void onEnable() {
        stickUtil = new StickUtil(this);
        regionManager = new RegionManager(this);
        regionManager.load();

        getServer().getPluginManager().registerEvents(new SelectionListener(this), this);
        getServer().getPluginManager().registerEvents(new ProtectionListener(this), this);

        getCommand("protectionstick").setExecutor(new CommandHandler(this));
        getCommand("unprotectionstick").setExecutor(new CommandHandler(this));
        getCommand("listprotections").setExecutor(new CommandHandler(this));

        // Every 10 ticks (0.5s), show a particle grid of nearby regions to anyone holding a stick.
        new RegionVisualizer(this).runTaskTimer(this, 20L, 10L);

        getLogger().info("ProtectionSticks enabled with " + regionManager.getAll().size() + " protected area(s) loaded.");
    }

    @Override
    public void onDisable() {
        if (regionManager != null) {
            regionManager.save();
        }
    }

    public StickUtil getStickUtil() {
        return stickUtil;
    }

    public RegionManager getRegionManager() {
        return regionManager;
    }
}
