package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.InputRichBlockType;

/**
 * A divider, corresponding to the HTML tag &lt;hr/&gt;.
 *
 * @param type Type of the block, always 'divider'
 * @see <a href="https://core.telegram.org/bots/api#inputrichblockdivider">InputRichBlockDivider in the Bot API</a>
 */
public record InputRichBlockDivider(
    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) InputRichBlockType type
) implements InputRichBlock {

    public static InputRichBlockDivider of() {
        return new InputRichBlockDivider(InputRichBlockType.DIVIDER);
    }
}
