package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import io.jiogram.types.RichText;
import io.jiogram.types.RichTextType;

/**
 * A reference.
 *
 * @param type Type of the rich text, always 'reference'
 * @param text Text of the reference
 * @param name The name of the reference
 * @see <a href="https://core.telegram.org/bots/api#richtextreference">RichTextReference in the Bot API</a>
 */
@JsonDeserialize
public record RichTextReference(
    @JsonProperty("type") RichTextType type,
    @JsonProperty("text") RichText text,
    @JsonProperty("name") String name
) implements RichText {

    public static RichTextReference of(RichText text, String name) {
        return new RichTextReference(RichTextType.REFERENCE, text, name);
    }

    public RichTextReference withText(RichText text) {
        return new RichTextReference(type, text, name);
    }

    public RichTextReference withName(String name) {
        return new RichTextReference(type, text, name);
    }
}
