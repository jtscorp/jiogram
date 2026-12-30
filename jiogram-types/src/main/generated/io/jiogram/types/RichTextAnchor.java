package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import io.jiogram.types.RichTextType;

/**
 * An anchor.
 *
 * @param type Type of the rich text, always 'anchor'
 * @param name The name of the anchor
 * @see <a href="https://core.telegram.org/bots/api#richtextanchor">RichTextAnchor in the Bot API</a>
 */
@JsonDeserialize
public record RichTextAnchor(
    @JsonProperty("type") RichTextType type,
    @JsonProperty("name") String name
) implements RichText {

    public static RichTextAnchor of(String name) {
        return new RichTextAnchor(RichTextType.ANCHOR, name);
    }

    public RichTextAnchor withName(String name) {
        return new RichTextAnchor(type, name);
    }
}
