package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.EmojiTypeType;

/**
 * A custom emoji.
 *
 * @param type Type of the emoji, always 'custom_emoji'
 * @param customEmojiId Identifier of the custom emoji. Use getCustomEmojiStickers to get full
 *     information about the sticker.
 * @see <a href="https://core.telegram.org/bots/api#emojitypecustomemoji">EmojiTypeCustomEmoji in the Bot API</a>
 */
public record EmojiTypeCustomEmoji(
    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) EmojiTypeType type,
    @JsonProperty("custom_emoji_id") String customEmojiId
) implements EmojiType {

    public static EmojiTypeCustomEmoji of(String customEmojiId) {
        return new EmojiTypeCustomEmoji(EmojiTypeType.CUSTOM_EMOJI, customEmojiId);
    }

    public EmojiTypeCustomEmoji withCustomEmojiId(String customEmojiId) {
        return new EmojiTypeCustomEmoji(type, customEmojiId);
    }
}
