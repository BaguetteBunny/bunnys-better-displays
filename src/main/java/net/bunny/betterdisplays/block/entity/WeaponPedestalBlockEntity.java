package net.bunny.betterdisplays.block.entity;

import net.bunny.betterdisplays.block.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.Containers;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.ticks.ContainerSingleItem;
import org.jspecify.annotations.Nullable;

public class WeaponPedestalBlockEntity extends BlockEntity implements ContainerSingleItem.BlockContainerSingleItem {
    public NonNullList<ItemStack> inventory = NonNullList.withSize(1, ItemStack.EMPTY);
    public Integer rotation = 0;
    public Float extraDepth = 0f;

    public WeaponPedestalBlockEntity(BlockPos worldPosition, BlockState blockState) {
        super(ModBlockEntities.WEAPON_PEDESTAL_BE, worldPosition, blockState);
    }

    @Override
    public BlockEntity getContainerBlockEntity() {
        return this;
    }

    @Override
    public ItemStack getTheItem() {
        return inventory.getFirst();
    }

    @Override
    public void setTheItem(ItemStack itemStack) {
        setChanged();
        inventory.set(0, itemStack.copyWithCount(1));

        if (getTheItem().is(ItemTags.AXES) || getTheItem().is(ItemTags.MACE_ENCHANTABLE)) this.extraDepth = 0.1f;
        else if (getTheItem().is(ItemTags.TRIDENT_ENCHANTABLE) || getTheItem().is(ItemTags.PICKAXES)) this.extraDepth = 0.075f;
        else if (getTheItem().is(ItemTags.SPEARS) || getTheItem().is(ItemTags.SHOVELS) || getTheItem().is(ItemTags.HOES)) this.extraDepth = 0.05f;
    }

    @Override
    public void clearContent() {
        inventory.set(0, ItemStack.EMPTY);
    }

    public void drops() {
        Containers.dropContents(this.level, this.worldPosition, this.inventory);
    }

    public void rotate() {
        this.rotation = (this.rotation + 1) % 8;
        setChanged();
    }

    // BE Data Methods
    @Override
    protected void saveAdditional(ValueOutput output) {
        super.saveAdditional(output);
        ContainerHelper.saveAllItems(output, this.inventory);
        output.putInt("ShouldRotate", this.rotation);
        output.putFloat("ExtraDepth", this.extraDepth);
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        ContainerHelper.loadAllItems(input, this.inventory);
        this.rotation = input.getIntOr("ShouldRotate", 0);
        this.extraDepth = input.getFloatOr("ExtraDepth", 0f);
    }

    // BE Sync Methods
    @Override
    public void setChanged() {
        super.setChanged();
        if (!level.isClientSide()) {
            level.sendBlockUpdated(worldPosition, this.getBlockState(), this.getBlockState(), 3);
        }
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        return saveWithoutMetadata(registries);
    }

    @Override
    public @Nullable Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }
}