package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.RichBlockType;
import io.jiogram.types.RichText;

/**
 * A footer, corresponding to the HTML tag &lt;footer&gt;.
 *
 * @param type Type of the block, always 'footer'
 * @param text Text of the block
 * @see <a href="https://core.telegram.org/bots/api#richblockfooter">RichBlockFooter in the Bot API</a>
 */
public record RichBlockFooter(
    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) RichBlockType type,
    @JsonProperty("text") RichText text
) implements RichBlock {

    public static RichBlockFooter of(RichText text) {
        return new RichBlockFooter(RichBlockType.FOOTER, text);
    }

    public RichBlockFooter withText(RichText text) {
        return new RichBlockFooter(type, text);
    }
}
