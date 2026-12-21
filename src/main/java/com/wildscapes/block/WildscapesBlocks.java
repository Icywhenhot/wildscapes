package com.wildscapes.block;

import com.wildscapes.particle.WildscapesParticles;
import net.minecraft.world.level.block.CampfireBlock;
import net.minecraft.world.level.block.LanternBlock;
import net.minecraft.world.level.block.TorchBlock;
import net.minecraft.world.level.block.WallTorchBlock;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;

import java.util.function.Function;
import java.util.function.Supplier;

import com.google.common.collect.ImmutableSet;

import com.wildscapes.Wildscapes;
import com.wildscapes.item.WildscapesItems;
import com.wildscapes.worldgen.WildscapesTreeGrowers;

import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.StandingAndWallBlockItem;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.PlaceOnWaterBlockItem;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.ButtonBlock;
import net.minecraft.world.level.block.CeilingHangingSignBlock;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.FenceBlock;
import net.minecraft.world.level.block.FenceGateBlock;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.PressurePlateBlock;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.StandingSignBlock;
import net.minecraft.world.level.block.TrapDoorBlock;
import net.minecraft.world.level.block.WallHangingSignBlock;
import net.minecraft.world.level.block.WallSignBlock;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;

public final class WildscapesBlocks {
    private WildscapesBlocks() {}

    public static final TagKey<Block> SOIL = TagKey.create(Registries.BLOCK, new ResourceLocation(Wildscapes.MODID, "soil"));

    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(Registries.BLOCK, Wildscapes.MODID);

    public static final BlockSetType CYPRESS_SET = BlockSetType.register(new BlockSetType("wildscapes:cypress"));
    public static final WoodType CYPRESS_TYPE = WoodType.register(new WoodType("wildscapes:cypress", CYPRESS_SET));

    public static final RegistryObject<RotatedPillarBlock> STRIPPED_CYPRESS_LOG = register("stripped_cypress_log",
            () -> new RotatedPillarBlock(logProps()));
    public static final RegistryObject<RotatedPillarBlock> CYPRESS_LOG = register("cypress_log",
            () -> new StrippableLogBlock(STRIPPED_CYPRESS_LOG, logProps()));

    public static final RegistryObject<RotatedPillarBlock> STRIPPED_CYPRESS_WOOD = register("stripped_cypress_wood",
            () -> new RotatedPillarBlock(logProps()));
    public static final RegistryObject<RotatedPillarBlock> CYPRESS_WOOD = register("cypress_wood",
            () -> new StrippableLogBlock(STRIPPED_CYPRESS_WOOD, logProps()));

