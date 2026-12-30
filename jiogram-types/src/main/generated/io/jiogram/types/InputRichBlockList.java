package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.InputRichBlockListItem;
import io.jiogram.types.InputRichBlockType;
import java.util.List;

/**
 * A list of blocks, corresponding to the HTML tag &lt;ul&gt; or &lt;ol&gt; with multiple nested
 * tags &lt;li&gt;.
 *
 * @param type Type of the block, always 'list'
 * @param items Items of the list
 * @see <a href="https://core.telegram.org/bots/api#inputrichblocklist">InputRichBlockList in the Bot API</a>
 */
public record InputRichBlockList(
    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) InputRichBlockType type,
    @JsonProperty("items") List<InputRichBlockListItem> items
) implements InputRichBlock {

    public static InputRichBlockList of(List<InputRichBlockListItem> items) {
        return new InputRichBlockList(InputRichBlockType.LIST, items);
    }

    public InputRichBlockList withItems(List<InputRichBlockListItem> items) {
        return new InputRichBlockList(type, items);
    }
}
