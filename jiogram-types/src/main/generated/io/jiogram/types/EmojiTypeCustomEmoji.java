package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.EmojiTypeType;
import java.util.Objects;

/**
 * A custom emoji.
 *
 * @see <a href="https://core.telegram.org/bots/api#emojitypecustomemoji">EmojiTypeCustomEmoji in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class EmojiTypeCustomEmoji implements EmojiType {

    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY)
    private final EmojiTypeType type;

    @JsonProperty("custom_emoji_id")
    private final String customEmojiId;

    /**
     * Creates a new {@code EmojiTypeCustomEmoji} instance.
     *
     * @param type Type of the emoji, always 'custom_emoji'
     * @param customEmojiId Identifier of the custom emoji. Use getCustomEmojiStickers to get full
     *     information about the sticker.
     */
    @JsonCreator
    public EmojiTypeCustomEmoji(
            @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) EmojiTypeType type,
            @JsonProperty("custom_emoji_id") String customEmojiId) {
        this.type = type;
        this.customEmojiId = customEmojiId;
    }

    public static EmojiTypeCustomEmoji of(String customEmojiId) {
        return new EmojiTypeCustomEmoji(EmojiTypeType.CUSTOM_EMOJI, customEmojiId);
    }

    /**
     * Type of the emoji, always 'custom_emoji'
     */
    public EmojiTypeType type() {
        return type;
    }

    /**
     * Identifier of the custom emoji. Use getCustomEmojiStickers to get full information about the
     * sticker.
     */
    public String customEmojiId() {
        return customEmojiId;
    }

    public EmojiTypeCustomEmoji withCustomEmojiId(String customEmojiId) {
        return new EmojiTypeCustomEmoji(type, customEmojiId);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof EmojiTypeCustomEmoji)) {
            return false;
        }
        EmojiTypeCustomEmoji that = (EmojiTypeCustomEmoji) o;
        return Objects.equals(this.type, that.type)
                && Objects.equals(this.customEmojiId, that.customEmojiId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.customEmojiId);
    }

    @Override
    public String toString() {
        return "EmojiTypeCustomEmoji[type=" + this.type
                + ", customEmojiId=" + this.customEmojiId
                + "]";
    }
}
