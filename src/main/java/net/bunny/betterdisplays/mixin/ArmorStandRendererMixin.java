package net.bunny.betterdisplays.mixin;

import net.bunny.betterdisplays.config.ModConfig;
import net.bunny.betterdisplays.events.ModEvents;
import net.minecraft.client.renderer.entity.ArmorStandRenderer;
import net.minecraft.client.renderer.entity.state.ArmorStandRenderState;
import net.minecraft.world.entity.decoration.ArmorStand;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ArmorStandRenderer.class)
public class ArmorStandRendererMixin {

    @Inject(method = "extractRenderState(Lnet/minecraft/world/entity/decoration/ArmorStand;Lnet/minecraft/client/renderer/entity/state/ArmorStandRenderState;F)V", at = @At("TAIL"))
    private void bunny$revealIfEmpty(ArmorStand entity, ArmorStandRenderState state, float partialTicks, CallbackInfo ci) {
        if (entity.isInvisible() && !ModEvents.hasAnyEquipment(entity) && ModConfig.INSTANCE.darkenInvisibleAndEmptyArmorStands) {
            state.isInvisible = false;
            state.isInvisibleToPlayer = false;

            int dim_multiplier = 3;

            int block = (state.lightCoords >> 4) & 15;
            int sky = (state.lightCoords >> 20) & 15;
            state.lightCoords = ((block / dim_multiplier) << 4) | ((sky / dim_multiplier) << 20);
        }
    }
}
