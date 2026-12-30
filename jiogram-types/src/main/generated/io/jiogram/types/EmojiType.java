package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

/**
 * This object describes an emoji. Currently, it can be one of
 * <br>- EmojiTypeEmoji
 * <br>- EmojiTypeCustomEmoji
 *
 * @see <a href="https://core.telegram.org/bots/api#emojitype">EmojiType in the Bot API</a>
 */
@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, property = "type", visible = true, defaultImpl = EmojiTypeUnknown.class)
@JsonSubTypes({
    @JsonSubTypes.Type(value = EmojiTypeCustomEmoji.class, name = "custom_emoji"),
    @JsonSubTypes.Type(value = EmojiTypeEmoji.class, name = "emoji")
})
public sealed interface EmojiType permits EmojiTypeCustomEmoji, EmojiTypeEmoji, EmojiTypeUnknown {}
