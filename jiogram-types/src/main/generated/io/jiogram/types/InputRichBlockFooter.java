package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.InputRichBlockType;
import io.jiogram.types.RichText;

/**
 * A footer, corresponding to the HTML tag &lt;footer&gt;.
 *
 * @param type Type of the block, always 'footer'
 * @param text Text of the block
 * @see <a href="https://core.telegram.org/bots/api#inputrichblockfooter">InputRichBlockFooter in the Bot API</a>
 */
public record InputRichBlockFooter(
    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) InputRichBlockType type,
    @JsonProperty("text") RichText text
) implements InputRichBlock {

    public static InputRichBlockFooter of(RichText text) {
        return new InputRichBlockFooter(InputRichBlockType.FOOTER, text);
    }

    public InputRichBlockFooter withText(RichText text) {
        return new InputRichBlockFooter(type, text);
    }
}
