package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.RichText;
import io.jiogram.types.RichTextType;
import tools.jackson.databind.annotation.JsonDeserialize;

/**
 * A subscript text.
 *
 * @param type Type of the rich text, always 'subscript'
 * @param text The text
 * @see <a href="https://core.telegram.org/bots/api#richtextsubscript">RichTextSubscript in the Bot API</a>
 */
@JsonDeserialize
public record RichTextSubscript(
    @JsonProperty("type") RichTextType type,
    @JsonProperty("text") RichText text
) implements RichText {

    public static RichTextSubscript of(RichText text) {
        return new RichTextSubscript(RichTextType.SUBSCRIPT, text);
    }

    public RichTextSubscript withText(RichText text) {
        return new RichTextSubscript(type, text);
    }
}
