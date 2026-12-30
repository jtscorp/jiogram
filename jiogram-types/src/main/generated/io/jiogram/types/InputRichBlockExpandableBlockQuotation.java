package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.InputRichBlock;
import io.jiogram.types.InputRichBlockType;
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
 * @see <a href="https://core.telegram.org/bots/api#inputrichblockexpandableblockquotation">InputRichBlockExpandableBlockQuotation in the Bot API</a>
 */
public record InputRichBlockExpandableBlockQuotation(
    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) InputRichBlockType type,
    @JsonProperty("blocks") List<InputRichBlock> blocks,
    @JsonProperty("credit") @Nullable RichText credit
) implements InputRichBlock {

    public static InputRichBlockExpandableBlockQuotation of(List<InputRichBlock> blocks) {
        return new InputRichBlockExpandableBlockQuotation(InputRichBlockType.EXPANDABLE_BLOCKQUOTE, blocks, null);
    }

    public InputRichBlockExpandableBlockQuotation withBlocks(List<InputRichBlock> blocks) {
        return new InputRichBlockExpandableBlockQuotation(type, blocks, credit);
    }

    public InputRichBlockExpandableBlockQuotation withCredit(@Nullable RichText credit) {
        return new InputRichBlockExpandableBlockQuotation(type, blocks, credit);
    }
}
