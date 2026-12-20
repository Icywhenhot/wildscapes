package com.wildscapes.particle.client;

import com.wildscapes.particle.WildscapesParticles;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SingleQuadParticle;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;

public class SoulVaporParticle extends SingleQuadParticle {
    private final float phase = random.nextFloat() * Mth.TWO_PI;
    private final float spin = random.nextBoolean() ? 0.025F : -0.025F;
    private final SpriteSet sprites;
    private final boolean spark;
    private final float size;
    private int nextSpark;

    private SoulVaporParticle(ClientLevel level, double x, double y, double z, SpriteSet sprites, boolean spark) {
        super(level, x, y, z, sprites.get(0, 1));
        this.sprites = sprites;
        this.spark = spark;
        hasPhysics = false;
        roll = oRoll = (random.nextFloat() - 0.5F) * 0.7F;
        if (spark) {
            lifetime = 10 + random.nextInt(8);
            size = 0.035F + random.nextFloat() * 0.04F;
            quadSize = 0;
            friction = 0.91F;
            gCol = 0.55F + random.nextFloat() * 0.3F;
            bCol = 0.9F;
        } else {
            lifetime = 32 + random.nextInt(24);
            yd = 0.05 + random.nextDouble() * 0.025;
            friction = 0.995F;
            size = 0.32F + random.nextFloat() * 0.15F;
            quadSize = size;
            nextSpark = 3 + random.nextInt(4);
        }
    }

    @Override
    public void tick() {
        oRoll = roll;
        if (spark) {
            super.tick();
            float t = Math.min(1, (float) age / lifetime);
            float flash = (float) Math.sin(Math.PI * Math.sqrt(t));
            quadSize = size * flash;
            alpha = flash;
            roll += spin * 3;
            return;
        }

        double angle = phase + age * 0.18;
        xd = Math.cos(angle) * 0.021;
        zd = Math.sin(angle) * 0.021;
        roll += spin * (float) Math.sin(angle);
        super.tick();
        setSpriteFromAge(sprites);
        if (age == nextSpark && age < lifetime) {
            double direction = random.nextDouble() * Mth.TWO_PI;
            double dx = Math.cos(direction);
            double dz = Math.sin(direction);
            double offset = size * (0.2 + random.nextDouble() * 0.45);
            level.addParticle(WildscapesParticles.SOUL_GLINT, xo + dx * offset, yo - 0.06, zo + dz * offset,
                    dx * 0.012, 0.004, dz * 0.012);
            nextSpark += 4 + random.nextInt(4);
        }
    }

    @Override
    protected float getU0() {
        return spin < 0 ? super.getU1() : super.getU0();
    }

    @Override
    protected float getU1() {
        return spin < 0 ? super.getU0() : super.getU1();
    }

    @Override
    public int getLightCoords(float partialTick) {
        return 0xF000F0;
    }

    @Override
    public Layer getLayer() {
        return Layer.TRANSLUCENT;
    }

    public record Provider(SpriteSet sprites) implements ParticleProvider<SimpleParticleType> {
        @Override
        public Particle createParticle(SimpleParticleType type, ClientLevel level, double x, double y, double z,
                double xd, double yd, double zd, RandomSource random) {
            var particle = new SoulVaporParticle(level, x, y, z, sprites, type == WildscapesParticles.SOUL_GLINT);
            if (particle.spark) {
                particle.setParticleSpeed(xd, yd, zd);
            }
            return particle;
        }
    }
}
