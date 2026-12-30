package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.RichBlockTableCell;
import io.jiogram.types.RichBlockType;
import io.jiogram.types.RichText;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * A table, corresponding to the HTML tag &lt;table&gt;.
 *
 * @param type Type of the block, always 'table'
 * @param cells Cells of the table
 * @param isBordered True, if the table has borders
 * @param isStriped True, if the table is striped
 * @param isCompact True, if table cells have smaller indents
 * @param caption Caption of the table
 * @see <a href="https://core.telegram.org/bots/api#richblocktable">RichBlockTable in the Bot API</a>
 */
public record RichBlockTable(
    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) RichBlockType type,
    @JsonProperty("cells") List<List<RichBlockTableCell>> cells,
    @JsonProperty("is_bordered") @Nullable Boolean isBordered,
    @JsonProperty("is_striped") @Nullable Boolean isStriped,
    @JsonProperty("is_compact") @Nullable Boolean isCompact,
    @JsonProperty("caption") @Nullable RichText caption
) implements RichBlock {

    public static RichBlockTable of(List<List<RichBlockTableCell>> cells) {
        return new RichBlockTable(RichBlockType.TABLE, cells, null, null, null, null);
    }

    public RichBlockTable withCells(List<List<RichBlockTableCell>> cells) {
        return new RichBlockTable(type, cells, isBordered, isStriped, isCompact, caption);
    }

    public RichBlockTable withIsBordered(@Nullable Boolean isBordered) {
        return new RichBlockTable(type, cells, isBordered, isStriped, isCompact, caption);
    }

    public RichBlockTable withIsStriped(@Nullable Boolean isStriped) {
        return new RichBlockTable(type, cells, isBordered, isStriped, isCompact, caption);
    }

    public RichBlockTable withIsCompact(@Nullable Boolean isCompact) {
        return new RichBlockTable(type, cells, isBordered, isStriped, isCompact, caption);
    }

    public RichBlockTable withCaption(@Nullable RichText caption) {
        return new RichBlockTable(type, cells, isBordered, isStriped, isCompact, caption);
    }
}
