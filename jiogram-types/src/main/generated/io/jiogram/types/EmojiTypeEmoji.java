package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.EmojiTypeType;

/**
 * A regular emoji.
 *
 * @param type Type of the emoji, always 'emoji'
 * @param emoji The emoji
 * @see <a href="https://core.telegram.org/bots/api#emojitypeemoji">EmojiTypeEmoji in the Bot API</a>
 */
public record EmojiTypeEmoji(
    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) EmojiTypeType type,
    @JsonProperty("emoji") String emoji
) implements EmojiType {

    public static EmojiTypeEmoji of(String emoji) {
        return new EmojiTypeEmoji(EmojiTypeType.EMOJI, emoji);
    }

    public EmojiTypeEmoji withEmoji(String emoji) {
        return new EmojiTypeEmoji(type, emoji);
    }
}
