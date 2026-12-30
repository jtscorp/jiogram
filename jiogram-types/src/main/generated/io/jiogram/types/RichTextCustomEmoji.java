package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import io.jiogram.types.RichTextType;

/**
 * A custom emoji.
 *
 * @param type Type of the rich text, always 'custom_emoji'
 * @param customEmojiId Unique identifier of the custom emoji. Use getCustomEmojiStickers to get
 *     full information about the sticker.
 * @param alternativeText Alternative emoji for the custom emoji
 * @see <a href="https://core.telegram.org/bots/api#richtextcustomemoji">RichTextCustomEmoji in the Bot API</a>
 */
@JsonDeserialize
public record RichTextCustomEmoji(
    @JsonProperty("type") RichTextType type,
    @JsonProperty("custom_emoji_id") String customEmojiId,
    @JsonProperty("alternative_text") String alternativeText
) implements RichText {

    public static RichTextCustomEmoji of(String customEmojiId, String alternativeText) {
        return new RichTextCustomEmoji(RichTextType.CUSTOM_EMOJI, customEmojiId, alternativeText);
    }

    public RichTextCustomEmoji withCustomEmojiId(String customEmojiId) {
        return new RichTextCustomEmoji(type, customEmojiId, alternativeText);
    }

    public RichTextCustomEmoji withAlternativeText(String alternativeText) {
        return new RichTextCustomEmoji(type, customEmojiId, alternativeText);
    }
}
