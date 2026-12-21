package com.wildscapes.gametest;

import com.wildscapes.item.WildscapesItems;

import io.netty.channel.embedded.EmbeddedChannel;
import net.minecraft.commands.arguments.EntityAnchorArgument;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;

public final class MirelashTests {
    private MirelashTests() {}

    public static void anchoredHookPullsItsOwner(GameTestHelper helper) {
        ServerPlayer player = helper.makeMockServerPlayerInLevel();
        for (int y = 2; y < 7; y++) {
            helper.setBlock(new BlockPos(8, y, 5), Blocks.STONE);
        }
        Vec3 wall = helper.absoluteVec(new Vec3(8.0, 4.0, 5.5));
        player.snapTo(helper.absoluteVec(new Vec3(2.5, 3.0, 5.5)));
        player.lookAt(EntityAnchorArgument.Anchor.EYES, wall);
        ItemStack stack = new ItemStack(WildscapesItems.MIRELASH);
        player.setItemInHand(InteractionHand.MAIN_HAND, stack);
        Vec3 dir = wall.subtract(player.getEyePosition()).normalize();
        EmbeddedChannel channel = (EmbeddedChannel) player.connection.getConnection().channel();
        channel.outboundMessages().clear();
        stack.use(helper.getLevel(), player, InteractionHand.MAIN_HAND);

        helper.succeedWhen(() -> {
            boolean pulled = channel.outboundMessages().stream()
                    .anyMatch(msg -> msg instanceof ClientboundSetEntityMotionPacket motion
                            && motion.id() == player.getId() && motion.movement().dot(dir) > 0.05);
            helper.assertTrue(pulled, "player was never sent the pull");
        });
    }
}
