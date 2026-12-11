package com.li64.tide.client;

import com.li64.tide.compat.CompatHelper;
import com.li64.tide.data.fishing.DisplayData;
import com.li64.tide.registries.blocks.FishDisplayBlock;
import com.li64.tide.registries.blocks.entities.FishDisplayBlockEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.util.ProblemReporter;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.level.storage.TagValueInput;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import org.jetbrains.annotations.NotNull;

public class FishDisplayRenderer implements BlockEntityRenderer<FishDisplayBlockEntity, FishDisplayRenderer.State> {
    private final EntityRenderDispatcher entityRenderer;

    public FishDisplayRenderer(BlockEntityRendererProvider.Context context) {
        this.entityRenderer = context.entityRenderer();
    }

    public static class State extends BlockEntityRenderState {
        public @Nullable DisplayData displayData;
        public Direction facing = Direction.NORTH;
        public float scale = 1f;
        public @Nullable EntityRenderState entity;
    }

    @Override
    public @NotNull State createRenderState() {
        return new State();
    }

    @Override
    public void extractRenderState(@NotNull FishDisplayBlockEntity display, @NotNull State state, float partialTicks,
                                   @NotNull Vec3 cameraPosition, ModelFeatureRenderer.@Nullable CrumblingOverlay breakProgress) {
        BlockEntityRenderer.super.extractRenderState(display, state, partialTicks, cameraPosition, breakProgress);
        state.entity = null;
        state.displayData = null;
        if (display.isEmpty()) return;
        DisplayData displayData = display.getDisplayData();
        EntityType<?> entityType = displayData.entityType();
        if (entityType == null) return;
        state.displayData = displayData;
        state.facing = display.getBlockState().getValue(FishDisplayBlock.FACING);

        Entity entity = display.getRenderedEntity();
        if ((entity == null || entity.getType() != entityType) && Minecraft.getInstance().level != null) {
            entity = entityType.create(Minecraft.getInstance().level, EntitySpawnReason.LOAD);
            if (entity != null) {
                Entity loaded = entity;
                displayData.nbt().ifPresent(tag -> loaded.load(TagValueInput.create(
                        ProblemReporter.DISCARDING, loaded.registryAccess(), tag)));
                if (CompatHelper.isHybridAquaticLoaded()) CompatHelper.hybridAquaticApplyVariant(entity, display.getDisplayStack());
                entity.xRotO = entity.getXRot();
                entity.yRotO = entity.getYRot();
            }
            display.setRenderedEntity(entity);
        }
        if (entity == null) return;

        state.scale = Mth.sqrt((float) (display.getFishLength() / display.getBaseLength()));
        state.entity = this.entityRenderer.extractEntity(entity, 0f);
        state.entity.lightCoords = state.lightCoords;
    }

    @Override
    public void submit(@NotNull State state, @NotNull PoseStack poseStack, @NotNull SubmitNodeCollector collector, @NotNull CameraRenderState camera) {
        if (state.entity == null || state.displayData == null) return;
        DisplayData displayData = state.displayData;
        poseStack.pushPose();

        poseStack.translate(0.5f, 0.5f, 0.5f); // center rotation
        poseStack.mulPose(Axis.YP.rotationDegrees(-state.facing.toYRot() + 90)); // rotate based on facing direction
        poseStack.translate(0.5f, 0.0f, 0.0f); // move towards display

        // apply translations
        poseStack.translate(-displayData.z(), displayData.y(), displayData.x());
        // apply rotations
        poseStack.mulPose(Axis.ZP.rotationDegrees(displayData.roll() + 90f));
        poseStack.mulPose(Axis.XP.rotationDegrees(displayData.pitch()));
        poseStack.mulPose(Axis.YP.rotationDegrees(displayData.yaw()));

        poseStack.scale(state.scale, state.scale, state.scale);
        this.entityRenderer.submit(state.entity, camera, 0.0, 0.0, 0.0, poseStack, collector);

        poseStack.popPose();
    }
}
