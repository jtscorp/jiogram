package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.RichText;
import io.jiogram.types.RichTextType;
import tools.jackson.databind.annotation.JsonDeserialize;

/**
 * A marked text.
 *
 * @param type Type of the rich text, always 'marked'
 * @param text The text
 * @see <a href="https://core.telegram.org/bots/api#richtextmarked">RichTextMarked in the Bot API</a>
 */
@JsonDeserialize
public record RichTextMarked(
    @JsonProperty("type") RichTextType type,
    @JsonProperty("text") RichText text
) implements RichText {

    public static RichTextMarked of(RichText text) {
        return new RichTextMarked(RichTextType.MARKED, text);
    }

    public RichTextMarked withText(RichText text) {
        return new RichTextMarked(type, text);
    }
}
