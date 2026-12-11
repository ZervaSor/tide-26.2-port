package com.li64.tide.registries.particles;

import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SingleQuadParticle;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.client.renderer.state.level.QuadParticleRenderState;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.ARGB;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import org.jetbrains.annotations.NotNull;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import com.mojang.math.Axis;

import java.util.function.BiConsumer;

public class MagicChain extends SingleQuadParticle {
    private static final float OFFSET = 1.0f;
    private static final float MOVE_DST = 2.0f;
    private static final float MOVE_SPEED = 6f;

    private final BiConsumer<Quaternionf, Camera> facingCameraFunc;

    protected MagicChain(ClientLevel level, double x, double y, double z, SpriteSet sprites, float quadSize, float rotation) {
        super(level, x, y, z, 0, 0, 0, sprites.first());
        this.lifetime = 18;
        this.hasPhysics = false;
        this.xd = 0;
        this.yd = 0;
        this.zd = 0;
        this.quadSize = quadSize;
        this.setSpriteFromAge(sprites);
        this.facingCameraFunc = (q, cam) -> q.set(cam.rotation()).mul(Axis.ZP.rotationDegrees(rotation));
    }

    @Override
    public void tick() {
        super.tick();
        float t = (float) this.age / this.lifetime;
        this.alpha = 1f - t;
    }

    @Override
    protected @NotNull Layer getLayer() {
        return Layer.TRANSLUCENT;
    }

    @Override
    public @NotNull FacingCameraMode getFacingCameraMode() {
        return (q, cam, f) -> facingCameraFunc.accept(q, cam);
    }

    /**
     * The chain slides out of the frozen mob: the visible part of the quad grows
     * downward from the top edge, with the texture revealed from its bottom up.
     */
    @Override
    protected void extractRotatedQuad(@NotNull QuadParticleRenderState state, @NotNull Quaternionf rotation,
                                      float x, float y, float z, float partialTicks) {
        float size = this.getQuadSize(partialTicks);
        float moveT = Mth.clamp(((float) this.age + partialTicks) * MOVE_SPEED / this.lifetime, 0f, 1.0f);
        float halfHeight = MOVE_DST * moveT / 2f;
        if (halfHeight <= 0.001f) return;
        float centerY = 1f + OFFSET - halfHeight;
        Vector3f offset = new Vector3f(0f, centerY * size, 0f).rotate(rotation);
        state.add(this.getLayer(),
                x + offset.x, y + offset.y, z + offset.z,
                rotation.x, rotation.y, rotation.z, rotation.w,
                size * halfHeight,
                this.getU0(), this.getU1(),
                Mth.lerp(moveT, this.getV1(), this.getV0()), this.getV1(),
                ARGB.colorFromFloat(this.alpha, this.rCol, this.gCol, this.bCol),
                this.getLightCoords(partialTicks));
    }

    public record Provider(SpriteSet sprites) implements ParticleProvider<SimpleParticleType> {
        @Override
        public Particle createParticle(@NotNull SimpleParticleType type, @NotNull ClientLevel level,
                                       double x, double y, double z, double vx, double vy, double vz, @NotNull RandomSource random) {
            return new MagicChain(level, x, y, z, sprites,
                    1.0f + random.nextFloat() * 0.6f,
                    (random.nextFloat() - 0.5f) * 200f);
        }
    }
}
