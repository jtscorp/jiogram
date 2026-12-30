package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.RichText;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

/**
 * Cell in a table.
 *
 * @see <a href="https://core.telegram.org/bots/api#richblocktablecell">RichBlockTableCell in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class RichBlockTableCell {

    @JsonProperty("text")
    private final @Nullable RichText text;

    @JsonProperty("is_header")
    private final @Nullable Boolean isHeader;

    @JsonProperty("colspan")
    private final @Nullable Long colspan;

    @JsonProperty("rowspan")
    private final @Nullable Long rowspan;

    @JsonProperty("align")
    private final String align;

    @JsonProperty("valign")
    private final String valign;

    /**
     * Creates a new {@code RichBlockTableCell} instance.
     *
     * @param text Text in the cell. If omitted, then the cell is invisible.
     * @param isHeader True, if the cell is a header cell
     * @param colspan The number of columns the cell spans if it is bigger than 1
     * @param rowspan The number of rows the cell spans if it is bigger than 1
     * @param align Horizontal cell content alignment. Currently, must be one of 'left', 'center',
     *     or 'right'.
     * @param valign Vertical cell content alignment. Currently, must be one of 'top', 'middle', or
     *     'bottom'.
     */
    @JsonCreator
    public RichBlockTableCell(
            @JsonProperty("text") @Nullable RichText text,
            @JsonProperty("is_header") @Nullable Boolean isHeader,
            @JsonProperty("colspan") @Nullable Long colspan,
            @JsonProperty("rowspan") @Nullable Long rowspan,
            @JsonProperty("align") String align,
            @JsonProperty("valign") String valign) {
        this.text = text;
        this.isHeader = isHeader;
        this.colspan = colspan;
        this.rowspan = rowspan;
        this.align = align;
        this.valign = valign;
    }

    public static RichBlockTableCell of(String align, String valign) {
        return new RichBlockTableCell(null, null, null, null, align, valign);
    }

    /**
     * Text in the cell. If omitted, then the cell is invisible.
     */
    public @Nullable RichText text() {
        return text;
    }

    /**
     * True, if the cell is a header cell
     */
    public @Nullable Boolean isHeader() {
        return isHeader;
    }

    /**
     * The number of columns the cell spans if it is bigger than 1
     */
    public @Nullable Long colspan() {
        return colspan;
    }

    /**
     * The number of rows the cell spans if it is bigger than 1
     */
    public @Nullable Long rowspan() {
        return rowspan;
    }

    /**
     * Horizontal cell content alignment. Currently, must be one of 'left', 'center', or 'right'.
     */
    public String align() {
        return align;
    }

    /**
     * Vertical cell content alignment. Currently, must be one of 'top', 'middle', or 'bottom'.
     */
    public String valign() {
        return valign;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RichBlockTableCell)) {
            return false;
        }
        RichBlockTableCell that = (RichBlockTableCell) o;
        return Objects.equals(this.text, that.text)
                && Objects.equals(this.isHeader, that.isHeader)
                && Objects.equals(this.colspan, that.colspan)
                && Objects.equals(this.rowspan, that.rowspan)
                && Objects.equals(this.align, that.align)
                && Objects.equals(this.valign, that.valign);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.text, this.isHeader, this.colspan, this.rowspan, this.align, this.valign);
    }

    @Override
    public String toString() {
        return "RichBlockTableCell[text=" + this.text
                + ", isHeader=" + this.isHeader
                + ", colspan=" + this.colspan
                + ", rowspan=" + this.rowspan
                + ", align=" + this.align
                + ", valign=" + this.valign
                + "]";
    }
}
