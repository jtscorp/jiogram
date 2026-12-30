package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import io.jiogram.types.RichText;
import io.jiogram.types.RichTextType;

/**
 * A monowidth text.
 *
 * @param type Type of the rich text, always 'code'
 * @param text The text
 * @see <a href="https://core.telegram.org/bots/api#richtextcode">RichTextCode in the Bot API</a>
 */
@JsonDeserialize
public record RichTextCode(
    @JsonProperty("type") RichTextType type,
    @JsonProperty("text") RichText text
) implements RichText {

    public static RichTextCode of(RichText text) {
        return new RichTextCode(RichTextType.CODE, text);
    }

    public RichTextCode withText(RichText text) {
        return new RichTextCode(type, text);
    }
}
