package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import io.jiogram.types.RichText;
import io.jiogram.types.RichTextType;

/**
 * A link to a reference.
 *
 * @param type Type of the rich text, always 'reference_link'
 * @param text The link text
 * @param referenceName The name of the reference
 * @see <a href="https://core.telegram.org/bots/api#richtextreferencelink">RichTextReferenceLink in the Bot API</a>
 */
@JsonDeserialize
public record RichTextReferenceLink(
    @JsonProperty("type") RichTextType type,
    @JsonProperty("text") RichText text,
    @JsonProperty("reference_name") String referenceName
) implements RichText {

    public static RichTextReferenceLink of(RichText text, String referenceName) {
        return new RichTextReferenceLink(RichTextType.REFERENCE_LINK, text, referenceName);
    }

    public RichTextReferenceLink withText(RichText text) {
        return new RichTextReferenceLink(type, text, referenceName);
    }

    public RichTextReferenceLink withReferenceName(String referenceName) {
        return new RichTextReferenceLink(type, text, referenceName);
    }
}
