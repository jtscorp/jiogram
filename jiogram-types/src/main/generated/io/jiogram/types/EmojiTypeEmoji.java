package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.EmojiTypeType;
import java.util.Objects;

/**
 * A regular emoji.
 *
 * @see <a href="https://core.telegram.org/bots/api#emojitypeemoji">EmojiTypeEmoji in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class EmojiTypeEmoji implements EmojiType {

    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY)
    private final EmojiTypeType type;

    @JsonProperty("emoji")
    private final String emoji;

    /**
     * Creates a new {@code EmojiTypeEmoji} instance.
     *
     * @param type Type of the emoji, always 'emoji'
     * @param emoji The emoji
     */
    @JsonCreator
    public EmojiTypeEmoji(
            @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) EmojiTypeType type,
            @JsonProperty("emoji") String emoji) {
        this.type = type;
        this.emoji = emoji;
    }

    public static EmojiTypeEmoji of(String emoji) {
        return new EmojiTypeEmoji(EmojiTypeType.EMOJI, emoji);
    }

    /**
     * Type of the emoji, always 'emoji'
     */
    public EmojiTypeType type() {
        return type;
    }

    /**
     * The emoji
     */
    public String emoji() {
        return emoji;
    }

    public EmojiTypeEmoji withEmoji(String emoji) {
        return new EmojiTypeEmoji(type, emoji);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof EmojiTypeEmoji)) {
            return false;
        }
        EmojiTypeEmoji that = (EmojiTypeEmoji) o;
        return Objects.equals(this.type, that.type)
                && Objects.equals(this.emoji, that.emoji);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.emoji);
    }

    @Override
    public String toString() {
        return "EmojiTypeEmoji[type=" + this.type
                + ", emoji=" + this.emoji
                + "]";
    }
}
