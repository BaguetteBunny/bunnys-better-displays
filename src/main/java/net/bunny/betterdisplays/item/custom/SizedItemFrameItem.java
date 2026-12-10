package net.bunny.betterdisplays.item.custom;

import net.bunny.betterdisplays.util.ItemFrameAccess;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.decoration.GlowItemFrame;
import net.minecraft.world.entity.decoration.HangingEntity;
import net.minecraft.world.entity.decoration.ItemFrame;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.GameEvent;

public class SizedItemFrameItem extends Item {
    private final EntityType<? extends HangingEntity> type;
    private final float size;

    public SizedItemFrameItem(final EntityType<? extends HangingEntity> entityType, float added_size, final Item.Properties properties) {
        super(properties);
        this.type = entityType;
        this.size = added_size;
    }

    public InteractionResult useOn(final UseOnContext context) {
        BlockPos pos = context.getClickedPos();
        Direction clickedFace = context.getClickedFace();
        BlockPos blockPos = pos.relative(clickedFace);
        Player player = context.getPlayer();
        ItemStack itemInHand = context.getItemInHand();
        if (player != null && !this.mayPlace(player, clickedFace, itemInHand, blockPos)) {
            return InteractionResult.FAIL;
        } else {
            Level level = context.getLevel();
            HangingEntity entity;


            if (this.type == EntityType.ITEM_FRAME) {
                entity = new ItemFrame(level, blockPos, clickedFace);
            } else {
                if (this.type != EntityType.GLOW_ITEM_FRAME) {
                    return InteractionResult.SUCCESS;
                }

                entity = new GlowItemFrame(level, blockPos, clickedFace);
            }

            ((ItemFrameAccess) entity).bunny$setItemScale(this.size);
            ((ItemFrameAccess) entity).bunny$setItemFrameScale(this.size);

            EntityType.createDefaultStackConfig(level, itemInHand, player).accept(entity);
            if (entity.survives()) {
                if (!level.isClientSide()) {
                    entity.playPlacementSound();
                    level.gameEvent(player, GameEvent.ENTITY_PLACE, entity.position());
                    level.addFreshEntity(entity);
                }

                itemInHand.shrink(1);
                return InteractionResult.SUCCESS;
            } else {
                return InteractionResult.CONSUME;
            }
        }
    }

    protected boolean mayPlace(final Player player, final Direction direction, final ItemStack itemStack, final BlockPos blockPos) {
        return player.level().isInsideBuildHeight(blockPos) && player.mayUseItemAt(blockPos, direction, itemStack);
    }
}
