package com.wildscapes;

import com.wildscapes.item.WildscapesEnchantments;
import com.wildscapes.block.WildscapesBlocks;
import com.wildscapes.block.entity.WildscapesBlockEntities;
import com.wildscapes.entity.WildscapesEntities;
import com.wildscapes.entity.client.AbominationModels;
import com.wildscapes.entity.client.CypressBoatRenderer;
import com.wildscapes.effect.client.PhaseVision;
import com.wildscapes.entity.client.AbominationRenderer;
import com.wildscapes.entity.client.CauldronOfSoulsRenderer;
import com.wildscapes.entity.client.CauldronRenderer;
import com.wildscapes.entity.client.EmpoweredEvokerRenderer;
import com.wildscapes.entity.client.MirageLayer;
import com.wildscapes.entity.client.MirelashHookRenderer;
import com.wildscapes.entity.client.MirelashModels;
import com.wildscapes.entity.client.SlimeBubbleLayer;
import com.wildscapes.entity.client.RedesignedBoggedModel;
import com.wildscapes.entity.client.RedesignedBoggedRenderer;
import com.wildscapes.entity.client.RedesignedIllusionerModel;
import com.wildscapes.entity.client.RedesignedIllusionerRenderer;
import com.wildscapes.entity.client.RedesignedSlimeModels;
import com.wildscapes.entity.client.RedesignedSlimeRenderer;
import com.wildscapes.entity.client.RedesignedWitchModel;
import com.wildscapes.entity.client.RedesignedWitchRenderer;
import com.wildscapes.entity.client.SwampIllagerModels;
import com.wildscapes.entity.client.SwampPillagerRenderer;
import com.wildscapes.entity.client.SwampVindicatorRenderer;
import com.wildscapes.entity.client.WildscapesModelLayers;
import com.wildscapes.effect.Intangibility;
import com.wildscapes.item.MirelashItem;
import com.wildscapes.item.WildscapesItems;
import com.wildscapes.item.WitchCampMap;
import com.wildscapes.particle.WildscapesParticles;
import com.wildscapes.particle.client.BrewBubbleParticle;
import com.wildscapes.particle.client.ResidueParticle;
import com.wildscapes.particle.client.SoulVaporParticle;
import net.minecraft.client.particle.FlameParticle;
import com.wildscapes.particle.client.IngredientSteamParticle;
import com.wildscapes.particle.client.SoulTrailParticle;
import com.wildscapes.particle.client.MultiJumpParticle;
import com.wildscapes.client.ConfigScreen;

import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.NoopRenderer;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.packs.resources.ResourceManagerReloadListener;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.client.ConfigScreenHandler;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.client.event.RegisterClientReloadListenersEvent;
import net.minecraftforge.client.event.RegisterColorHandlersEvent;
import net.minecraftforge.client.event.RegisterParticleProvidersEvent;

