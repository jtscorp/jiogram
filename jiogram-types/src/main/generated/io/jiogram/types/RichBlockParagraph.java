package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.RichBlockType;
import io.jiogram.types.RichText;

/**
 * A text paragraph, corresponding to the HTML tag &lt;p&gt;.
 *
 * @param type Type of the block, always 'paragraph'
 * @param text Text of the block
 * @see <a href="https://core.telegram.org/bots/api#richblockparagraph">RichBlockParagraph in the Bot API</a>
 */
public record RichBlockParagraph(
    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) RichBlockType type,
    @JsonProperty("text") RichText text
) implements RichBlock {

    public static RichBlockParagraph of(RichText text) {
        return new RichBlockParagraph(RichBlockType.PARAGRAPH, text);
    }

    public RichBlockParagraph withText(RichText text) {
        return new RichBlockParagraph(type, text);
    }
}
