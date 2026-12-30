package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import io.jiogram.types.RichText;
import io.jiogram.types.RichTextType;

/**
 * An underlined text.
 *
 * @param type Type of the rich text, always 'underline'
 * @param text The text
 * @see <a href="https://core.telegram.org/bots/api#richtextunderline">RichTextUnderline in the Bot API</a>
 */
@JsonDeserialize
public record RichTextUnderline(
    @JsonProperty("type") RichTextType type,
    @JsonProperty("text") RichText text
) implements RichText {

    public static RichTextUnderline of(RichText text) {
        return new RichTextUnderline(RichTextType.UNDERLINE, text);
    }

    public RichTextUnderline withText(RichText text) {
        return new RichTextUnderline(type, text);
    }
}
