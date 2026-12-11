package com.li64.tide.registries;

import com.li64.tide.Tide;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.EquipmentAssets;

import java.util.EnumMap;
import java.util.Map;

public class TideArmorMaterials {
    public static final TagKey<Item> REPAIRS_DRAGONFIN_ARMOR = TagKey.create(Registries.ITEM, Tide.resource("repairs_dragonfin_armor"));
    public static final ResourceKey<EquipmentAsset> DRAGONFIN_ASSET = ResourceKey.create(EquipmentAssets.ROOT_ID, Tide.resource("dragonfin"));

    public static final ArmorMaterial DRAGONFIN = new ArmorMaterial(37, new EnumMap<>(Map.of(
            ArmorType.BOOTS, 5,
            ArmorType.LEGGINGS, 6,
            ArmorType.CHESTPLATE, 8,
            ArmorType.HELMET, 3,
            ArmorType.BODY, 11
    )), 12, SoundEvents.ARMOR_EQUIP_NETHERITE, 3.0f, 0.1f, REPAIRS_DRAGONFIN_ARMOR, DRAGONFIN_ASSET);

    public static void init() {}
}
