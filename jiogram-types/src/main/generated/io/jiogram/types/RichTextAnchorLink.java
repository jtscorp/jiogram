package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import io.jiogram.types.RichText;
import io.jiogram.types.RichTextType;

/**
 * A link to an anchor.
 *
 * @param type Type of the rich text, always 'anchor_link'
 * @param text The link text
 * @param anchorName The name of the anchor. If the name is empty, then the link brings back to the
 *     top of the message.
 * @see <a href="https://core.telegram.org/bots/api#richtextanchorlink">RichTextAnchorLink in the Bot API</a>
 */
@JsonDeserialize
public record RichTextAnchorLink(
    @JsonProperty("type") RichTextType type,
    @JsonProperty("text") RichText text,
    @JsonProperty("anchor_name") String anchorName
) implements RichText {

    public static RichTextAnchorLink of(RichText text, String anchorName) {
        return new RichTextAnchorLink(RichTextType.ANCHOR_LINK, text, anchorName);
    }

    public RichTextAnchorLink withText(RichText text) {
        return new RichTextAnchorLink(type, text, anchorName);
    }

    public RichTextAnchorLink withAnchorName(String anchorName) {
        return new RichTextAnchorLink(type, text, anchorName);
    }
}
