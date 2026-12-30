package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.RichBlock;
import java.util.List;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

/**
 * An item of a list.
 *
 * @see <a href="https://core.telegram.org/bots/api#richblocklistitem">RichBlockListItem in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class RichBlockListItem {

    @JsonProperty("label")
    private final String label;

    @JsonProperty("blocks")
    private final List<RichBlock> blocks;

    @JsonProperty("has_checkbox")
    private final @Nullable Boolean hasCheckbox;

    @JsonProperty("is_checked")
    private final @Nullable Boolean isChecked;

    @JsonProperty("value")
    private final @Nullable Long value;

    @JsonProperty("type")
    private final @Nullable String type;

    /**
     * Creates a new {@code RichBlockListItem} instance.
     *
     * @param label Label of the item
     * @param blocks The content of the item
     * @param hasCheckbox True, if the item has a checkbox
     * @param isChecked True, if the item has a checked checkbox
     * @param value For ordered lists, the numeric value of the item label
     * @param type For ordered lists, the type of the item label; must be one of 'a' for lowercase
     *     letters, 'A' for uppercase letters, 'i' for lowercase Roman numerals, 'I' for uppercase
     *     Roman numerals, or '1' for decimal numbers
     */
    @JsonCreator
    public RichBlockListItem(
            @JsonProperty("label") String label,
            @JsonProperty("blocks") List<RichBlock> blocks,
            @JsonProperty("has_checkbox") @Nullable Boolean hasCheckbox,
            @JsonProperty("is_checked") @Nullable Boolean isChecked,
            @JsonProperty("value") @Nullable Long value,
            @JsonProperty("type") @Nullable String type) {
        this.label = label;
        this.blocks = blocks;
        this.hasCheckbox = hasCheckbox;
        this.isChecked = isChecked;
        this.value = value;
        this.type = type;
    }

    public static RichBlockListItem of(String label, List<RichBlock> blocks) {
        return new RichBlockListItem(label, blocks, null, null, null, null);
    }

    /**
     * Label of the item
     */
    public String label() {
        return label;
    }

    /**
     * The content of the item
     */
    public List<RichBlock> blocks() {
        return blocks;
    }

    /**
     * True, if the item has a checkbox
     */
    public @Nullable Boolean hasCheckbox() {
        return hasCheckbox;
    }

    /**
     * True, if the item has a checked checkbox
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

    public RichBlockListItem withLabel(String label) {
        return new RichBlockListItem(label, blocks, hasCheckbox, isChecked, value, type);
    }

    public RichBlockListItem withBlocks(List<RichBlock> blocks) {
        return new RichBlockListItem(label, blocks, hasCheckbox, isChecked, value, type);
    }

    public RichBlockListItem withHasCheckbox(@Nullable Boolean hasCheckbox) {
        return new RichBlockListItem(label, blocks, hasCheckbox, isChecked, value, type);
    }

    public RichBlockListItem withIsChecked(@Nullable Boolean isChecked) {
        return new RichBlockListItem(label, blocks, hasCheckbox, isChecked, value, type);
    }

    public RichBlockListItem withValue(@Nullable Long value) {
        return new RichBlockListItem(label, blocks, hasCheckbox, isChecked, value, type);
    }

    public RichBlockListItem withType(@Nullable String type) {
        return new RichBlockListItem(label, blocks, hasCheckbox, isChecked, value, type);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RichBlockListItem)) {
            return false;
        }
        RichBlockListItem that = (RichBlockListItem) o;
        return Objects.equals(this.label, that.label)
                && Objects.equals(this.blocks, that.blocks)
                && Objects.equals(this.hasCheckbox, that.hasCheckbox)
                && Objects.equals(this.isChecked, that.isChecked)
                && Objects.equals(this.value, that.value)
                && Objects.equals(this.type, that.type);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.label, this.blocks, this.hasCheckbox, this.isChecked, this.value, this.type);
    }

    @Override
    public String toString() {
        return "RichBlockListItem[label=" + this.label
                + ", blocks=" + this.blocks
                + ", hasCheckbox=" + this.hasCheckbox
                + ", isChecked=" + this.isChecked
                + ", value=" + this.value
                + ", type=" + this.type
                + "]";
    }
}
