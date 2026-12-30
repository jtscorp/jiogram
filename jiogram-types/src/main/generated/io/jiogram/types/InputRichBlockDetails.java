package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.InputRichBlock;
import io.jiogram.types.InputRichBlockType;
import io.jiogram.types.RichText;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * An expandable block for details disclosure, corresponding to the HTML tag &lt;details&gt;.
 *
 * @param type Type of the block, always 'details'
 * @param summary Always shown summary of the block
 * @param blocks Content of the block
 * @param isOpen Pass True if the content of the block is visible by default
 * @see <a href="https://core.telegram.org/bots/api#inputrichblockdetails">InputRichBlockDetails in the Bot API</a>
 */
public record InputRichBlockDetails(
    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) InputRichBlockType type,
    @JsonProperty("summary") RichText summary,
    @JsonProperty("blocks") List<InputRichBlock> blocks,
    @JsonProperty("is_open") @Nullable Boolean isOpen
) implements InputRichBlock {

    public static InputRichBlockDetails of(RichText summary, List<InputRichBlock> blocks) {
        return new InputRichBlockDetails(InputRichBlockType.DETAILS, summary, blocks, null);
    }

    public InputRichBlockDetails withSummary(RichText summary) {
        return new InputRichBlockDetails(type, summary, blocks, isOpen);
    }

    public InputRichBlockDetails withBlocks(List<InputRichBlock> blocks) {
        return new InputRichBlockDetails(type, summary, blocks, isOpen);
    }

    public InputRichBlockDetails withIsOpen(@Nullable Boolean isOpen) {
        return new InputRichBlockDetails(type, summary, blocks, isOpen);
    }
}
