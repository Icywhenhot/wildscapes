package com.wildscapes.mixin;

import com.wildscapes.block.WildscapesBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.BaseFireBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BaseFireBlock.class)
abstract class BaseFireBlockMixin {
    @Inject(method = "getState", at = @At("HEAD"), cancellable = true)
    private static void voidfire(BlockGetter level, BlockPos pos, CallbackInfoReturnable<BlockState> cir) {
        if (level.getBlockState(pos.below()).is(Blocks.END_STONE)) {
            cir.setReturnValue(WildscapesBlocks.VOIDFIRE.get().defaultBlockState());
        }
    }
}
