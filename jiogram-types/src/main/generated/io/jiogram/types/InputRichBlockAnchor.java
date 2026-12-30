package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.InputRichBlockType;

/**
 * A block with an anchor, corresponding to the HTML tag &lt;a&gt; with the attribute name.
 *
 * @param type Type of the block, always 'anchor'
 * @param name The name of the anchor
 * @see <a href="https://core.telegram.org/bots/api#inputrichblockanchor">InputRichBlockAnchor in the Bot API</a>
 */
public record InputRichBlockAnchor(
    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) InputRichBlockType type,
    @JsonProperty("name") String name
) implements InputRichBlock {

    public static InputRichBlockAnchor of(String name) {
        return new InputRichBlockAnchor(InputRichBlockType.ANCHOR, name);
    }

    public InputRichBlockAnchor withName(String name) {
        return new InputRichBlockAnchor(type, name);
    }
}
