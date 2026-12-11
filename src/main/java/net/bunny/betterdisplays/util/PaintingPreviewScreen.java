package net.bunny.betterdisplays.util;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.decoration.painting.PaintingVariant;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.glfw.GLFW;

public class PaintingPreviewScreen extends Screen {
    private final PaintingVariant variant;
    private final Identifier texture;
    private final @Nullable Screen parent;

    public static @Nullable Screen keepAlive;

    public PaintingPreviewScreen(Holder<PaintingVariant> holder, @Nullable Screen parent) {
        super(Component.empty());
        this.variant = holder.value();
        this.parent = parent;
        Identifier id = variant.assetId();
        this.texture = id.withPath(p -> "textures/painting/" + p + ".png");

        this.minecraft.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.PAINTING_PLACE, .75F));
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a) {
        super.extractRenderState(graphics, mouseX, mouseY, a);

        int texW = variant.width() * 16;
        int texH = variant.height() * 16;

        int scale = Math.max(1, Math.min((this.width - 40) / texW, (this.height - 60) / texH));
        int drawW = texW * scale;
        int drawH = texH * scale;
        int x = (this.width - drawW) / 2;
        int y = (this.height - drawH) / 2;

        graphics.fill(x - 4, y - 4, x + drawW + 4, y + drawH + 4, 0xFF3B2A1A);

        graphics.blit(RenderPipelines.GUI_TEXTURED, texture, x, y, 0.0F, 0.0F, drawW, drawH, texW, texH, texW, texH);

        variant.title().ifPresent(t -> graphics.centeredText(this.font, t, this.width / 2, y - 18, 0xFFFFFFFF));
    }

    @Override
    public boolean keyPressed(KeyEvent event) {
        this.onClose();
        return true;
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        this.onClose();
        return true;
    }

    @Override
    public boolean isPauseScreen() { return false; }

    @Override
    public void onClose() {
        this.minecraft.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.PAINTING_BREAK, .75F));
        this.minecraft.setScreen(parent);
    }


    @Override
    public void removed() {
        keepAlive = null;
        super.removed();
    }
}
