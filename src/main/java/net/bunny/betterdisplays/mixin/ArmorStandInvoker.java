package net.bunny.betterdisplays.mixin;

import net.minecraft.world.entity.decoration.ArmorStand;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(ArmorStand.class)
public interface ArmorStandInvoker {

    @Invoker("setSmall")
    void bunny$setSmall(boolean small);
}
