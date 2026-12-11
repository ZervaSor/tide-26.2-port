package com.li64.tide.registries.entities.renderers;

import com.li64.tide.Tide;
import com.li64.tide.registries.entities.models.FishModel;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Mob;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class FishRenderer<M extends FishModel> extends MobRenderer<Mob, FishRenderState, FishModel> {
    private final Identifier texLocation;
    private final double xTiltScale;
    private final float swimAnimSpeed;
    private final float swimAnimScale;
    private final boolean renderTranslucent;

    public FishRenderer(String key, M model, EntityRendererProvider.Context context) {
        super(context, model, model.shadowRadius());
        this.texLocation = Tide.resource("textures/entity/fish/" + key + ".png");
        this.xTiltScale = model.xTiltScale();
        this.swimAnimSpeed = model.swimAnimSpeed();
        this.swimAnimScale = model.swimAnimScale();
        this.renderTranslucent = model.renderTranslucent();
    }

    public @NotNull Identifier getTextureLocation() {
        return this.texLocation;
    }

    @Override
    public @NotNull Identifier getTextureLocation(@NotNull FishRenderState state) {
        return this.getTextureLocation();
    }

    @Override
    public @NotNull FishRenderState createRenderState() {
        return new FishRenderState();
    }

    @Override
    public void extractRenderState(@NotNull Mob fish, @NotNull FishRenderState state, float partialTick) {
        super.extractRenderState(fish, state, partialTick);
        state.inFluid = fish.isInWater() || fish.isInLava();
        state.isDisplay = state.ageInTicks == 0;
        if (state.inFluid || !flipInAir()) {
            float tilt = Mth.clamp((float) (fish.getDeltaMovement().y() * 1.5 * xTiltScale), -Mth.HALF_PI, Mth.HALF_PI);
            fish.setXRot(tilt);
            state.tiltXRot = Mth.lerp(partialTick, fish.xRotO, fish.getXRot());
        }
    }

    @Override
    protected void setupRotations(@NotNull FishRenderState state, @NotNull PoseStack poseStack, float bodyRot, float entityScale) {
        super.setupRotations(state, poseStack, bodyRot, entityScale);
        float f = swimAnimScale * 4.3f * Mth.sin(swimAnimSpeed * state.ageInTicks);
        poseStack.mulPose(Axis.YP.rotationDegrees(f));
        if (!state.inFluid && flipInAir()) {
            poseStack.translate(0.1f, 0.1f, -0.1f);
            poseStack.mulPose(Axis.ZP.rotationDegrees(90f));
        }
        else poseStack.mulPose(Axis.XP.rotation(state.tiltXRot));
    }

    private boolean flipInAir() {
        return model.flipInAir();
    }

    @Override
    protected int getModelTint(@NotNull FishRenderState state) {
        return model.tint();
    }

    @Override
    protected @Nullable RenderType getRenderType(@NotNull FishRenderState state, boolean isBodyVisible, boolean forceTransparent, boolean appearGlowing) {
        if (this.renderTranslucent && isBodyVisible) return RenderTypes.entityTranslucent(this.getTextureLocation(state));
        return super.getRenderType(state, isBodyVisible, forceTransparent, appearGlowing);
    }

    @Override
    protected int getBlockLightLevel(@NotNull Mob fish, @NotNull BlockPos pos) {
        return Math.max(super.getBlockLightLevel(fish, pos), model.brightnessOverride());
    }
}
