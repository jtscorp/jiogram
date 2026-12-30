package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import io.jiogram.types.RichTextType;
import java.util.Objects;

/**
 * A custom emoji.
 *
 * @see <a href="https://core.telegram.org/bots/api#richtextcustomemoji">RichTextCustomEmoji in the Bot API</a>
 */
@JsonDeserialize
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class RichTextCustomEmoji implements RichText {

    @JsonProperty("type")
    private final RichTextType type;

    @JsonProperty("custom_emoji_id")
    private final String customEmojiId;

    @JsonProperty("alternative_text")
    private final String alternativeText;

    /**
     * Creates a new {@code RichTextCustomEmoji} instance.
     *
     * @param type Type of the rich text, always 'custom_emoji'
     * @param customEmojiId Unique identifier of the custom emoji. Use getCustomEmojiStickers to get
     *     full information about the sticker.
     * @param alternativeText Alternative emoji for the custom emoji
     */
    @JsonCreator
    public RichTextCustomEmoji(
            @JsonProperty("type") RichTextType type,
            @JsonProperty("custom_emoji_id") String customEmojiId,
            @JsonProperty("alternative_text") String alternativeText) {
        this.type = type;
        this.customEmojiId = customEmojiId;
        this.alternativeText = alternativeText;
    }

    public static RichTextCustomEmoji of(String customEmojiId, String alternativeText) {
        return new RichTextCustomEmoji(RichTextType.CUSTOM_EMOJI, customEmojiId, alternativeText);
    }

    /**
     * Type of the rich text, always 'custom_emoji'
     */
    public RichTextType type() {
        return type;
    }

    /**
     * Unique identifier of the custom emoji. Use getCustomEmojiStickers to get full information
     * about the sticker.
     */
    public String customEmojiId() {
        return customEmojiId;
    }

    /**
     * Alternative emoji for the custom emoji
     */
    public String alternativeText() {
        return alternativeText;
    }

    public RichTextCustomEmoji withCustomEmojiId(String customEmojiId) {
        return new RichTextCustomEmoji(type, customEmojiId, alternativeText);
    }

    public RichTextCustomEmoji withAlternativeText(String alternativeText) {
        return new RichTextCustomEmoji(type, customEmojiId, alternativeText);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RichTextCustomEmoji)) {
            return false;
        }
        RichTextCustomEmoji that = (RichTextCustomEmoji) o;
        return Objects.equals(this.type, that.type)
                && Objects.equals(this.customEmojiId, that.customEmojiId)
                && Objects.equals(this.alternativeText, that.alternativeText);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.customEmojiId, this.alternativeText);
    }

    @Override
    public String toString() {
        return "RichTextCustomEmoji[type=" + this.type
                + ", customEmojiId=" + this.customEmojiId
                + ", alternativeText=" + this.alternativeText
                + "]";
    }
}
