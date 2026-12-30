package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.RichText;
import org.jspecify.annotations.Nullable;

/**
 * Cell in a table.
 *
 * @param text Text in the cell. If omitted, then the cell is invisible.
 * @param isHeader True, if the cell is a header cell
 * @param colspan The number of columns the cell spans if it is bigger than 1
 * @param rowspan The number of rows the cell spans if it is bigger than 1
 * @param align Horizontal cell content alignment. Currently, must be one of 'left', 'center', or
 *     'right'.
 * @param valign Vertical cell content alignment. Currently, must be one of 'top', 'middle', or
 *     'bottom'.
 * @see <a href="https://core.telegram.org/bots/api#richblocktablecell">RichBlockTableCell in the Bot API</a>
 */
public record RichBlockTableCell(
    @JsonProperty("text") @Nullable RichText text,
    @JsonProperty("is_header") @Nullable Boolean isHeader,
    @JsonProperty("colspan") @Nullable Long colspan,
    @JsonProperty("rowspan") @Nullable Long rowspan,
    @JsonProperty("align") String align,
    @JsonProperty("valign") String valign
) {

    public static RichBlockTableCell of(String align, String valign) {
        return new RichBlockTableCell(null, null, null, null, align, valign);
    }

    public RichBlockTableCell withText(@Nullable RichText text) {
        return new RichBlockTableCell(text, isHeader, colspan, rowspan, align, valign);
    }

    public RichBlockTableCell withIsHeader(@Nullable Boolean isHeader) {
        return new RichBlockTableCell(text, isHeader, colspan, rowspan, align, valign);
    }

    public RichBlockTableCell withColspan(@Nullable Long colspan) {
        return new RichBlockTableCell(text, isHeader, colspan, rowspan, align, valign);
    }

    public RichBlockTableCell withRowspan(@Nullable Long rowspan) {
        return new RichBlockTableCell(text, isHeader, colspan, rowspan, align, valign);
    }

    public RichBlockTableCell withAlign(String align) {
        return new RichBlockTableCell(text, isHeader, colspan, rowspan, align, valign);
    }

    public RichBlockTableCell withValign(String valign) {
        return new RichBlockTableCell(text, isHeader, colspan, rowspan, align, valign);
    }
}
