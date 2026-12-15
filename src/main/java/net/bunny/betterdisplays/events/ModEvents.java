package net.bunny.betterdisplays.events;

import net.bunny.betterdisplays.components.ModComponents;
import net.bunny.betterdisplays.components.custom.NameTagProperties;
import net.bunny.betterdisplays.config.ModConfig;
import net.bunny.betterdisplays.item.custom.ColoredNameTagItem;
import net.bunny.betterdisplays.util.SignItemAccess;
import net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.fabricmc.fabric.api.event.player.UseEntityCallback;
import net.minecraft.ChatFormatting;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.EnchantmentTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.SignBlock;
import net.minecraft.world.level.block.entity.HangingSignBlockEntity;
import net.minecraft.world.level.block.entity.SignBlockEntity;
import net.minecraft.world.level.block.entity.SignText;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class ModEvents {
    public static void register() {
        UseBlockCallback.EVENT.register(ModEvents::changeSignFormat);
        UseBlockCallback.EVENT.register(ModEvents::changeHangingSignItem);
        UseEntityCallback.EVENT.register(ModEvents::changeArmorStand);
        UseEntityCallback.EVENT.register(ModEvents::applyNameTagFormatting);
        ItemTooltipCallback.EVENT.register(ModEvents::applyNameTagFormatTooltip);
    }

    private static InteractionResult changeHangingSignItem(Player player, Level level, InteractionHand hand, BlockHitResult hit) {
        if (hand != InteractionHand.MAIN_HAND || !player.isShiftKeyDown() || !ModConfig.INSTANCE.allowHangingSignEquipItems) return InteractionResult.PASS;
        if (!(level.getBlockEntity(hit.getBlockPos()) instanceof HangingSignBlockEntity sign)) return InteractionResult.PASS;

        SignItemAccess access = (SignItemAccess) sign;
        ItemStack held = player.getMainHandItem();
        if (held.getItem() instanceof SignApplicator) return InteractionResult.PASS;

        boolean hasItem = !access.bunny$getDisplayItem().isEmpty();
        if (!hasItem && held.isEmpty()) return InteractionResult.PASS;

        if (!level.isClientSide()) {
            if (hasItem) {
                ItemStack out = access.bunny$getDisplayItem();
                access.bunny$setDisplayItem(ItemStack.EMPTY);
                if (!player.getInventory().add(out)) player.drop(out, false);
            } else {
                access.bunny$setDisplayItem(held);
                if (!player.hasInfiniteMaterials()) held.shrink(1);
            }
            level.playSound(null, hit.getBlockPos(), SoundEvents.ITEM_PICKUP, SoundSource.BLOCKS, 1.0F, hasItem ? 1.0F : 2.0F);
        }
        return InteractionResult.SUCCESS;
    }

    private static void applyNameTagFormatTooltip(ItemStack itemStack, Item.TooltipContext tooltipContext, TooltipFlag tooltipFlag, List<Component> components) {
        NameTagProperties p = itemStack.get(ModComponents.NAME_TAG_PROPERTIES);
        if (p == null) return;
        if (p.bold()) components.add(Component.translatable("tooltip.bunnys-better-displays.format.bold").withStyle(ChatFormatting.GRAY));
        if (p.italic()) components.add(Component.translatable("tooltip.bunnys-better-displays.format.italic").withStyle(ChatFormatting.GRAY));
        if (p.obfuscated()) components.add(Component.translatable("tooltip.bunnys-better-displays.format.obfuscated").withStyle(ChatFormatting.GRAY));
    }

    private static InteractionResult applyNameTagFormatting(Player player, Level level, InteractionHand hand, Entity entity, @Nullable EntityHitResult hitResult) {
        if (player.isSpectator()) return InteractionResult.PASS;

        ItemStack stack = player.getItemInHand(hand);
        if (!(entity instanceof LivingEntity living)) return InteractionResult.PASS;

        if (stack.getItem() instanceof ColoredNameTagItem) {
            return stack.interactLivingEntity(player, living, hand);
        }

        if (stack.is(Items.NAME_TAG) && stack.has(ModComponents.NAME_TAG_PROPERTIES)) {
            NameTagProperties props = stack.get(ModComponents.NAME_TAG_PROPERTIES);
            int count = stack.getCount();
            InteractionResult result = stack.interactLivingEntity(player, living, hand);
            if (result.consumesAction() && !level.isClientSide() && living.getCustomName() != null) {
                living.setCustomName(props.apply(living.getCustomName()));
            }
            if (player.hasInfiniteMaterials()) stack.setCount(count);
            return result;
        }
        return InteractionResult.PASS;
    }

    private static InteractionResult changeArmorStand(Player player, Level level, InteractionHand hand, Entity entity, @Nullable EntityHitResult hitResult) {
        if (hand != InteractionHand.MAIN_HAND || level.isClientSide() || !player.isShiftKeyDown() || !(entity instanceof ArmorStand stand)) {
            return InteractionResult.PASS;
        }

        ItemStack stack = player.getMainHandItem();

        if (stack.is(Items.STICK) && !stand.showArms() && ModConfig.INSTANCE.allowArmorStandHaveArms) {
            stand.setShowArms(true);
            if (!player.hasInfiniteMaterials()) stack.shrink(1);
        } else if (stack.is(Items.PHANTOM_MEMBRANE) && !stand.isInvisible() && ModConfig.INSTANCE.allowArmorStandsTurnInvisible) {
            stand.setInvisible(true);
            if (!player.hasInfiniteMaterials()) stack.shrink(1);
        } else if (ModConfig.INSTANCE.allowArmorStandSwapAllItems) {
            ItemStack playerHead  = player.getItemBySlot(EquipmentSlot.HEAD);
            ItemStack playerChest = player.getItemBySlot(EquipmentSlot.CHEST);
            ItemStack playerLegs  = player.getItemBySlot(EquipmentSlot.LEGS);
            ItemStack playerFeet  = player.getItemBySlot(EquipmentSlot.FEET);
            ItemStack playerHand  = player.getItemBySlot(EquipmentSlot.MAINHAND);

            player.setItemSlot(EquipmentSlot.HEAD,  stand.getItemBySlot(EquipmentSlot.HEAD));
            player.setItemSlot(EquipmentSlot.CHEST, stand.getItemBySlot(EquipmentSlot.CHEST));
            player.setItemSlot(EquipmentSlot.LEGS,  stand.getItemBySlot(EquipmentSlot.LEGS));
            player.setItemSlot(EquipmentSlot.FEET,  stand.getItemBySlot(EquipmentSlot.FEET));

            stand.setItemSlot(EquipmentSlot.HEAD,  playerHead);
            stand.setItemSlot(EquipmentSlot.CHEST, playerChest);
            stand.setItemSlot(EquipmentSlot.LEGS,  playerLegs);
            stand.setItemSlot(EquipmentSlot.FEET,  playerFeet);

            if (stand.showArms()) {
                player.setItemSlot(EquipmentSlot.MAINHAND, stand.getItemBySlot(EquipmentSlot.MAINHAND));
                stand.setItemSlot(EquipmentSlot.MAINHAND, playerHand);
            }
        }

        level.playSound(null, stand.blockPosition(), SoundEvents.UI_BUTTON_CLICK.value(), SoundSource.BLOCKS, 1.0F, 1.0F);
        return InteractionResult.SUCCESS_SERVER;
    }

    private static InteractionResult changeSignFormat(Player player, Level level, InteractionHand hand, BlockHitResult hit) {
        if (level.isClientSide()) return InteractionResult.PASS;
        if (!(level.getBlockState(hit.getBlockPos()).getBlock() instanceof SignBlock)) return InteractionResult.PASS;
        if (!(level.getBlockEntity(hit.getBlockPos()) instanceof SignBlockEntity sign)) return InteractionResult.PASS;
        if (sign.isWaxed()) return InteractionResult.PASS;

        ItemStack stack = player.getItemInHand(hand);
        ChatFormatting format = null;

        if (stack.is(Items.INK_SAC) && ModConfig.INSTANCE.allowBoldSign) format = ChatFormatting.BOLD;
        else if (stack.is(Items.GHAST_TEAR) && ModConfig.INSTANCE.allowItalicSign) format = ChatFormatting.ITALIC;
        else if (isCurseBook(stack) && ModConfig.INSTANCE.allowObfuscatedSign) format = ChatFormatting.OBFUSCATED;

        if (format == null) return InteractionResult.PASS;

        if (applyFormat(sign, player, sign.isFacingFrontText(player), format)) {
            level.playSound(null, hit.getBlockPos(), SoundEvents.DYE_USE, SoundSource.BLOCKS, 1.0F, 0.5F);
            if (!player.hasInfiniteMaterials()) stack.shrink(1);
            return InteractionResult.SUCCESS_SERVER;
        }
        return InteractionResult.PASS;
    }

    private static boolean applyFormat(SignBlockEntity sign, Player player, boolean front, ChatFormatting format) {
        boolean filtering = player.isTextFilteringEnabled();
        SignText current = sign.getText(front);

        boolean anyToChange = false;
        for (Component line : current.getMessages(filtering)) {
            if (line.getString().isEmpty()) continue;
            Style style = line.getStyle();
            if (!style.applyFormat(format).equals(style)) {
                anyToChange = true;
                break;
            }
        }
        if (!anyToChange) return false;

        return sign.updateText(text -> {
            for (int i = 0; i < 4; i++) {
                Component line = text.getMessage(i, filtering);
                if (line.getString().isEmpty()) continue;
                text = text.setMessage(i, line.copy().withStyle(format));
            }
            return text;
        }, front);
    }

    public static boolean isCurseBook(ItemStack stack) {
        if (!stack.is(Items.ENCHANTED_BOOK)) return false;

        ItemEnchantments stored = stack.get(DataComponents.STORED_ENCHANTMENTS);
        if (stored == null) return false;

        for (Holder<Enchantment> enchantment : stored.keySet()) {
            if (enchantment.is(EnchantmentTags.CURSE)) return true;
        }
        return false;
    }

    public static boolean hasAnyEquipment(ArmorStand stand) {
        for (EquipmentSlot slot : EquipmentSlot.values()) {
            if (!stand.getItemBySlot(slot).isEmpty()) return true;
        }
        return false;
    }
}