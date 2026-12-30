package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.RichBlock;
import io.jiogram.types.RichBlockType;
import io.jiogram.types.RichText;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * An expandable block for details disclosure, corresponding to the HTML tag &lt;details&gt;.
 *
 * @param type Type of the block, always 'details'
 * @param summary Always shown summary of the block
 * @param blocks Content of the block
 * @param isOpen True, if the content of the block is visible by default
 * @see <a href="https://core.telegram.org/bots/api#richblockdetails">RichBlockDetails in the Bot API</a>
 */
public record RichBlockDetails(
    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) RichBlockType type,
    @JsonProperty("summary") RichText summary,
    @JsonProperty("blocks") List<RichBlock> blocks,
    @JsonProperty("is_open") @Nullable Boolean isOpen
) implements RichBlock {

    public static RichBlockDetails of(RichText summary, List<RichBlock> blocks) {
        return new RichBlockDetails(RichBlockType.DETAILS, summary, blocks, null);
    }

    public RichBlockDetails withSummary(RichText summary) {
        return new RichBlockDetails(type, summary, blocks, isOpen);
    }

    public RichBlockDetails withBlocks(List<RichBlock> blocks) {
        return new RichBlockDetails(type, summary, blocks, isOpen);
    }

    public RichBlockDetails withIsOpen(@Nullable Boolean isOpen) {
        return new RichBlockDetails(type, summary, blocks, isOpen);
    }
}
