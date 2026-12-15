package net.bunny.betterdisplays.mixin;

import net.bunny.betterdisplays.util.SignItemAccess;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.SignBlockEntity;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SignBlockEntity.class)
public abstract class SignBlockEntityMixin implements SignItemAccess {
    @Unique private ItemStack bunny$displayItem = ItemStack.EMPTY;

    @Inject(method = "saveAdditional", at = @At("TAIL"))
    private void bunny$save(ValueOutput output, CallbackInfo ci) {
        if (!bunny$displayItem.isEmpty()) output.store("DisplayItem", ItemStack.CODEC, bunny$displayItem);
    }

    @Inject(method = "loadAdditional", at = @At("TAIL"))
    private void bunny$load(ValueInput input, CallbackInfo ci) {
        bunny$displayItem = input.read("DisplayItem", ItemStack.CODEC).orElse(ItemStack.EMPTY);
    }

    @Override public ItemStack bunny$getDisplayItem() { return bunny$displayItem; }

    @Override
    public void bunny$setDisplayItem(ItemStack stack) {
        bunny$displayItem = stack.isEmpty() ? ItemStack.EMPTY : stack.copyWithCount(1);
        BlockEntity be = (BlockEntity) (Object) this;
        be.setChanged();
        if (be.getLevel() != null && !be.getLevel().isClientSide()) {
            be.getLevel().sendBlockUpdated(be.getBlockPos(), be.getBlockState(), be.getBlockState(), 3);
        }
    }
}
