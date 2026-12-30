package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.RichText;
import io.jiogram.types.RichTextType;
import tools.jackson.databind.annotation.JsonDeserialize;

/**
 * A superscript text.
 *
 * @param type Type of the rich text, always 'superscript'
 * @param text The text
 * @see <a href="https://core.telegram.org/bots/api#richtextsuperscript">RichTextSuperscript in the Bot API</a>
 */
@JsonDeserialize
public record RichTextSuperscript(
    @JsonProperty("type") RichTextType type,
    @JsonProperty("text") RichText text
) implements RichText {

    public static RichTextSuperscript of(RichText text) {
        return new RichTextSuperscript(RichTextType.SUPERSCRIPT, text);
    }

    public RichTextSuperscript withText(RichText text) {
        return new RichTextSuperscript(type, text);
    }
}
