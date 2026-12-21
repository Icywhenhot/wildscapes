package com.wildscapes.particle.client;

import org.joml.Quaternionf;
import org.joml.Vector3f;

import com.mojang.blaze3d.vertex.VertexConsumer;
import com.wildscapes.particle.SoulTrailOptions;
import com.wildscapes.particle.WildscapesParticles;

import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.client.particle.TextureSheetParticle;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;

public class SoulTrailParticle extends TextureSheetParticle {
    private static final int RISE = 10;

    private final SpriteSet sprites;
    private final Vec3 from;
    private final Vec3 peak;
    private final Vec3 to;
    private final Vec3 sway;
    private final Vec3 twist;
    private final float waves;
    private final float phase;
    private double nextGlint = 0.15 + random.nextDouble() * 0.3;
    private Vec3 heading = new Vec3(0.0, 1.0, 0.0);

    protected SoulTrailParticle(ClientLevel level, double x, double y, double z, SoulTrailOptions options, SpriteSet sprites) {
        super(level, x, y, z);
        this.sprites = sprites;
        this.from = new Vec3(x, y, z);
        double angle = random.nextDouble() * Mth.TWO_PI;
        double radius = 0.55 + random.nextDouble() * 0.85;
        this.peak = from.add(Math.cos(angle) * radius, 0.4 + random.nextDouble() * 1.3, Math.sin(angle) * radius);
        this.to = options.target();
        this.lifetime = Math.max(RISE + 5, options.duration());
        this.hasPhysics = false;
        this.gravity = 0.0F;
        this.quadSize *= 1.4F + random.nextFloat() * 0.4F;
        this.waves = 1.5F + random.nextFloat() * 1.5F;
        this.phase = random.nextFloat() * Mth.TWO_PI;

        Vec3 dir = to.subtract(peak).normalize();
        Vec3 side = dir.cross(new Vec3(0.0, 1.0, 0.0));
        side = side.lengthSqr() < 1.0E-4 ? new Vec3(1.0, 0.0, 0.0) : side.normalize();
        Vec3 lift = side.cross(dir).normalize();
        double spin = random.nextDouble() * Math.PI;
        double amp = 0.5 + random.nextDouble() * 0.4;
        this.sway = side.scale(Math.cos(spin) * amp).add(lift.scale(Math.sin(spin) * amp));
        this.twist = dir.cross(sway);
        setSprite(sprites.get(0, 4));
    }

    @Override
    public ParticleRenderType getRenderType() {
        return ParticleRenderType.PARTICLE_SHEET_TRANSLUCENT;
    }

    @Override
    protected int getLightColor(float partialTick) {
        return 0xF000F0;
    }

    private Vec3 at(float age) {
        if (age <= RISE) {
            float t = age / RISE;
            return from.lerp(peak, 1.0 - Math.pow(1.0 - t, 3));
        }
        float t = Math.min(1.0F, (age - RISE) / (lifetime - RISE));
        float eased = t * t * (3.0F - 2.0F * t);
        double angle = t * Mth.TWO_PI * waves + phase;
        double envelope = Math.sin(t * Math.PI);
        double arc = Math.min(3.0, peak.distanceTo(to) * 0.16);
        return peak.lerp(to, eased)
                .add(0, arc * envelope * envelope, 0)
                .add(sway.scale(Math.cos(angle) * envelope))
                .add(twist.scale(Math.sin(angle) * envelope));
    }

    @Override
    public void tick() {
        xo = x;
        yo = y;
        zo = z;
        if (age++ >= lifetime) {
            remove();
            return;
        }
        Vec3 p = at(age);
        leaveGlints(p);
        Vec3 next = at(age + 1);
        Vec3 step = next.subtract(p);
        if (step.lengthSqr() > 1.0E-6) {
            heading = step.normalize();
        }
        setPos(p.x, p.y, p.z);
        setSprite(sprites.get((age / 3) % 5, 4));
        float t = (float) age / lifetime;
        alpha = t > 0.9F ? (1.0F - t) / 0.1F : 1.0F;
    }

    private void leaveGlints(Vec3 end) {
        Vec3 start = new Vec3(xo, yo, zo);
        double distance = start.distanceTo(end);
        while (nextGlint < distance) {
            Vec3 pos = start.lerp(end, nextGlint / distance);
            level.addParticle(WildscapesParticles.SOUL_GLINT.get(), pos.x, pos.y, pos.z,
                    random.triangle(0, 0.014), random.triangle(0.004, 0.01), random.triangle(0, 0.014));
            nextGlint += Math.max(distance * 0.5, 0.45 + random.nextDouble() * 0.25);
        }
        nextGlint -= distance;
    }

    @Override
    public void render(VertexConsumer buffer, Camera camera, float partialTicks) {
        float tilt = Mth.clamp((age + partialTicks - RISE + 2.0F) / 6.0F, 0.0F, 1.0F);
        float angle = 0.0F;
        if (tilt > 0.0F) {
            Vector3f local = new Vector3f((float) heading.x, (float) heading.y, (float) heading.z)
                    .rotate(new Quaternionf(camera.rotation()).conjugate());
            angle = (float) Mth.atan2(-local.x, local.y) * tilt;
        }
        oRoll = angle;
        roll = angle;
        super.render(buffer, camera, partialTicks);
    }

    public static class Provider implements ParticleProvider<SoulTrailOptions> {
        private final SpriteSet sprites;

        public Provider(SpriteSet sprites) {
            this.sprites = sprites;
        }

        @Override
        public Particle createParticle(SoulTrailOptions options, ClientLevel level, double x, double y, double z,
                double xd, double yd, double zd) {
            return new SoulTrailParticle(level, x, y, z, options, sprites);
        }
    }
}
