package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.InputRichBlock;
import java.util.List;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

/**
 * An item of a list to be sent.
 *
 * @see <a href="https://core.telegram.org/bots/api#inputrichblocklistitem">InputRichBlockListItem in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class InputRichBlockListItem {

    @JsonProperty("blocks")
    private final List<InputRichBlock> blocks;

    @JsonProperty("has_checkbox")
    private final @Nullable Boolean hasCheckbox;

    @JsonProperty("is_checked")
    private final @Nullable Boolean isChecked;

    @JsonProperty("value")
    private final @Nullable Long value;

    @JsonProperty("type")
    private final @Nullable String type;

    /**
     * Creates a new {@code InputRichBlockListItem} instance.
     *
     * @param blocks The content of the item
     * @param hasCheckbox Pass True if the item has a checkbox
     * @param isChecked Pass True if the item has a checked checkbox
     * @param value For ordered lists, the numeric value of the item label
     * @param type For ordered lists, the type of the item label; must be one of 'a' for lowercase
     *     letters, 'A' for uppercase letters, 'i' for lowercase Roman numerals, 'I' for uppercase
     *     Roman numerals, or '1' for decimal numbers
     */
    @JsonCreator
    public InputRichBlockListItem(
            @JsonProperty("blocks") List<InputRichBlock> blocks,
            @JsonProperty("has_checkbox") @Nullable Boolean hasCheckbox,
            @JsonProperty("is_checked") @Nullable Boolean isChecked,
            @JsonProperty("value") @Nullable Long value,
            @JsonProperty("type") @Nullable String type) {
        this.blocks = blocks;
        this.hasCheckbox = hasCheckbox;
        this.isChecked = isChecked;
        this.value = value;
        this.type = type;
    }

    public static InputRichBlockListItem of(List<InputRichBlock> blocks) {
        return new InputRichBlockListItem(blocks, null, null, null, null);
    }

    /**
     * The content of the item
     */
    public List<InputRichBlock> blocks() {
        return blocks;
    }

    /**
     * Pass True if the item has a checkbox
     */
    public @Nullable Boolean hasCheckbox() {
        return hasCheckbox;
    }

    /**
     * Pass True if the item has a checked checkbox
     */
    public @Nullable Boolean isChecked() {
        return isChecked;
    }

    /**
     * For ordered lists, the numeric value of the item label
     */
    public @Nullable Long value() {
        return value;
    }

    /**
     * For ordered lists, the type of the item label; must be one of 'a' for lowercase letters, 'A'
     * for uppercase letters, 'i' for lowercase Roman numerals, 'I' for uppercase Roman numerals, or
     * '1' for decimal numbers
     */
    public @Nullable String type() {
        return type;
    }

    public InputRichBlockListItem withBlocks(List<InputRichBlock> blocks) {
        return new InputRichBlockListItem(blocks, hasCheckbox, isChecked, value, type);
    }

    public InputRichBlockListItem withHasCheckbox(@Nullable Boolean hasCheckbox) {
        return new InputRichBlockListItem(blocks, hasCheckbox, isChecked, value, type);
    }

    public InputRichBlockListItem withIsChecked(@Nullable Boolean isChecked) {
        return new InputRichBlockListItem(blocks, hasCheckbox, isChecked, value, type);
    }

    public InputRichBlockListItem withValue(@Nullable Long value) {
        return new InputRichBlockListItem(blocks, hasCheckbox, isChecked, value, type);
    }

    public InputRichBlockListItem withType(@Nullable String type) {
        return new InputRichBlockListItem(blocks, hasCheckbox, isChecked, value, type);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof InputRichBlockListItem)) {
            return false;
        }
        InputRichBlockListItem that = (InputRichBlockListItem) o;
        return Objects.equals(this.blocks, that.blocks)
                && Objects.equals(this.hasCheckbox, that.hasCheckbox)
                && Objects.equals(this.isChecked, that.isChecked)
                && Objects.equals(this.value, that.value)
                && Objects.equals(this.type, that.type);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.blocks, this.hasCheckbox, this.isChecked, this.value, this.type);
    }

    @Override
    public String toString() {
        return "InputRichBlockListItem[blocks=" + this.blocks
                + ", hasCheckbox=" + this.hasCheckbox
                + ", isChecked=" + this.isChecked
                + ", value=" + this.value
                + ", type=" + this.type
                + "]";
    }
}
