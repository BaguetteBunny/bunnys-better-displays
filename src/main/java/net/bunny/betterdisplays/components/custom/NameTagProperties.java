package net.bunny.betterdisplays.components.custom;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;

public record NameTagProperties(boolean bold, boolean italic, boolean obfuscated) {
    public static final NameTagProperties EMPTY = new NameTagProperties(false, false, false);

    public static final Codec<NameTagProperties> CODEC = RecordCodecBuilder.create(i -> i.group(
            Codec.BOOL.optionalFieldOf("bold", false).forGetter(NameTagProperties::bold),
            Codec.BOOL.optionalFieldOf("italic", false).forGetter(NameTagProperties::italic),
            Codec.BOOL.optionalFieldOf("obfuscated", false).forGetter(NameTagProperties::obfuscated)
    ).apply(i, NameTagProperties::new));

    public static final StreamCodec<ByteBuf, NameTagProperties> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.BOOL, NameTagProperties::bold,
            ByteBufCodecs.BOOL, NameTagProperties::italic,
            ByteBufCodecs.BOOL, NameTagProperties::obfuscated,
            NameTagProperties::new);

    public NameTagProperties withBold() { return new NameTagProperties(true, italic, obfuscated); }
    public NameTagProperties withItalic() { return new NameTagProperties(bold, true, obfuscated); }
    public NameTagProperties withObfuscated() { return new NameTagProperties(bold, italic, true); }

    public Component apply(Component name) {
        MutableComponent out = Component.empty().append(name);
        if (bold) out = out.withStyle(ChatFormatting.BOLD);
        if (italic) out = out.withStyle(ChatFormatting.ITALIC);
        if (obfuscated) out = out.withStyle(ChatFormatting.OBFUSCATED);
        return out;
    }
}
