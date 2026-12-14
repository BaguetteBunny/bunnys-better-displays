package net.bunny.betterdisplays.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.bunny.betterdisplays.config.ModConfig;
import net.bunny.betterdisplays.item.ModItems;
import net.bunny.betterdisplays.util.ItemFrameAccess;
import net.minecraft.core.BlockPos;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.decoration.ItemFrame;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gamerules.GameRules;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ItemFrame.class)
public abstract class ItemFrameMixin extends Entity implements ItemFrameAccess {

    private static final EntityDataAccessor<Float> ITEM_SCALE = SynchedEntityData.defineId(ItemFrameMixin.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Float> ITEM_FRAME_SCALE = SynchedEntityData.defineId(ItemFrameMixin.class, EntityDataSerializers.FLOAT);

    @Shadow private boolean fixed;

    public ItemFrameMixin(EntityType<?> type, Level level) {
        super(type, level);
    }

    @Inject(method = "defineSynchedData", at = @At("TAIL"))
    private void bunny$addScaleData(SynchedEntityData.Builder builder, CallbackInfo ci) {
        builder.define(ITEM_SCALE, 0.0F);
        builder.define(ITEM_FRAME_SCALE, 0.0F);
    }

    @Inject(method = "addAdditionalSaveData", at = @At("TAIL"))
    private void bunny$saveScale(ValueOutput output, CallbackInfo ci) {
        output.putFloat("ItemScale", this.getEntityData().get(ITEM_SCALE));
        output.putFloat("ItemFrameScale", this.getEntityData().get(ITEM_FRAME_SCALE));
    }

    @Inject(method = "readAdditionalSaveData", at = @At("TAIL"))
    private void bunny$loadScale(ValueInput input, CallbackInfo ci) {
        this.getEntityData().set(ITEM_SCALE, input.getFloatOr("ItemScale", 0.0F));
        this.getEntityData().set(ITEM_FRAME_SCALE, input.getFloatOr("ItemFrameScale", 0.0F));
    }

    @Override
    public float bunny$getItemScale() {
        return this.getEntityData().get(ITEM_SCALE);
    }

    @Override
    public void bunny$setItemScale(float scale) {
        this.getEntityData().set(ITEM_SCALE, scale);
    }

    @Override
    public float bunny$getItemFrameScale() {
        return this.getEntityData().get(ITEM_FRAME_SCALE);
    }

    @Override
    public void bunny$setItemFrameScale(float scale) {
        this.getEntityData().set(ITEM_FRAME_SCALE, scale);
    }
    
    @Inject(method = "dropItem(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/entity/Entity;Z)V", at = @At("HEAD"), cancellable = true)
    private void bunny$dropMembrane(ServerLevel level, Entity causedBy, boolean withFrame, CallbackInfo ci) {
        if (this.fixed) return;

        ItemFrame frame = (ItemFrame) (Object) this;
        boolean drops = level.getGameRules().get(GameRules.ENTITY_DROPS) && !(causedBy instanceof Player p && p.hasInfiniteMaterials());

        if (drops && withFrame && frame.isInvisible()) {
            bunny$spawn(level, new ItemStack(Items.PHANTOM_MEMBRANE));
        }
    }

    @ModifyExpressionValue(
            method = {
                    "dropItem(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/entity/Entity;Z)V",
                    "getPickResult"
            },
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/decoration/ItemFrame;getFrameItemStack()Lnet/minecraft/world/item/ItemStack;"
            )
    )
    private ItemStack bunny$dropSizedFrame(ItemStack original) {
        float scale = this.bunny$getItemScale();
        boolean glow = this.is(EntityType.GLOW_ITEM_FRAME);

        if (scale > 0.1F)  return new ItemStack(glow ? ModItems.BIG_GLOW_ITEM_FRAME : ModItems.BIG_ITEM_FRAME);
        if (scale < -0.1F) return new ItemStack(glow ? ModItems.SMALL_GLOW_ITEM_FRAME : ModItems.SMALL_ITEM_FRAME);
        return original;
    }

    @Unique
    private void bunny$spawn(ServerLevel level, ItemStack stack) {
        level.addFreshEntity(new ItemEntity(level, this.getX(), this.getY() + 0.1, this.getZ(), stack));
    }

    @Inject(method = "interact", at = @At("HEAD"), cancellable = true)
    private void bunny$itemFrameInteraction(Player player, InteractionHand hand, Vec3 location, CallbackInfoReturnable<InteractionResult> cir) {
        ItemStack stack = player.getItemInHand(hand);
        ItemFrame frame = (ItemFrame) (Object) this;
        Level level = player.level();

        BlockPos chestPos = frame.getPos().relative(frame.getDirection().getOpposite());
        BlockState state = level.getBlockState(chestPos);

        // Prevent Map entering in Big Item Frame
        if (this.bunny$getItemScale() > 0.1F && frame.getItem().isEmpty() && stack.is(Items.FILLED_MAP)) {
            cir.setReturnValue(InteractionResult.FAIL);
            return;
        }

        // Disable Open if Chest
        if (!frame.getItem().isEmpty() && !player.isShiftKeyDown() && bunny$isChest(state.getBlock())
                && ModConfig.INSTANCE.disableItemFrameInteractionIfChest) {
            InteractionResult result = state.useWithoutItem(level, player, new BlockHitResult(
                    player.position(), frame.getDirection().getOpposite(), chestPos, false));

            if (result.consumesAction() && !level.isClientSide()) {
                player.swing(hand, true);
                cir.setReturnValue(result);
                return;
            }
        }

        // Make Invisible
        if (hand == InteractionHand.MAIN_HAND && player.isShiftKeyDown()
                && stack.is(Items.PHANTOM_MEMBRANE) && !frame.isInvisible() && ModConfig.INSTANCE.allowItemFramesTurnInvisible) {
            if (!level.isClientSide()) {
                frame.setInvisible(true);
                stack.hurtAndBreak(1, player, EquipmentSlot.MAINHAND);
                level.playSound(null, frame.blockPosition(), SoundEvents.ENCHANTMENT_TABLE_USE,
                        SoundSource.BLOCKS, 2.0F, 1.5F);
            }
            cir.setReturnValue(InteractionResult.SUCCESS);
        }
    }

    @Unique
    private boolean bunny$isChest(Block block) {
        return block instanceof ChestBlock || block instanceof EnderChestBlock;
    }

    @Unique
    private float bunny$sizePitch() {
        return Mth.clamp(1.0F - this.bunny$getItemScale() * 1.5F, 0.5F, 2.0F);
    }

    @ModifyArg(method = "playPlacementSound", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/decoration/ItemFrame;playSound(Lnet/minecraft/sounds/SoundEvent;FF)V"), index = 2)
    private float bunny$placePitch(float pitch) {
        return pitch * bunny$sizePitch();
    }

    @ModifyArg(method = "dropItem(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/entity/Entity;)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/decoration/ItemFrame;playSound(Lnet/minecraft/sounds/SoundEvent;FF)V"), index = 2)
    private float bunny$breakPitch(float pitch) {
        return pitch * bunny$sizePitch();
    }
}