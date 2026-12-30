package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.RichBlock;
import io.jiogram.types.RichBlockType;
import io.jiogram.types.RichText;
import java.util.List;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

/**
 * A block quotation, corresponding to the HTML tag &lt;blockquote&gt; with custom attribute
 * "expandable".
 *
 * @see <a href="https://core.telegram.org/bots/api#richblockexpandableblockquotation">RichBlockExpandableBlockQuotation in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class RichBlockExpandableBlockQuotation implements RichBlock {

    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY)
    private final RichBlockType type;

    @JsonProperty("blocks")
    private final List<RichBlock> blocks;

    @JsonProperty("credit")
    private final @Nullable RichText credit;

    /**
     * Creates a new {@code RichBlockExpandableBlockQuotation} instance.
     *
     * @param type Type of the block, always 'expandable_blockquote'
     * @param blocks Content of the block
     * @param credit Credit of the block
     */
    @JsonCreator
    public RichBlockExpandableBlockQuotation(
            @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) RichBlockType type,
            @JsonProperty("blocks") List<RichBlock> blocks,
            @JsonProperty("credit") @Nullable RichText credit) {
        this.type = type;
        this.blocks = blocks;
        this.credit = credit;
    }

    public static RichBlockExpandableBlockQuotation of(List<RichBlock> blocks) {
        return new RichBlockExpandableBlockQuotation(RichBlockType.EXPANDABLE_BLOCKQUOTE, blocks, null);
    }

    /**
     * Type of the block, always 'expandable_blockquote'
     */
    public RichBlockType type() {
        return type;
    }

    /**
     * Content of the block
     */
    public List<RichBlock> blocks() {
        return blocks;
    }

    /**
     * Credit of the block
     */
    public @Nullable RichText credit() {
        return credit;
    }

    public RichBlockExpandableBlockQuotation withBlocks(List<RichBlock> blocks) {
        return new RichBlockExpandableBlockQuotation(type, blocks, credit);
    }

    public RichBlockExpandableBlockQuotation withCredit(@Nullable RichText credit) {
        return new RichBlockExpandableBlockQuotation(type, blocks, credit);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RichBlockExpandableBlockQuotation)) {
            return false;
        }
        RichBlockExpandableBlockQuotation that = (RichBlockExpandableBlockQuotation) o;
        return Objects.equals(this.type, that.type)
                && Objects.equals(this.blocks, that.blocks)
                && Objects.equals(this.credit, that.credit);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.blocks, this.credit);
    }

    @Override
    public String toString() {
        return "RichBlockExpandableBlockQuotation[type=" + this.type
                + ", blocks=" + this.blocks
                + ", credit=" + this.credit
                + "]";
    }
}
