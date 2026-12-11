package com.li64.tide.mixin;

import com.li64.tide.Tide;
import com.li64.tide.registries.items.TideFishingRodItem;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.references.ItemIds;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.function.Function;

/** Replaces the vanilla fishing rod with Tide's rod (when enabled in the config). */
@Mixin(Items.class)
public abstract class ItemsMixin {
    @Inject(method = "registerItem(Lnet/minecraft/resources/ResourceKey;Ljava/util/function/Function;Lnet/minecraft/world/item/Item$Properties;)Lnet/minecraft/world/item/Item;",
            at = @At("HEAD"), cancellable = true)
    private static void tide$replaceFishingRod(ResourceKey<Item> id, Function<Item.Properties, Item> factory,
                                               Item.Properties properties, CallbackInfoReturnable<Item> cir) {
        if (id != ItemIds.FISHING_ROD) return;
        if (Tide.SERVER_CONFIG == null) Tide.setupConfigs();
        if (!Tide.SERVER_CONFIG.general.overrideVanillaRod) return;
        Item item = new TideFishingRodItem(1, 32, properties.setId(id));
        cir.setReturnValue(Registry.register(BuiltInRegistries.ITEM, id, item));
    }
}
