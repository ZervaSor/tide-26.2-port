package com.li64.tide.registries.entities.renderers;

import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;

/** Render state shared by all of Tide's fish. */
public class FishRenderState extends LivingEntityRenderState {
    /** True when the fish is in water or lava (it flops on its side otherwise). */
    public boolean inFluid = true;
    /** Interpolated pitch from vertical movement. */
    public float tiltXRot;
    /** True when drawn on a fish display rather than in the world (no animation offsets). */
    public boolean isDisplay;
}
