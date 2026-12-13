package net.bunny.betterdisplays.block.custom;

import com.mojang.serialization.MapCodec;
import net.bunny.betterdisplays.block.entity.WeaponPedestalBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jspecify.annotations.Nullable;

public class WeaponPedestalBlock extends BaseEntityBlock {
    public static final VoxelShape SHAPE = Shapes.or(
            Block.box(0, 0, 0, 16, 4, 16),
            Block.box(3, 4, 3, 13, 5, 13)
    );

    private static MapCodec<WeaponPedestalBlock> CODEC = simpleCodec(WeaponPedestalBlock::new);

    public WeaponPedestalBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return CODEC;
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos worldPosition, BlockState blockState) {
        return new WeaponPedestalBlockEntity(worldPosition, blockState);
    }

    @Override
    public void playerDestroy(Level level, Player player, BlockPos pos, BlockState state, @Nullable BlockEntity blockEntity, ItemStack destroyedWith) {
        if (blockEntity instanceof WeaponPedestalBlockEntity weaponPedestalBlockEntity) {
            weaponPedestalBlockEntity.drops();
            level.updateNeighbourForOutputSignal(pos, this);
        }
        super.playerDestroy(level, player, pos, state, blockEntity, destroyedWith);
    }

    @Override
    protected InteractionResult useItemOn(ItemStack itemStack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        if (level.getBlockEntity(pos) instanceof WeaponPedestalBlockEntity weaponPedestalBlockEntity) {

            if (player.isShiftKeyDown()) {
                if (!level.isClientSide()) weaponPedestalBlockEntity.rotate();
                level.playSound(player, pos, SoundEvents.STONE_PLACE, SoundSource.BLOCKS, 1f, 2f);
                return InteractionResult.SUCCESS;
            }

            boolean isItemFrameEmpty = weaponPedestalBlockEntity.isEmpty();

            if (isItemFrameEmpty && !itemStack.isEmpty() && isValidItem(itemStack)) {
                weaponPedestalBlockEntity.setTheItem(itemStack);
                if (!player.hasInfiniteMaterials()) itemStack.shrink(1);
                level.playSound(player, pos, SoundEvents.STONE_PLACE, SoundSource.BLOCKS, 1f, 2f);
            }

            else if (!isItemFrameEmpty) {
                ItemStack stackOnPedestal = weaponPedestalBlockEntity.getTheItem();
                weaponPedestalBlockEntity.clearContent();

                if (!player.getInventory().add(stackOnPedestal)) player.drop(stackOnPedestal, false);

                level.playSound(player, pos, SoundEvents.STONE_BREAK, SoundSource.BLOCKS, 1f, 1f);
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

    public boolean isValidItem(ItemStack stack) {
        if (stack.is(ItemTags.SWORDS)) return true;
        if (stack.is(ItemTags.AXES)) return true;
        if (stack.is(ItemTags.PICKAXES)) return true;
        if (stack.is(ItemTags.SHOVELS)) return true;
        if (stack.is(ItemTags.TRIDENT_ENCHANTABLE)) return true;
        if (stack.is(ItemTags.MACE_ENCHANTABLE)) return true;
        if (stack.is(ItemTags.HOES)) return true;
        if (stack.is(ItemTags.LUNGE_ENCHANTABLE)) return true;
        return false;
    }
}
