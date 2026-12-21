package com.wildscapes.particle;

import com.mojang.serialization.Codec;
import com.wildscapes.Wildscapes;

import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.Registries;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;

public final class WildscapesParticles {
    private WildscapesParticles() {}

    public static final DeferredRegister<ParticleType<?>> PARTICLE_TYPES =
            DeferredRegister.create(Registries.PARTICLE_TYPE, Wildscapes.MODID);

    public static final SimpleParticleType VOID_FLAME = new SimpleParticleType(false);

    static {
        PARTICLE_TYPES.register("void_flame", () -> VOID_FLAME);
    }

    public static final RegistryObject<SimpleParticleType> SOUL_VAPOR =
            PARTICLE_TYPES.register("soul_vapor", () -> new SimpleParticleType(false));

    public static final RegistryObject<SimpleParticleType> SOUL_GLINT =
            PARTICLE_TYPES.register("soul_glint", () -> new SimpleParticleType(false));

    public static final RegistryObject<SimpleParticleType> MULTI_JUMP =
            PARTICLE_TYPES.register("multi_jump", () -> new SimpleParticleType(true));

    public static final RegistryObject<SimpleParticleType> BREW_BUBBLE =
            PARTICLE_TYPES.register("brew_bubble", () -> new SimpleParticleType(false));

    public static final RegistryObject<SimpleParticleType> INGREDIENT_STEAM =
            PARTICLE_TYPES.register("ingredient_steam", () -> new SimpleParticleType(false));

    public static final RegistryObject<SimpleParticleType> RESIDUE_SPLAT =
            PARTICLE_TYPES.register("residue_splat", () -> new SimpleParticleType(true));

    public static final RegistryObject<SimpleParticleType> RESIDUE_WISP =
            PARTICLE_TYPES.register("residue_wisp", () -> new SimpleParticleType(false));

    public static final RegistryObject<SimpleParticleType> RESIDUE_SWIRL =
            PARTICLE_TYPES.register("residue_swirl", () -> new SimpleParticleType(false));

    public static final RegistryObject<SimpleParticleType> SOUL_HARVEST_SPARK =
            PARTICLE_TYPES.register("soul_harvest_spark", () -> new SimpleParticleType(false));

    public static final RegistryObject<SimpleParticleType> EMPOWERED_WISP =
            PARTICLE_TYPES.register("empowered_wisp", () -> new SimpleParticleType(false));

    public static final RegistryObject<SimpleParticleType> EMPOWERED_RING =
            PARTICLE_TYPES.register("empowered_ring", () -> new SimpleParticleType(false));

    public static final RegistryObject<SimpleParticleType> EMPOWERED_SOUL =
            PARTICLE_TYPES.register("empowered_soul", () -> new SimpleParticleType(false));

    public static final RegistryObject<SimpleParticleType> SOUL_MOTE =
            PARTICLE_TYPES.register("soul_mote", () -> new SimpleParticleType(false));

    public static final RegistryObject<SimpleParticleType> LOST_SOUL =
            PARTICLE_TYPES.register("lost_soul", () -> new SimpleParticleType(false));

    public static final RegistryObject<SimpleParticleType> BONFIRE_EMBER =
            PARTICLE_TYPES.register("bonfire_ember", () -> new SimpleParticleType(false));

    public static final RegistryObject<SimpleParticleType> CAULDRON_SWIRL =
            PARTICLE_TYPES.register("cauldron_swirl", () -> new SimpleParticleType(false));

    public static final RegistryObject<SimpleParticleType> CAULDRON_REWARD =
            PARTICLE_TYPES.register("cauldron_reward", () -> new SimpleParticleType(false));

    public static final RegistryObject<SimpleParticleType> SUMMON_WRAITH =
            PARTICLE_TYPES.register("summon_wraith", () -> new SimpleParticleType(false));

    public static final RegistryObject<SimpleParticleType> SUMMON_RISE =
            PARTICLE_TYPES.register("summon_rise", () -> new SimpleParticleType(false));

    public static final RegistryObject<SimpleParticleType> SUMMON_MOTE =
            PARTICLE_TYPES.register("summon_mote", () -> new SimpleParticleType(false));

    public static final RegistryObject<ParticleType<SoulTrailOptions>> SOUL_TRAIL =
            PARTICLE_TYPES.register("soul_trail", () -> new ParticleType<SoulTrailOptions>(true, SoulTrailOptions.DESERIALIZER) {
                @Override
                public Codec<SoulTrailOptions> codec() {
                    return SoulTrailOptions.CODEC;
                }

            });

    public static void register(IEventBus bus) {
        PARTICLE_TYPES.register(bus);
    }
}
