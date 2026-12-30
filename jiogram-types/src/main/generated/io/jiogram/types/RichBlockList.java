package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.RichBlockListItem;
import io.jiogram.types.RichBlockType;
import java.util.List;

/**
 * A list of blocks, corresponding to the HTML tag &lt;ul&gt; or &lt;ol&gt; with multiple nested
 * tags &lt;li&gt;.
 *
 * @param type Type of the block, always 'list'
 * @param items Items of the list
 * @see <a href="https://core.telegram.org/bots/api#richblocklist">RichBlockList in the Bot API</a>
 */
public record RichBlockList(
    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) RichBlockType type,
    @JsonProperty("items") List<RichBlockListItem> items
) implements RichBlock {

    public static RichBlockList of(List<RichBlockListItem> items) {
        return new RichBlockList(RichBlockType.LIST, items);
    }

    public RichBlockList withItems(List<RichBlockListItem> items) {
        return new RichBlockList(type, items);
    }
}
