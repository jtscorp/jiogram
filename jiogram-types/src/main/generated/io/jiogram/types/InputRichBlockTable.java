package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.InputRichBlockType;
import io.jiogram.types.RichBlockTableCell;
import io.jiogram.types.RichText;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * A table, corresponding to the HTML tag &lt;table&gt;.
 *
 * @param type Type of the block, always 'table'
 * @param cells Cells of the table
 * @param isBordered Pass True if the table has borders
 * @param isStriped Pass True if the table is striped
 * @param isCompact Pass True if table cells must have smaller indents
 * @param caption Caption of the table
 * @see <a href="https://core.telegram.org/bots/api#inputrichblocktable">InputRichBlockTable in the Bot API</a>
 */
public record InputRichBlockTable(
    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) InputRichBlockType type,
    @JsonProperty("cells") List<List<RichBlockTableCell>> cells,
    @JsonProperty("is_bordered") @Nullable Boolean isBordered,
    @JsonProperty("is_striped") @Nullable Boolean isStriped,
    @JsonProperty("is_compact") @Nullable Boolean isCompact,
    @JsonProperty("caption") @Nullable RichText caption
) implements InputRichBlock {

    public static InputRichBlockTable of(List<List<RichBlockTableCell>> cells) {
        return new InputRichBlockTable(InputRichBlockType.TABLE, cells, null, null, null, null);
    }

    public InputRichBlockTable withCells(List<List<RichBlockTableCell>> cells) {
        return new InputRichBlockTable(type, cells, isBordered, isStriped, isCompact, caption);
    }

    public InputRichBlockTable withIsBordered(@Nullable Boolean isBordered) {
        return new InputRichBlockTable(type, cells, isBordered, isStriped, isCompact, caption);
    }

    public InputRichBlockTable withIsStriped(@Nullable Boolean isStriped) {
        return new InputRichBlockTable(type, cells, isBordered, isStriped, isCompact, caption);
    }

    public InputRichBlockTable withIsCompact(@Nullable Boolean isCompact) {
        return new InputRichBlockTable(type, cells, isBordered, isStriped, isCompact, caption);
    }

    public InputRichBlockTable withCaption(@Nullable RichText caption) {
        return new InputRichBlockTable(type, cells, isBordered, isStriped, isCompact, caption);
    }
}
