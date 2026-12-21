package com.wildscapes.block.entity;

import java.util.ArrayList;
import java.util.List;

import org.jetbrains.annotations.Nullable;

import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import com.wildscapes.block.CauldronSoups;
import com.wildscapes.block.CauldronSwap;
import com.wildscapes.block.WildscapesCauldronBlock;
import com.wildscapes.item.SoupContents;
import com.wildscapes.item.WildscapesItems;
import com.wildscapes.particle.WildscapesParticles;
import com.wildscapes.recipe.CauldronBrewRecipe;
import com.wildscapes.recipe.CauldronInput;
import com.wildscapes.recipe.SoupIngredientRecipe;
import com.wildscapes.sound.WildscapesSounds;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.nbt.Tag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import com.wildscapes.item.StoredPotion;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class CauldronBlockEntity extends BlockEntity {
    public enum Contents { EMPTY, WATER, POTION, BREW }

    public static final int WATER_COLOR = 0x3F76E4;

    public static final int MIX_DURATION = 600;

    public static final int MAX_LEVEL = 3;


    private Contents contents = Contents.EMPTY;
    private int fillLevel;

    private int dyeColor = -1;
    private StoredPotion potion = StoredPotion.EMPTY;
    private boolean hasSoupBase;

    private ItemStack base = ItemStack.EMPTY;
    private final List<ItemStack> added = new ArrayList<>();
    private boolean offMenu;
    private ItemStack brewed = ItemStack.EMPTY;
    @Nullable
    private Ingredient brewVessel;

    private boolean cooled;
    private final List<MobEffectInstance> soupEffects = new ArrayList<>();

    private ItemStack pendingIngredient = ItemStack.EMPTY;
    private int mixTicks;

    private int ambientTimer;

    private long clientMixStart = -1;

    private boolean clientBoilSoundActive;

    public CauldronBlockEntity(BlockPos pos, BlockState state) {
        super(WildscapesBlockEntities.CAULDRON.get(), pos, state);
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, CauldronBlockEntity be) {
        boolean heat = WildscapesCauldronBlock.hasHeatSourceBelow(level, pos);
        boolean boilingState = state.getValue(WildscapesCauldronBlock.BOILING);
        if (heat != boilingState) {
            level.setBlock(pos, state.setValue(WildscapesCauldronBlock.BOILING, heat), Block.UPDATE_ALL);
            if (heat) {
                level.playSound(null, pos, WildscapesSounds.CAULDRON_BOIL_START.get(), SoundSource.BLOCKS, 0.8F, 1.0F);
            } else {
                be.onHeatLost((ServerLevel) level, pos);
            }
        }

        if (be.mixTicks > 0) {
            be.mixTicks--;
            if (be.mixTicks == 0) {
                be.finishMixing((ServerLevel) level, pos);
            }
        }

        if (heat && (be.hasFinishedSoup() || be.hasFinishedBrew())
                && be.pendingIngredient.isEmpty() && be.mixTicks == 0) {
            if (++be.ambientTimer >= 40) {
                be.ambientTimer = 0;
                ((ServerLevel) level).sendParticles(ParticleTypes.HAPPY_VILLAGER,
                        pos.getX() + 0.5, pos.getY() + be.getSurfaceHeight() + 0.05, pos.getZ() + 0.5,
                        2, 0.25, 0.05, 0.25, 0.0);
            }
        }

        be.tryRevert(level, pos, heat);
    }

    public static void clientTick(Level level, BlockPos pos, BlockState state, CauldronBlockEntity be) {
        if (!state.getValue(WildscapesCauldronBlock.BOILING) || be.fillLevel <= 0) {
            return;
        }

        if (!be.clientBoilSoundActive) {
            com.wildscapes.entity.client.CauldronBoilSound.start(be);
        }

        if (be.mixTicks > 0) {
            if (be.clientMixStart < 0) {
                be.clientMixStart = level.getGameTime();
            }
        } else {
            be.clientMixStart = -1;
        }

        double surface = pos.getY() + surfaceHeight(true, be.fillLevel);
        var random = level.random;

        boolean brewing = be.hasSoupBase;
        int puffs = be.mixTicks > 0 ? 3 : 1;
        for (int i = 0; i < puffs; i++) {
            double x = pos.getX() + 0.25 + random.nextDouble() * 0.5;
            double z = pos.getZ() + 0.25 + random.nextDouble() * 0.5;
            if (brewing) {
                if (random.nextBoolean()) {
                    level.addParticle(WildscapesParticles.BREW_BUBBLE.get(), x, surface, z,
                            0.0, 0.06 + random.nextDouble() * 0.04, 0.0);
                }
            } else {
                level.addParticle(ParticleTypes.BUBBLE_POP, x, surface, z, 0.0, 0.02, 0.0);
            }
        }

        if (!be.pendingIngredient.isEmpty() && random.nextInt(3) == 0) {
            double x = pos.getX() + 0.35 + random.nextDouble() * 0.3;
            double z = pos.getZ() + 0.35 + random.nextDouble() * 0.3;
            level.addParticle(WildscapesParticles.INGREDIENT_STEAM.get(), x, surface + 0.05, z,
                    0.0, 0.04 + random.nextDouble() * 0.04, 0.0);
        }

        if (random.nextInt(4) == 0) {
            level.addParticle(ParticleTypes.SMOKE, pos.getX() + 0.5, surface + 0.1, pos.getZ() + 0.5,
                    0.0, 0.01, 0.0);
        }
    }

    private void finishMixing(ServerLevel level, BlockPos pos) {
        if (!pendingIngredient.isEmpty()) {
            boolean known = tracked();
            CauldronInput pot = potWith(pendingIngredient);
            SoupIngredientRecipe soup = soupWith(pendingIngredient);
            if (soup == null) {
                offMenu = true;
                soupEffects.clear();
            } else {
                int existing = indexOfEffect(soup.effect());
                if (existing >= 0) {
                    soupEffects.set(existing, soup.instance(soupEffects.get(existing).getAmplifier() + 1));
                } else {
                    soupEffects.add(soup.instance(0));
                }
            }
            added.add(pendingIngredient);
            CauldronBrewRecipe brew = known ? CauldronSoups.brewFor(level, pot).orElse(null) : null;
            brewed = brew == null ? ItemStack.EMPTY : brew.assemble(pot, level.registryAccess());
            brewVessel = brew == null ? null : brew.container().orElse(null);
        }
        pendingIngredient = ItemStack.EMPTY;
        level.playSound(null, pos, WildscapesSounds.CAULDRON_SOUP_DONE.get(), SoundSource.BLOCKS, 1.0F, 1.0F);
        level.sendParticles(ParticleTypes.HAPPY_VILLAGER,
                pos.getX() + 0.5, pos.getY() + getSurfaceHeight() + 0.05, pos.getZ() + 0.5,
                12, 0.3, 0.2, 0.3, 0.0);
        sync();
    }

    private void tryRevert(Level level, BlockPos pos, boolean heat) {
        if (heat && CauldronSwap.enabled()) {
            return;
        }
        boolean plainWater = contents == Contents.WATER && dyeColor == -1;
        if (contents == Contents.EMPTY || plainWater) {
            WildscapesCauldronBlock.revertToVanilla(level, pos, contents == Contents.EMPTY ? 0 : fillLevel);
        }
    }

    public void setPlainWater(int newLevel) {
        contents = Contents.WATER;
        fillLevel = Math.min(newLevel, MAX_LEVEL);
        dyeColor = -1;
        potion = StoredPotion.EMPTY;
        clearBrew();
        sync();
    }

    public void setDyedWater(int newLevel, int color) {
        contents = Contents.WATER;
        fillLevel = Math.min(newLevel, MAX_LEVEL);
        dyeColor = color;
        clearBrew();
        sync();
    }

    public void mixInDye(int color) {
        dyeColor = dyeColor == -1 ? color : average(dyeColor, color);
        sync();
    }

    public void drainWater() {
        if (--fillLevel <= 0) {
            reset();
        } else {
            sync();
        }
    }

    public boolean addPotion(StoredPotion added) {
        if (contents == Contents.POTION) {
            if (fillLevel >= MAX_LEVEL || !samePotion(potion, added)) {
                return false;
            }
            fillLevel++;
        } else if (contents == Contents.EMPTY || fillLevel == 0) {
            contents = Contents.POTION;
            potion = added;
            fillLevel = 1;
            dyeColor = -1;
            clearBrew();
        } else {
            return false;
        }
        sync();
        return true;
    }

    public StoredPotion takePotion() {
        StoredPotion taken = potion;
        if (--fillLevel <= 0) {
            reset();
        }
        sync();
        return taken;
    }

    public void startSoupBase(ItemStack stack) {
        clearBrew();
        base = stack.copy();
        base.setCount(1);
        contents = Contents.BREW;
        hasSoupBase = true;
        dyeColor = -1;
        potion = StoredPotion.EMPTY;
        sync();
    }

    public boolean addIngredient(ItemStack stack) {
        if (!canAcceptIngredient(stack)) {
            return false;
        }
        pendingIngredient = stack.copy();
        pendingIngredient.setCount(1);
        sync();
        return true;
    }

    public void startMixing() {
        if (cooled || pendingIngredient.isEmpty() || mixTicks > 0) {
            return;
        }
        mixTicks = stirTime();
        sync();
    }

    public ItemStack scoopSoup() {
        ItemStack bowl = new ItemStack(WildscapesItems.MAGIC_SOUP.get());
        new SoupContents(List.copyOf(soupEffects)).write(bowl);
        if (--fillLevel <= 0) {
            reset();
        }
        sync();
        return bowl;
    }

    public ItemStack scoopBrew() {
        ItemStack out = brewed.copy();
        if (--fillLevel <= 0) {
            reset();
        }
        sync();
        return out;
    }

    public void reset() {
        contents = Contents.EMPTY;
        fillLevel = 0;
        dyeColor = -1;
        potion = StoredPotion.EMPTY;
        clearBrew();
        sync();
    }

    private void clearBrew() {
        hasSoupBase = false;
        base = ItemStack.EMPTY;
        added.clear();
        offMenu = false;
        brewed = ItemStack.EMPTY;
        brewVessel = null;
        cooled = false;
        soupEffects.clear();
        pendingIngredient = ItemStack.EMPTY;
        mixTicks = 0;
    }

    private void onHeatLost(ServerLevel level, BlockPos pos) {
        if (contents != Contents.BREW) {
            return;
        }
        if (mixTicks > 0) {
            mixTicks = 0;
            finishMixing(level, pos);
        }
        if (!pendingIngredient.isEmpty()) {
            Block.popResource(level, pos.above(), pendingIngredient);
            pendingIngredient = ItemStack.EMPTY;
        }
        if (soupEffects.isEmpty() && brewed.isEmpty()) {
            contents = fillLevel > 0 ? Contents.WATER : Contents.EMPTY;
            dyeColor = -1;
            clearBrew();
        } else {
            cooled = true;
        }
        sync();
    }

    private int indexOfEffect(MobEffect effect) {
        for (int i = 0; i < soupEffects.size(); i++) {
            if (soupEffects.get(i).getEffect() == effect) {
                return i;
            }
        }
        return -1;
    }

    public Contents getContents() {
        return contents;
    }

    public int getFillLevel() {
        return fillLevel;
    }

    public boolean isBrewing() {
        return contents == Contents.BREW && hasSoupBase && !cooled
                && pendingIngredient.isEmpty() && mixTicks == 0;
    }

    public boolean canAcceptIngredient(ItemStack stack) {
        if (!isBrewing()) {
            return false;
        }
        return soupWith(stack) != null
                || tracked() && CauldronSoups.brewStartingWith(level, potWith(stack)).isPresent();
    }

    @Nullable
    private SoupIngredientRecipe soupWith(ItemStack stack) {
        if (offMenu || !base.is(CauldronSoups.BASE_INGREDIENT)) {
            return null;
        }
        SoupIngredientRecipe soup = CauldronSoups.soupFor(level, stack).orElse(null);
        if (soup == null) {
            return null;
        }
        int existing = indexOfEffect(soup.effect());
        boolean room = existing < 0
                ? soupEffects.size() < CauldronSoups.MAX_EFFECTS
                : soupEffects.get(existing).getAmplifier() < soup.maxLevel() - 1;
        return room ? soup : null;
    }

    private CauldronInput potWith(ItemStack stack) {
        List<ItemStack> all = new ArrayList<>(added);
        all.add(stack);
        return new CauldronInput(base, all);
    }

    private boolean tracked() {
        return added.size() >= soupEffects.size();
    }

    private int stirTime() {
        if (!tracked()) {
            return MIX_DURATION;
        }
        CauldronInput pot = potWith(pendingIngredient);
        var brew = CauldronSoups.brewFor(level, pot);
        if (brew.isEmpty() && soupWith(pendingIngredient) == null) {
            brew = CauldronSoups.brewStartingWith(level, pot);
        }
        return brew.map(CauldronBrewRecipe::time).orElse(MIX_DURATION);
    }

    public boolean isCooled() {
        return cooled;
    }

    public boolean isAwaitingStir() {
        return !pendingIngredient.isEmpty() && mixTicks == 0;
    }

    public boolean isMixing() {
        return mixTicks > 0;
    }

    public long getClientMixStart() {
        return clientMixStart;
    }

    public void setClientBoilSoundActive(boolean active) {
        clientBoilSoundActive = active;
    }

    public boolean hasSoupBase() {
        return hasSoupBase;
    }

    public boolean hasFinishedSoup() {
        return contents == Contents.BREW && !soupEffects.isEmpty() && brewed.isEmpty();
    }

    public boolean hasFinishedBrew() {
        return contents == Contents.BREW && !brewed.isEmpty();
    }

    public boolean canScoopBrew(ItemStack held) {
        return hasFinishedBrew() && mixTicks == 0 && pendingIngredient.isEmpty()
                && (brewVessel == null ? held.isEmpty() : brewVessel.test(held));
    }

    public ItemStack getPendingIngredient() {
        return pendingIngredient;
    }

    public StoredPotion getPotion() {
        return potion;
    }

    public static float surfaceHeight(boolean boiling, int fillLevel) {
        return boiling ? 0.1875F + 0.25F * fillLevel : 0.30F + 0.17F * fillLevel;
    }

    public float getSurfaceHeight() {
        return surfaceHeight(getBlockState().getValue(WildscapesCauldronBlock.BOILING), fillLevel);
    }

    public int getSurfaceColor() {
        return switch (contents) {
            case EMPTY -> -1;
            case WATER -> dyeColor == -1 ? WATER_COLOR : dyeColor;
            case POTION -> potion.getColor();
            case BREW -> CauldronSoups.colorOf(soupEffects);
        };
    }

    private static boolean samePotion(StoredPotion a, StoredPotion b) {
        return a.potion().equals(b.potion());
    }

    private static int average(int a, int b) {
        int r = (((a >> 16) & 0xFF) + ((b >> 16) & 0xFF)) / 2;
        int g = (((a >> 8) & 0xFF) + ((b >> 8) & 0xFF)) / 2;
        int bl = ((a & 0xFF) + (b & 0xFF)) / 2;
        return (r << 16) | (g << 8) | bl;
    }

    public static int dyeColor(DyeColor dye) {
        float[] rgb = dye.getTextureDiffuseColors();
        return ((int) (rgb[0] * 255) << 16) | ((int) (rgb[1] * 255) << 8) | (int) (rgb[2] * 255);
    }

    private void sync() {
        setChanged();
        if (level != null && !level.isClientSide) {
            level.sendBlockUpdated(getBlockPos(), getBlockState(), getBlockState(), Block.UPDATE_ALL);
        }
    }

    @Override
    protected void saveAdditional(CompoundTag tag) {
        super.saveAdditional(tag);
        tag.putByte("Contents", (byte) contents.ordinal());
        tag.putByte("Level", (byte) fillLevel);
        tag.putInt("DyeColor", dyeColor);
        tag.putBoolean("HasBase", hasSoupBase);
        tag.putBoolean("Cooled", cooled);
        tag.putInt("MixTicks", mixTicks);
        if (!potion.equals(StoredPotion.EMPTY)) {
            tag.put("Potion", potion.save());
        }
        if (!pendingIngredient.isEmpty()) {
            tag.put("Pending", pendingIngredient.save(new CompoundTag()));
        }
        if (!base.isEmpty()) {
            tag.put("Base", base.save(new CompoundTag()));
        }
        if (!added.isEmpty()) {
            ListTag items = new ListTag();
            for (ItemStack stack : added) {
                items.add(stack.save(new CompoundTag()));
            }
            tag.put("Added", items);
        }
        tag.putBoolean("OffMenu", offMenu);
        if (!brewed.isEmpty()) {
            tag.put("Brewed", brewed.save(new CompoundTag()));
        }
        if (brewVessel != null) {
            tag.putString("BrewVessel", brewVessel.toJson().toString());
        }
        if (!soupEffects.isEmpty()) {
            tag.put("Effects", new SoupContents(soupEffects).save());
        }
    }

    @Override
    public void load(CompoundTag tag) {
        super.load(tag);
        contents = Contents.values()[Math.max(0, Math.min(tag.getByte("Contents"), Contents.values().length - 1))];
        fillLevel = tag.getByte("Level");
        dyeColor = tag.getInt("DyeColor");
        hasSoupBase = tag.getBoolean("HasBase");
        cooled = tag.getBoolean("Cooled");
        mixTicks = tag.getInt("MixTicks");
        potion = tag.contains("Potion")
                ? StoredPotion.load(tag.getCompound("Potion"))
                : StoredPotion.EMPTY;
        pendingIngredient = ItemStack.of(tag.getCompound("Pending"));
        if (tag.contains("Pending", Tag.TAG_STRING)) {
            ResourceLocation id = ResourceLocation.tryParse(tag.getString("Pending"));
            if (id != null) {
                pendingIngredient = BuiltInRegistries.ITEM.getOptional(id).map(ItemStack::new).orElse(ItemStack.EMPTY);
            }
        }
        base = tag.contains("Base") ? ItemStack.of(tag.getCompound("Base"))
                : hasSoupBase ? new ItemStack(CauldronSoups.BASE_INGREDIENT) : ItemStack.EMPTY;
        added.clear();
        ListTag items = tag.getList("Added", Tag.TAG_COMPOUND);
        for (int i = 0; i < items.size(); i++) {
            added.add(ItemStack.of(items.getCompound(i)));
        }
        offMenu = tag.getBoolean("OffMenu");
        brewed = ItemStack.of(tag.getCompound("Brewed"));
        brewVessel = null;
        if (tag.contains("BrewVessel", Tag.TAG_STRING)) {
            try {
                brewVessel = Ingredient.fromJson(JsonParser.parseString(tag.getString("BrewVessel")), false);
            } catch (JsonParseException ex) {
                brewVessel = Ingredient.EMPTY;
            }
        }
        soupEffects.clear();
        if (tag.contains("Effects")) {
            soupEffects.addAll(SoupContents.load(tag.getList("Effects", Tag.TAG_COMPOUND)).effects());
        }
    }

    @Override
    public CompoundTag getUpdateTag() {
        CompoundTag tag = new CompoundTag();
        saveAdditional(tag);
        return tag;
    }

    @Nullable
    @Override
    public Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }
}
