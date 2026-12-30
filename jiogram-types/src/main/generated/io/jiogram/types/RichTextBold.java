package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import io.jiogram.types.RichText;
import io.jiogram.types.RichTextType;

/**
 * A bold text.
 *
 * @param type Type of the rich text, always 'bold'
 * @param text The text
 * @see <a href="https://core.telegram.org/bots/api#richtextbold">RichTextBold in the Bot API</a>
 */
@JsonDeserialize
public record RichTextBold(
    @JsonProperty("type") RichTextType type,
    @JsonProperty("text") RichText text
) implements RichText {

    public static RichTextBold of(RichText text) {
        return new RichTextBold(RichTextType.BOLD, text);
    }

    public RichTextBold withText(RichText text) {
        return new RichTextBold(type, text);
    }
}
