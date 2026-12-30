package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import io.jiogram.types.RichText;
import io.jiogram.types.RichTextType;

/**
 * An italicized text.
 *
 * @param type Type of the rich text, always 'italic'
 * @param text The text
 * @see <a href="https://core.telegram.org/bots/api#richtextitalic">RichTextItalic in the Bot API</a>
 */
@JsonDeserialize
public record RichTextItalic(
    @JsonProperty("type") RichTextType type,
    @JsonProperty("text") RichText text
) implements RichText {

    public static RichTextItalic of(RichText text) {
        return new RichTextItalic(RichTextType.ITALIC, text);
    }

    public RichTextItalic withText(RichText text) {
        return new RichTextItalic(type, text);
    }
}
