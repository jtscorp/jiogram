package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.InputRichBlockType;
import io.jiogram.types.RichText;
import org.jspecify.annotations.Nullable;

/**
 * A quotation with centered text, loosely corresponding to the HTML tag &lt;aside&gt;.
 *
 * @param type Type of the block, always 'pullquote'
 * @param text Text of the block
 * @param credit Credit of the block
 * @see <a href="https://core.telegram.org/bots/api#inputrichblockpullquotation">InputRichBlockPullQuotation in the Bot API</a>
 */
public record InputRichBlockPullQuotation(
    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) InputRichBlockType type,
    @JsonProperty("text") RichText text,
    @JsonProperty("credit") @Nullable RichText credit
) implements InputRichBlock {

    public static InputRichBlockPullQuotation of(RichText text) {
        return new InputRichBlockPullQuotation(InputRichBlockType.PULLQUOTE, text, null);
    }

    public InputRichBlockPullQuotation withText(RichText text) {
        return new InputRichBlockPullQuotation(type, text, credit);
    }

    public InputRichBlockPullQuotation withCredit(@Nullable RichText credit) {
        return new InputRichBlockPullQuotation(type, text, credit);
    }
}
