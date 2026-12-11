package net.bunny.betterdisplays.item.custom;

import net.bunny.betterdisplays.components.ModComponents;
import net.bunny.betterdisplays.components.custom.NameTagProperties;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.NameTagItem;
import org.jspecify.annotations.NonNull;

import java.util.Map;

public class ColoredNameTagItem extends NameTagItem {
    private static final Map<String, Integer> NAME_COLORS = Map.of(
            "Ysabella", 8388608,
            "Dream", 43315,
            "Baguette_Bunny", 16714856,
            "sdantaray", 65535,
            "TheCryingGrim", 14863280,
            "Dawk1203", 15511040,
            "Mogswamp", 4388243,
            "Fundy", 16570281
    );

    public final int firstTextColor;
    public final int secondTextColor;

    public ColoredNameTagItem(Item.Properties properties, int firstTextColor, int secondTextColor) {
        super(properties);
        this.firstTextColor = firstTextColor;
        this.secondTextColor = secondTextColor;
    }

    public ColoredNameTagItem(Item.Properties properties, int color) {
        this(properties, color, color);
    }

    @Override
    public @NonNull InteractionResult interactLivingEntity(ItemStack stack, @NonNull Player player, @NonNull LivingEntity target, @NonNull InteractionHand hand) {
        Component colorlessText = stack.get(DataComponents.CUSTOM_NAME);

        if (colorlessText == null || target instanceof Player) return InteractionResult.PASS;

        if (!player.level().isClientSide() && target.isAlive()) {
            Component named;
            if (this.firstTextColor != this.secondTextColor) {
                named = setGradient(colorlessText, this.firstTextColor, this.secondTextColor);
            } else {
                named = colorize(colorlessText, NAME_COLORS.getOrDefault(colorlessText.getString(), this.firstTextColor));
            }

            NameTagProperties props = stack.getOrDefault(ModComponents.NAME_TAG_PROPERTIES, NameTagProperties.EMPTY);
            target.setCustomName(props.apply(named));

            if (target instanceof Mob mob) mob.setPersistenceRequired();
            if (!player.hasInfiniteMaterials()) stack.shrink(1);
        }

        return InteractionResult.SUCCESS;
    }

    private static MutableComponent colorize(Component text, int color) {
        return text.copy().withStyle(style -> style.withColor(color));
    }

    public static Component setGradient(Component text, int firstColor, int secondColor) {
        String textStr = text.getString();
        if (textStr.isEmpty()) return text;

        int[] first = intToRGB(firstColor);
        int[] second = intToRGB(secondColor);
        int length = textStr.length();

        double rStep = (second[0] - first[0]) / (double) length;
        double gStep = (second[1] - first[1]) / (double) length;
        double bStep = (second[2] - first[2]) / (double) length;

        int[] current = first.clone();
        MutableComponent result = colorize(Component.literal(String.valueOf(textStr.charAt(0))), firstColor);

        for (int i = 1; i < length; i++) {
            current[0] = (int) (current[0] + rStep);
            current[1] = (int) (current[1] + gStep);
            current[2] = (int) (current[2] + bStep);

            result.append(colorize(Component.literal(String.valueOf(textStr.charAt(i))), RGBtoInt(current)));
        }
        return result;
    }

    public static int[] intToRGB(int color) {
        return new int[]{(color >> 16) & 0xFF, (color >> 8) & 0xFF, color & 0xFF};
    }

    public static int RGBtoInt(int[] rgb) {
        return (rgb[0] << 16) | (rgb[1] << 8) | rgb[2];
    }
}
