package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.RichBlockType;
import io.jiogram.types.RichText;
import org.jspecify.annotations.Nullable;

/**
 * A quotation with centered text, loosely corresponding to the HTML tag &lt;aside&gt;.
 *
 * @param type Type of the block, always 'pullquote'
 * @param text Text of the block
 * @param credit Credit of the block
 * @see <a href="https://core.telegram.org/bots/api#richblockpullquotation">RichBlockPullQuotation in the Bot API</a>
 */
public record RichBlockPullQuotation(
    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) RichBlockType type,
    @JsonProperty("text") RichText text,
    @JsonProperty("credit") @Nullable RichText credit
) implements RichBlock {

    public static RichBlockPullQuotation of(RichText text) {
        return new RichBlockPullQuotation(RichBlockType.PULLQUOTE, text, null);
    }

    public RichBlockPullQuotation withText(RichText text) {
        return new RichBlockPullQuotation(type, text, credit);
    }

    public RichBlockPullQuotation withCredit(@Nullable RichText credit) {
        return new RichBlockPullQuotation(type, text, credit);
    }
}
