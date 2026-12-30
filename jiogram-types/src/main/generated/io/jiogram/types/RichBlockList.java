package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.RichBlockListItem;
import io.jiogram.types.RichBlockType;
import java.util.List;
import java.util.Objects;

/**
 * A list of blocks, corresponding to the HTML tag &lt;ul&gt; or &lt;ol&gt; with multiple nested
 * tags &lt;li&gt;.
 *
 * @see <a href="https://core.telegram.org/bots/api#richblocklist">RichBlockList in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class RichBlockList implements RichBlock {

    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY)
    private final RichBlockType type;

    @JsonProperty("items")
    private final List<RichBlockListItem> items;

    /**
     * Creates a new {@code RichBlockList} instance.
     *
     * @param type Type of the block, always 'list'
     * @param items Items of the list
     */
    @JsonCreator
    public RichBlockList(
            @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) RichBlockType type,
            @JsonProperty("items") List<RichBlockListItem> items) {
        this.type = type;
        this.items = items;
    }

    public static RichBlockList of(List<RichBlockListItem> items) {
        return new RichBlockList(RichBlockType.LIST, items);
    }

    /**
     * Type of the block, always 'list'
     */
    public RichBlockType type() {
        return type;
    }

    /**
     * Items of the list
     */
    public List<RichBlockListItem> items() {
        return items;
    }

    public RichBlockList withItems(List<RichBlockListItem> items) {
        return new RichBlockList(type, items);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RichBlockList)) {
            return false;
        }
        RichBlockList that = (RichBlockList) o;
        return Objects.equals(this.type, that.type)
                && Objects.equals(this.items, that.items);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.items);
    }

    @Override
    public String toString() {
        return "RichBlockList[type=" + this.type
                + ", items=" + this.items
                + "]";
    }
}
