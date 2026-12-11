package com.li64.tide.mixin;

import net.minecraft.util.context.ContextKeySet;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

import java.util.function.Consumer;

@Mixin(LootContextParamSets.class)
public class LootContextParamSetsMixin {
    // Allows fishing loot tables to read the block state (used for fishing mediums like lava/void)
    @ModifyVariable(at = @At("HEAD"), method = "register", argsOnly = true)
    private static Consumer<ContextKeySet.Builder> tide$addBlockState(Consumer<ContextKeySet.Builder> consumer, String name) {
        if (!name.equals("fishing")) return consumer;
        return builder -> builder.required(LootContextParams.ORIGIN)
                .required(LootContextParams.TOOL)
                .optional(LootContextParams.THIS_ENTITY)
                .optional(LootContextParams.BLOCK_STATE);
    }
}
