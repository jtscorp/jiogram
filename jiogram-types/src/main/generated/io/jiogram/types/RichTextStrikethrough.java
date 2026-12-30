package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import io.jiogram.types.RichText;
import io.jiogram.types.RichTextType;

/**
 * A strikethrough text.
 *
 * @param type Type of the rich text, always 'strikethrough'
 * @param text The text
 * @see <a href="https://core.telegram.org/bots/api#richtextstrikethrough">RichTextStrikethrough in the Bot API</a>
 */
@JsonDeserialize
public record RichTextStrikethrough(
    @JsonProperty("type") RichTextType type,
    @JsonProperty("text") RichText text
) implements RichText {

    public static RichTextStrikethrough of(RichText text) {
        return new RichTextStrikethrough(RichTextType.STRIKETHROUGH, text);
    }

    public RichTextStrikethrough withText(RichText text) {
        return new RichTextStrikethrough(type, text);
    }
}
