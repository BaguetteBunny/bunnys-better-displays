package net.bunny.betterdisplays.util;

import net.minecraft.client.renderer.item.ItemStackRenderState;

public interface SignRenderItemAccess {
    ItemStackRenderState bunny$getItemState();
    float bunny$getAngle();
    void bunny$setAngle(float angle);
}
