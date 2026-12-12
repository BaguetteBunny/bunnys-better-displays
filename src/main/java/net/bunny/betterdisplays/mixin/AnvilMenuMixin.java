package net.bunny.betterdisplays.mixin;

import net.bunny.betterdisplays.components.ModComponents;
import net.bunny.betterdisplays.components.custom.NameTagProperties;
import net.bunny.betterdisplays.config.ModConfig;
import net.bunny.betterdisplays.item.custom.ColoredNameTagItem;
import net.minecraft.world.inventory.AnvilMenu;
import net.minecraft.world.inventory.DataSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import static net.bunny.betterdisplays.events.ModEvents.isCurseBook;

@Mixin(AnvilMenu.class)
public abstract class AnvilMenuMixin {
    @Shadow private int repairItemCountCost;
    @Shadow @Final private DataSlot cost;

    @Inject(method = "createResult", at = @At("HEAD"), cancellable = true)
    private void bunny$formatNameTag(CallbackInfo ci) {
        AnvilMenu menu = (AnvilMenu) (Object) this;
        ItemStack left = menu.getSlot(0).getItem();
        ItemStack right = menu.getSlot(1).getItem();

        if (!left.is(Items.NAME_TAG) && !(left.getItem() instanceof ColoredNameTagItem)) return;

        NameTagProperties current = left.getOrDefault(ModComponents.NAME_TAG_PROPERTIES, NameTagProperties.EMPTY);
        NameTagProperties updated = null;

        if (right.is(Items.INK_SAC) && !current.bold() && ModConfig.INSTANCE.allowBoldNameTag) updated = current.withBold();
        else if (right.is(Items.GHAST_TEAR) && !current.italic() && ModConfig.INSTANCE.allowItalicNameTag) updated = current.withItalic();
        else if (isCurseBook(right) && !current.obfuscated() && ModConfig.INSTANCE.allowObfuscatedNameTag) updated = current.withObfuscated();

        if (updated == null) return;

        ItemStack result = left.copy();
        result.set(ModComponents.NAME_TAG_PROPERTIES, updated);

        menu.getSlot(2).set(result);
        this.cost.set(1);
        this.repairItemCountCost = 1;
        menu.broadcastChanges();
        ci.cancel();
    }
}
