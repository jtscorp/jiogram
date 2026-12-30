package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.RichBlockType;

/**
 * A divider, corresponding to the HTML tag &lt;hr/&gt;.
 *
 * @param type Type of the block, always 'divider'
 * @see <a href="https://core.telegram.org/bots/api#richblockdivider">RichBlockDivider in the Bot API</a>
 */
public record RichBlockDivider(
    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) RichBlockType type
) implements RichBlock {

    public static RichBlockDivider of() {
        return new RichBlockDivider(RichBlockType.DIVIDER);
    }
}
