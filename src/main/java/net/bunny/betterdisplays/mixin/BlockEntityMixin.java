package net.bunny.betterdisplays.mixin;

import net.bunny.betterdisplays.util.SignItemAccess;
import net.minecraft.core.BlockPos;
import net.minecraft.world.Containers;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.HangingSignBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BlockEntity.class)
public abstract class BlockEntityMixin {

    @Inject(method = "preRemoveSideEffects", at = @At("HEAD"))
    private void bunny$dropSignItem(BlockPos pos, BlockState state, CallbackInfo ci) {
        if (!((Object) this instanceof HangingSignBlockEntity sign)) return;

        Level level = sign.getLevel();
        if (level == null || level.isClientSide()) return;

        SignItemAccess access = (SignItemAccess) sign;
        ItemStack stack = access.bunny$getDisplayItem();
        if (stack.isEmpty()) return;

        Containers.dropItemStack(level, pos.getX(), pos.getY(), pos.getZ(), stack);
        access.bunny$setDisplayItem(ItemStack.EMPTY);
    }
}
