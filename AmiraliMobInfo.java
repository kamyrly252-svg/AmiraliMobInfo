package com.amirali.mobinfo;

import com.amirali.mobinfo.modules.NearbyMobInfo;
import com.amirali.mobinfo.modules.AutoTotem;
import meteordevelopment.meteorclient.MeteorAddon;
import meteordevelopment.meteorclient.systems.modules.Category;
import meteordevelopment.meteorclient.systems.modules.Modules;
import meteordevelopment.meteorclient.systems.modules.Categories;

public class AmiraliMobInfo extends MeteorAddon {
    public static final Category CATEGORY = new Category("Amirali");

    @Override
    public void onInitialize() {
        Categories.registerCategory(CATEGORY);
        Modules.get().add(new NearbyMobInfo());
        Modules.get().add(new AutoTotem());
    }

    @Override
    public String getName() {
        return "Amirali Mob Info";
    }

    @Override
    public String getPackage() {
        return "com.amirali.mobinfo";
    }
}
