package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.RichBlockType;

/**
 * A block with an anchor, corresponding to the HTML tag &lt;a&gt; with the attribute name.
 *
 * @param type Type of the block, always 'anchor'
 * @param name The name of the anchor
 * @see <a href="https://core.telegram.org/bots/api#richblockanchor">RichBlockAnchor in the Bot API</a>
 */
public record RichBlockAnchor(
    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) RichBlockType type,
    @JsonProperty("name") String name
) implements RichBlock {

    public static RichBlockAnchor of(String name) {
        return new RichBlockAnchor(RichBlockType.ANCHOR, name);
    }

    public RichBlockAnchor withName(String name) {
        return new RichBlockAnchor(type, name);
    }
}
