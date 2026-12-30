package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.InputRichBlock;
import io.jiogram.types.InputRichBlockType;
import io.jiogram.types.RichText;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * A block quotation, corresponding to the HTML tag &lt;blockquote&gt;.
 *
 * @param type Type of the block, always 'blockquote'
 * @param blocks Content of the block
 * @param credit Credit of the block
 * @see <a href="https://core.telegram.org/bots/api#inputrichblockblockquotation">InputRichBlockBlockQuotation in the Bot API</a>
 */
public record InputRichBlockBlockQuotation(
    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) InputRichBlockType type,
    @JsonProperty("blocks") List<InputRichBlock> blocks,
    @JsonProperty("credit") @Nullable RichText credit
) implements InputRichBlock {

    public static InputRichBlockBlockQuotation of(List<InputRichBlock> blocks) {
        return new InputRichBlockBlockQuotation(InputRichBlockType.BLOCKQUOTE, blocks, null);
    }

    public InputRichBlockBlockQuotation withBlocks(List<InputRichBlock> blocks) {
        return new InputRichBlockBlockQuotation(type, blocks, credit);
    }

    public InputRichBlockBlockQuotation withCredit(@Nullable RichText credit) {
        return new InputRichBlockBlockQuotation(type, blocks, credit);
    }
}
