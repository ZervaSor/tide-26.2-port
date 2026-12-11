package com.li64.tide.registries.entities.misc;

import com.li64.tide.registries.entities.misc.fishing.StarArrowModel;
import com.li64.tide.Tide;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.util.LightCoordsUtil;
import org.jetbrains.annotations.NotNull;

public class StarArrowRenderer extends EntityRenderer<StarArrow, StarArrowRenderer.State> {
    public static final Identifier STAR_ARROW_LOCATION = Tide.resource("textures/entity/projectiles/star_arrow.png");

    private final StarArrowModel model;

    public StarArrowRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.model = new StarArrowModel(context.bakeLayer(StarArrowModel.MODEL_LOCATION));
    }

    public static class State extends EntityRenderState {
        public float yRot;
        public float xRot;
    }

    @Override
    public @NotNull State createRenderState() {
        return new State();
    }

    @Override
    public void extractRenderState(@NotNull StarArrow entity, @NotNull State state, float partialTick) {
        super.extractRenderState(entity, state, partialTick);
        state.yRot = entity.getYRot(partialTick);
        state.xRot = entity.getXRot(partialTick);
    }

    @Override
    protected int getBlockLightLevel(@NotNull StarArrow entity, @NotNull BlockPos pos) {
        return 15;
    }

    @Override
    public void submit(@NotNull State state, @NotNull PoseStack poseStack, @NotNull SubmitNodeCollector collector, @NotNull CameraRenderState camera) {
        super.submit(state, poseStack, collector, camera);
        poseStack.pushPose();
        poseStack.translate(0, 0.25, 0);
        poseStack.mulPose(Axis.YP.rotationDegrees(state.yRot - 90f));
        poseStack.mulPose(Axis.ZP.rotationDegrees(state.xRot));
        poseStack.scale(1, -1, 1);
        poseStack.translate(0, -1.28, 0);
        collector.submitModelPart(model.root, poseStack, RenderTypes.entityCutout(STAR_ARROW_LOCATION),
                LightCoordsUtil.FULL_BRIGHT, OverlayTexture.NO_OVERLAY, null);
        poseStack.popPose();
    }
}