@EventBusSubscriber(modid = Wildscapes.MODID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class WildscapesClient {
    private WildscapesClient() {}

    static void registerConfigScreen(FMLJavaModLoadingContext context) {
        if (ModList.get().isLoaded("cloth_config")) {
            context.registerExtensionPoint(ConfigScreenHandler.ConfigScreenFactory.class,
                    () -> new ConfigScreenHandler.ConfigScreenFactory((mc, parent) -> ConfigScreen.create(parent)));
        }
    }

    @SubscribeEvent
    static void clientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            Sheets.addWoodType(WildscapesBlocks.CYPRESS_TYPE);
            ItemProperties.register(Items.FILLED_MAP,
                    ResourceLocation.fromNamespaceAndPath(Wildscapes.MODID, "witch_camp"),
                    (stack, level, holder, seed) -> WitchCampMap.isWitchCampMap(stack) ? 1F : 0F);
            ItemProperties.register(WildscapesItems.MIRELASH.get(),
                    ResourceLocation.fromNamespaceAndPath(Wildscapes.MODID, "active"),
                    (stack, level, holder, seed) -> level != null && holder != null
                            && MirelashItem.isHookOut(level, holder) ? 1F : 0F);
            ItemProperties.register(WildscapesItems.ILLUSIONIST_NECKLACE.get(),
                    ResourceLocation.fromNamespaceAndPath(Wildscapes.MODID, "active"),
                    (stack, level, holder, seed) -> holder instanceof Player player
                            && (player.getMainHandItem() == stack || player.getOffhandItem() == stack)
                            && Intangibility.isActive(player) ? 1F : 0F);
            ItemProperties.register(Items.ENCHANTED_BOOK,
                    ResourceLocation.fromNamespaceAndPath(Wildscapes.MODID, "elasticity"),
                    (stack, level, holder, seed) -> hasStoredEnchantment(stack, WildscapesEnchantments.ELASTICITY.get()) ? 1F : 0F);
            ItemProperties.register(Items.ENCHANTED_BOOK,
                    ResourceLocation.fromNamespaceAndPath(Wildscapes.MODID, "slime_snare"),
                    (stack, level, holder, seed) -> hasStoredEnchantment(stack, WildscapesEnchantments.SLIME_SNARE.get()) ? 1F : 0F);
            ItemProperties.register(Items.ENCHANTED_BOOK,
                    ResourceLocation.fromNamespaceAndPath(Wildscapes.MODID, "multi_jump"),
                    (stack, level, holder, seed) -> hasStoredEnchantment(stack, WildscapesEnchantments.MULTI_JUMP.get()) ? 1F : 0F);
            ItemProperties.register(Items.ENCHANTED_BOOK,
                    ResourceLocation.fromNamespaceAndPath(Wildscapes.MODID, "empowered_jump"),
                    (stack, level, holder, seed) -> hasStoredEnchantment(stack, WildscapesEnchantments.EMPOWERED_JUMP.get()) ? 1F : 0F);
        });
    }

    private static boolean hasStoredEnchantment(ItemStack stack, Enchantment enchantment) {
        return EnchantmentHelper.getEnchantments(stack).containsKey(enchantment);
    }

    @SubscribeEvent
    static void registerItemColors(RegisterColorHandlersEvent.Item event) {
        event.register((stack, layer) -> 0xFFFFFFFF, WildscapesItems.ILLUSIONER_SPAWN_EGG.get(),
                Items.WITCH_SPAWN_EGG);
    }

    @SubscribeEvent
    static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(WildscapesModelLayers.PILLAGER_SWAMP, SwampIllagerModels::createPillagerLayer);
        event.registerLayerDefinition(WildscapesModelLayers.VINDICATOR, SwampIllagerModels::createVindicatorLayer);
        event.registerLayerDefinition(WildscapesModelLayers.ILLUSIONER, RedesignedIllusionerModel::createBodyLayer);
        event.registerLayerDefinition(WildscapesModelLayers.WITCH, RedesignedWitchModel::createBodyLayer);
        event.registerLayerDefinition(WildscapesModelLayers.BOGGED, RedesignedBoggedModel::createBodyLayer);
        event.registerLayerDefinition(WildscapesModelLayers.SLIME_SMALL, RedesignedSlimeModels::createSmallInnerLayer);
        event.registerLayerDefinition(WildscapesModelLayers.SLIME_SMALL_OUTER, RedesignedSlimeModels::createSmallOuterLayer);
        event.registerLayerDefinition(WildscapesModelLayers.SLIME_MEDIUM, RedesignedSlimeModels::createMediumInnerLayer);
        event.registerLayerDefinition(WildscapesModelLayers.SLIME_MEDIUM_OUTER, RedesignedSlimeModels::createMediumOuterLayer);
        event.registerLayerDefinition(WildscapesModelLayers.SLIME_LARGE, RedesignedSlimeModels::createLargeInnerLayer);
        event.registerLayerDefinition(WildscapesModelLayers.SLIME_LARGE_OUTER, RedesignedSlimeModels::createLargeOuterLayer);
        event.registerLayerDefinition(WildscapesModelLayers.MIRELASH_HOOK, MirelashModels::createHookLayer);
        event.registerLayerDefinition(WildscapesModelLayers.MIRELASH_SEGMENT, MirelashModels::createSegmentLayer);
        event.registerLayerDefinition(WildscapesModelLayers.SLIME_BUBBLE, MirelashModels::createSlimeBubbleLayer);
        event.registerLayerDefinition(WildscapesModelLayers.TONGUE_SEGMENT, AbominationModels::createTongueSegment);
        event.registerLayerDefinition(WildscapesModelLayers.TONGUE_TIP, AbominationModels::createTongueTip);
        event.registerLayerDefinition(WildscapesModelLayers.ABOMINATION_GRASP, AbominationModels::createGrasp);
    }

    @SubscribeEvent
    static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(WildscapesEntities.CYPRESS_BOAT.get(), ctx -> new CypressBoatRenderer(ctx, false));
        event.registerEntityRenderer(WildscapesEntities.CYPRESS_CHEST_BOAT.get(), ctx -> new CypressBoatRenderer(ctx, true));
        event.registerEntityRenderer(WildscapesEntities.ABOMINATION.get(), AbominationRenderer::new);
        event.registerEntityRenderer(WildscapesEntities.MIRELASH_HOOK.get(), MirelashHookRenderer::new);
        event.registerEntityRenderer(WildscapesEntities.RESIDUE_CLOUD.get(), NoopRenderer::new);
        event.registerEntityRenderer(WildscapesEntities.INCENDIARY_BOTTLE.get(), ThrownItemRenderer::new);

        event.registerEntityRenderer(WildscapesEntities.BOGGED.get(), RedesignedBoggedRenderer::new);
        if (!WildscapesConfig.CLIENT_SPEC.isLoaded() || WildscapesConfig.MOB_MODELS.get() != WildscapesConfig.MobModels.VANILLA) {
            event.registerEntityRenderer(EntityType.PILLAGER, SwampPillagerRenderer::new);
            event.registerEntityRenderer(EntityType.VINDICATOR, SwampVindicatorRenderer::new);
            event.registerEntityRenderer(EntityType.ILLUSIONER, RedesignedIllusionerRenderer::new);
            event.registerEntityRenderer(EntityType.WITCH, RedesignedWitchRenderer::new);
            event.registerEntityRenderer(EntityType.EVOKER, EmpoweredEvokerRenderer::new);
            event.registerEntityRenderer(EntityType.SLIME, RedesignedSlimeRenderer::new);
        }

        event.registerBlockEntityRenderer(WildscapesBlockEntities.CAULDRON.get(), CauldronRenderer::new);
        event.registerBlockEntityRenderer(WildscapesBlockEntities.CAULDRON_OF_SOULS.get(), CauldronOfSoulsRenderer::new);
    }

    @SuppressWarnings({"rawtypes", "unchecked"})
    @SubscribeEvent
    static void addLayers(EntityRenderersEvent.AddLayers event) {
        for (EntityType<?> type : BuiltInRegistries.ENTITY_TYPE) {
            EntityRenderer<?> renderer = event.getRenderer((EntityType) type);
            if (renderer instanceof LivingEntityRenderer living) {
                living.addLayer(new MirageLayer(living));
                living.addLayer(new SlimeBubbleLayer(living, event.getContext().getModelSet()));
            }
        }
    }

    @SubscribeEvent
    static void registerReloadListeners(RegisterClientReloadListenersEvent event) {
        event.registerReloadListener((ResourceManagerReloadListener) manager -> PhaseVision.reload());
    }

    @SubscribeEvent
    static void registerParticleProviders(RegisterParticleProvidersEvent event) {
        event.registerSpriteSet(WildscapesParticles.VOID_FLAME, FlameParticle.Provider::new);
        event.registerSpriteSet(WildscapesParticles.SOUL_VAPOR.get(), SoulVaporParticle.Provider::new);
        event.registerSpriteSet(WildscapesParticles.SOUL_GLINT.get(), SoulVaporParticle.Provider::new);
        event.registerSpriteSet(WildscapesParticles.BREW_BUBBLE.get(), BrewBubbleParticle.Provider::new);
        event.registerSpriteSet(WildscapesParticles.INGREDIENT_STEAM.get(), IngredientSteamParticle.Provider::new);
        event.registerSpriteSet(WildscapesParticles.RESIDUE_SPLAT.get(),
                sprites -> new ResidueParticle.Provider(sprites, 15, 2.4F, 0.82F, 0.02F));
        event.registerSpriteSet(WildscapesParticles.RESIDUE_WISP.get(),
                sprites -> new ResidueParticle.Provider(sprites, 18, 0.9F, 0.95F, 0.01F));
        event.registerSpriteSet(WildscapesParticles.RESIDUE_SWIRL.get(),
                sprites -> new ResidueParticle.Provider(sprites, 14, 1.3F, 0.93F, 0.02F));
        event.registerSpriteSet(WildscapesParticles.SOUL_TRAIL.get(), SoulTrailParticle.Provider::new);
        event.registerSpriteSet(WildscapesParticles.MULTI_JUMP.get(), MultiJumpParticle.Provider::new);
        event.registerSpriteSet(WildscapesParticles.SOUL_HARVEST_SPARK.get(),
                sprites -> new ResidueParticle.Provider(sprites, 16, 0.5F, 0.92F, 0.01F));
        event.registerSpriteSet(WildscapesParticles.EMPOWERED_WISP.get(),
                sprites -> new ResidueParticle.Provider(sprites, 14, 1.1F, 0.94F, 0.0F));
        event.registerSpriteSet(WildscapesParticles.EMPOWERED_RING.get(),
                sprites -> new ResidueParticle.Provider(sprites, 14, 1.2F, 0.94F, 0.0F));
        event.registerSpriteSet(WildscapesParticles.EMPOWERED_SOUL.get(),
                sprites -> new ResidueParticle.Provider(sprites, 16, 0.9F, 0.94F, 0.01F));
        event.registerSpriteSet(WildscapesParticles.SOUL_MOTE.get(),
                sprites -> new ResidueParticle.Provider(sprites, 20, 0.35F, 0.9F, 0.01F));
        event.registerSpriteSet(WildscapesParticles.LOST_SOUL.get(),
                sprites -> new ResidueParticle.Provider(sprites, 14, 1.4F, 0.9F, 0.02F));
        event.registerSpriteSet(WildscapesParticles.BONFIRE_EMBER.get(),
                sprites -> new ResidueParticle.Provider(sprites, 18, 0.3F, 0.96F, 0.0F));
        event.registerSpriteSet(WildscapesParticles.CAULDRON_SWIRL.get(),
                sprites -> new ResidueParticle.Provider(sprites, 16, 1.2F, 0.95F, 0.01F));
        event.registerSpriteSet(WildscapesParticles.CAULDRON_REWARD.get(),
                sprites -> new ResidueParticle.Provider(sprites, 14, 1.5F, 0.9F, 0.02F));
        event.registerSpriteSet(WildscapesParticles.SUMMON_WRAITH.get(),
                sprites -> new ResidueParticle.Provider(sprites, 16, 1.8F, 0.92F, 0.02F));
        event.registerSpriteSet(WildscapesParticles.SUMMON_RISE.get(),
                sprites -> new ResidueParticle.Provider(sprites, 16, 1.6F, 0.9F, 0.03F));
        event.registerSpriteSet(WildscapesParticles.SUMMON_MOTE.get(),
                sprites -> new ResidueParticle.Provider(sprites, 18, 0.35F, 0.92F, 0.02F));
    }
}
