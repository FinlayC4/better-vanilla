package me.ducklifee.bettervanilla.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.WitherSkullBlock;
import net.minecraft.world.level.block.entity.SkullBlockEntity;

/** Makes it so a Wither can only be summoned (via building it) in the Nether. */
@Mixin(WitherSkullBlock.class)
public class RestrictWitherSummonMixin {

    @Inject(method = "checkSpawn(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/entity/SkullBlockEntity;)V", at = @At("HEAD"), cancellable = true)
    private static void checkSpawn(Level level, BlockPos pos, SkullBlockEntity blockEntity, CallbackInfo ci) {
        // The actual checkSpawn method ensures it is not client side at the start
        if (level.isClientSide()) return;
        
        // Only allow a Wither be summoned (via building it) in the Nether
        if (level.dimension() != Level.NETHER) {
            ci.cancel();
        }
    }
}
