package net.bunny.betterdisplays.mixin;

import net.bunny.betterdisplays.config.ModConfig;
import net.bunny.betterdisplays.util.PaintingPreviewScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.StonecutterScreen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.decoration.painting.PaintingVariant;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.StonecutterMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.display.SlotDisplayContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(StonecutterScreen.class)
public abstract class StonecutterScreenMixin extends AbstractContainerScreen<StonecutterMenu> {
    @Shadow private int startIndex;
    @Shadow private boolean displayRecipes;

    private StonecutterScreenMixin(StonecutterMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
    }

    @Inject(method = "mouseClicked", at = @At("HEAD"), cancellable = true)
    private void bunny$previewPainting(MouseButtonEvent event, boolean doubleClick, CallbackInfoReturnable<Boolean> cir) {
        if (!this.displayRecipes || event.button() != 1 || !ModConfig.INSTANCE.allowPaintingPreviewInStonecutter) return;

        int xo = this.leftPos + 52;
        int yo = this.topPos + 14;
        int endIndex = this.startIndex + 12;
        var visible = this.menu.getVisibleRecipes();

        for (int index = this.startIndex; index < endIndex && index < visible.size(); index++) {
            int pos = index - this.startIndex;
            double xx = event.x() - (xo + pos % 4 * 16);
            double yy = event.y() - (yo + pos / 4 * 18);

            if (xx >= 0 && yy >= 0 && xx < 16 && yy < 18) {
                var display = visible.entries().get(index).recipe().optionDisplay();
                ItemStack stack = display.resolveForFirstStack(
                        SlotDisplayContext.fromLevel(this.minecraft.level));

                Holder<PaintingVariant> variant = stack.get(DataComponents.PAINTING_VARIANT);
                if (variant != null) {
                    PaintingPreviewScreen.keepAlive = (Screen) (Object) this;
                    this.minecraft.setScreen(new PaintingPreviewScreen(variant, (Screen) (Object) this));
                    cir.setReturnValue(true);
                }
                return;
            }
        }
    }
}
