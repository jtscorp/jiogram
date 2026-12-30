package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.InputRichBlockType;
import io.jiogram.types.RichText;

/**
 * A text paragraph, corresponding to the HTML tag &lt;p&gt;.
 *
 * @param type Type of the block, always 'paragraph'
 * @param text Text of the block
 * @see <a href="https://core.telegram.org/bots/api#inputrichblockparagraph">InputRichBlockParagraph in the Bot API</a>
 */
public record InputRichBlockParagraph(
    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) InputRichBlockType type,
    @JsonProperty("text") RichText text
) implements InputRichBlock {

    public static InputRichBlockParagraph of(RichText text) {
        return new InputRichBlockParagraph(InputRichBlockType.PARAGRAPH, text);
    }

    public InputRichBlockParagraph withText(RichText text) {
        return new InputRichBlockParagraph(type, text);
    }
}
