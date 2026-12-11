package com.li64.tide.registries.items;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;

public class SwordfishItem extends Item {
    public SwordfishItem(ToolMaterial material, int damageMod, float speedMod, Properties properties) {
        super(properties.sword(material, damageMod, speedMod));
    }
}
