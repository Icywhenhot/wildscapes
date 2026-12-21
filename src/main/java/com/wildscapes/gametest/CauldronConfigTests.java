package com.wildscapes.gametest;

import com.wildscapes.block.CauldronSwap;
import com.wildscapes.block.WildscapesBlocks;
import com.wildscapes.block.WildscapesCauldronBlock;
import com.wildscapes.block.entity.CauldronBlockEntity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LayeredCauldronBlock;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

public final class CauldronConfigTests {
    private CauldronConfigTests() {}

    public static void cauldronsFollowTheConfig(GameTestHelper helper) {
        boolean on = CauldronSwap.enabled();
        var level = helper.getLevel();
        Block heated = on ? WildscapesBlocks.CAULDRON : Blocks.CAULDRON;

        BlockPos pot = new BlockPos(5, 3, 5);
        helper.setBlock(pot, Blocks.CAULDRON.defaultBlockState());
        helper.setBlock(pot.below(), Blocks.CAMPFIRE.defaultBlockState());
        CauldronSwap.onPlace(level, helper.absolutePos(pot));
        helper.assertBlockPresent(heated, pot);

        BlockPos water = new BlockPos(9, 3, 5);
        helper.setBlock(water, Blocks.WATER_CAULDRON.defaultBlockState().setValue(LayeredCauldronBlock.LEVEL, 3));
        var player = helper.makeMockPlayer(GameType.SURVIVAL);
        player.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(Items.DYE.pick(net.minecraft.world.item.DyeColor.RED)));
        BlockPos at = helper.absolutePos(water);
        var res = CauldronSwap.onRightClick(player, level, InteractionHand.MAIN_HAND,
                new BlockHitResult(Vec3.atCenterOf(at), Direction.UP, at, false));
        helper.assertTrue((res == InteractionResult.PASS) != on, "dyeing the water ignored the config");
        helper.assertBlockPresent(on ? WildscapesBlocks.CAULDRON : Blocks.WATER_CAULDRON, water);

        BlockPos old = new BlockPos(13, 3, 5);
        helper.setBlock(old.below(), Blocks.CAMPFIRE.defaultBlockState());
        helper.setBlock(old, WildscapesBlocks.CAULDRON.defaultBlockState().setValue(WildscapesCauldronBlock.BOILING, true));
        ((CauldronBlockEntity) level.getBlockEntity(helper.absolutePos(old))).setPlainWater(2);
        helper.runAfterDelay(5, () -> {
            helper.assertBlockPresent(heated, pot);
            helper.assertBlockPresent(on ? WildscapesBlocks.CAULDRON : Blocks.WATER_CAULDRON, old);
            helper.succeed();
        });
    }
}
