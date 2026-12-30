package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.RichBlockTableCell;
import io.jiogram.types.RichBlockType;
import io.jiogram.types.RichText;
import java.util.List;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

/**
 * A table, corresponding to the HTML tag &lt;table&gt;.
 *
 * @see <a href="https://core.telegram.org/bots/api#richblocktable">RichBlockTable in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class RichBlockTable implements RichBlock {

    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY)
    private final RichBlockType type;

    @JsonProperty("cells")
    private final List<List<RichBlockTableCell>> cells;

    @JsonProperty("is_bordered")
    private final @Nullable Boolean isBordered;

    @JsonProperty("is_striped")
    private final @Nullable Boolean isStriped;

    @JsonProperty("is_compact")
    private final @Nullable Boolean isCompact;

    @JsonProperty("caption")
    private final @Nullable RichText caption;

    /**
     * Creates a new {@code RichBlockTable} instance.
     *
     * @param type Type of the block, always 'table'
     * @param cells Cells of the table
     * @param isBordered True, if the table has borders
     * @param isStriped True, if the table is striped
     * @param isCompact True, if table cells have smaller indents
     * @param caption Caption of the table
     */
    @JsonCreator
    public RichBlockTable(
            @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) RichBlockType type,
            @JsonProperty("cells") List<List<RichBlockTableCell>> cells,
            @JsonProperty("is_bordered") @Nullable Boolean isBordered,
            @JsonProperty("is_striped") @Nullable Boolean isStriped,
            @JsonProperty("is_compact") @Nullable Boolean isCompact,
            @JsonProperty("caption") @Nullable RichText caption) {
        this.type = type;
        this.cells = cells;
        this.isBordered = isBordered;
        this.isStriped = isStriped;
        this.isCompact = isCompact;
        this.caption = caption;
    }

    public static RichBlockTable of(List<List<RichBlockTableCell>> cells) {
        return new RichBlockTable(RichBlockType.TABLE, cells, null, null, null, null);
    }

    /**
     * Type of the block, always 'table'
     */
    public RichBlockType type() {
        return type;
    }

    /**
     * Cells of the table
     */
    public List<List<RichBlockTableCell>> cells() {
        return cells;
    }

    /**
     * True, if the table has borders
     */
    public @Nullable Boolean isBordered() {
        return isBordered;
    }

    /**
     * True, if the table is striped
     */
    public @Nullable Boolean isStriped() {
        return isStriped;
    }

    /**
     * True, if table cells have smaller indents
     */
    public @Nullable Boolean isCompact() {
        return isCompact;
    }

    /**
     * Caption of the table
     */
    public @Nullable RichText caption() {
        return caption;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RichBlockTable)) {
            return false;
        }
        RichBlockTable that = (RichBlockTable) o;
        return Objects.equals(this.type, that.type)
                && Objects.equals(this.cells, that.cells)
                && Objects.equals(this.isBordered, that.isBordered)
                && Objects.equals(this.isStriped, that.isStriped)
                && Objects.equals(this.isCompact, that.isCompact)
                && Objects.equals(this.caption, that.caption);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.cells, this.isBordered, this.isStriped, this.isCompact, this.caption);
    }

    @Override
    public String toString() {
        return "RichBlockTable[type=" + this.type
                + ", cells=" + this.cells
                + ", isBordered=" + this.isBordered
                + ", isStriped=" + this.isStriped
                + ", isCompact=" + this.isCompact
                + ", caption=" + this.caption
                + "]";
    }
}
