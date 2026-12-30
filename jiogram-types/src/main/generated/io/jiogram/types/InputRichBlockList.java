package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.InputRichBlockListItem;
import io.jiogram.types.InputRichBlockType;
import java.util.List;
import java.util.Objects;

/**
 * A list of blocks, corresponding to the HTML tag &lt;ul&gt; or &lt;ol&gt; with multiple nested
 * tags &lt;li&gt;.
 *
 * @see <a href="https://core.telegram.org/bots/api#inputrichblocklist">InputRichBlockList in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class InputRichBlockList implements InputRichBlock {

    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY)
    private final InputRichBlockType type;

    @JsonProperty("items")
    private final List<InputRichBlockListItem> items;

    /**
     * Creates a new {@code InputRichBlockList} instance.
     *
     * @param type Type of the block, always 'list'
     * @param items Items of the list
     */
    @JsonCreator
    public InputRichBlockList(
            @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) InputRichBlockType type,
            @JsonProperty("items") List<InputRichBlockListItem> items) {
        this.type = type;
        this.items = items;
    }

    public static InputRichBlockList of(List<InputRichBlockListItem> items) {
        return new InputRichBlockList(InputRichBlockType.LIST, items);
    }

    /**
     * Type of the block, always 'list'
     */
    public InputRichBlockType type() {
        return type;
    }

    /**
     * Items of the list
     */
    public List<InputRichBlockListItem> items() {
        return items;
    }

    public InputRichBlockList withItems(List<InputRichBlockListItem> items) {
        return new InputRichBlockList(type, items);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof InputRichBlockList)) {
            return false;
        }
        InputRichBlockList that = (InputRichBlockList) o;
        return Objects.equals(this.type, that.type)
                && Objects.equals(this.items, that.items);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.items);
    }

    @Override
    public String toString() {
        return "InputRichBlockList[type=" + this.type
                + ", items=" + this.items
                + "]";
    }
}
