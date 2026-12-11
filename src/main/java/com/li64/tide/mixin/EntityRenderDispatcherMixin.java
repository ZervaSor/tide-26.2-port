package com.li64.tide.mixin;


//? if !forge {
//?}

import com.li64.tide.data.FreezableMob;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

/** Frozen mobs (Enchanted Pocket Watch) are drawn without tick interpolation so they stay perfectly still. */
@Mixin(EntityRenderer.class)
public class EntityRenderDispatcherMixin {
    @ModifyVariable(method = "createRenderState(Lnet/minecraft/world/entity/Entity;F)Lnet/minecraft/client/renderer/entity/state/EntityRenderState;",
            at = @At("HEAD"), argsOnly = true)
    private float tide$freezePartialTick(float partialTicks, Entity entity) {
        if (entity instanceof FreezableMob freezable && freezable.tide$isFrozen()
                && !(entity instanceof Mob mob && mob.isDeadOrDying())) return 0f;
        return partialTicks;
    }
}