    public static final RegistryObject<Block> CYPRESS_PLANKS = register("cypress_planks",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_BROWN)
                    .strength(2.0F, 3.0F)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()));

    public static final RegistryObject<LeavesBlock> CYPRESS_LEAVES = register("cypress_leaves",
            () -> new LeavesBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT)
                    .strength(0.2F)
                    .randomTicks()
                    .sound(SoundType.GRASS)
                    .noOcclusion()
                    .isValidSpawn((state, level, pos, type) -> false)
                    .isSuffocating((state, level, pos) -> false)
                    .isViewBlocking((state, level, pos) -> false)
                    .ignitedByLava()
                    .pushReaction(PushReaction.DESTROY)
                    .isRedstoneConductor((state, level, pos) -> false)));

    public static final RegistryObject<CypressSaplingBlock> CYPRESS_SAPLING = register("cypress_sapling",
            () -> new CypressSaplingBlock(WildscapesTreeGrowers.CYPRESS, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT)
                    .noCollission()
                    .randomTicks()
                    .instabreak()
                    .sound(SoundType.GRASS)
                    .pushReaction(PushReaction.DESTROY)));

    public static final RegistryObject<DoorBlock> CYPRESS_DOOR = register("cypress_door",
            () -> new DoorBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_BROWN)
                    .strength(3.0F)
                    .noOcclusion()
                    .pushReaction(PushReaction.DESTROY)
                    .ignitedByLava(), BlockSetType.OAK));

    public static final RegistryObject<TrapDoorBlock> CYPRESS_TRAPDOOR = register("cypress_trapdoor",
            () -> new TrapDoorBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_BROWN)
                    .strength(3.0F)
                    .noOcclusion()
                    .isValidSpawn((state, level, pos, type) -> false)
                    .ignitedByLava(), BlockSetType.OAK));

    public static final RegistryObject<FenceBlock> CYPRESS_FENCE = register("cypress_fence",
            () -> new FenceBlock(plankProps()));

    public static final RegistryObject<FenceGateBlock> CYPRESS_FENCE_GATE = register("cypress_fence_gate",
            () -> new FenceGateBlock(plankProps(), WoodType.OAK));

    public static final RegistryObject<StairBlock> CYPRESS_STAIRS = register("cypress_stairs",
            () -> new StairBlock(CYPRESS_PLANKS.get().defaultBlockState(), plankProps()));

    public static final RegistryObject<SlabBlock> CYPRESS_SLAB = register("cypress_slab",
            () -> new SlabBlock(plankProps()));

    public static final RegistryObject<ButtonBlock> CYPRESS_BUTTON = register("cypress_button",
            () -> new ButtonBlock(BlockBehaviour.Properties.of()
                    .noCollission()
                    .strength(0.5F)
                    .pushReaction(PushReaction.DESTROY), CYPRESS_SET, 30, true));

    public static final RegistryObject<PressurePlateBlock> CYPRESS_PRESSURE_PLATE = register("cypress_pressure_plate",
            () -> new PressurePlateBlock(PressurePlateBlock.Sensitivity.EVERYTHING, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_BROWN)
                    .forceSolidOn()
                    .instrument(NoteBlockInstrument.BASS)
                    .noCollission()
                    .strength(0.5F)
                    .ignitedByLava()
                    .pushReaction(PushReaction.DESTROY), CYPRESS_SET));

    public static final RegistryObject<StandingSignBlock> CYPRESS_SIGN = BLOCKS.register("cypress_sign",
            () -> new StandingSignBlock(signProps(), CYPRESS_TYPE));

    public static final RegistryObject<WallSignBlock> CYPRESS_WALL_SIGN = BLOCKS.register("cypress_wall_sign",
            () -> new WallSignBlock(signProps(), CYPRESS_TYPE));

    public static final RegistryObject<CeilingHangingSignBlock> CYPRESS_HANGING_SIGN = BLOCKS.register(
            "cypress_hanging_sign", () -> new CeilingHangingSignBlock(signProps(), CYPRESS_TYPE));

    public static final RegistryObject<WallHangingSignBlock> CYPRESS_WALL_HANGING_SIGN = BLOCKS.register(
            "cypress_wall_hanging_sign", () -> new WallHangingSignBlock(signProps(), CYPRESS_TYPE));

    public static final RegistryObject<DuckweedBlock> DUCKWEED = register("duckweed",
            () -> new DuckweedBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT)
                    .noCollission()
                    .instabreak()
                    .sound(SoundType.GRASS)
                    .pushReaction(PushReaction.DESTROY)),

            block -> new PlaceOnWaterBlockItem(block, new Item.Properties()));

    public static final RegistryObject<RushesBlock> RUSHES = register("rushes",
            () -> new RushesBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT)
                    .noCollission()
                    .instabreak()
                    .sound(SoundType.GRASS)
                    .offsetType(BlockBehaviour.OffsetType.XZ)
                    .pushReaction(PushReaction.DESTROY)));

    public static final RegistryObject<ShortRushesBlock> SHORT_RUSHES = register("short_rushes",
            () -> new ShortRushesBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT)
                    .noCollission()
                    .instabreak()
                    .sound(SoundType.GRASS)
                    .offsetType(BlockBehaviour.OffsetType.XZ)
                    .pushReaction(PushReaction.DESTROY)));

    public static final RegistryObject<LuminousMushroomBlock> LUMINOUS_MUSHROOM = register("luminous_mushroom",
            () -> new LuminousMushroomBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_YELLOW)
                    .noCollission()
                    .instabreak()
                    .sound(SoundType.GRASS)
                    .lightLevel(state -> 7)
                    .pushReaction(PushReaction.DESTROY)),
            block -> new StandingAndWallBlockItem(block, WildscapesBlocks.SHELF_LUMINOUS_MUSHROOM.get(),
                    new Item.Properties(), Direction.DOWN));

    public static final RegistryObject<ShelfMushroomBlock> SHELF_LUMINOUS_MUSHROOM = BLOCKS.register("shelf_luminous_mushroom",
            () -> new ShelfMushroomBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_YELLOW)
                    .noCollission()
                    .instabreak()
                    .sound(SoundType.GRASS)
                    .lightLevel(state -> 7)
                    .pushReaction(PushReaction.DESTROY)));

    public static final RegistryObject<DrapingMossCarpetBlock> MOSS_CARPET = BLOCKS.register("moss_carpet",
            () -> new DrapingMossCarpetBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_GREEN)
                    .strength(0.1F)
                    .randomTicks()
                    .sound(SoundType.MOSS_CARPET)
                    .pushReaction(PushReaction.DESTROY)));

    public static final RegistryObject<HangingMossBlock> HANGING_MOSS = BLOCKS.register("hanging_moss",
            () -> new HangingMossBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_GREEN)
                    .noCollission()
                    .instabreak()
                    .randomTicks()
                    .sound(SoundType.MOSS_CARPET)
                    .noOcclusion()
                    .pushReaction(PushReaction.DESTROY)));

    public static final RegistryObject<BonfireBlock> BONFIRE = register("bonfire",
            () -> new BonfireBlock(1.0F, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_BROWN)
                    .strength(2.0F)
                    .sound(SoundType.WOOD)
                    .lightLevel(state -> 15)
                    .noOcclusion()
                    .ignitedByLava()));

    public static final RegistryObject<BonfireBlock> SOUL_BONFIRE = register("soul_bonfire",
            () -> new BonfireBlock(2.0F, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_BROWN)
                    .strength(2.0F)
                    .sound(SoundType.WOOD)
                    .lightLevel(state -> 10)
                    .noOcclusion()
                    .ignitedByLava()));

    public static final RegistryObject<BonfireBlock> VOIDFIRE_BONFIRE = register("voidfire_bonfire",
            () -> new BonfireBlock(2.0F, BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BROWN).strength(2.0F)
                    .sound(SoundType.WOOD).lightLevel(state -> 10).noOcclusion().ignitedByLava()));

    public static final RegistryObject<VoidfireBlock> VOIDFIRE = BLOCKS.register("voidfire",
            () -> new VoidfireBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_PURPLE).replaceable().noCollission()
                    .instabreak().lightLevel(state -> 10).sound(SoundType.WOOL)
                    .pushReaction(PushReaction.DESTROY).noLootTable()));

    public static final RegistryObject<WallTorchBlock> VOIDFIRE_WALL_TORCH = BLOCKS.register("voidfire_wall_torch",
            () -> new WallTorchBlock(torchProps(BlockBehaviour.Properties.of()), WildscapesParticles.VOID_FLAME) {
                @Override
                public String getDescriptionId() {
                    return "block.wildscapes.voidfire_torch";
                }
            });

    public static final RegistryObject<TorchBlock> VOIDFIRE_TORCH = register("voidfire_torch",
            () -> new TorchBlock(torchProps(BlockBehaviour.Properties.of()), WildscapesParticles.VOID_FLAME) {},
            block -> new StandingAndWallBlockItem(block, VOIDFIRE_WALL_TORCH.get(), new Item.Properties(), Direction.DOWN));

    public static final RegistryObject<LanternBlock> VOIDFIRE_LANTERN = register("voidfire_lantern",
            () -> new LanternBlock(BlockBehaviour.Properties.of().mapColor(MapColor.METAL).forceSolidOn().strength(3.5F)
                    .sound(SoundType.LANTERN).lightLevel(state -> 10).noOcclusion().pushReaction(PushReaction.DESTROY)));

    public static final RegistryObject<CampfireBlock> VOIDFIRE_CAMPFIRE = register("voidfire_campfire",
            () -> new CampfireBlock(false, 2, BlockBehaviour.Properties.of().mapColor(MapColor.PODZOL).instrument(NoteBlockInstrument.BASS)
                    .strength(2.0F).sound(SoundType.WOOD).lightLevel(state -> state.getValue(BlockStateProperties.LIT) ? 10 : 0)
                    .noOcclusion().ignitedByLava()));

    private static BlockBehaviour.Properties torchProps(BlockBehaviour.Properties p) {
        return p.noCollission().instabreak().lightLevel(state -> 10).sound(SoundType.WOOD).pushReaction(PushReaction.DESTROY);
    }

    public static final RegistryObject<CauldronOfSoulsBlock> CAULDRON_OF_SOULS = register("cauldron_of_souls",
            () -> new CauldronOfSoulsBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_PURPLE)
                    .strength(-1.0F, 3600000.0F)
                    .sound(com.wildscapes.sound.WildscapesSounds.SUMMONING_BONFIRE)
                    .lightLevel(state -> state.getValue(CauldronOfSoulsBlock.PHASE) == CauldronOfSoulsBlock.Phase.INACTIVE ? 3 : 10)
                    .noOcclusion()
                    .noLootTable()));

    public static final RegistryObject<SummoningBonfireBlock> SUMMONING_BONFIRE = register("summoning_bonfire",
            () -> new SummoningBonfireBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_PURPLE)
                    .strength(-1.0F, 3600000.0F)
                    .sound(com.wildscapes.sound.WildscapesSounds.SUMMONING_BONFIRE)
                    .lightLevel(state -> state.getValue(SummoningBonfireBlock.LIT) ? 12 : 0)
                    .noOcclusion()
                    .noLootTable()));

    public static final RegistryObject<IncendiaryFireBlock> INCENDIARY_FIRE = BLOCKS.register("incendiary_fire",
            () -> new IncendiaryFireBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_PURPLE)
                    .replaceable()
                    .noCollission()
                    .instabreak()
                    .lightLevel(state -> 12)
                    .sound(SoundType.WOOL)
                    .pushReaction(PushReaction.DESTROY)
                    .noLootTable()));

    public static final RegistryObject<WildscapesCauldronBlock> CAULDRON = BLOCKS.register("cauldron",
            () -> new WildscapesCauldronBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.STONE)
                    .strength(2.0F)
                    .sound(SoundType.METAL)
                    .requiresCorrectToolForDrops()
                    .noOcclusion()
                    .lightLevel(state -> state.getValue(WildscapesCauldronBlock.BOILING) ? 3 : 0)));

    private static BlockBehaviour.Properties plankProps() {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.COLOR_BROWN)
                .strength(2.0F, 3.0F)
                .sound(SoundType.WOOD)
                .ignitedByLava();
    }

    private static BlockBehaviour.Properties signProps() {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.COLOR_BROWN)
                .forceSolidOn()
                .instrument(NoteBlockInstrument.BASS)
                .noCollission()
                .strength(1.0F)
                .ignitedByLava();
    }

    private static BlockBehaviour.Properties logProps() {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.COLOR_BROWN)
                .strength(2.0F)
                .sound(SoundType.WOOD)
                .ignitedByLava();
    }

    static <T extends Block> RegistryObject<T> register(String name, Supplier<T> supplier) {
        RegistryObject<T> block = BLOCKS.register(name, supplier);
        WildscapesItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
        return block;
    }

    private static <T extends Block> RegistryObject<T> register(String name, Supplier<T> supplier,
            Function<T, ? extends BlockItem> itemFactory) {
        RegistryObject<T> block = BLOCKS.register(name, supplier);
        WildscapesItems.ITEMS.register(name, () -> itemFactory.apply(block.get()));
        return block;
    }

    public static void register(IEventBus bus) {
        MudBrickBlocks.init();
        BLOCKS.register(bus);
        bus.addListener(WildscapesBlocks::addSignBlocks);
    }

    private static void addSignBlocks(FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            BlockEntityType.CAMPFIRE.validBlocks = ImmutableSet.<Block>builder()
                    .addAll(BlockEntityType.CAMPFIRE.validBlocks)
                    .add(VOIDFIRE_CAMPFIRE.get()).build();
            BlockEntityType.SIGN.validBlocks = ImmutableSet.<Block>builder()
                    .addAll(BlockEntityType.SIGN.validBlocks)
                    .add(CYPRESS_SIGN.get(), CYPRESS_WALL_SIGN.get()).build();
            BlockEntityType.HANGING_SIGN.validBlocks = ImmutableSet.<Block>builder()
                    .addAll(BlockEntityType.HANGING_SIGN.validBlocks)
                    .add(CYPRESS_HANGING_SIGN.get(), CYPRESS_WALL_HANGING_SIGN.get()).build();
        });
    }
}
