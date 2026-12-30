package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.RichBlock;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * An item of a list.
 *
 * @param label Label of the item
 * @param blocks The content of the item
 * @param hasCheckbox True, if the item has a checkbox
 * @param isChecked True, if the item has a checked checkbox
 * @param value For ordered lists, the numeric value of the item label
 * @param type For ordered lists, the type of the item label; must be one of 'a' for lowercase
 *     letters, 'A' for uppercase letters, 'i' for lowercase Roman numerals, 'I' for uppercase Roman
 *     numerals, or '1' for decimal numbers
 * @see <a href="https://core.telegram.org/bots/api#richblocklistitem">RichBlockListItem in the Bot API</a>
 */
public record RichBlockListItem(
    @JsonProperty("label") String label,
    @JsonProperty("blocks") List<RichBlock> blocks,
    @JsonProperty("has_checkbox") @Nullable Boolean hasCheckbox,
    @JsonProperty("is_checked") @Nullable Boolean isChecked,
    @JsonProperty("value") @Nullable Long value,
    @JsonProperty("type") @Nullable String type
) {

    public static RichBlockListItem of(String label, List<RichBlock> blocks) {
        return new RichBlockListItem(label, blocks, null, null, null, null);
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
}
