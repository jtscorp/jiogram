package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.RichBlock;
import io.jiogram.types.RichBlockType;
import io.jiogram.types.RichText;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * A block quotation, corresponding to the HTML tag &lt;blockquote&gt;.
 *
 * @param type Type of the block, always 'blockquote'
 * @param blocks Content of the block
 * @param credit Credit of the block
 * @see <a href="https://core.telegram.org/bots/api#richblockblockquotation">RichBlockBlockQuotation in the Bot API</a>
 */
public record RichBlockBlockQuotation(
    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) RichBlockType type,
    @JsonProperty("blocks") List<RichBlock> blocks,
    @JsonProperty("credit") @Nullable RichText credit
) implements RichBlock {

    public static RichBlockBlockQuotation of(List<RichBlock> blocks) {
        return new RichBlockBlockQuotation(RichBlockType.BLOCKQUOTE, blocks, null);
    }

    public RichBlockBlockQuotation withBlocks(List<RichBlock> blocks) {
        return new RichBlockBlockQuotation(type, blocks, credit);
    }

    public RichBlockBlockQuotation withCredit(@Nullable RichText credit) {
        return new RichBlockBlockQuotation(type, blocks, credit);
    }
}
