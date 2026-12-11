package com.li64.tide.client;

import com.li64.tide.Tide;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.client.renderer.RenderPipelines;

public final class TidePipelines {
    /** GUI pipeline that fills a texture's opaque pixels with the vertex colour. */
    public static final RenderPipeline GUI_FLAT_COLOR = RenderPipelines.register(
            RenderPipeline.builder(RenderPipelines.GUI_TEXTURED_SNIPPET)
                    .withLocation(Tide.resource("pipeline/gui_flat_color"))
                    .withFragmentShader(Tide.resource("core/flat_color"))
                    .build());

    private TidePipelines() {}

    public static void init() {}
}
