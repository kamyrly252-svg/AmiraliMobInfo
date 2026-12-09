package com.amirali.mobinfo.modules;

import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.DoubleSetting;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.network.chat.Component;

public class NearbyMobInfo extends Module {
    private final SettingGroup sgGeneral = settings.getDefaultGroup();

    private final Setting<Double> range = sgGeneral.add(new DoubleSetting.Builder()
        .name("range")
        .description("Maximum distance for the informational readout.")
        .defaultValue(32)
        .min(4)
        .max(128)
        .sliderMax(128)
        .build()
    );

    private final Setting<Boolean> showHealth = sgGeneral.add(new BoolSetting.Builder()
        .name("show-health")
        .description("Show the nearest mob's current health.")
        .defaultValue(true)
        .build()
    );

    private final Setting<Boolean> showDistance = sgGeneral.add(new BoolSetting.Builder()
        .name("show-distance")
        .description("Show the nearest mob's distance.")
        .defaultValue(true)
        .build()
    );

    private final Setting<Integer> updateTicks = sgGeneral.add(new IntSetting.Builder()
        .name("update-ticks")
        .description("How often the action-bar information refreshes (20 ticks = about 1 second).")
        .defaultValue(10)
        .min(2)
        .max(40)
        .sliderMax(40)
        .build()
    );

    private int ticks;

    public NearbyMobInfo() {
        super(com.amirali.mobinfo.AmiraliMobInfo.CATEGORY, "nearby-mob-info", "Displays information about the closest non-player mob. It does not attack or control entities.");
    }

    @Override
    public void onActivate() {
        ticks = 0;
    }

    @EventHandler
    private void onTick(TickEvent.Pre event) {
        if (mc.player == null || mc.level == null) return;
        if (++ticks < updateTicks.get()) return;
        ticks = 0;

        LivingEntity nearest = null;
        double nearestDistance = range.get() * range.get();

        for (Entity entity : mc.level.entitiesForRendering()) {
            if (!(entity instanceof LivingEntity living) || entity instanceof Player || !living.isAlive()) continue;
            double distance = mc.player.distanceToSqr(living);
            if (distance <= nearestDistance) {
                nearestDistance = distance;
                nearest = living;
            }
        }

        if (nearest == null) {
            mc.player.displayClientMessage(Component.literal("Mob Info: no nearby mobs"), true);
            return;
        }

        StringBuilder line = new StringBuilder("Mob: ").append(nearest.getName().getString());
        if (showHealth.get()) {
            line.append(" | HP: ").append(String.format(java.util.Locale.ROOT, "%.1f", nearest.getHealth()));
            line.append("/").append(String.format(java.util.Locale.ROOT, "%.1f", nearest.getMaxHealth()));
        }
        if (showDistance.get()) {
            line.append(" | Distance: ").append(String.format(java.util.Locale.ROOT, "%.1f", Math.sqrt(nearestDistance)));
        }
        mc.player.displayClientMessage(Component.literal(line.toString()), true);
    }
}
