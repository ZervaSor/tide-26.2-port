package com.li64.tide.registries.entities.misc.fishing;

import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.world.phys.Vec3;

public class TideFishingHookRenderState extends EntityRenderState {
    public boolean hasOwner;
    public float initialYaw;
    public Identifier hookTexture;
    public Identifier bobberTexture;
    public boolean renderBobberItem;
    public final ItemStackRenderState bobberItem = new ItemStackRenderState();
    public Vec3 lineOriginOffset = Vec3.ZERO;
    public int lineColor = 0xFF000000;
}
