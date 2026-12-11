package com.li64.tide.client;

import com.li64.tide.Tide;
import com.li64.tide.registries.items.FishSatchelItem;
import com.li64.tide.data.item.TideItemData;
import com.mojang.serialization.MapCodec;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.item.properties.conditional.ConditionalItemModelProperties;
import net.minecraft.client.renderer.item.properties.conditional.ConditionalItemModelProperty;
import net.minecraft.client.renderer.item.properties.numeric.RangeSelectItemModelProperties;
import net.minecraft.client.renderer.item.properties.numeric.RangeSelectItemModelProperty;
import net.minecraft.world.entity.ItemOwner;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.FishingRodItem;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;

/**
 * Item model properties used by Tide's item model definitions (assets/tide/items).
 * The bow's pull and pulling use vanilla's minecraft:use_duration and minecraft:using_item.
 */
public class TideItemModelProperties {
    /** tide:fishing_rod/cast - true while the holder's hook is out (works for Tide's rods too). */
    public record Cast() implements ConditionalItemModelProperty {
        public static final MapCodec<Cast> MAP_CODEC = MapCodec.unit(new Cast());

        @Override
        public boolean get(ItemStack stack, @Nullable ClientLevel level, @Nullable LivingEntity owner, int seed, ItemDisplayContext context) {
            if (!(owner instanceof Player player) || player.fishing == null) return false;
            boolean main = player.getMainHandItem() == stack;
            boolean off = player.getOffhandItem() == stack;
            if (player.getMainHandItem().getItem() instanceof FishingRodItem) off = false;
            return main || off;
        }

        @Override
        public MapCodec<Cast> type() {
            return MAP_CODEC;
        }
    }

    /** tide:satchel_state - 0 closed, 0.3 open and empty, 0.6 one fish, 1 more fish. */
    public record SatchelState() implements RangeSelectItemModelProperty {
        public static final MapCodec<SatchelState> MAP_CODEC = MapCodec.unit(new SatchelState());

        @Override
        public float get(ItemStack stack, @Nullable ClientLevel level, @Nullable ItemOwner owner, int seed) {
            boolean isOpen = TideItemData.FISH_SATCHEL_OPENED.getOrDefault(stack, false);
            if (!isOpen) return 0f;
            int fishCount = FishSatchelItem.getFishCount(stack);
            if (fishCount > 0) return fishCount > 1 ? 1f : 0.6f;
            return 0.3f;
        }

        @Override
        public MapCodec<SatchelState> type() {
            return MAP_CODEC;
        }
    }

    public static void registerAll() {
        ConditionalItemModelProperties.ID_MAPPER.put(Tide.resource("fishing_rod/cast"), Cast.MAP_CODEC);
        RangeSelectItemModelProperties.ID_MAPPER.put(Tide.resource("satchel_state"), SatchelState.MAP_CODEC);
    }
}
