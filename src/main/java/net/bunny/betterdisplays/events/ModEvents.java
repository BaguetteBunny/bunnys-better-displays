package net.bunny.betterdisplays.events;

import net.fabricmc.fabric.api.event.player.UseBlockCallback;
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
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.SignBlock;
import net.minecraft.world.level.block.entity.SignBlockEntity;
import net.minecraft.world.level.block.entity.SignText;
import net.minecraft.world.phys.BlockHitResult;

public class ModEvents {
    public static void register() {
        UseBlockCallback.EVENT.register(ModEvents::changeSignFormat);
    }

    private static InteractionResult changeSignFormat(Player player, Level level, InteractionHand hand, BlockHitResult hit) {
        if (level.isClientSide()) return InteractionResult.PASS;
        if (!(level.getBlockState(hit.getBlockPos()).getBlock() instanceof SignBlock)) return InteractionResult.PASS;
        if (!(level.getBlockEntity(hit.getBlockPos()) instanceof SignBlockEntity sign)) return InteractionResult.PASS;
        if (sign.isWaxed()) return InteractionResult.PASS;

        ItemStack stack = player.getItemInHand(hand);
        ChatFormatting format = null;

        if (stack.is(Items.INK_SAC)) format = ChatFormatting.BOLD;
        else if (stack.is(Items.GHAST_TEAR)) format = ChatFormatting.ITALIC;
        else if (isCurseBook(stack)) format = ChatFormatting.OBFUSCATED;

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
}