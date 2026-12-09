
package com.amirali.mobinfo.modules;

import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.player.FindItemResult;
import meteordevelopment.meteorclient.utils.player.InvUtils;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.world.item.Items;

public class AutoTotem extends Module {
    public AutoTotem() {
        super(com.amirali.mobinfo.AmiraliMobInfo.CATEGORY,
            "auto-totem",
            "Moves a Totem of Undying into your offhand when missing.");
    }

    @EventHandler
    private void onTick(TickEvent.Pre event) {
        if (mc.player == null || mc.level == null) return;

        if (mc.player.getOffhandItem().is(Items.TOTEM_OF_UNDYING)) return;
        if (!mc.player.containerMenu.getCarried().isEmpty()) return;

        FindItemResult totem = InvUtils.find(Items.TOTEM_OF_UNDYING);
        if (!totem.found()) return;

        InvUtils.move().from(totem.slot()).toOffhand();
    }
}
