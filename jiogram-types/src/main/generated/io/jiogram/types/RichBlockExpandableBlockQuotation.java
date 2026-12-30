package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.RichBlock;
import io.jiogram.types.RichBlockType;
import io.jiogram.types.RichText;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * A block quotation, corresponding to the HTML tag &lt;blockquote&gt; with custom attribute
 * "expandable".
 *
 * @param type Type of the block, always 'expandable_blockquote'
 * @param blocks Content of the block
 * @param credit Credit of the block
 * @see <a href="https://core.telegram.org/bots/api#richblockexpandableblockquotation">RichBlockExpandableBlockQuotation in the Bot API</a>
 */
public record RichBlockExpandableBlockQuotation(
    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) RichBlockType type,
    @JsonProperty("blocks") List<RichBlock> blocks,
    @JsonProperty("credit") @Nullable RichText credit
) implements RichBlock {

    public static RichBlockExpandableBlockQuotation of(List<RichBlock> blocks) {
        return new RichBlockExpandableBlockQuotation(RichBlockType.EXPANDABLE_BLOCKQUOTE, blocks, null);
    }

    public RichBlockExpandableBlockQuotation withBlocks(List<RichBlock> blocks) {
        return new RichBlockExpandableBlockQuotation(type, blocks, credit);
    }

    public RichBlockExpandableBlockQuotation withCredit(@Nullable RichText credit) {
        return new RichBlockExpandableBlockQuotation(type, blocks, credit);
    }
}
