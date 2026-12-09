package com.amirali.mobinfo.modules;

import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.player.FindItemResult;
import meteordevelopment.meteorclient.utils.player.InvUtils;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.world.item.Items;

/**
 * Keeps a Totem of Undying in the offhand.
 * Checks on every client tick (no configurable delay) and uses Meteor's
 * inventory move helper to swap the totem into the offhand.
 */
public class AutoTotem extends Module {
    public AutoTotem() {
        super(com.amirali.mobinfo.AmiraliMobInfo.CATEGORY,
            "auto-totem",
            "Immediately moves a Totem of Undying into your offhand when it is missing.");
    }

    @EventHandler
    private void onTick(TickEvent.Pre event) {
        if (mc.player == null || mc.level == null) return;

        // Already protected; do nothing.
        if (mc.player.getOffhandItem().is(Items.TOTEM_OF_UNDYING)) return;

        // Keep this safety check: moving inventory slots while an item is on the
        // cursor can disrupt a manual drag operation. It is not a timed cooldown.
        if (!mc.player.containerMenu.getCarried().isEmpty()) return;

        // Scan and request the offhand move on the first eligible client tick.
        // No timer, sleep, scheduled task, or configurable delay is used.
        FindItemResult totem = InvUtils.find(Items.TOTEM_OF_UNDYING);
        if (!totem.found()) return;

        // Meteor's move action swaps the selected inventory slot with the offhand.
        InvUtils.move().from(totem.slot()).toOffhand();
    }
}
