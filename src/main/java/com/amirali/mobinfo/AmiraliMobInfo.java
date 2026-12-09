
package com.amirali.mobinfo;

import com.amirali.mobinfo.modules.AutoTotem;
import meteordevelopment.meteorclient.addons.MeteorAddon;
import meteordevelopment.meteorclient.systems.modules.Category;
import meteordevelopment.meteorclient.systems.modules.Modules;

public class AmiraliMobInfo extends MeteorAddon {
    public static final Category CATEGORY = new Category("Amirali");

    @Override
    public void onInitialize() {
        Modules.get().add(new AutoTotem());
    }

    @Override
    public String getPackage() {
        return "com.amirali.mobinfo";
    }
}
