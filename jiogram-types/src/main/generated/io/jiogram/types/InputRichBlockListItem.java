package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.InputRichBlock;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * An item of a list to be sent.
 *
 * @param blocks The content of the item
 * @param hasCheckbox Pass True if the item has a checkbox
 * @param isChecked Pass True if the item has a checked checkbox
 * @param value For ordered lists, the numeric value of the item label
 * @param type For ordered lists, the type of the item label; must be one of 'a' for lowercase
 *     letters, 'A' for uppercase letters, 'i' for lowercase Roman numerals, 'I' for uppercase Roman
 *     numerals, or '1' for decimal numbers
 * @see <a href="https://core.telegram.org/bots/api#inputrichblocklistitem">InputRichBlockListItem in the Bot API</a>
 */
public record InputRichBlockListItem(
    @JsonProperty("blocks") List<InputRichBlock> blocks,
    @JsonProperty("has_checkbox") @Nullable Boolean hasCheckbox,
    @JsonProperty("is_checked") @Nullable Boolean isChecked,
    @JsonProperty("value") @Nullable Long value,
    @JsonProperty("type") @Nullable String type
) {

    public static InputRichBlockListItem of(List<InputRichBlock> blocks) {
        return new InputRichBlockListItem(blocks, null, null, null, null);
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
}
