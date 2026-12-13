package net.bunny.betterdisplays.block.custom;

import com.mojang.serialization.MapCodec;
import net.bunny.betterdisplays.block.entity.ItemStandBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jspecify.annotations.Nullable;

public class ItemStandBlock extends BaseEntityBlock {
    public static final VoxelShape SHAPE = Block.box(1, 0, 1, 15, 2, 15);
    public static final VoxelShape GLASS_BOX_SHAPE = Block.box(1, 0, 1, 15, 14, 15);
    private static MapCodec<ItemStandBlock> CODEC = simpleCodec(ItemStandBlock::new);
    public static final BooleanProperty HAS_GLASS_BOX = BooleanProperty.create("has_glass_box");

    public ItemStandBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(this.stateDefinition.any().setValue(HAS_GLASS_BOX, false));
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return CODEC;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(HAS_GLASS_BOX);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        if (state.getValue(ItemStandBlock.HAS_GLASS_BOX))
            return GLASS_BOX_SHAPE;
        return SHAPE;
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos worldPosition, BlockState blockState) {
        return new ItemStandBlockEntity(worldPosition, blockState);
    }

    @Override
    public void playerDestroy(Level level, Player player, BlockPos pos, BlockState state, @Nullable BlockEntity blockEntity, ItemStack destroyedWith) {
        if (blockEntity instanceof ItemStandBlockEntity itemStandBlockEntity) {
            itemStandBlockEntity.drops();
            level.updateNeighbourForOutputSignal(pos, this);
        }
        super.playerDestroy(level, player, pos, state, blockEntity, destroyedWith);
    }

    @Override
    protected InteractionResult useItemOn(ItemStack itemStack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        if (level.getBlockEntity(pos) instanceof ItemStandBlockEntity itemStandBlockEntity) {


            if (itemStack.getItem() == Items.GLASS && !state.getValue(ItemStandBlock.HAS_GLASS_BOX)) {
                level.setBlock(pos, state.setValue(HAS_GLASS_BOX, true), Block.UPDATE_ALL);
                if (!player.hasInfiniteMaterials()) itemStack.shrink(1);
                level.playSound(player, pos, SoundEvents.ITEM_PICKUP, SoundSource.BLOCKS, 1f, 2f);
                return InteractionResult.SUCCESS;
            }
            if (itemStack.isEmpty() && state.getValue(ItemStandBlock.HAS_GLASS_BOX)) {
                ItemStack glassItem = new ItemStack(Items.GLASS);
                level.setBlock(pos, state.setValue(HAS_GLASS_BOX, false), Block.UPDATE_ALL);
                if (!player.getInventory().add(glassItem)) player.drop(glassItem, false);
                level.playSound(player, pos, SoundEvents.ITEM_PICKUP, SoundSource.BLOCKS, 1f, 1f);
                return InteractionResult.SUCCESS;
            }


            boolean isItemFrameEmpty = itemStandBlockEntity.isEmpty();

            if (isItemFrameEmpty && !itemStack.isEmpty()) {
                itemStandBlockEntity.setTheItem(itemStack);
                if (!player.hasInfiniteMaterials()) itemStack.shrink(1);
                level.playSound(player, pos, SoundEvents.ITEM_PICKUP, SoundSource.BLOCKS, 1f, 2f);
            }

            else if (!isItemFrameEmpty) {
                ItemStack stackOnPedestal = itemStandBlockEntity.getTheItem();
                itemStandBlockEntity.clearContent();

                if (!player.getInventory().add(stackOnPedestal)) player.drop(stackOnPedestal, false);

                level.playSound(player, pos, SoundEvents.ITEM_PICKUP, SoundSource.BLOCKS, 1f, 1f);
            }
        }
        return InteractionResult.SUCCESS;
    }

    @Override
    protected boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        BlockPos below = pos.below();
        return level.getBlockState(below).isFaceSturdy(level, below, Direction.UP);
    }

    @Override
    protected BlockState updateShape(BlockState state, LevelReader level, ScheduledTickAccess ticks, BlockPos pos, Direction directionToNeighbour, BlockPos neighbourPos, BlockState neighbourState, RandomSource random) {
        if (directionToNeighbour == Direction.DOWN && !state.canSurvive(level, pos)) {
            return Blocks.AIR.defaultBlockState();
        }
        return super.updateShape(state, level, ticks, pos, directionToNeighbour, neighbourPos, neighbourState, random);
    }
}
