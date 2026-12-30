package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import io.jiogram.types.RichText;
import io.jiogram.types.RichTextType;

/**
 * A text covered by a spoiler.
 *
 * @param type Type of the rich text, always 'spoiler'
 * @param text The text
 * @see <a href="https://core.telegram.org/bots/api#richtextspoiler">RichTextSpoiler in the Bot API</a>
 */
@JsonDeserialize
public record RichTextSpoiler(
    @JsonProperty("type") RichTextType type,
    @JsonProperty("text") RichText text
) implements RichText {

    public static RichTextSpoiler of(RichText text) {
        return new RichTextSpoiler(RichTextType.SPOILER, text);
    }

    public RichTextSpoiler withText(RichText text) {
        return new RichTextSpoiler(type, text);
    }
}
