package net.bunny.betterdisplays.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.bunny.betterdisplays.item.ModItems;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.gamerules.GameRules;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ArmorStand.class)
public abstract class ArmorStandMixin {

    @Inject(method = "brokenByAnything", at = @At("HEAD"))
    private void bunny$extraUsedDrops(ServerLevel level, DamageSource source, CallbackInfo ci) {
        if (!level.getGameRules().get(GameRules.ENTITY_DROPS)) return;

        ArmorStand stand = (ArmorStand) (Object) this;

        if (stand.showArms()) {
            Block.popResource(level, stand.blockPosition(), new ItemStack(Items.STICK));
        }
        if (stand.isInvisible()) {
            Block.popResource(level, stand.blockPosition(), new ItemStack(Items.PHANTOM_MEMBRANE));
        }
    }

    @ModifyExpressionValue(
            method = { "brokenByPlayer", "getPickResult" },
            at = @At(
                    value = "FIELD",
                    target = "Lnet/minecraft/world/item/Items;ARMOR_STAND:Lnet/minecraft/world/item/Item;"
            )
    )
    private Item bunny$sizedItemDrop(Item original) {
        ArmorStand stand = (ArmorStand) (Object) this;
        boolean small = stand.isSmall();
        boolean plate = stand.showBasePlate();

        if (plate && !small) return original;
        if (plate) return ModItems.SMALL_ARMOR_STAND;
        return small ? ModItems.SMALL_PLATELESS_ARMOR_STAND : ModItems.PLATELESS_ARMOR_STAND;
    }

    @ModifyExpressionValue(
            method = "hurtServer",
            at = @At(
                    value = "FIELD",
                    target = "Lnet/minecraft/world/entity/decoration/ArmorStand;invisible:Z",
                    opcode = Opcodes.GETFIELD
            )
    )
    private boolean bunny$allowHurtWhenInvisible(boolean invisible) {
        return false;
    }
}
